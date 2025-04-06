package week9.quiz;

public class QuizTime extends Quiz
{
    public static void main(String[] args)
    {
        Quiz quiz = new Quiz();
        quiz.generateQuestions("quizquestions.txt");
        Question q = new Question("Is this an extra question?", "yes");
        quiz.add(q);
        quiz.giveQuiz(quiz.questions);

    }
}
