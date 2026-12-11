package Application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;

import Database.LottoDAO;

public class Main extends Application {

    private TextArea resultArea = new TextArea();

    @Override
    public void start(Stage primaryStage) {

        Label lblMin = new Label("Minimum Number:");
        TextField txtMin = new TextField();

        Label lblMax = new Label("Maximum Number:");
        TextField txtMax = new TextField();

        Label lblQty = new Label("Quantity of Balls:");
        TextField txtQty = new TextField();

        Button btnGenerate =
                new Button("Generate Lotto Numbers");

        resultArea.setEditable(false);

        btnGenerate.setOnAction(e -> {

            try {

                int min =
                        Integer.parseInt(txtMin.getText());

                int max =
                        Integer.parseInt(txtMax.getText());

                int qty =
                        Integer.parseInt(txtQty.getText());

                SecureRandom random =
                        new SecureRandom();

                Hashtable<Integer, Integer> numbers =
                        new Hashtable<>();

                while(numbers.size() < qty) {

                    int num =
                            random.nextInt(max - min + 1)
                                    + min;

                    numbers.put(num, num);
                }

                ArrayList<Integer> result =
                        new ArrayList<>(numbers.keySet());

                Collections.sort(result);

                StringBuilder output =
                        new StringBuilder();

                for(int n : result) {
                    output.append(n).append(" ");
                }

                resultArea.setText(output.toString());

                LottoDAO.saveNumbers(
                        output.toString());

                for(int i = 1; i <= 5; i++) {

                    Thread thread =
                            new Thread(
                                    new LottoTask(i));

                    thread.start();
                }

            }
            catch(Exception ex) {

                Alert alert =
                        new Alert(
                                Alert.AlertType.ERROR);

                alert.setContentText(
                        "Invalid Input");

                alert.showAndWait();
            }
        });

        VBox root = new VBox(10);

        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                lblMin,
                txtMin,
                lblMax,
                txtMax,
                lblQty,
                txtQty,
                btnGenerate,
                resultArea
        );

        Scene scene =
                new Scene(root,400,400);

        primaryStage.setTitle(
                "Anton Ang Lotto Generator");

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}