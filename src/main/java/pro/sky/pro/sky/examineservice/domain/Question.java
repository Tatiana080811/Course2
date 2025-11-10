package pro.sky.pro.sky.examineservice.domain;

import java.util.HashMap;
import java.util.Map;

public class Question {
    private String question;
    private String answer;
    private Long id;

    public Question(String question, String answer, Long id) {
        this.question = question;
        this.answer = answer;
        this.id = id;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("question", question);
        map.put("answer", answer);
        map.put("id", id);
        return map;
    }
    public static void main(String[] args) {

        Question q1 = new Question("Что такое полиморфизм?", "Способность объектов разных классов отвечать одинаково на одинаковые запросы.", 10000000000L);
        System.out.println(q1.toString());
        System.out.println(q1.toMap());
    }
}