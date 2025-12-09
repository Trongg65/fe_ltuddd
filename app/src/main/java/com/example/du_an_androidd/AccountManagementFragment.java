package com.example.du_an_androidd;

import android.content.Intent;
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

import java.util.ArrayList;
import java.util.List;

/**
 * Account Management Fragment
 * Displays account list and account management actions
 */
public class AccountManagementFragment extends Fragment {

    private RecyclerView rvAccounts;
    private Button btnAddAccount;
    private Button btnChangePassword;
    private Button btnLogout;
    private Button btnExam;
    private AccountAdapter accountAdapter;
    private List<Account> accountList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_account_management, container, false);

        rvAccounts = view.findViewById(R.id.rvAccounts);
        btnAddAccount = view.findViewById(R.id.btnAddAccount);
        btnChangePassword = view.findViewById(R.id.btnChangePassword);
        btnLogout = view.findViewById(R.id.btnLogout);
        btnExam = view.findViewById(R.id.btnExam);

        // Initialize dummy data
        accountList = new ArrayList<>();
        accountList.add(new Account("admin", "Administrator"));
        accountList.add(new Account("demoabc", "Demo User"));

        // Setup RecyclerView
        accountAdapter = new AccountAdapter(accountList);
        rvAccounts.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAccounts.setAdapter(accountAdapter);

        // Button listeners
        btnAddAccount.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Thêm tài khoản", Toast.LENGTH_SHORT).show();
        });

        btnChangePassword.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Đổi mật khẩu", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), LoginActivity.class);
            startActivity(intent);
            if (getActivity() != null) {
                getActivity().finish();
            }
        });

        btnExam.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Bài thi", Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    // Account model class
    public static class Account {
        private String username;
        private String information;

        public Account(String username, String information) {
            this.username = username;
            this.information = information;
        }

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getInformation() { return information; }
        public void setInformation(String information) { this.information = information; }
    }
}

