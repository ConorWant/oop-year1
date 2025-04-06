package week9.quiz;

import java.util.ArrayList;
import java.util.Arrays;

public class Question
{
    private String question;
    private String answer;
    private String acceptableAnswers;

    public Question(String question, String answer)
    {
        this.question = question;
        this.answer = answer;
    }

    public Question(String question, String answer, String acceptableAnswers)
    {
        this.question = question;
        this.answer = answer;
        this.acceptableAnswers = acceptableAnswers;
    }

    public String getQuestion()
    {
        return question;
    }

    public void setQuestion(String question)
    {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

}
