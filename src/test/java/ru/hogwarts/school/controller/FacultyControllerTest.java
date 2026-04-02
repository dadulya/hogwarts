package ru.hogwarts.school.controller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import ru.hogwarts.school.model.Faculty;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FacultyControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testCreateFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Gryffindor");
        faculty.setColor("Red");

        Faculty response = restTemplate.postForObject("/faculty", faculty, Faculty.class);

        Assertions.assertEquals("Gryffindor", response.getName());
    }

    @Test
    public void testGetFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Slytherin");
        faculty.setColor("Green");

        Faculty created = restTemplate.postForObject("/faculty", faculty, Faculty.class);

        Faculty response = restTemplate.getForObject("/faculty/" + created.getId(), Faculty.class);

        Assertions.assertEquals(created.getId(), response.getId());
    }

    @Test
    public void testDeleteFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Hufflepuff");
        faculty.setColor("Yellow");

        Faculty created = restTemplate.postForObject("/faculty", faculty, Faculty.class);

        restTemplate.delete("/faculty/" + created.getId());
    }
}