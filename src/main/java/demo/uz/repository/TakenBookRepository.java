package demo.uz.repository;

import demo.uz.dto.TakenBook;
import demo.uz.enums.LoanStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TakenBookRepository {
    private static final String SELECT = "select t.*, p.name || ' ' || p.surname as student_name, b.title as book_title " +
            "from taken_book t join profile p on p.id=t.student_id join book b on b.id=t.book_id ";

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Integer lockVisibleBookAndGetLoanDays(Integer bookId) {
        List<Integer> days = jdbcTemplate.query("select available_day from book where id=? and visible=true for update",
                (rs, rowNum) -> rs.getInt(1), bookId);
        return days.isEmpty() ? null : days.get(0);
    }

    public boolean hasActiveLoan(Integer bookId) {
        Integer count = jdbcTemplate.queryForObject("select count(*) from taken_book where book_id=? and status='TOOK'",
                Integer.class, bookId);
        return count != null && count > 0;
    }

    public int create(Integer studentId, Integer bookId, Date borrowedDate, Date dueDate, String note) {
        return jdbcTemplate.update("insert into taken_book(student_id,book_id,created_date,due_date,status,note) values(?,?,?,?,?,?)",
                studentId, bookId, borrowedDate, dueDate, LoanStatus.TOOK.name(), note);
    }

    public int returnForStudent(Integer loanId, Integer studentId, Date returnedDate) {
        return jdbcTemplate.update("update taken_book set status='RETURNED',returned_date=? " +
                "where id=? and student_id=? and status='TOOK'", returnedDate, loanId, studentId);
    }

    public int returnByStaff(Integer loanId, Date returnedDate) {
        return jdbcTemplate.update("update taken_book set status='RETURNED',returned_date=? where id=? and status='TOOK'",
                returnedDate, loanId);
    }

    public List<TakenBook> activeForStudent(Integer studentId) {
        return jdbcTemplate.query(SELECT + "where t.student_id=? and t.status='TOOK' order by t.due_date, t.id",
                this::mapLoan, studentId);
    }

    public List<TakenBook> historyForStudent(Integer studentId) {
        return jdbcTemplate.query(SELECT + "where t.student_id=? order by t.created_date desc, t.id desc",
                this::mapLoan, studentId);
    }

    public List<TakenBook> activeLoans() {
        return jdbcTemplate.query(SELECT + "where t.status='TOOK' order by t.due_date, p.surname, p.name",
                this::mapLoan);
    }

    public List<TakenBook> overdueLoans() {
        return jdbcTemplate.query(SELECT + "where t.status='TOOK' and t.due_date < current_date order by t.due_date",
                this::mapLoan);
    }

    public List<TakenBook> overdueForStudent(Integer studentId) {
        return jdbcTemplate.query(SELECT + "where t.student_id=? and t.status='TOOK' and t.due_date < current_date order by t.due_date",
                this::mapLoan, studentId);
    }

    public List<TakenBook> historyForBook(Integer bookId) {
        return jdbcTemplate.query(SELECT + "where t.book_id=? order by t.created_date desc, t.id desc",
                this::mapLoan, bookId);
    }

    public List<TakenBook> allHistory() {
        return jdbcTemplate.query(SELECT + "order by t.created_date desc, t.id desc", this::mapLoan);
    }

    public List<StudentBookCount> countByStudent() {
        return jdbcTemplate.query("select p.id, p.name || ' ' || p.surname as student_name, count(t.id) as book_count " +
                        "from profile p left join taken_book t on t.student_id=p.id where p.role='STUDENT' " +
                        "group by p.id,p.name,p.surname order by book_count desc,p.surname,p.name",
                (rs, rowNum) -> new StudentBookCount(rs.getInt("id"), rs.getString("student_name"), rs.getLong("book_count")));
    }

    private TakenBook mapLoan(ResultSet rs, int rowNum) throws SQLException {
        TakenBook loan = new TakenBook();
        loan.setId(rs.getInt("id"));
        loan.setStudentId(rs.getInt("student_id"));
        loan.setBookId(rs.getInt("book_id"));
        loan.setStudentName(rs.getString("student_name"));
        loan.setBookTitle(rs.getString("book_title"));
        loan.setCreatedDate(rs.getDate("created_date").toLocalDate());
        loan.setDueDate(rs.getDate("due_date").toLocalDate());
        Date returned = rs.getDate("returned_date");
        loan.setReturnedDate(returned == null ? null : returned.toLocalDate());
        loan.setStatus(LoanStatus.valueOf(rs.getString("status")));
        loan.setNote(rs.getString("note"));
        return loan;
    }

    public record StudentBookCount(Integer studentId, String studentName, long count) { }
}