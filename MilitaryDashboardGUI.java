package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import model.Leave;
import model.Officer;
import model.Soldier;
import model.Training;
import service.LeaveService;
import service.PersonnelService;
import service.TrainingService;

public class MilitaryDashboardGUI extends JFrame {

    // Colors: Blue + Green + Yellow
    private final Color BLUE = new Color(13, 71, 161);
    private final Color GREEN = new Color(46, 125, 50);
    private final Color YELLOW = new Color(255, 193, 7);
    private final Color LIGHT_BLUE = new Color(227, 242, 253);
    private final Color LIGHT_GREEN = new Color(232, 245, 233);
    private final Color LIGHT_YELLOW = new Color(255, 249, 196);

    private PersonnelService personnelService;
    private LeaveService leaveService;
    private TrainingService trainingService;

    // Dashboard
    private JLabel lblTotal, lblSoldiers, lblOfficers;
    private JLabel lblTraining, lblPending, lblApproved;

    // Personnel
    private JTextField txtId, txtName, txtPhone, txtUnit;
    private JComboBox<String> cmbType, cmbRank;
    private JTable personnelTable;
    private DefaultTableModel personnelModel;

    // Training
    private JTextField txtTrainId, txtCourse, txtTrainDate;
    private JComboBox<String> cmbTrainStatus;
    private DefaultTableModel trainingModel;

    // Leave
    private JTextField txtLeaveId, txtReason, txtDays;
    private JTable leaveTable;
    private DefaultTableModel leaveModel;

    // Service History
    private JTextField txtHistoryId;
    private JTextArea historyArea;

