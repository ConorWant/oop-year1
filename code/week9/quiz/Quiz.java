package week9.quiz;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class Quiz
{

    Question[] questions = new Question[25];
    private int correctAnswer = 0;
    private int wrongAnswer = 0;

    public Quiz()
    {

    }

    public void add(Question question)
    {
        for (int i = 0; i < questions.length; i++)
        {
            if (questions[i] == null)
            {
                questions[i] = question;
                break;
            }
        }
    }

    public void askQuestion(Question question)
    {
        System.out.println(question.getQuestion());
    }

    public void readAnswer(Question question)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your answer: ");
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase(question.getAnswer()))
        {
            System.out.println("Correct, Well Done!\n");
            correctAnswer++;
        }
        else
        {
            System.out.println("Incorrect!\n");
            wrongAnswer++;
        }
    }

    public void giveQuiz(Question[] questions)
    {
        for (int i = 0; i < questions.length; i++)
        {
            if (questions[i] != null)
            {
                System.out.println("Question " + (i+1) + ": ");
                askQuestion(questions[i]);
                readAnswer(questions[i]);
            }
        }
        showResults();
    }
    public void showResults()
    {
        System.out.println("***Quiz Results***");
        System.out.println("You scored " + correctAnswer + " out of " + (correctAnswer + wrongAnswer));
    }

    public void generateQuestions(String filename)
    {
        try
        {
            FileReader fileReader = new FileReader(filename);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line;
            String[] questionData;
            while (true)
            {
                line = bufferedReader.readLine();
                if (line == null) break;
                questionData = line.split(" \\| ");
                Question q = new Question(questionData[0], questionData[1]);
                add(q);

            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + filename);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
