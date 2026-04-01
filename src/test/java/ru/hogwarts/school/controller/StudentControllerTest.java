package ru.hogwarts.school.controller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school.model.Student;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class StudentControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testCreateStudent() {
        Student student = new Student();
        student.setName("Harry");
        student.setAge(15);

        Student response = restTemplate.postForObject("/student", student, Student.class);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("Harry", response.getName());
    }

    @Test
    public void testGetStudent() {
        Student student = new Student();
        student.setName("Ron");
        student.setAge(14);

        Student created = restTemplate.postForObject("/student", student, Student.class);

        Student response = restTemplate.getForObject("/student/" + created.getId(), Student.class);

        Assertions.assertEquals(created.getId(), response.getId());
    }

    @Test
    public void testUpdateStudent() {
        Student student = new Student();
        student.setName("Hermione");
        student.setAge(14);

        Student created = restTemplate.postForObject("/student", student, Student.class);

        created.setAge(16);
        restTemplate.put("/student", created);

        Student updated = restTemplate.getForObject("/student/" + created.getId(), Student.class);

        Assertions.assertEquals(16, updated.getAge());
    }

    @Test
    public void testDeleteStudent() {
        Student student = new Student();
        student.setName("Draco");
        student.setAge(15);

        Student created = restTemplate.postForObject("/student", student, Student.class);

        restTemplate.delete("/student/" + created.getId());

        ResponseEntity<String> response =
                restTemplate.getForEntity("/student/" + created.getId(), String.class);

        Assertions.assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    public void testFilterStudents() {
        ResponseEntity<Student[]> response =
                restTemplate.getForEntity("/student/filter?min=10&max=20", Student[].class);

        Assertions.assertEquals(200, response.getStatusCodeValue());
    }
}
