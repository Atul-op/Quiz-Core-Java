import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        QuestionService questionService = new QuestionService();
        questionService.displayQuestion();
        questionService.playQuiz(sc);
    }
}
