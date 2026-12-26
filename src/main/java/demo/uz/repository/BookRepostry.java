package demo.uz.repository;

import demo.uz.dto.Book;
import demo.uz.dto.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
@Repository
public class BookRepostry {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Book book){
        String sql = "insert into book ( title ,  author, category_id , publish_data , available_day , created_data,visible ) values " +
                "(?,?,?,?,?,?,?)";
        return jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getCategoryId(),
                Date.valueOf(book.getPublishDate()), book.getAvailableDay(), Timestamp.valueOf(book.getCreatedDate()),
                book.isVisible());
    }

    public List<Book> getAll(){
        return jdbcTemplate.query(selectSql() + " where b.visible=true and c.visible=true order by b.id",
                this::mapBook);
    }

    public List<Book> search(String query){
        String pattern = "%" + query.trim().toLowerCase(java.util.Locale.ROOT) + "%";
        return jdbcTemplate.query(selectSql() +
                        " where b.visible=true and c.visible=true and (lower(b.title) like ? or lower(b.author) like ?) order by b.id",
                this::mapBook, pattern, pattern);
    }

    public List<Book> getByCategory(Integer categoryId) {
        return jdbcTemplate.query(selectSql() + " where b.visible=true and c.visible=true and b.category_id=? order by b.title",
                this::mapBook, categoryId);
    }

    public Book getById(Integer id) {
        List<Book> books = jdbcTemplate.query(selectSql() + " where b.id=? and b.visible=true and c.visible=true",
                this::mapBook, id);
        return books.isEmpty() ? null : books.get(0);
    }

    public int update(Book book) {
        return jdbcTemplate.update("update book set title=?, author=?, category_id=?, publish_data=?, available_day=? where id=? and visible=true",
                book.getTitle(), book.getAuthor(), book.getCategoryId(), Date.valueOf(book.getPublishDate()),
                book.getAvailableDay(), book.getId());
    }

    public int delete(Integer bookId) {
        return jdbcTemplate.update("update book set visible=false where id=? and visible=true", bookId);
    }

    private String selectSql() {
        return "select b.*, c.title as category_name from book b join category c on c.id=b.category_id";
    }

    private Book mapBook(ResultSet rs, int rowNum) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setCategoryId(rs.getInt("category_id"));
        Date publishDate = rs.getDate("publish_data");
        book.setPublishDate(publishDate == null ? null : publishDate.toLocalDate());
        book.setAvailableDay(rs.getInt("available_day"));
        Timestamp created = rs.getTimestamp("created_data");
        book.setCreatedDate(created == null ? null : created.toLocalDateTime());
        book.setVisible(rs.getBoolean("visible"));
        Category category = new Category();
        category.setId(rs.getInt("category_id"));
        category.setTitle(rs.getString("category_name"));
        book.setCategory(category);
        return book;
    }
}

