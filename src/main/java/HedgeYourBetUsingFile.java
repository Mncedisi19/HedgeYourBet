import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class HedgeYourBetUsingFile extends JFrame implements ActionListener {


    int WINDOW_WIDTH = 500;
    int WINDOW_HEIGHT = 380;

    int QUESTION_FONT_SIZE = 20;
    int ANSWER_FONT_SIZE = 17;


    int BOX_SIZE = 25;

    Color QUESTION_COLOR = Color.BLACK;
  



    JLabel questionLabel;
    JLabel scoreLabel;
    JLabel oldScoreLabel;
   


    JCheckBox box1;
    JCheckBox box2;
    JCheckBox box3;

    JButton nextButton;

    int questionNumber = 1;
    int totalScore = 0;
    int lastScore = 0;

    public HedgeYourBetUsingFile() {

     
        lastScore = getOldScore();
       


        setTitle("Hedge Your Bet - Saved Score");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));
    


        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1));

        oldScoreLabel = new JLabel(
            "Your score last time was: " + lastScore,
            SwingConstants.CENTER
        );

        oldScoreLabel.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        questionLabel = new JLabel();
        questionLabel.setFont(
            new Font("Arial", Font.BOLD, QUESTION_FONT_SIZE)
        );

        questionLabel.setForeground(QUESTION_COLOR);
        questionLabel.setHorizontalAlignment(
            SwingConstants.CENTER
        );

        topPanel.add(oldScoreLabel);
        topPanel.add(questionLabel);

        add(topPanel, BorderLayout.NORTH);


        JPanel answerPanel = new JPanel();
        answerPanel.setLayout(
            new GridLayout(3, 1, 5, 5)
        );

       
        box1 = new JCheckBox("California");
        box2 = new JCheckBox("Florida");
        box3 = new JCheckBox("New York");

        box1.setFont(
            new Font("Arial", Font.PLAIN, ANSWER_FONT_SIZE)
        );

        box2.setFont(
            new Font("Arial", Font.PLAIN, ANSWER_FONT_SIZE)
        );

        box3.setFont(
            new Font("Arial", Font.PLAIN, ANSWER_FONT_SIZE)
        );

 
        box1.setPreferredSize(
            new Dimension(BOX_SIZE, BOX_SIZE)
        );

        box2.setPreferredSize(
            new Dimension(BOX_SIZE, BOX_SIZE)
        );

        box3.setPreferredSize(
            new Dimension(BOX_SIZE, BOX_SIZE)
        );

        answerPanel.add(box1);
        answerPanel.add(box2);
        answerPanel.add(box3);

        add(answerPanel, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
      

        nextButton = new JButton("Submit Answer");
        nextButton.addActionListener(this);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        bottomPanel.add(nextButton);
        bottomPanel.add(scoreLabel);

        add(bottomPanel, BorderLayout.SOUTH);

     
        showQuestion();

        setLocationRelativeTo(null);
        setVisible(true);
    }


    public int getOldScore() {

        File myFile = new File("score.txt");

 
        if (!myFile.exists()) {
            return 0;
        }

        int number = 0;

        try {

            FileReader fr = new FileReader(myFile);
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();

            if (line != null) {
                number = Integer.parseInt(line);
            }

            br.close();

        } catch (Exception e) {

  
     
            number = 0;
        }

        return number;
    }



    public void saveScore(int scoreToSave) {

        try {

            FileWriter fw = new FileWriter("score.txt");
            PrintWriter pw = new PrintWriter(fw);

            pw.println(scoreToSave);

            pw.close();

        } catch (Exception e) {

            System.out.println(
                "The score could not be saved."
            );
        }
    }



    public void showQuestion() {

        if (questionNumber == 1) {

            questionLabel.setText(
                "<html><center>Which state is home to Hollywood?</center></html>"
            );

        }

        if (questionNumber == 2) {

            questionLabel.setText(
                "<html><center>Which state is known as the \"Sunshine State\"?</center></html>"
            );

        }

        if (questionNumber == 3) {

            questionLabel.setText(
                "<html><center>In which state can you find Wall Street?</center></html>"
            );

        }

        if (questionNumber == 4) {

            questionLabel.setText(
                "<html><center>Which state has Sacramento as its capital?</center></html>"
            );

        }

        if (questionNumber == 5) {

            questionLabel.setText(
                "<html><center>Which state is home to Walt Disney World?</center></html>"
            );

        }

     
        box1.setSelected(false);
        box2.setSelected(false);
        box3.setSelected(false);
    }



    public void actionPerformed(ActionEvent e) {


        int correctAnswer = 0;

        if (questionNumber == 1) {
            correctAnswer = 1;
        }

        if (questionNumber == 2) {
            correctAnswer = 2;
        }

        if (questionNumber == 3) {
            correctAnswer = 3;
        }

        if (questionNumber == 4) {
            correctAnswer = 1;
        }

        if (questionNumber == 5) {
            correctAnswer = 2;
        }

 

        int howManyChecked = 0;

        if (box1.isSelected()) {
            howManyChecked++;
        }

        if (box2.isSelected()) {
            howManyChecked++;
        }

        if (box3.isSelected()) {
            howManyChecked++;
        }

        if (howManyChecked == 0) {

            JOptionPane.showMessageDialog(
                this,
                "Please choose at least one answer."
            );

            return;
        }

  

        boolean gotItRight = false;

        if (correctAnswer == 1 && box1.isSelected()) {
            gotItRight = true;
        }

        if (correctAnswer == 2 && box2.isSelected()) {
            gotItRight = true;
        }

        if (correctAnswer == 3 && box3.isSelected()) {
            gotItRight = true;
        }

 

        if (howManyChecked == 3) {

            totalScore += 1;

        } else if (gotItRight && howManyChecked == 1) {

            totalScore += 5;

        } else if (gotItRight && howManyChecked == 2) {

            totalScore += 2;

        } else {

            totalScore += 0;
        }

        scoreLabel.setText(
            "Score: " + totalScore
        );

        questionNumber++;


        if (questionNumber <= 5) {

            showQuestion();

        } else {

       
            saveScore(totalScore);

            String finalMessage;

            if (totalScore > 21) {

                finalMessage =
                    "Fantastic! You really know your states!";

            } else if (totalScore > 15) {

                finalMessage =
                    "Very good! Nice job!";

            } else {

                finalMessage =
                    "OK! Maybe you can beat your score next time.";
            }

            JOptionPane.showMessageDialog(
                this,
                "Game over!\n\n"
                + "Your final score is "
                + totalScore
                + ".\n\n"
                + finalMessage
            );
System.exit(0);

        }
    }

    public static void main(String[] args) {

        new HedgeYourBetUsingFile();
    }
}
