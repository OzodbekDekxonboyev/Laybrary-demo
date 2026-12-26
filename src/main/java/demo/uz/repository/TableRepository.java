package demo.uz.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class TableRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createdTable(){
        String profile  = "create table if not exists profile(" +
                " id serial primary key, " +
                "name varchar(25) not null, " +
                "surname varchar(25) not null, " +
                "login varchar(25) not null unique," +
                "password varchar(255) not null," +
                "phone varchar(12) not null," +
                "status varchar(15) not null check (status in ('ACTIVE','BLOCK'))," +
                "role varchar(15) not null check (role in ('STUDENT','STAFF','ADMIN'))," +
                "created_data timestamp  default now())";
        executeTable(profile);

        String category = "create table if not exists category(" +
                "id serial primary key " +
                ", title varchar(100) not null," +
                "created_data timestamp default now()," +
                "visible boolean default true)";
        executeTable(category);

        String book = "create table if not exists book (" +
                "id serial primary key ," +
                "title varchar(200) not null ," +
                "author varchar(150) not null ," +
                "category_id int not null ," +
                "publish_data date not null ," +
                "available_day int not null check (available_day > 0)," +
                "created_data timestamp default now()," +
                "visible boolean default true ," +
                "constraint fk_category_id foreign key (category_id )references category(id))";
        executeTable(book);

        executeTable("alter table profile alter column password type varchar(255)");
        executeTable("alter table category alter column title type varchar(100)");
        executeTable("alter table book alter column title type varchar(200)");
        executeTable("alter table book alter column author type varchar(150)");
        executeTable("create unique index if not exists profile_login_lower_uq on profile (lower(login))");
        executeTable("create unique index if not exists category_title_lower_uq on category (lower(title))");

        String takenBook = "create table if not exists taken_book(" +
                "id serial primary key," +
                "student_id int not null references profile(id)," +
                "book_id int not null references book(id)," +
                "created_date date not null default current_date," +
                "due_date date not null," +
                "returned_date date," +
                "status varchar(15) not null check (status in ('TOOK', 'RETURNED'))," +
                "note varchar(500)," +
                "check ((status='TOOK' and returned_date is null) or (status='RETURNED' and returned_date is not null)))";
        executeTable(takenBook);
        executeTable("create index if not exists taken_book_student_created_idx on taken_book (student_id, created_date desc)");
        executeTable("create index if not exists taken_book_due_idx on taken_book (due_date) where status = 'TOOK'");
        executeTable("create unique index if not exists taken_book_one_active_copy_uq on taken_book (book_id) where status = 'TOOK'");


    }
    public  void executeTable(String sql){
        jdbcTemplate.execute(sql);
    }
}
