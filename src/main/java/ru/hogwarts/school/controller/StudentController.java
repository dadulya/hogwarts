package ru.hogwarts.school.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudent(id);

        if (student.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student.get());
    }
    @PutMapping
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/filter")
    public List<Student> getStudentsByAge(
            @RequestParam int min,
            @RequestParam int max) {
        return studentService.getStudentsByAgeBetween(min, max);
    }

    @GetMapping("/{id}/faculty")
    public Faculty getFaculty(@PathVariable Long id) {
        return studentService.getStudent(id).get().getFaculty();
    }

    @PostMapping(value = "/{id}/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadAvatar(
            @PathVariable Long id,
            @RequestParam MultipartFile avatar) throws IOException {

        if (avatar.getSize() > 1024 * 300) {
            return ResponseEntity.badRequest().body("File too big");
        }

        studentService.uploadAvatar(id, avatar);
        return ResponseEntity.ok("Uploaded");
    }

    @GetMapping("/{id}/avatar/preview")
    public ResponseEntity<byte[]> getAvatarPreview(@PathVariable Long id) {

        Avatar avatar = studentService.findAvatar(id);

        return ResponseEntity.ok()
                .header("Content-Type", avatar.getMediaType())
                .body(avatar.getData());
    }

    @GetMapping("/{id}/avatar")
    public void getAvatar(@PathVariable Long id, HttpServletResponse response) throws IOException {

        Avatar avatar = studentService.findAvatar(id);

        Path path = Path.of(avatar.getFilePath());

        try (InputStream is = Files.newInputStream(path);
             OutputStream os = response.getOutputStream()) {

            response.setContentType(avatar.getMediaType());
            response.setContentLength((int) avatar.getFileSize());

            is.transferTo(os);
        }
    }

    @GetMapping("/count")
    public long getCount() {
        return studentService.getStudentsCount();
    }


    @GetMapping("/last-five")
    public List<Student> getLastFiveStudents() {
        return studentService.getLastFiveStudents();
    }

    @GetMapping("/names-a")
    public List<String> getStudentsNamesStartsWithA() {
        return studentService.getStudentsNamesStartsWithA();
    }

    @GetMapping("/average-age")
    public double getAverageAge() {
        return studentService.getAverageAge();
    }

    @GetMapping("/sum")
    public int getSum() {
        return studentService.getSum();
    }

    @GetMapping("/students/print-parallel")
    public void printParallel() {

            List<Student> students = studentService.getAllStudents();
            System.out.println(students.get(0).getName());
            System.out.println(students.get(1).getName());

        Thread thread1 = new Thread(() -> {
            System.out.println(students.get(2).getName());
            System.out.println(students.get(3).getName());
        });


         Thread thread2 = new Thread(() -> {
             System.out.println(students.get(4).getName());
             System.out.println(students.get(5).getName());
        });

        thread1.start();
        thread2.start();
    }

    @GetMapping("/students/print-synchronized")
    public void printSynchronized() {
        List<Student> students = studentService.getAllStudents();
        printName(students.get(0).getName());
        printName(students.get(1).getName());
        Thread thread1 = new Thread(() -> {
            printName(students.get(2).getName());
            printName(students.get(3).getName());
        });

        Thread thread2 = new Thread(() -> {
            printName(students.get(4).getName());
            printName(students.get(5).getName());
        });

        thread1.start();
        thread2.start();
    }
    private synchronized void printName(String name) {
            System.out.println(name);
        }
}