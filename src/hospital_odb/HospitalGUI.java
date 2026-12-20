package hospital_odb;

import javax.swing.*;
import java.awt.*;

public class HospitalGUI extends JFrame {

    private JTextArea outputArea = new JTextArea(12, 48);

    public HospitalGUI() {
        setTitle("Hospital ObjectDB Management System");
        setSize(700, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Doctors", createDoctorPanel());
        tabs.addTab("Patients", createPatientPanel());
        tabs.addTab("Appointments & Stats", createAppointmentPanel());

        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        setLayout(new BorderLayout());
        add(tabs, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    private JPanel createDoctorPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField specField = new JTextField();

        p.add(new JLabel("Doctor ID (for Update/Delete):"));
        p.add(idField);
        p.add(new JLabel("Doctor Name:"));
        p.add(nameField);
        p.add(new JLabel("Specialty:"));
        p.add(specField);

        JPanel btns = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton updBtn = new JButton("Update");
        JButton delBtn = new JButton("Delete");
        JButton listBtn = new JButton("Show All");

        addBtn.addActionListener(e -> {
            DB.addDoctor(new Doctor(nameField.getText(), specField.getText()));
            showDoctors();
        });
        updBtn.addActionListener(e -> {
            try {
                DB.updateDoctor(Integer.parseInt(idField.getText()), nameField.getText(), specField.getText());
                showDoctors();
            } catch (Exception ex) { showError("Enter a valid Doctor ID"); }
        });
        delBtn.addActionListener(e -> {
            try {
                DB.deleteDoctor(Integer.parseInt(idField.getText()));
                showDoctors();
            } catch (Exception ex) { showError("Enter a valid Doctor ID"); }
        });
        listBtn.addActionListener(e -> showDoctors());

        btns.add(addBtn); btns.add(updBtn); btns.add(delBtn); btns.add(listBtn);
        p.add(new JLabel("Actions:"));
        p.add(btns);
        return p;
    }

    private JPanel createPatientPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        p.add(new JLabel("Patient ID (for Update/Delete):"));
        p.add(idField);
        p.add(new JLabel("Patient Name:"));
        p.add(nameField);
        p.add(new JLabel("Phone:"));
        p.add(phoneField);

        JPanel btns = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton updBtn = new JButton("Update");
        JButton delBtn = new JButton("Delete");
        JButton listBtn = new JButton("Show All");

        addBtn.addActionListener(e -> {
            DB.addPatient(new Patient(nameField.getText(), phoneField.getText()));
            showPatients();
        });
        updBtn.addActionListener(e -> {
            try {
                DB.updatePatient(Integer.parseInt(idField.getText()), nameField.getText(), phoneField.getText());
                showPatients();
            } catch (Exception ex) { showError("Enter a valid Patient ID"); }
        });
        delBtn.addActionListener(e -> {
            try {
                DB.deletePatient(Integer.parseInt(idField.getText()));
                showPatients();
            } catch (Exception ex) { showError("Enter a valid Patient ID"); }
        });
        listBtn.addActionListener(e -> showPatients());

        btns.add(addBtn); btns.add(updBtn); btns.add(delBtn); btns.add(listBtn);
        p.add(new JLabel("Actions:"));
        p.add(btns);
        return p;
    }

    private JPanel createAppointmentPanel() {
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField appIdField = new JTextField();
        JTextField docIdField = new JTextField();
        JTextField patIdField = new JTextField();
        JTextField feeField = new JTextField();

        p.add(new JLabel("Appointment ID (for Update/Delete):"));
        p.add(appIdField);
        p.add(new JLabel("Doctor ID:"));
        p.add(docIdField);
        p.add(new JLabel("Patient ID:"));
        p.add(patIdField);
        p.add(new JLabel("Fee (EGP):"));
        p.add(feeField);

        JPanel btns = new JPanel();
        JButton addBtn = new JButton("Book");
        JButton delBtn = new JButton("Cancel");
        JButton listBtn = new JButton("All Bookings");
        JButton statsBtn = new JButton("Financial Stats");

        addBtn.addActionListener(e -> {
            try {
                boolean ok = DB.addAppointment(
                    Integer.parseInt(docIdField.getText()),
                    Integer.parseInt(patIdField.getText()),
                    Double.parseDouble(feeField.getText())
                );
                if (!ok) showError("Doctor ID or Patient ID not found!");
                showAppointments();
            } catch (Exception ex) { showError("Check IDs and Fee values"); }
        });
        delBtn.addActionListener(e -> {
            try {
                DB.deleteAppointment(Integer.parseInt(appIdField.getText()));
                showAppointments();
            } catch (Exception ex) { showError("Enter a valid Appointment ID"); }
        });
        listBtn.addActionListener(e -> showAppointments());
        statsBtn.addActionListener(e -> {
            outputArea.setText("=== Aggregate Queries Results ===\n"
                + "Total Appointments (COUNT): " + DB.getTotalAppointmentsCount() + "\n"
                + "Total Revenue (SUM): " + DB.getTotalRevenue() + " EGP\n"
                + "Average Fee (AVG): " + DB.getAverageFee() + " EGP\n");
        });

        btns.add(addBtn); btns.add(delBtn); btns.add(listBtn); btns.add(statsBtn);
        p.add(new JLabel("Actions:"));
        p.add(btns);
        return p;
    }

    private void showDoctors() {
        StringBuilder sb = new StringBuilder("=== Doctors List ===\n");
        DB.getAllDoctors().forEach(d -> sb.append(d).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showPatients() {
        StringBuilder sb = new StringBuilder("=== Patients List ===\n");
        DB.getAllPatients().forEach(p -> sb.append(p).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showAppointments() {
        StringBuilder sb = new StringBuilder("=== Appointments List ===\n");
        DB.getAllAppointments().forEach(a -> sb.append(a).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}
