package pro.sky.pro.sky;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.pro.sky.examineservice.domain.Question;
import pro.sky.pro.sky.service.ExaminerServiceImpl;

import java.util.ArrayList;
import java.util.List;
public class ExaminerServiceImplTest {
    private ExaminerServiceImpl examinerService;
    private List<Question> testQuestions;

    @BeforeEach
    void setUp() {
        examinerService = new ExaminerServiceImpl();

        testQuestions = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            testQuestions.add(new Question("Вопрос №" + i, "Ответ №" + i, 100000000000L));
        }
        examinerService.questions.addAll(testQuestions);
    }
    @Test
    void shouldGenerateUniqueQuestionsWhenCountIsLessThanTotal() {
        int requestedCount = 5;
        List<Question> result = examinerService.generateExam(requestedCount);
        assertEquals(requestedCount, result.size());
        assertEquals(result.stream().distinct().count(), requestedCount);
    }

    @Test
    void shouldThrowBadRequestWhenCountGreaterThanTotal() {

        int requestedCount = 15;
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.generateExam(requestedCount));
        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void shouldReturnSingleQuestionForSmallCount() {
        int requestedCount = 1;
        List<Question> result = examinerService.generateExam(requestedCount);
        assertEquals(requestedCount, result.size());
    }

    @Test
    void shouldGetRandomQuestionFromNonEmptyCollection() {

        Question result = examinerService.getRandomQuestion();
        assertTrue(testQuestions.contains(result));
    }
    @Test
    void shouldFailToGetRandomQuestionFromEmptyCollection() {
        ExaminerServiceImpl emptyService = new ExaminerServiceImpl();
        assertThrows(IllegalStateException.class, () -> emptyService.getRandomQuestion());
    }
    @Test
    void shouldNotRemoveNonexistentQuestion() {
        boolean notRemoved = examinerService.removeQuestion("Некорректный вопрос", "Некорректный ответ");
        assertFalse(notRemoved);
    }
    @Test
    void shouldReturnCorrectTotalNumberOfQuestions() {
        int expectedSize = testQuestions.size();
        assertEquals(expectedSize, examinerService.getTotalNumberOfQuestions());
    }



}
