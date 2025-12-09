package com.example.du_an_androidd;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * Statistics Fragment
 * Displays top selling books and revenue statistics
 */
public class StatisticsFragment extends Fragment {

    private RecyclerView rvTopBooks;
    private TextView tvDailyRevenue;
    private TextView tvMonthlyRevenue;
    private TextView tvYearlyRevenue;
    private TopBookAdapter topBookAdapter;
    private List<TopBook> topBookList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_statistics, container, false);

        rvTopBooks = view.findViewById(R.id.rvTopBooks);
        tvDailyRevenue = view.findViewById(R.id.tvDailyRevenue);
        tvMonthlyRevenue = view.findViewById(R.id.tvMonthlyRevenue);
        tvYearlyRevenue = view.findViewById(R.id.tvYearlyRevenue);

        // Initialize dummy data for top books
        topBookList = new ArrayList<>();
        topBookList.add(new TopBook("Sách lớp 10", "Hn", 19));
        topBookList.add(new TopBook("Tư duy logic", "codedoan", 15));
        topBookList.add(new TopBook("Thuật thao túng", "abba", 12));

        // Setup RecyclerView
        topBookAdapter = new TopBookAdapter(topBookList);
        rvTopBooks.setLayoutManager(new LinearLayoutManager(getContext()));
        rvTopBooks.setAdapter(topBookAdapter);

        // Set revenue statistics (dummy data)
        tvDailyRevenue.setText("821400.0");
        tvMonthlyRevenue.setText("911400.0");
        tvYearlyRevenue.setText("911400.0");

        return view;
    }

    // TopBook model class
    public static class TopBook {
        private String title;
        private String author;
        private int quantitySold;

        public TopBook(String title, String author, int quantitySold) {
            this.title = title;
            this.author = author;
            this.quantitySold = quantitySold;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public int getQuantitySold() { return quantitySold; }
    }
}

