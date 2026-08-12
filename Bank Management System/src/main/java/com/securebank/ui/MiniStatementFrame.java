package com.securebank.ui;

import com.securebank.config.AppConfig;
import com.securebank.dao.TransactionDao;
import com.securebank.model.BankTransaction;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MiniStatementFrame extends FrameBase {
    private final Session session;
    private final TransactionDao dao = new TransactionDao();

    public MiniStatementFrame(Session session) {
        super("SecureBank - Mini Statement", 900, 520);
        this.session = session;
        build();
    }

    private void build() {
        JPanel p = Ui.panel();
        p.add(Ui.title("Mini Statement - Last 10 Transactions"), BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Date", "Type", "Amount", "Balance", "Reference"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };

        try {
            List<BankTransaction> list =
                    dao.latest(session.getAccount().getId(), 10);

            for (BankTransaction t : list) {
                model.addRow(new Object[]{
                        t.getCreatedAt(),
                        t.getType(),
                        Ui.money(t.getAmount()),
                        Ui.money(t.getBalanceAfter()),
                        t.getReferenceNo()
                });
            }
        } catch (Exception e) {
            Ui.error(this, "Could not load statement: " + e.getMessage());
        }

        JTable table = new JTable(model);
        Ui.styleTable(table);
        table.setRowHeight(28);
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel footer = new JLabel("Database: " + AppConfig.DB_FILE);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 10));
        footer.setForeground(Color.GRAY);
        p.add(footer, BorderLayout.SOUTH);

        setContentPane(p);
    }
}
