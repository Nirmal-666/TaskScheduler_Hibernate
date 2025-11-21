package ui;

import dao.TaskDAO;
import entity.Task;
import model.TaskTableModel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class TaskSchedulerUIHibernate extends JFrame {

    private TaskDAO dao = new TaskDAO();
    private JTable table;
    private JTextField titleField, descField, dateField;

    public TaskSchedulerUIHibernate() {

        // -------------------- FRAME SETTINGS -------------------------
        setTitle("Task Scheduler - Hibernate");
        setSize(1100, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // -------------------- TOP HEADER -----------------------------
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 79, 150));
        headerPanel.setPreferredSize(new Dimension(100, 70));

        JLabel title = new JLabel("Task Scheduler - Hibernate");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        headerPanel.add(title);
        add(headerPanel, BorderLayout.NORTH);

        // -------------------- SIDEBAR -------------------------------
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 100));
        sidebar.setBackground(new Color(240, 240, 240));
        sidebar.setLayout(new GridLayout(7, 1, 10, 10));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        JButton btnAdd = styledButton("Add Task");
        JButton btnRefresh = styledButton("Refresh");
        JButton btnDelete = styledButton("Delete Task");
        JButton btnComplete = styledButton("Mark Complete");

        sidebar.add(btnAdd);
        sidebar.add(btnRefresh);
        sidebar.add(btnComplete);
        sidebar.add(btnDelete);

        add(sidebar, BorderLayout.WEST);

        // -------------------- MAIN CENTER PANEL ---------------------
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(0, 20));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // -------------------- INPUT FORM ----------------------------
        JPanel form = new JPanel();
        form.setLayout(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Add New Task"));
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        titleField = new JTextField(20);
        descField = new JTextField(20);
        dateField = new JTextField(20);
        dateField.setText("YYYY-MM-DD");

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Title:"), gbc);

        gbc.gridx = 1;
        form.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Description:"), gbc);

        gbc.gridx = 1;
        form.add(descField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Due Date:"), gbc);

        gbc.gridx = 1;
        form.add(dateField, gbc);

        mainPanel.add(form, BorderLayout.NORTH);

        // -------------------- TASK TABLE ----------------------------
        table = new JTable();
        refreshTable();

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Task List"));

        mainPanel.add(tableScroll, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // -------------------- BUTTON ACTIONS ------------------------
        btnAdd.addActionListener(e -> {
            dao.addTask(titleField.getText(), descField.getText(), dateField.getText());
            clearInputs();
            refreshTable();
        });

        btnRefresh.addActionListener(e -> refreshTable());

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) table.getValueAt(row, 0);
                dao.deleteTask(id);
                refreshTable();
            } else {
                showMsg("Select a task to delete!");
            }
        });

        btnComplete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) table.getValueAt(row, 0);
                dao.updateStatus(id, "complete");
                refreshTable();
            } else {
                showMsg("Select a task to mark complete!");
            }
        });

        setVisible(true);
    }

    private JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(46, 79, 150));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return btn;
    }

    private void clearInputs() {
        titleField.setText("");
        descField.setText("");
        dateField.setText("YYYY-MM-DD");
    }

    private void refreshTable() {
        List<Task> taskList = dao.getAllTasks();
        table.setModel(new TaskTableModel(taskList));
    }

    private void showMsg(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TaskSchedulerUIHibernate::new);
    }
}
