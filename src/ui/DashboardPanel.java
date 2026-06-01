package ui;

import service.ExpenseService;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel(ExpenseService service) {

        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel income = new JLabel("Total Income: " + service.totalIncome());
        JLabel expense = new JLabel("Total Expense: " + service.totalExpense());
        JLabel balance = new JLabel("Balance: " + service.balance());
        JLabel insight = new JLabel("Insight: " + service.smartInsight());

        add(income);
        add(expense);
        add(balance);
        add(insight);
    }
}