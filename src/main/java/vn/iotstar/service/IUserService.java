package vn.iotstar.service;

import java.util.List;
import vn.iotstar.models.User;

public interface IUserService {
    
    // Đăng nhập
    User login(String email, String password);

    // Đăng ký
    boolean register(String email, String password, String fullname, Integer phone);

    // Kiểm tra tồn tại
    boolean checkExistEmail(String email);
    boolean checkExistPhone(Integer phone);

    // CRUD
    void insert(User user);   // Thêm user mới
    void update(User user);   // Cập nhật user
    void delete(int id);      // Xóa user

    // Truy vấn
    List<User> findAll();
    User findById(int id);
    User findByUsername(String username);
    User findByEmail(String email);
    User findByPhone(int phone);

    // Cập nhật mật khẩu hoặc quyền (tùy chỉnh)
    boolean updatePwd(User user, String newPassword);
}
