// src/Main.java
import model.Question;
import java.util.*;

public class consoleversion {

    public static void main(String[] args) {
        List<Question> questionBank = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        // Sample questions
        questionBank.add(new Question("What is the capital of India?",
                new String[]{"Delhi", "Mumbai", "Bangalore", "Chennai"}, 0));
        questionBank.add(new Question("What is 5 + 7?",
                new String[]{"10", "11", "12", "13"}, 2));
        questionBank.add(new Question("Java is a ____ programming language.",
                new String[]{"Procedural", "Functional", "Object-Oriented", "Assembly"}, 2));

        // Shuffle questions
        Collections.shuffle(questionBank);

        for (int i = 0; i < questionBank.size(); i++) {
            Question q = questionBank.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + q.getQuestionText());

            String[] options = q.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt() - 1;

            if (answer == q.getCorrectIndex()) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + options[q.getCorrectIndex()]);
            }
        }

        System.out.println("\nQuiz Finished! Your Score: " + score + " / " + questionBank.size());
        scanner.close();
    }
}
