package com.example.du_an_androidd;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * Invoice Management Fragment
 * Displays list of invoices
 */
public class InvoiceManagementFragment extends Fragment {

    private RecyclerView rvInvoices;
    private InvoiceAdapter invoiceAdapter;
    private List<Invoice> invoiceList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_invoice_management, container, false);

        rvInvoices = view.findViewById(R.id.rvInvoices);

        // Initialize dummy data
        invoiceList = new ArrayList<>();
        invoiceList.add(new Invoice(1, "2023-03-06"));
        invoiceList.add(new Invoice(2, "2023-03-07"));
        invoiceList.add(new Invoice(3, "2023-03-08"));

        // Setup RecyclerView
        invoiceAdapter = new InvoiceAdapter(invoiceList, new InvoiceAdapter.OnInvoiceClickListener() {
            @Override
            public void onViewDetailClick(Invoice invoice) {
                Toast.makeText(getContext(), "Xem chi tiết hóa đơn ID: " + invoice.getId(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDeleteClick(Invoice invoice) {
                invoiceList.remove(invoice);
                invoiceAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "Đã xóa hóa đơn", Toast.LENGTH_SHORT).show();
            }
        });

        rvInvoices.setLayoutManager(new LinearLayoutManager(getContext()));
        rvInvoices.setAdapter(invoiceAdapter);

        return view;
    }

    // Invoice model class
    public static class Invoice {
        private int id;
        private String purchaseDate;

        public Invoice(int id, String purchaseDate) {
            this.id = id;
            this.purchaseDate = purchaseDate;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getPurchaseDate() { return purchaseDate; }
        public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }
    }
}

