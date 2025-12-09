package com.example.du_an_androidd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * RecyclerView Adapter for Book list
 */
public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private List<BookManagementFragment.Book> bookList;
    private OnBookClickListener listener;

    public interface OnBookClickListener {
        void onEditClick(BookManagementFragment.Book book);
        void onDeleteClick(BookManagementFragment.Book book);
        void onViewMoreClick(BookManagementFragment.Book book);
    }

    public BookAdapter(List<BookManagementFragment.Book> bookList, OnBookClickListener listener) {
        this.bookList = bookList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        BookManagementFragment.Book book = bookList.get(position);
        holder.tvBookTitle.setText("Tiêu Đề: " + book.getTitle());
        holder.tvAuthor.setText("Tác Giả: " + book.getAuthor());

        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(book));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(book));
        holder.btnViewMore.setOnClickListener(v -> listener.onViewMoreClick(book));
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView tvBookTitle;
        TextView tvAuthor;
        ImageButton btnEdit;
        ImageButton btnDelete;
        android.widget.Button btnViewMore;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnViewMore = itemView.findViewById(R.id.btnViewMore);
        }
    }
}

