package pro.sky.pro.sky.service;

import org.springframework.stereotype.Service;
import pro.sky.pro.sky.examineservice.domain.Question;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class JavaQuestionService implements QuestionService {

    private final List<Question> questions = new ArrayList<>();
    private final Random random = new Random();

    @Override
    public void addQuestion(Question question) {
        this.questions.add(question);
    }

    @Override
    public void deleteQuestionByIndex(int index) {
        if (index >= 0 && index < questions.size()) {
            questions.remove(index);
        }
    }

    @Override
    public List<Question> getAllQuestions() {
        return new ArrayList<>(this.questions);
    }

    @Override
    public Question getQuestionByIndex(int index) {
        if (index >= 0 && index < questions.size()) {
            return questions.get(index);
        }
        return null;
    }

    @Override
    public void updateQuestion(int index, Question updatedQuestion) {
        if (index >= 0 && index < questions.size()) {
            questions.set(index, updatedQuestion);
        }
    }

    @Override
    public boolean containsQuestion(Question question) {
        return questions.contains(question);
    }

    @Override
    public int getTotalNumberOfQuestions() {
        return questions.size();
    }

    @Override
    public List<Question> generateExam(int count) {
        int totalAvailableQuestions = questions.size();
        if (count > totalAvailableQuestions) {
            throw new IllegalArgumentException("Невозможно создать экзамен: недостаточно вопросов.");
        }

        List<Question> generatedExam = new ArrayList<>();
        while (generatedExam.size() < count) {
            int nextIndex = random.nextInt(totalAvailableQuestions);
            Question question = questions.get(nextIndex);
            if (!generatedExam.contains(question)) {
                generatedExam.add(question);
            }
        }
        return generatedExam;
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Список вопросов пуст.");
        }
        Random random = new Random();
        return questions.get(random.nextInt(questions.size()));
    }

    @Override
    public boolean removeQuestion(String questionText, String answer) {
        return questions.removeIf(q -> q.getQuestion().equals(questionText) && q.getAnswer().equals(answer));
    }
}