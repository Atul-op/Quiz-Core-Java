import java.util.Scanner;

public class QuestionService
{
    private Question[] questions = new Question[5];
    private String[] selection = new String[5];
    public QuestionService()
    {
        questions[0] = new Question(1, "Size of int in byte", "1", "2", "4", "8", "4");
        questions[1] = new Question(2, "Size of boolean in byte", "1", "2", "4", "8", "1");
        questions[2] = new Question(3, "Size of float in byte", "1", "2", "4", "8", "4");
        questions[3] = new Question(4, "Size of double in byte", "1", "2", "4", "8", "8");
        questions[4] = new Question(5, "Size of char in byte", "1", "2", "4", "8", "2");
    }
    public void displayQuestion()
    {
        for(Question question : questions)
        {
            System.out.println(question);
        }
    }
    public void playQuiz(Scanner sc)
    {
        int i = 0;
        for(Question question : questions)
        {
            System.out.println("Question "+question.getId()+": "+question.getQuestion()+"?");
            System.out.println("a) "+question.getOpt1());
            System.out.println("b) "+question.getOpt2());
            System.out.println("c) "+question.getOpt3());
            System.out.println("d) "+question.getOpt4());
            System.out.print("Enter Answer : ");
            selection[i++] = sc.nextLine();
        }
        System.out.println("Entered Answers : ");
        for(int j = 0;j < 5;j++)
        {
            System.out.println((j+1)+") "+selection[j]);
        }
        System.out.println("Actual Answers : ");
        for(int j = 0;j < 5;j++)
        {
            System.out.println((j+1)+") "+questions[j].getAnswer());
        }
        int score = 0;
        for(int j = 0;j < 5;j++)
        {
            if(selection[j].equals(questions[j].getAnswer()))
                score++;
        }
        System.out.println("Your Score : "+score);

    }
}
