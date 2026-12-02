package com.example.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.CategoryRepository;
import com.example.bookstore.service.BookService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final CategoryRepository categoryRepository;

    public BookController(BookService bookService, CategoryRepository categoryRepository) {
        this.bookService = bookService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("books", bookService.search(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        return "books";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("pageTitle", "Thêm sách");
        return "book-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("book") Book book,
                       BindingResult result,
                       @RequestParam(required = false) Long categoryId,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            model.addAttribute("pageTitle", book.getId() == null ? "Thêm sách" : "Cập nhật sách");
            return "book-form";
        }
        bookService.save(book, categoryId);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu thông tin sách thành công!");
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("selectedCategoryId", book.getCategory() == null ? null : book.getCategory().getId());
        model.addAttribute("pageTitle", "Cập nhật sách");
        return "book-form";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa sách thành công!");
        return "redirect:/books";
    }
}
