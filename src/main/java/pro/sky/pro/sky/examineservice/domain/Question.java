package pro.sky.pro.sky.examineservice.domain;

import java.util.UUID;

public class Question {
    private String question;
    private String answer;
    private UUID id;

    public Question(String question, String answer, UUID id) {
        this.question = question;
        this.answer = answer;
        this.id = id;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "Question{" +
                "question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                "id=" + id +
                '}';

    }
}