package ui;

import model.*;
import service.ExpenseService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class AddTransactionPanel extends JPanel {

    public AddTransactionPanel(ExpenseService service) {

        setLayout(new GridLayout(6, 2, 10, 10));

        JTextField amountField = new JTextField();

        JComboBox<TransactionType> typeBox =
                new JComboBox<>(TransactionType.values());

        JComboBox<Category> categoryBox =
                new JComboBox<>(Category.values());

        JButton addBtn = new JButton("Add");

        add(new JLabel("Amount"));
        add(amountField);

        add(new JLabel("Type"));
        add(typeBox);

        add(new JLabel("Category"));
        add(categoryBox);

        add(new JLabel(""));
        add(addBtn);

        addBtn.addActionListener(e -> {
            double amount = Double.parseDouble(amountField.getText());

            Transaction t = new Transaction(
                    typeBox.getSelectedItem(),
                    categoryBox.getSelectedItem(),
                    amount,
                    LocalDate.now()
            );

            service.add(t);

            JOptionPane.showMessageDialog(this, "Transaction Added!");
        });
    }
}