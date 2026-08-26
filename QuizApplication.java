package quizapp;

import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. What is the capital of India?",
            "2. Which planet is known as the Red Planet?",
            "3. Which is the largest ocean in the world?",
            "4. Who invented the telephone?",
            "5. Which animal is known as the King of the Jungle?",
            "6. Which is the largest continent?",
            "7. How many days are there in a leap year?",
            "8. Which gas do plants absorb from the atmosphere?",
            "9. Which is the fastest land animal?",
            "10. Which is the largest mammal in the world?"
        };

        String[][] options = {
            {"A. Mumbai", "B. Chennai", "C. New Delhi", "D. Kolkata"},
            {"A. Earth", "B. Mars", "C. Jupiter", "D. Venus"},
            {"A. Atlantic Ocean", "B. Indian Ocean", "C. Arctic Ocean", "D. Pacific Ocean"},
            {"A. Alexander Graham Bell", "B. Thomas Edison", "C. Isaac Newton", "D. Albert Einstein"},
            {"A. Tiger", "B. Lion", "C. Elephant", "D. Leopard"},
            {"A. Africa", "B. Asia", "C. Europe", "D. Australia"},
            {"A. 365", "B. 366", "C. 364", "D. 367"},
            {"A. Oxygen", "B. Nitrogen", "C. Carbon Dioxide", "D. Hydrogen"},
            {"A. Lion", "B. Horse", "C. Cheetah", "D. Tiger"},
            {"A. Elephant", "B. Blue Whale", "C. Giraffe", "D. Great White Shark"}
        };

        char[] answers = {
            'C', 'B', 'D', 'A', 'B',
            'B', 'B', 'C', 'C', 'B'
        };

        boolean playAgain = true;

        while (playAgain) {

            int score = 0;

            System.out.println("\n=================================");
            System.out.println("       QUIZ APPLICATION");
            System.out.println("=================================");

            for (int i = 0; i < questions.length; i++) {

                System.out.println("\n" + questions[i]);

                for (String option : options[i]) {
                    System.out.println(option);
                }

                System.out.print("Enter your answer (A/B/C/D): ");
                char userAnswer = sc.next().toUpperCase().charAt(0);

                if (userAnswer == answers[i]) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Wrong!");
                    System.out.println("Correct answer: " + answers[i]);
                }
            }

            double percentage =
                    ((double) score / questions.length) * 100;

            System.out.println("\n=================================");
            System.out.println("           QUIZ RESULT");
            System.out.println("=================================");
            System.out.println("Total Questions : " + questions.length);
            System.out.println("Correct Answers : " + score);
            System.out.println("Wrong Answers   : " + (questions.length - score));
            System.out.println("Percentage      : " + percentage + "%");

            if (percentage >= 80) {
                System.out.println("Result: Excellent!");
            } else if (percentage >= 50) {
                System.out.println("Result: Good!");
            } else {
                System.out.println("Result: Keep Practicing!");
            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            char choice = sc.next().toUpperCase().charAt(0);

            if (choice != 'Y') {
                playAgain = false;
                System.out.println("\nThank you for playing!");
            }
        }

        sc.close();
    }
}