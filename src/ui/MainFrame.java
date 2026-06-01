package ui;

import service.ExpenseService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final ExpenseService service;

    public MainFrame(ExpenseService service) {
        this.service = service;

        setTitle("Smart Expense Analyzer");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Dashboard", new DashboardPanel(service));
        tabs.add("Add Transaction", new AddTransactionPanel(service));
        tabs.add("Reports", new ReportPanel(service));

        add(tabs, BorderLayout.CENTER);
    }
}