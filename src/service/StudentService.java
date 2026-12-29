
package service;

import model.Student;
import generic.DataManager;

import java.util.*;
import java.util.stream.Collectors;

public class StudentService {

    private DataManager<Student> studentManager = new DataManager<>();
    private Set<Integer> studentIds = new HashSet<>();
    private Map<String, List<Student>> departmentMap = new HashMap<>();

    public void addStudent(Student student) {
        if (studentIds.contains(student.getStudentId())) {
            throw new IllegalArgumentException("Student ID already exists!");
        }

        studentManager.add(student);
        studentIds.add(student.getStudentId());

        departmentMap.computeIfAbsent(
                student.getDepartment(),
                key -> new ArrayList<>()
        ).add(student);
    }

    public List<Student> getAllStudents() {
        return studentManager.getAll();
    }

    public Optional<Student> searchStudent(int studentId) {
        return studentManager.find(
                s -> s.getStudentId() == studentId
        );
    }

    public boolean deleteStudent(int studentId) {
        Optional<Student> result = searchStudent(studentId);

        if (result.isPresent()) {
            Student student = result.get();

            studentManager.remove(student);
            studentIds.remove(studentId);

            List<Student> departmentStudents =
                    departmentMap.get(student.getDepartment());

            if (departmentStudents != null) {
                departmentStudents.remove(student);

                if (departmentStudents.isEmpty()) {
                    departmentMap.remove(student.getDepartment());
                }
            }

            return true;
        }

        return false;
    }

    public List<Student> sortByName() {
        return studentManager.getAll().stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    public List<Student> sortByMarks() {
        return studentManager.getAll().stream()
                .sorted(
                    Comparator.comparingDouble(Student::getMarks)
                    .reversed()
                )
                .collect(Collectors.toList());
    }

    public List<Student> filterByDepartment(String department) {
        return studentManager.getAll().stream()
                .filter(s -> s.getDepartment()
                        .equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public double calculateAverageMarks() {
        return studentManager.getAll().stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);
    }

    public Map<String, List<Student>> getDepartmentMap() {
        return departmentMap;
    }

    public int getStudentCount() {
        return studentManager.getCount();
    }

    public boolean updateStudent(
            int studentId,
            Student updatedStudent) {

        Optional<Student> result = searchStudent(studentId);

        if (result.isPresent()) {
            Student existing = result.get();

            String oldDepartment = existing.getDepartment();
            String newDepartment = updatedStudent.getDepartment();

            if (!oldDepartment.equals(newDepartment)) {

                List<Student> oldList =
                        departmentMap.get(oldDepartment);

                if (oldList != null) {
                    oldList.remove(existing);

                    if (oldList.isEmpty()) {
                        departmentMap.remove(oldDepartment);
                    }
                }

                departmentMap.computeIfAbsent(
                        newDepartment,
                        key -> new ArrayList<>()
                ).add(existing);
            }

            existing.setName(updatedStudent.getName());
            existing.setDepartment(newDepartment);
            existing.setYear(updatedStudent.getYear());
            existing.setMarks(updatedStudent.getMarks());

            return true;
        }

        return false;
    }
}
