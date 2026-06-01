package ui;

import service.ExpenseService;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ReportPanel extends JPanel {

    public ReportPanel(ExpenseService service) {

        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);

        StringBuilder sb = new StringBuilder();

        sb.append("CATEGORY TOTALS\n");
        for (Map.Entry<?, Double> e : service.categoryTotals().entrySet()) {
            sb.append(e.getKey()).append(" : ").append(e.getValue()).append("\n");
        }

        sb.append("\nDAILY EXPENSE\n");
        service.dailyExpense().forEach((k, v) ->
                sb.append(k).append(" : ").append(v).append("\n")
        );

        area.setText(sb.toString());

        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}