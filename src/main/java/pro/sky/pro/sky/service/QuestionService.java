package pro.sky.pro.sky.service;

import pro.sky.pro.sky.examineservice.domain.Question;

import java.util.List;

public interface QuestionService {
    void addQuestion(Question question);

    List<Question> getAllQuestions();

    boolean removeQuestion(String questionText, String answer);

    List<Question> generateExam(int count);

    Question getRandomQuestion();

    boolean containsQuestion(Question question);

    int getTotalNumberOfQuestions();

    void deleteQuestionByIndex(int index);

    Question getQuestionByIndex(int index);

    void updateQuestion(int index, Question updatedQuestion);
}
