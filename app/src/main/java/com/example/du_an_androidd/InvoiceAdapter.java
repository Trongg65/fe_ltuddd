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
 * RecyclerView Adapter for Invoice list
 */
public class InvoiceAdapter extends RecyclerView.Adapter<InvoiceAdapter.InvoiceViewHolder> {

    private List<InvoiceManagementFragment.Invoice> invoiceList;
    private OnInvoiceClickListener listener;

    public interface OnInvoiceClickListener {
        void onViewDetailClick(InvoiceManagementFragment.Invoice invoice);
        void onDeleteClick(InvoiceManagementFragment.Invoice invoice);
    }

    public InvoiceAdapter(List<InvoiceManagementFragment.Invoice> invoiceList, OnInvoiceClickListener listener) {
        this.invoiceList = invoiceList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public InvoiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_invoice, parent, false);
        return new InvoiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InvoiceViewHolder holder, int position) {
        InvoiceManagementFragment.Invoice invoice = invoiceList.get(position);
        holder.tvInvoiceId.setText("ID Hóa Đơn: " + invoice.getId());
        holder.tvPurchaseDate.setText("Ngày Mua: " + invoice.getPurchaseDate());

        holder.btnViewDetail.setOnClickListener(v -> listener.onViewDetailClick(invoice));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(invoice));
    }

    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    static class InvoiceViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvoiceId;
        TextView tvPurchaseDate;
        ImageButton btnViewDetail;
        ImageButton btnDelete;

        public InvoiceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoiceId = itemView.findViewById(R.id.tvInvoiceId);
            tvPurchaseDate = itemView.findViewById(R.id.tvPurchaseDate);
            btnViewDetail = itemView.findViewById(R.id.btnViewDetail);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

