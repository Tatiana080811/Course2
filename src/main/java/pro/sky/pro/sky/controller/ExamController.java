package pro.sky.pro.sky.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.pro.sky.service.ExaminerService;
import pro.sky.pro.sky.examineservice.domain.Question;

import java.util.List;

public class ExamController {
    private final ExaminerService examinerService;

    @Autowired
    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping(value = "/exam/questions", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Question> getQuestions(@RequestParam int amount) {
        return examinerService.generateExam(amount);
    }
}

