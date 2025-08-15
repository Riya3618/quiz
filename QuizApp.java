import java.util.*;

public class QuizApp {
    static class Question {
        String questionText;
        List<String> options;
        int correctOptionIndex;

        Question(String questionText, List<String> options, int correctOptionIndex) {
            this.questionText = questionText;
            this.options = options;
            this.correctOptionIndex = correctOptionIndex;
        }

        boolean isCorrect(int choice) {
            return choice == correctOptionIndex;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Q1", Arrays.asList("a", "b", "c", "d"), 1));
        questions.add(new Question("Q2", Arrays.asList("a", "b", "c", "d"), 0));
        questions.add(new Question("Q3", Arrays.asList("Beijing", "Tokyo", "Seoul", "Bangkok"), 1));

        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + q.questionText);
            for (int j = 0; j < q.options.size(); j++) {
                System.out.println((j + 1) + ". " + q.options.get(j));
            }
            int userChoice = -1;
            while (true) {
                System.out.print("Your answer (1-" + q.options.size() + "): ");
                if (scanner.hasNextInt()) {
                    userChoice = scanner.nextInt() - 1;
                    if (userChoice >= 0 && userChoice < q.options.size()) break;
                } else {
                    scanner.next();
                }
                System.out.println("Invalid choice. Please try again.");
            }
            if (q.isCorrect(userChoice)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.options.get(q.correctOptionIndex));
            }
        }
        System.out.println("\nQuiz Finished!");
        System.out.println("Your Score: " + score + " / " + questions.size());
        scanner.close();
    }
}
