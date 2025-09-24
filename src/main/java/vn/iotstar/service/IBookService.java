package vn.iotstar.service;

import vn.iotstar.models.Book;
import java.util.List;

public interface IBookService {
    List<Book> findAll();
    Book findById(int id);
    void insert(Book book);
    void update(Book book);
    void delete(int id);
}
