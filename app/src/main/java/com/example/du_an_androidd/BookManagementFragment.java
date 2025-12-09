package com.example.du_an_androidd;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Book Management Fragment
 * Displays list of books and allows adding new books
 */
public class BookManagementFragment extends Fragment {

    private RecyclerView rvBooks;
    private FloatingActionButton fabAddBook;
    private BookAdapter bookAdapter;
    private List<Book> bookList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_management, container, false);

        rvBooks = view.findViewById(R.id.rvBooks);
        fabAddBook = view.findViewById(R.id.fabAddBook);

        // Initialize dummy data
        bookList = new ArrayList<>();
        bookList.add(new Book("Sách lớp 10", "Hn", "NXB Giáo Dục", 50000, 100, 1));
        bookList.add(new Book("Tư duy logic", "codedoan", "NXB Trẻ", 75000, 50, 2));
        bookList.add(new Book("Thuật thao túng", "abba", "NXB Tổng Hợp", 90000, 30, 1));
        bookList.add(new Book("Đọc vị bất kỳ ai", "David", "NXB Lao Động", 85000, 40, 3));

        // Setup RecyclerView
        bookAdapter = new BookAdapter(bookList, new BookAdapter.OnBookClickListener() {
            @Override
            public void onEditClick(Book book) {
                showAddBookDialog(book);
            }

            @Override
            public void onDeleteClick(Book book) {
                bookList.remove(book);
                bookAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "Đã xóa sách", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onViewMoreClick(Book book) {
                Toast.makeText(getContext(), "Xem chi tiết: " + book.getTitle(), Toast.LENGTH_SHORT).show();
            }
        });

        rvBooks.setLayoutManager(new LinearLayoutManager(getContext()));
        rvBooks.setAdapter(bookAdapter);

        // Add book button
        fabAddBook.setOnClickListener(v -> showAddBookDialog(null));

        return view;
    }

    private void showAddBookDialog(Book book) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_book, null);
        builder.setView(dialogView);

        com.google.android.material.textfield.TextInputEditText etTitle = dialogView.findViewById(R.id.etTitle);
        com.google.android.material.textfield.TextInputEditText etAuthor = dialogView.findViewById(R.id.etAuthor);
        com.google.android.material.textfield.TextInputEditText etPublisher = dialogView.findViewById(R.id.etPublisher);
        com.google.android.material.textfield.TextInputEditText etPrice = dialogView.findViewById(R.id.etPrice);
        com.google.android.material.textfield.TextInputEditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        com.google.android.material.textfield.TextInputEditText etCategoryId = dialogView.findViewById(R.id.etCategoryId);
        Button btnSave = dialogView.findViewById(R.id.btnSave);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);

        AlertDialog dialog = builder.create();

        if (book != null) {
            etTitle.setText(book.getTitle());
            etAuthor.setText(book.getAuthor());
            etPublisher.setText(book.getPublisher());
            etPrice.setText(String.valueOf(book.getPrice()));
            etQuantity.setText(String.valueOf(book.getQuantity()));
            etCategoryId.setText("ID: " + book.getCategoryId() + " - Thể Loại: Sách văn học");
        }

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            String publisher = etPublisher.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String quantityStr = etQuantity.getText().toString().trim();

            if (title.isEmpty() || author.isEmpty() || publisher.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                if (book == null) {
                    // Add new book
                    bookList.add(new Book(title, author, publisher, Double.parseDouble(priceStr), Integer.parseInt(quantityStr), 1));
                    Toast.makeText(getContext(), "Đã thêm sách", Toast.LENGTH_SHORT).show();
                } else {
                    // Update existing book
                    book.setTitle(title);
                    book.setAuthor(author);
                    book.setPublisher(publisher);
                    book.setPrice(Double.parseDouble(priceStr));
                    book.setQuantity(Integer.parseInt(quantityStr));
                    Toast.makeText(getContext(), "Đã cập nhật sách", Toast.LENGTH_SHORT).show();
                }
                bookAdapter.notifyDataSetChanged();
                dialog.dismiss();
            }
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    // Book model class
    public static class Book {
        private String title;
        private String author;
        private String publisher;
        private double price;
        private int quantity;
        private int categoryId;

        public Book(String title, String author, String publisher, double price, int quantity, int categoryId) {
            this.title = title;
            this.author = author;
            this.publisher = publisher;
            this.price = price;
            this.quantity = quantity;
            this.categoryId = categoryId;
        }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getPublisher() { return publisher; }
        public void setPublisher(String publisher) { this.publisher = publisher; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public int getCategoryId() { return categoryId; }
        public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    }
}

