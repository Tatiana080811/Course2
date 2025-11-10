package pro.sky.pro.sky.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.pro.sky.examineservice.domain.Question;

import java.util.*;

@Service
public abstract class ExaminerServiceImpl implements QuestionService {


    private final List<Question> questions = new ArrayList<>();

    public ExaminerServiceImpl() {}

    @Override
    public List<Question> generateExam(int count) {
        int totalAvailableQuestions = questions.size();

        if (count > totalAvailableQuestions) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Запрошено больше вопросов (" + count +
                            "), чем доступно (" + totalAvailableQuestions + ").");
        }

        Set<Question> uniqueQuestions = new LinkedHashSet<>();

        Random random = new Random();
        while (uniqueQuestions.size() < count) {
            Question randomQuestion = questions.get(random.nextInt(totalAvailableQuestions));
            uniqueQuestions.add(randomQuestion);
        }

        return new ArrayList<>(uniqueQuestions);
    }

    @Override
    public Question getRandomQuestion() {
        if (!questions.isEmpty()) {
            Random random = new Random();
            return questions.get(random.nextInt(questions.size()));
        }
        throw new IllegalStateException("Нет доступных вопросов.");
    }

    @Override
    public int getTotalNumberOfQuestions() {
        return questions.size();
    }

    @Override
    public boolean removeQuestion(String questionText, String answer) {
        return questions.removeIf(q -> q.getQuestion().equals(questionText) && q.getAnswer().equals(answer));
    }

    @Override
    public List<Question> getAllQuestions() {
        return Collections.unmodifiableList(questions);
    }

    @Override
    public void updateQuestion(int index, Question updatedQuestion) {
        if (index >= 0 && index < questions.size()) {
            questions.set(index, updatedQuestion);
        } else {
            throw new IndexOutOfBoundsException("Недопустимый индекс для обновления вопроса.");
        }
    }

    @Override
    public void addQuestion(Question question) {
        questions.add(question);
    }
}