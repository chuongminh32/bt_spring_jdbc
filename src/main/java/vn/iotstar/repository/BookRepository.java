package vn.iotstar.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import vn.iotstar.models.Book;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 📌 RowMapper để map ResultSet -> Book object
    private RowMapper<Book> bookRowMapper = new RowMapper<Book>() {
        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
            Book book = new Book();
            book.setBookId(rs.getInt("bookid"));              // PK
            book.setIsbn(rs.getString("isbn"));
            book.setTitle(rs.getString("title"));
            book.setPublisher(rs.getString("publisher"));
            book.setPrice(rs.getDouble("price"));
            book.setDescription(rs.getString("description"));
            book.setPublishDate(rs.getDate("publish_date"));
            book.setCoverImage(rs.getString("cover_image"));
            book.setQuantity(rs.getInt("quantity"));
            return book;
        }
    };

    // 📌 Lấy toàn bộ sách
    public List<Book> findAll() {
        String sql = "SELECT * FROM Books";
        return jdbcTemplate.query(sql, bookRowMapper);
    }

    // 📌 Tìm theo ID
    public Optional<Book> findById(int id) {
        String sql = "SELECT * FROM Books WHERE bookid = ?";
        List<Book> result = jdbcTemplate.query(sql, bookRowMapper, id);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    // 📌 Thêm sách mới
    public int save(Book book) {
        String sql = "INSERT INTO Books (isbn, title, publisher, price, description, publish_date, cover_image, quantity) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                book.getIsbn(),
                book.getTitle(),
                book.getPublisher(),
                book.getPrice(),
                book.getDescription(),
                book.getPublishDate(),
                book.getCoverImage(),
                book.getQuantity()
        );
    }

    // 📌 Cập nhật sách
    public int update(Book book) {
        String sql = "UPDATE Books SET isbn=?, title=?, publisher=?, price=?, description=?, publish_date=?, cover_image=?, quantity=? "
                   + "WHERE bookid=?";
        return jdbcTemplate.update(sql,
                book.getIsbn(),
                book.getTitle(),
                book.getPublisher(),
                book.getPrice(),
                book.getDescription(),
                book.getPublishDate(),
                book.getCoverImage(),
                book.getQuantity(),
                book.getBookId()
        );
    }

    // 📌 Xóa theo ID
    public int deleteById(int id) {
        String sql = "DELETE FROM Books WHERE bookid=?";
        return jdbcTemplate.update(sql, id);
    }
}
