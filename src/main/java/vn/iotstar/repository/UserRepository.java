package vn.iotstar.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import vn.iotstar.models.User;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Mapper để map dữ liệu từ ResultSet sang đối tượng User
    private RowMapper<User> userRowMapper = new RowMapper<User>() {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setEmail(rs.getString("email"));
            user.setFullName(rs.getString("fullname"));
            user.setPhone(rs.getInt("phone"));
            user.setPassword(rs.getString("passwd"));
            user.setSignupDate(rs.getTimestamp("signup_date"));
            user.setLastLogin(rs.getTimestamp("last_login"));
            user.setIsAdmin(rs.getBoolean("is_admin"));
            user.setAvatar(rs.getString("avatar"));
            return user;
        }
    };

    // Lấy toàn bộ user
    public List<User> findAll() {
        String sql = "SELECT * FROM Users";
        return jdbcTemplate.query(sql, userRowMapper);
    }

    // Tìm theo email
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM Users WHERE email = ?";
        List<User> users = jdbcTemplate.query(sql, userRowMapper, email);
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }

    // Tìm theo phone
    public Optional<User> findByPhone(int phone) {
        String sql = "SELECT * FROM Users WHERE phone = ?";
        List<User> users = jdbcTemplate.query(sql, userRowMapper, phone);
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }

    // Tìm theo username (mình giả định username = fullName hoặc có cột riêng)
    public Optional<User> findByUsername(String username) {
        String sql = "SELECT * FROM Users WHERE fullname = ?";
        List<User> users = jdbcTemplate.query(sql, userRowMapper, username);
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }

    // Thêm user mới
    public int save(User user) {
        String sql = "INSERT INTO Users (email, fullname, phone, passwd, signup_date, last_login, is_admin, avatar) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                user.getEmail(),
                user.getFullName(),
                user.getPhone(),
                user.getPassword(),
                user.getSignupDate(),
                user.getLastLogin(),
                user.getIsAdmin(),
                user.getAvatar()
        );
    }

    // Cập nhật user
    public int update(User user) {
        String sql = "UPDATE Users SET email=?, fullname=?, phone=?, passwd=?, signup_date=?, last_login=?, is_admin=?, avatar=? "
                   + "WHERE id=?";
        return jdbcTemplate.update(sql,
                user.getEmail(),
                user.getFullName(),
                user.getPhone(),
                user.getPassword(),
                user.getSignupDate(),
                user.getLastLogin(),
                user.getIsAdmin(),
                user.getAvatar(),
                user.getId()
        );
    }

    // Xóa user theo id
    public int deleteById(int id) {
        String sql = "DELETE FROM Users WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    // Tìm theo id
    public Optional<User> findById(int id) {
        String sql = "SELECT * FROM Users WHERE id=?";
        List<User> users = jdbcTemplate.query(sql, userRowMapper, id);
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }
}
