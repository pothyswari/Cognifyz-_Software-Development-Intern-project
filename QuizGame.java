import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ GAME");
        System.out.println("================================");

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("Answer the following questions.\n");

        // Question 1
        System.out.println("1. Which language is used for Android development?");
        System.out.println("a) HTML");
        System.out.println("b) Java");
        System.out.println("c) CSS");

        System.out.print("Enter your answer: ");
        String ans1 = sc.nextLine();

        if (ans1.equalsIgnoreCase("b")) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer! Correct answer is Java.");
        }

        // Question 2
        System.out.println("\n2. Which keyword creates an object in Java?");
        System.out.println("a) class");
        System.out.println("b) static");
        System.out.println("c) new");

        System.out.print("Enter your answer: ");
        String ans2 = sc.nextLine();

        if (ans2.equalsIgnoreCase("c")) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer! Correct answer is new.");
        }

        // Question 3
        System.out.println("\n3. Which method is the starting point of Java?");
        System.out.println("a) main()");
        System.out.println("b) start()");
        System.out.println("c) run()");

        System.out.print("Enter your answer: ");
        String ans3 = sc.nextLine();

        if (ans3.equalsIgnoreCase("a")) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer! Correct answer is main().");
        }

        // Question 4
        System.out.println("\n4. Which loop executes at least once?");
        System.out.println("a) for");
        System.out.println("b) while");
        System.out.println("c) do-while");

        System.out.print("Enter your answer: ");
        String ans4 = sc.nextLine();

        if (ans4.equalsIgnoreCase("c")) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer! Correct answer is do-while.");
        }

        // Question 5
        System.out.println("\n5. Which symbol ends a Java statement?");
        System.out.println("a) .");
        System.out.println("b) ;");
        System.out.println("c) :");

        System.out.print("Enter your answer: ");
        String ans5 = sc.nextLine();

        if (ans5.equalsIgnoreCase("b")) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer! Correct answer is semicolon.");
        }

        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Your Score: " + score + "/5");

        if (score == 5) {
            System.out.println("Excellent Performance!");
        } else if (score >= 3) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        System.out.println("Thank you for playing!");

        sc.close();
    }
}