package pro.sky.pro.sky.controller;

import pro.sky.pro.sky.examineservice.domain.Question;
import pro.sky.pro.sky.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService questionService;

    @Autowired
    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }


    @PostMapping("/add")
    public String addQuestion(@RequestParam(required=true) String question, @RequestParam(required=true) String answer) {
        Long id = UUID.randomUUID().getMostSignificantBits();
        questionService.addQuestion(new Question(question, answer, id));
        return "Вопрос успешно добавлен!";
    }

    @GetMapping("/")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }


    @DeleteMapping("/remove")
    public String removeQuestion(@RequestParam(required=true) String question, @RequestParam(required=true) String answer) {
        boolean result = questionService.removeQuestion(question, answer);
        if(result){
            return "Вопрос успешно удалён.";
        } else {
            return "Вопрос не найден.";
        }
    }
}