    public MilitaryDashboardGUI() {
        personnelService = new PersonnelService();
        leaveService = new LeaveService();
        trainingService = new TrainingService();

        setTitle("Smart Military Management System");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(LIGHT_BLUE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel heading = new JLabel(
                "Smart Military Management System",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(BLUE);
        heading.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, YELLOW));
        heading.setPreferredSize(new Dimension(100, 65));
        mainPanel.add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 14));
        tabs.addTab("Dashboard", createDashboardPanel());
        tabs.addTab("Personnel", createPersonnelPanel());
        tabs.addTab("Training Records", createTrainingPanel());
        tabs.addTab("Leave Management", createLeavePanel());
        tabs.addTab("Service History", createHistoryPanel());
        mainPanel.add(tabs, BorderLayout.CENTER);

        add(mainPanel);
        refreshAll();
        setVisible(true);
    }

    // ---------------- Dashboard ----------------
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 20, 20));
        panel.setBackground(LIGHT_BLUE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        lblTotal = new JLabel("0", SwingConstants.CENTER);
        lblSoldiers = new JLabel("0", SwingConstants.CENTER);
        lblOfficers = new JLabel("0", SwingConstants.CENTER);
        lblTraining = new JLabel("0", SwingConstants.CENTER);
        lblPending = new JLabel("0", SwingConstants.CENTER);
        lblApproved = new JLabel("0", SwingConstants.CENTER);

        panel.add(makeCard("Total Personnel", lblTotal, BLUE));
        panel.add(makeCard("Soldiers", lblSoldiers, GREEN));
        panel.add(makeCard("Officers", lblOfficers, new Color(249, 168, 37)));
        panel.add(makeCard("Training Records", lblTraining, GREEN));
        panel.add(makeCard("Pending Leaves", lblPending, new Color(249, 168, 37)));
        panel.add(makeCard("Approved Leaves", lblApproved, BLUE));
        return panel;
    }

    private JPanel makeCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 55));
        valueLabel.setForeground(Color.WHITE);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    // ---------------- Personnel ----------------
    private JPanel createPersonnelPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(LIGHT_GREEN);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));
        formPanel.setBackground(LIGHT_YELLOW);
        formPanel.setBorder(BorderFactory.createTitledBorder("Personnel Information"));

        formPanel.add(new JLabel("Service ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Type:"));
        cmbType = new JComboBox<>(new String[]{"Soldier", "Officer"});
        formPanel.add(cmbType);

        formPanel.add(new JLabel("Rank:"));
        cmbRank = new JComboBox<>(PersonnelService.RANKS);
        formPanel.add(cmbRank);

        formPanel.add(new JLabel("Unit:"));
        txtUnit = new JTextField();
        formPanel.add(txtUnit);

        String[] columns = {"Service ID", "Name", "Phone", "Type", "Rank", "Unit"};
        personnelModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        personnelTable = new JTable(personnelModel);
        JScrollPane scrollPane = new JScrollPane(personnelTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Personnel Records"));

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.setOpaque(false);
        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);
        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 6, 10, 10));
        buttonPanel.setOpaque(false);

        JButton btnAdd = makeButton("Register", GREEN);
        JButton btnUpdate = makeButton("Update", BLUE);
        JButton btnDelete = makeButton("Delete", new Color(198, 40, 40));
        JButton btnSearch = makeButton("Search", BLUE);
        JButton btnPromote = makeButton("Promote", new Color(249, 168, 37));
        JButton btnClear = makeButton("Clear", GREEN);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnPromote);
        buttonPanel.add(btnClear);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> registerSoldier());
        btnUpdate.addActionListener(e -> updateSoldier());
        btnDelete.addActionListener(e -> deleteSoldier());
        btnSearch.addActionListener(e -> searchSoldier());
        btnPromote.addActionListener(e -> promoteSoldier());
        btnClear.addActionListener(e -> clearPersonnelFields());

        personnelTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedSoldier();
            }
        });

        return panel;
    }

    private void registerSoldier() {
        if (!validatePersonnelFields()) {
            return;
        }
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        String type = (String) cmbType.getSelectedItem();
        String rank = (String) cmbRank.getSelectedItem();
        String unit = txtUnit.getText().trim();

        Soldier soldier;
        if (type.equals("Officer")) {
            soldier = new Officer(id, name, phone, rank, unit);
        } else {
            soldier = new Soldier(id, name, phone, rank, unit);
        }
        soldier.addHistory(LocalDate.now() + " - Joined as " + rank
                + " in " + unit);

        if (personnelService.addPerson(soldier)) {
            refreshAll();
            JOptionPane.showMessageDialog(this, "Member registered successfully!");
            clearPersonnelFields();
        } else {
            JOptionPane.showMessageDialog(this, "Service ID already exists!");
        }
    }

    private void updateSoldier() {
        if (!validatePersonnelFields()) {
            return;
        }
        boolean updated = personnelService.updateSoldier(
                txtId.getText().trim(),
                txtName.getText().trim(),
                txtPhone.getText().trim(),
                (String) cmbRank.getSelectedItem(),
                txtUnit.getText().trim()
        );
        if (updated) {
            refreshAll();
            JOptionPane.showMessageDialog(this, "Member updated successfully!");
            clearPersonnelFields();
        } else {
            JOptionPane.showMessageDialog(this, "Member not found!");
        }
    }

    private void deleteSoldier() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Service ID.");
            return;
        }
        if (personnelService.searchSoldier(id) == null) {
            JOptionPane.showMessageDialog(this, "Member not found!");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this member?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            personnelService.deleteSoldier(id);
            refreshAll();
            JOptionPane.showMessageDialog(this, "Member deleted successfully!");
            clearPersonnelFields();
        }
    }

    private void searchSoldier() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Service ID.");
            return;
        }
        Soldier s = personnelService.searchSoldier(id);
        if (s != null) {
            txtName.setText(s.getName());
            txtPhone.setText(s.getPhone());
            cmbType.setSelectedItem(s.getCategory());
            cmbRank.setSelectedItem(s.getRank());
            txtUnit.setText(s.getUnit());
            JOptionPane.showMessageDialog(this, "Member found successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Member not found!");
        }
    }

    private void promoteSoldier() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Service ID.");
            return;
        }
        if (personnelService.promoteSoldier(id)) {
            refreshAll();
            JOptionPane.showMessageDialog(this, "Member promoted successfully!");
            clearPersonnelFields();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Member not found or already at the highest rank!");
        }
    }

    private void clearPersonnelFields() {
        txtId.setText("");
        txtName.setText("");
        txtPhone.setText("");
        txtUnit.setText("");
        cmbType.setSelectedIndex(0);
        cmbRank.setSelectedIndex(0);
        personnelTable.clearSelection();
    }

    private boolean validatePersonnelFields() {
        if (txtId.getText().trim().isEmpty()
                || txtName.getText().trim().isEmpty()
                || txtPhone.getText().trim().isEmpty()
                || txtUnit.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }
        return true;
    }

    private void loadSelectedSoldier() {
        int row = personnelTable.getSelectedRow();
        if (row >= 0) {
            txtId.setText(personnelModel.getValueAt(row, 0).toString());
            txtName.setText(personnelModel.getValueAt(row, 1).toString());
            txtPhone.setText(personnelModel.getValueAt(row, 2).toString());
            cmbType.setSelectedItem(personnelModel.getValueAt(row, 3).toString());
            cmbRank.setSelectedItem(personnelModel.getValueAt(row, 4).toString());
            txtUnit.setText(personnelModel.getValueAt(row, 5).toString());
        }
    }

    // ---------------- Training ----------------
    private JPanel createTrainingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(LIGHT_YELLOW);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        formPanel.setBackground(LIGHT_GREEN);
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Training Record"));

        formPanel.add(new JLabel("Service ID:"));
        formPanel.add(new JLabel("Course Name:"));
        formPanel.add(new JLabel("Date:"));
        formPanel.add(new JLabel("Status:"));
        formPanel.add(new JLabel(""));

        txtTrainId = new JTextField();
        txtCourse = new JTextField();
        txtTrainDate = new JTextField(LocalDate.now().toString());
        cmbTrainStatus = new JComboBox<>(new String[]{"Ongoing", "Completed"});
        JButton btnAddTraining = makeButton("Add Training", GREEN);

        formPanel.add(txtTrainId);
        formPanel.add(txtCourse);
        formPanel.add(txtTrainDate);
        formPanel.add(cmbTrainStatus);
        formPanel.add(btnAddTraining);
        panel.add(formPanel, BorderLayout.NORTH);

        String[] columns = {"Service ID", "Course", "Date", "Status"};
        trainingModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JScrollPane scrollPane = new JScrollPane(new JTable(trainingModel));
        scrollPane.setBorder(BorderFactory.createTitledBorder("Training Records"));
        panel.add(scrollPane, BorderLayout.CENTER);

        btnAddTraining.addActionListener(e -> addTraining());
        return panel;
    }

    private void addTraining() {
        String id = txtTrainId.getText().trim();
        String course = txtCourse.getText().trim();
        String date = txtTrainDate.getText().trim();
        String status = (String) cmbTrainStatus.getSelectedItem();

        if (id.isEmpty() || course.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        Soldier s = personnelService.searchSoldier(id);
        if (s == null) {
            JOptionPane.showMessageDialog(this, "Member not found!");
            return;
        }
        trainingService.addTraining(new Training(id, course, date, status));
        s.addHistory(date + " - Training: " + course + " (" + status + ")");
        refreshAll();
        JOptionPane.showMessageDialog(this, "Training record added!");
        txtTrainId.setText("");
        txtCourse.setText("");
    }

    // ---------------- Leave ----------------
    private JPanel createLeavePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(LIGHT_BLUE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBackground(LIGHT_YELLOW);
        formPanel.setBorder(BorderFactory.createTitledBorder("Leave Application"));

        formPanel.add(new JLabel("Service ID:"));
        formPanel.add(new JLabel("Reason:"));
        formPanel.add(new JLabel("Days:"));
        formPanel.add(new JLabel(""));

        txtLeaveId = new JTextField();
        txtReason = new JTextField();
        txtDays = new JTextField();
        JButton btnApply = makeButton("Apply Leave", GREEN);

        formPanel.add(txtLeaveId);
        formPanel.add(txtReason);
        formPanel.add(txtDays);
        formPanel.add(btnApply);
        panel.add(formPanel, BorderLayout.NORTH);

        String[] columns = {"Leave ID", "Service ID", "Reason", "Days", "Status"};
        leaveModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        leaveTable = new JTable(leaveModel);
        JScrollPane scrollPane = new JScrollPane(leaveTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Leave Requests"));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        buttonPanel.setOpaque(false);
        JButton btnApprove = makeButton("Approve Selected", GREEN);
        JButton btnReject = makeButton("Reject Selected", new Color(198, 40, 40));
        buttonPanel.add(btnApprove);
        buttonPanel.add(btnReject);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnApply.addActionListener(e -> applyLeave());
        btnApprove.addActionListener(e -> changeLeaveStatus("Approved"));
        btnReject.addActionListener(e -> changeLeaveStatus("Rejected"));
        return panel;
    }

    private void applyLeave() {
        String id = txtLeaveId.getText().trim();
        String reason = txtReason.getText().trim();
        String daysText = txtDays.getText().trim();

        if (id.isEmpty() || reason.isEmpty() || daysText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        if (personnelService.searchSoldier(id) == null) {
            JOptionPane.showMessageDialog(this, "Member not found!");
            return;
        }
        int days;
        try {
            days = Integer.parseInt(daysText);
            if (days <= 0) {
                JOptionPane.showMessageDialog(this, "Days must be more than 0.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid days.");
            return;
        }
        leaveService.applyLeave(id, reason, days);
        refreshAll();
        JOptionPane.showMessageDialog(this, "Leave applied successfully!");
        txtLeaveId.setText("");
        txtReason.setText("");
        txtDays.setText("");
    }

    private void changeLeaveStatus(String status) {
        int row = leaveTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a leave request.");
            return;
        }
        int leaveId = Integer.parseInt(leaveModel.getValueAt(row, 0).toString());
        Leave leave = leaveService.updateStatus(leaveId, status);
        if (leave == null) {
            JOptionPane.showMessageDialog(this, "This request is already processed.");
            return;
        }
        Soldier s = personnelService.searchSoldier(leave.getSoldierId());
        if (s != null) {
            s.addHistory(LocalDate.now() + " - Leave " + status + " ("
                    + leave.getDays() + " days, " + leave.getReason() + ")");
        }
        refreshAll();
        JOptionPane.showMessageDialog(this, "Leave " + status + "!");
    }

    // ---------------- Service History ----------------
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(LIGHT_GREEN);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.setBackground(LIGHT_YELLOW);
        topPanel.setBorder(BorderFactory.createTitledBorder("Search Service History"));

        topPanel.add(new JLabel("Enter Service ID:"));
        txtHistoryId = new JTextField();
        topPanel.add(txtHistoryId);
        JButton btnShow = makeButton("Show History", BLUE);
        topPanel.add(btnShow);
        panel.add(topPanel, BorderLayout.NORTH);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Service History"));
        panel.add(scrollPane, BorderLayout.CENTER);

        btnShow.addActionListener(e -> showHistory());
        return panel;
    }

    private void showHistory() {
        String id = txtHistoryId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Service ID.");
            return;
        }
        Soldier s = personnelService.searchSoldier(id);
        if (s == null) {
            JOptionPane.showMessageDialog(this, "Member not found!");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ID    : ").append(s.getId()).append("\n");
        sb.append("Name  : ").append(s.getName()).append("\n");
        sb.append("Type  : ").append(s.getCategory()).append("\n");
        sb.append("Rank  : ").append(s.getRank()).append("\n");
        sb.append("Unit  : ").append(s.getUnit()).append("\n");
        sb.append("-----------------------------------------\n");
        for (String record : s.getHistory()) {
            sb.append(record).append("\n");
        }
        historyArea.setText(sb.toString());
    }

    // ---------------- Helpers ----------------
    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        return button;
    }

    private void refreshAll() {
        refreshPersonnelTable();
        refreshTrainingTable();
        refreshLeaveTable();
        refreshDashboard();
    }

    private void refreshPersonnelTable() {
        personnelModel.setRowCount(0);
        for (Soldier s : personnelService.getAllPersonnel()) {
            Object[] row = {
                s.getId(), s.getName(), s.getPhone(),
                s.getCategory(), s.getRank(), s.getUnit()
            };
            personnelModel.addRow(row);
        }
    }

    private void refreshTrainingTable() {
        trainingModel.setRowCount(0);
        for (Training t : trainingService.getAllTrainings()) {
            Object[] row = {
                t.getSoldierId(), t.getCourse(), t.getDate(), t.getStatus()
            };
            trainingModel.addRow(row);
        }
    }

    private void refreshLeaveTable() {
        leaveModel.setRowCount(0);
        for (Leave l : leaveService.getAllLeaves()) {
            Object[] row = {
                l.getLeaveId(), l.getSoldierId(), l.getReason(),
                l.getDays(), l.getStatus()
            };
            leaveModel.addRow(row);
        }
    }

    private void refreshDashboard() {
        lblTotal.setText(String.valueOf(personnelService.getAllPersonnel().size()));
        lblSoldiers.setText(String.valueOf(personnelService.countSoldiers()));
        lblOfficers.setText(String.valueOf(personnelService.countOfficers()));
        lblTraining.setText(String.valueOf(trainingService.getAllTrainings().size()));
        lblPending.setText(String.valueOf(leaveService.countByStatus("Pending")));
        lblApproved.setText(String.valueOf(leaveService.countByStatus("Approved")));
    }
}
