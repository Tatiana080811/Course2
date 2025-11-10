package pro.sky.pro.sky;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.pro.sky.examineservice.domain.Question;
import pro.sky.pro.sky.service.JavaQuestionService;

import java.util.ArrayList;
import java.util.List;

public class JavaQuestionServiceTest {

    private JavaQuestionService service;
    private List<Question> testQuestions;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();


        testQuestions = new ArrayList<>();
        testQuestions.add(new Question("Что такое полиморфизм?", "Способность объекта иметь разные формы", 100000L));
        testQuestions.add(new Question("Какие типы наследования существуют в Java?", "Single, Multiple, Multilevel, Hierarchical, Hybrid", 5000000L));
        testQuestions.add(new Question("Что такое интерфейс?", "Абстрактный тип, определяющий методы, которые должны быть реализованы", 45000L));

        for (Question q : testQuestions) {
            service.addQuestion(q);
        }
    }

    @Test
    void testAddQuestion() {
        Question newQuestion = new Question("Что такое абстракция?", "Скрытие деталей реализации", 1006000L);
        service.addQuestion(newQuestion);
        assertTrue(service.containsQuestion(newQuestion));
    }

    @Test
    void testDeleteQuestionByIndex() {
        int initialSize = service.getTotalNumberOfQuestions();
        service.deleteQuestionByIndex(1);
        assertEquals(initialSize - 1, service.getTotalNumberOfQuestions());
    }

    @Test
    void testGetAllQuestions() {
        List<Question> allQuestions = service.getAllQuestions();
        assertNotNull(allQuestions);
        assertFalse(allQuestions.isEmpty());
        assertEquals(testQuestions.size(), allQuestions.size());
    }

    @Test
    void testGetQuestionByIndex() {
        Question expectedQuestion = testQuestions.get(1);
        Question actualQuestion = service.getQuestionByIndex(1);
        assertEquals(expectedQuestion, actualQuestion);
    }

    @Test
    void testUpdateQuestion() {
        Question updatedQuestion = new Question("Обновленный вопрос", "Новый ответ", 407770L);
        service.updateQuestion(0, updatedQuestion);
        assertEquals(updatedQuestion, service.getQuestionByIndex(0));
    }

    @Test
    void testContainsQuestion() {
        Question existingQuestion = testQuestions.get(0);
        assertTrue(service.containsQuestion(existingQuestion));
    }

    @Test
    void testGetTotalNumberOfQuestions() {
        assertEquals(testQuestions.size(), service.getTotalNumberOfQuestions());
    }

    @Test
    void testGenerateExam() {
        int examCount = 2;
        List<Question> exam = service.generateExam(examCount);
        assertEquals(examCount, exam.size());
        assertFalse(exam.contains(null));
    }

    @Test
    void testGetRandomQuestion() {
        Question randomQuestion = service.getRandomQuestion();
        assertNotNull(randomQuestion);
        assertTrue(testQuestions.contains(randomQuestion));
    }

    @Test
    void testRemoveQuestion() {
        Question toBeRemoved = testQuestions.get(0);
        boolean result = service.removeQuestion(toBeRemoved.getQuestion(), toBeRemoved.getAnswer());
        assertTrue(result);
        assertFalse(service.containsQuestion(toBeRemoved));
    }

}
