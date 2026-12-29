
package gui;

import model.Student;
import service.StudentService;
import file.FileHandler;
import exception.InvalidStudentException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class MainFrame extends JFrame {

    private StudentService studentService;
    private FileHandler fileHandler;

    private JTextField idField;
    private JTextField nameField;
    private JTextField departmentField;
    private JTextField yearField;
    private JTextField marksField;

    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public MainFrame() {

        studentService = new StudentService();
        fileHandler = new FileHandler();

        setTitle("Student Record Management System");
        setSize(1050, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createInterface();
        loadRecords();

        setVisible(true);
    }

    private void createInterface() {

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "STUDENT RECORD MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        add(heading, BorderLayout.NORTH);

        // Student form
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.setBorder(BorderFactory.createTitledBorder(
                "Student Details"));

        idField = new JTextField();
        nameField = new JTextField();
        departmentField = new JTextField();
        yearField = new JTextField();
        marksField = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Department:"));
        formPanel.add(departmentField);

        formPanel.add(new JLabel("Year (1-3):"));
        formPanel.add(yearField);

        formPanel.add(new JLabel("Marks (0-100):"));
        formPanel.add(marksField);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 3, 10, 10));

        JButton addButton = new JButton("Add Student");
        JButton searchButton = new JButton("Search");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete");

        JButton sortNameButton = new JButton("Sort by Name");
        JButton sortMarksButton = new JButton("Sort by Marks");
        JButton filterButton = new JButton("Filter Department");

        JButton averageButton = new JButton("Average Marks");
        JButton saveButton = new JButton("Save Records");
        JButton clearButton = new JButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);

        buttonPanel.add(deleteButton);
        buttonPanel.add(sortNameButton);
        buttonPanel.add(sortMarksButton);

        buttonPanel.add(filterButton);
        buttonPanel.add(averageButton);
        buttonPanel.add(saveButton);

        buttonPanel.add(clearButton);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.setBorder(BorderFactory.createEmptyBorder(
                5, 15, 5, 15));

        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.CENTER);

        // Table
        String[] columns = {
                "Student ID", "Name", "Department", "Year", "Marks"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        scrollPane.setBorder(BorderFactory.createTitledBorder(
                "Student Records"));

        // Select table row to populate form
        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = studentTable.getSelectedRow();

                if (row >= 0) {

                    idField.setText(
                            tableModel.getValueAt(row, 0).toString());

                    nameField.setText(
                            tableModel.getValueAt(row, 1).toString());

                    departmentField.setText(
                            tableModel.getValueAt(row, 2).toString());

                    yearField.setText(
                            tableModel.getValueAt(row, 3).toString());

                    marksField.setText(
                            tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));

        contentPanel.setBorder(BorderFactory.createEmptyBorder(
                5, 15, 5, 15));

        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");

        statusLabel.setBorder(BorderFactory.createEmptyBorder(
                8, 15, 8, 15));

        add(statusLabel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> addStudent());

        searchButton.addActionListener(e -> searchStudent());

        updateButton.addActionListener(e -> updateStudent());

        deleteButton.addActionListener(e -> deleteStudent());

        sortNameButton.addActionListener(e -> {
            refreshTable(studentService.sortByName());
            statusLabel.setText("Students sorted by name.");
        });

        sortMarksButton.addActionListener(e -> {
            refreshTable(studentService.sortByMarks());
            statusLabel.setText("Students sorted by marks.");
        });

        filterButton.addActionListener(e -> filterStudents());

        averageButton.addActionListener(e -> calculateAverage());

        saveButton.addActionListener(e -> saveRecords());

        clearButton.addActionListener(e -> clearFields());
    }

    // Validate student details
    private Student validateStudent()
            throws InvalidStudentException {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();

            String department = departmentField.getText().trim();

            int year = Integer.parseInt(yearField.getText().trim());

            double marks = Double.parseDouble(
                    marksField.getText().trim());

            if (id <= 0) {
                throw new InvalidStudentException(
                        "Student ID must be positive.");
            }

            if (name.isEmpty()) {
                throw new InvalidStudentException(
                        "Student name cannot be empty.");
            }

            if (department.isEmpty()) {
                throw new InvalidStudentException(
                        "Department cannot be empty.");
            }

            if (year < 1 || year > 3) {
                throw new InvalidStudentException(
                        "Year must be between 1 and 3.");
            }

            if (!Double.isFinite(marks) ||
                    marks < 0 || marks > 100) {

                throw new InvalidStudentException(
                        "Marks must be between 0 and 100.");
            }

            return new Student(id, name, department, year, marks);

        } catch (NumberFormatException e) {

            throw new InvalidStudentException(
                    "Enter valid numeric values for ID, year and marks.");
        }
    }

    // Add student
    private void addStudent() {

        try {

            Student student = validateStudent();

            studentService.addStudent(student);

            refreshTable(studentService.getAllStudents());

            clearFields();

            statusLabel.setText("Student added successfully.");

        } catch (InvalidStudentException |
                 IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this, e.getMessage(),
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Search student
    private void searchStudent() {

        String input = JOptionPane.showInputDialog(
                this, "Enter Student ID:");

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            int id = Integer.parseInt(input.trim());

            Optional<Student> result =
                    studentService.searchStudent(id);

            if (result.isPresent()) {

                Student student = result.get();

                refreshTable(List.of(student));

                idField.setText(String.valueOf(student.getStudentId()));
                nameField.setText(student.getName());
                departmentField.setText(student.getDepartment());
                yearField.setText(String.valueOf(student.getYear()));
                marksField.setText(String.valueOf(student.getMarks()));

                statusLabel.setText(
                        "Student found: " + student.getName());

            } else {

                JOptionPane.showMessageDialog(
                        this, "Student not found.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid student ID.");
        }
    }

    // Update student
    private void updateStudent() {

        try {

            Student updatedStudent = validateStudent();

            boolean updated = studentService.updateStudent(
                    updatedStudent.getStudentId(),
                    updatedStudent);

            if (updated) {

                refreshTable(studentService.getAllStudents());

                clearFields();

                statusLabel.setText(
                        "Student details updated successfully.");

            } else {

                JOptionPane.showMessageDialog(
                        this, "Student ID not found.");
            }

        } catch (InvalidStudentException e) {

            JOptionPane.showMessageDialog(
                    this, e.getMessage(),
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Delete student
    private void deleteStudent() {

        String input = JOptionPane.showInputDialog(
                this, "Enter Student ID to delete:");

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            int id = Integer.parseInt(input.trim());

            boolean deleted = studentService.deleteStudent(id);

            if (deleted) {

                refreshTable(studentService.getAllStudents());

                clearFields();

                statusLabel.setText(
                        "Student deleted successfully.");

            } else {

                JOptionPane.showMessageDialog(
                        this, "Student not found.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid student ID.");
        }
    }

    // Filter students
    private void filterStudents() {

        String department = JOptionPane.showInputDialog(
                this, "Enter Department:");

        if (department == null ||
                department.trim().isEmpty()) {
            return;
        }

        List<Student> filtered =
                studentService.filterByDepartment(
                        department.trim());

        refreshTable(filtered);

        statusLabel.setText(
                filtered.size() + " student(s) found.");
    }

    // Calculate average marks
    private void calculateAverage() {

        double average =
                studentService.calculateAverageMarks();

        JOptionPane.showMessageDialog(
                this,
                String.format("Average Marks: %.2f", average),
                "Student Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Refresh table
    private void refreshTable(List<Student> students) {

        tableModel.setRowCount(0);

        for (Student student : students) {

            Object[] row = {
                    student.getStudentId(),
                    student.getName(),
                    student.getDepartment(),
                    student.getYear(),
                    student.getMarks()
            };

            tableModel.addRow(row);
        }
    }

    // Save records
    private void saveRecords() {

        try {

            fileHandler.saveStudents(
                    studentService.getAllStudents());

            JOptionPane.showMessageDialog(
                    this, "Student records saved successfully.");

            statusLabel.setText("Records saved to file.");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "File saving failed: " + e.getMessage());
        }
    }

    // Load records
    private void loadRecords() {

        try {

            List<Student> students = fileHandler.loadStudents();

            for (Student student : students) {

                try {
                    studentService.addStudent(student);

                } catch (IllegalArgumentException e) {

                    System.out.println(
                            "Skipping duplicate student: "
                                    + student.getStudentId());
                }
            }

            refreshTable(studentService.getAllStudents());

            statusLabel.setText(
                    studentService.getStudentCount()
                            + " record(s) loaded.");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this, "Unable to load records: " + e.getMessage());
        }
    }

    // Clear fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        departmentField.setText("");
        yearField.setText("");
        marksField.setText("");

        studentTable.clearSelection();

        idField.requestFocus();
    }
}
