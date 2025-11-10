package pro.sky.pro.sky.service;

import pro.sky.pro.sky.examineservice.domain.Question;

import java.util.List;

public interface ExaminerService {

    void addQuestions(String question, String subject,String answer);

    List<Question>getAllQuestionsBySubject(String subject);

    List<Question>getRandomQuestions (String subject, int count);

    void deleteQuestion(String subject, long questionId);

    boolean verifyAnswer(String subject, long questionId, String userAnswer);


    List<Question> generateExam(int amount);

}


