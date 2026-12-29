
package file;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_PATH = "data/students.txt";

    public void saveStudents(List<Student> students)
            throws IOException {

        File file = new File(FILE_PATH);

        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(file))) {

            for (Student student : students) {

                writer.write(
                        student.getStudentId() + "\t" +
                        encode(student.getName()) + "\t" +
                        encode(student.getDepartment()) + "\t" +
                        student.getYear() + "\t" +
                        student.getMarks()
                );

                writer.newLine();
            }
        }
    }

    public List<Student> loadStudents() throws IOException {

        List<Student> students = new ArrayList<>();

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\t", -1);

                if (data.length != 5) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    String name = decode(data[1]);
                    String department = decode(data[2]);
                    int year = Integer.parseInt(data[3]);
                    double marks = Double.parseDouble(data[4]);

                    if (id > 0 && !name.isBlank()
                            && !department.isBlank()
                            && year >= 1 && year <= 3
                            && Double.isFinite(marks)
                            && marks >= 0 && marks <= 100) {

                        students.add(new Student(
                                id, name, department, year, marks));
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid record: " + line);
                }
            }
        }

        return students;
    }

    private String encode(String value) {
        return value.replace("\\", "\\\\")
                    .replace("\t", "\\t")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }

    private String decode(String value) {
        return value.replace("\\r", "\r")
                    .replace("\\n", "\n")
                    .replace("\\t", "\t")
                    .replace("\\\\", "\\");
    }
}
