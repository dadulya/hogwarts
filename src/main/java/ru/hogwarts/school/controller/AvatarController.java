package ru.hogwarts.school.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.service.StudentService;

@RestController
@RequestMapping("/avatar")
public class AvatarController {

    private final StudentService studentService;

    public AvatarController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Page<Avatar> getAllAvatars(
            @RequestParam int page,
            @RequestParam int size) {

        return studentService.getAllAvatars(page, size);
    }
}
