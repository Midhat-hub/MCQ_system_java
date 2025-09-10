// src/Main.java
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Question;

import java.util.*;

public class Main extends Application {

    private List<Question> questionBank = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;

    private Label questionLabel;
    private RadioButton[] optionButtons;
    private ToggleGroup toggleGroup;
    private Button submitButton;
    private Label resultLabel;

    @Override
    public void start(Stage primaryStage) {
        // Sample Questions
        questionBank.add(new Question("What is the capital of India?",
                new String[]{"Delhi", "Mumbai", "Bangalore", "Chennai"}, 0));
        questionBank.add(new Question("What is 5 + 7?",
                new String[]{"10", "11", "12", "13"}, 2));
        questionBank.add(new Question("Java is a ____ programming language.",
                new String[]{"Procedural", "Functional", "Object-Oriented", "Assembly"}, 2));

        Collections.shuffle(questionBank);

        // UI Components
        questionLabel = new Label();
        toggleGroup = new ToggleGroup();
        optionButtons = new RadioButton[4];
        VBox optionsBox = new VBox(10);

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new RadioButton();
            optionButtons[i].setToggleGroup(toggleGroup);
            optionsBox.getChildren().add(optionButtons[i]);
        }

        submitButton = new Button("Submit Answer");
        resultLabel = new Label();

        submitButton.setOnAction(e -> handleAnswer());

        VBox layout = new VBox(15, questionLabel, optionsBox, submitButton, resultLabel);
        layout.setPadding(new Insets(20));

        loadQuestion();

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setTitle("MCQ Quiz Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadQuestion() {
        if (currentIndex < questionBank.size()) {
            Question q = questionBank.get(currentIndex);
            questionLabel.setText((currentIndex + 1) + ". " + q.getQuestionText());

            String[] options = q.getOptions();
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[i]);
                optionButtons[i].setSelected(false);
            }
        }
    }

    private void handleAnswer() {
        RadioButton selected = (RadioButton) toggleGroup.getSelectedToggle();
        if (selected != null) {
            int selectedIndex = Arrays.asList(optionButtons).indexOf(selected);
            if (selectedIndex == questionBank.get(currentIndex).getCorrectIndex()) {
                score++;
                resultLabel.setText("Correct!");
            } else {
                String correctAns = questionBank.get(currentIndex).getOptions()[questionBank.get(currentIndex).getCorrectIndex()];
                resultLabel.setText("Wrong! Correct answer: " + correctAns);
            }

            currentIndex++;

            if (currentIndex < questionBank.size()) {
                loadQuestion();
            } else {
                resultLabel.setText("Quiz Finished! Your Score: " + score + " / " + questionBank.size());
                submitButton.setDisable(true);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
