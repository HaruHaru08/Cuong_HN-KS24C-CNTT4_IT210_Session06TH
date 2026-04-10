package com.example.it210_session06.controller;

import com.example.it210_session06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping
public class BookController {
    List<Book> bookList= new ArrayList<>(Arrays.asList(
          new Book(1,"Dế Mèn Phiêu Lưu Ký","Tô Hoài",220000),
          new Book(2,"Nhật Ký Đặng Thùy Trâm","Đặng Thùy Trâm",250000),
          new Book(3,"Cánh Đồng Bất Tận","Nguyễn Ngọc Tư",122000),
          new Book(4,"Cho Tôi Xin Một Vé Đi Tuổi Thơ ","Nguyễn Nhật ÁNh",222000)
    ));

    @RequestMapping("/books")
    public String Book(Model model){
        model.addAttribute("bookList",bookList);
        return  "bookList";
    }
    @RequestMapping("/books/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model){
        Optional<Book> foundBook = bookList.stream().filter(b -> b.getId() == id).findFirst();
        if (foundBook.isPresent()) {
            model.addAttribute("book", foundBook.get());
            return "bookDetail";
        } else {
            return "redirect:/books";
        }
    }
}
