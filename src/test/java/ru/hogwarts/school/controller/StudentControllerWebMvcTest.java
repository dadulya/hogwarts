package ru.hogwarts.school.controller;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;

import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
public class StudentControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    public void testGetStudent() throws Exception {

        Student student = new Student();
        student.setId(1L);
        student.setName("Harry");
        student.setAge(15);

        Mockito.when(studentService.getStudent(1L))
                .thenReturn(Optional.of(student));

        mockMvc.perform(get("/student/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Harry"));
    }

    @Test
    public void testNotFound() throws Exception {

        Mockito.when(studentService.getStudent(999L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/student/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetFaculty() throws Exception {
        Faculty faculty = new Faculty();
        faculty.setId(1L);
        faculty.setName("Gryffindor");

        Student student = new Student();
        student.setId(1L);
        student.setFaculty(faculty);

        Mockito.when(studentService.getStudent(1L))
                .thenReturn(Optional.of(student));

        mockMvc.perform(get("/student/1/faculty"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gryffindor"));
    }


    @Test
    void testUploadAvatar() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "avatar",
                "image.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "test image".getBytes()
        );

        mockMvc.perform(multipart("/student/1/avatar").file(file))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAvatarPreview() throws Exception {
        Avatar avatar = new Avatar();
        avatar.setMediaType("image/jpeg");
        avatar.setData("test".getBytes());

        Mockito.when(studentService.findAvatar(1L)).thenReturn(avatar);

        mockMvc.perform(get("/student/1/avatar/preview"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAvatar() throws Exception {
        Avatar avatar = new Avatar();
        avatar.setMediaType("image/jpeg");
        avatar.setFilePath("test.jpg");
        avatar.setFileSize(10);

        Mockito.when(studentService.findAvatar(1L)).thenReturn(avatar);

        mockMvc.perform(get("/student/1/avatar"))
                .andExpect(status().isOk());
    }
}