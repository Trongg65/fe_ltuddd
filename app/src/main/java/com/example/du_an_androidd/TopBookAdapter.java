package com.example.du_an_androidd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * RecyclerView Adapter for Top Books list
 */
public class TopBookAdapter extends RecyclerView.Adapter<TopBookAdapter.TopBookViewHolder> {

    private List<StatisticsFragment.TopBook> topBookList;

    public TopBookAdapter(List<StatisticsFragment.TopBook> topBookList) {
        this.topBookList = topBookList;
    }

    @NonNull
    @Override
    public TopBookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_top_book, parent, false);
        return new TopBookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopBookViewHolder holder, int position) {
        StatisticsFragment.TopBook book = topBookList.get(position);
        holder.tvBookTitle.setText("Tiêu Đề: " + book.getTitle());
        holder.tvAuthor.setText("Tác Giả: " + book.getAuthor());
        holder.tvQuantitySold.setText("Số Lượng Bán: " + book.getQuantitySold());
    }

    @Override
    public int getItemCount() {
        return topBookList.size();
    }

    static class TopBookViewHolder extends RecyclerView.ViewHolder {
        TextView tvBookTitle;
        TextView tvAuthor;
        TextView tvQuantitySold;

        public TopBookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvQuantitySold = itemView.findViewById(R.id.tvQuantitySold);
        }
    }
}

