import javax.swing.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

import static javax.swing.BorderFactory.createBevelBorder;

public class UI extends JFrame implements DocumentListener {

    JTextField[][] jTextField = new JTextField[9][9];
    JPanel[] jpanel = new JPanel[9];
    JPanel jPanel = new JPanel();

    public static int Difficulty = 3;
    public static final int width = 610;
    public static final int height = 560;
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public static int[][] answer = new int[9][9];

    public static void main(String[] args) {
        new UI();
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
    }

    UI() {
        int x = (screenSize.width-width)/2;
        int y = (screenSize.height-height)/2;
        this.setTitle("Sudoku");
        this.setVisible(true);
        this.setBounds(x,y,width,height);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setResizable(false);

        Container container = this.getContentPane();
        container.setBackground(Color.WHITE);
        container.setLayout(null);
        JLabel label = new JLabel("Welcome");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setBounds(150, 200, 300, 50);
        container.add(label);
        JLabel label2 = new JLabel("Game Difficulty:");
        label2.setBounds(480,50,100,50);
        container.add(label2);

        JButton rule = new JButton("Game Rule");
        rule.setBounds(410,460,100,50);
        rule.setBackground(Color.WHITE);
        container.add(rule);

        JButton start = new JButton("Start Game");
        start.setBounds(100,460,100,50);
        start.setBackground(Color.WHITE);
        container.add(start);

        JRadioButton jb = new JRadioButton("EASY");
        jb.setBackground(Color.WHITE);
        JRadioButton jb1 = new JRadioButton("STANDARD");
        jb1.setBackground(Color.WHITE);
        JRadioButton jb2 = new JRadioButton("HARD");
        jb2.setBackground(Color.WHITE);

        ButtonGroup group = new ButtonGroup();
        group.add(jb);
        group.add(jb1);
        group.add(jb2);
        jb.setSelected(true);

        JPanel jPanel2 = new JPanel();
        jPanel2.setBounds(460,100,100,150);
        jPanel2.setBackground(Color.WHITE);
        jPanel2.setVisible(true);

        jPanel2.add(jb,BorderLayout.SOUTH);
        jPanel2.add(jb1,BorderLayout.CENTER);
        jPanel2.add(jb2,BorderLayout.NORTH);

        container.add(jPanel2);

        jPanel.setBounds(50,50,360,360);
        jPanel.setBackground(Color.WHITE);
        jPanel.setVisible(false);
        jPanel.setLayout(new GridLayout(3,3,2,2));
        jPanel.setBorder(createBevelBorder(0,Color.BLACK,Color.BLACK));
        container.add(jPanel);
        for (int i = 0; i < 9; i++){
            jpanel[i] = new JPanel();
            jpanel[i].setBackground(Color.WHITE);
            jpanel[i].setBorder(createBevelBorder(1,Color.BLACK,Color.BLACK));
            jpanel[i].setLayout(new GridLayout(3,3,1,1));
            jPanel.add(jpanel[i]);
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                jTextField[i][j] = new JTextField();
                jTextField[i][j].setFont(new Font("Arial", Font.CENTER_BASELINE,22));
                jTextField[i][j].setBackground(Color.WHITE);
                jTextField[i][j].setAlignmentX(CENTER_ALIGNMENT);
                jTextField[i][j].setAlignmentY(CENTER_ALIGNMENT);
                jTextField[i][j].setMargin(new Insets(5, 10, 5, 5));

                int boxIndex = i / 3 * 3 + j / 3;
                jpanel[boxIndex].add(jTextField[i][j]);

                jTextField[i][j].setDocument(new JTextFieldLimit(1));
                Document document = jTextField[i][j].getDocument();
                document.addDocumentListener(this);
                int finalI = i;
                int finalJ = j;
                jTextField[i][j].addKeyListener(new KeyAdapter() {
                    @Override
                    public void keyReleased(KeyEvent e) {
                        jTextField[finalI][finalJ] = (JTextField)e.getSource();
                        if(isRight(Sudoku())==false){
                            jTextField[finalI][finalJ].setBackground(Color.RED);
                        }else{
                            jTextField[finalI][finalJ].setBackground(Color.WHITE);
                        }
                        if(isGameOver(Sudoku())){
                            JOptionPane.showMessageDialog((Component)null, "CONGRATULATION！", "GAME END", 1);
                        }
                        super.keyReleased(e);
                    }
                });
                jTextField[i][j].addMouseListener(new MouseAdapter(){
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        super.mouseEntered(e);
                        String num = jTextField[finalI][finalJ].getText();
                        for (int i = 0; i < 9; i++){
                            for (int j = 0; j < 9; j++) {
                                if(jTextField[i][j].getBackground().equals(Color.LIGHT_GRAY)){
                                if(!jTextField[i][j].getText().equals("")){
                                if(jTextField[i][j].getText().equals(num)){
                                    jTextField[i][j].setBackground(Color.YELLOW);
                                }
                                }
                                }
                                if(jTextField[i][j].getBackground().equals(Color.WHITE)){
                                    if(jTextField[i][j].getText().equals(num)){
                                        if(!jTextField[i][j].getText().equals("")) {
                                            jTextField[i][j].setBackground(Color.ORANGE);
                                        }
                                    }
                                }
                            }
                        }
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        super.mouseExited(e);
                        String num = jTextField[finalI][finalJ].getText();
                        for (int i = 0; i < 9; i++){
                            for (int j = 0; j < 9; j++) {
                                if(jTextField[i][j].getBackground().equals(Color.YELLOW)) {
                                    if (!jTextField[i][j].getText().equals("")) {
                                        if (jTextField[i][j].getText().equals(num)) {
                                            jTextField[i][j].setBackground(Color.LIGHT_GRAY);
                                        }
                                    }
                                }
                                if(jTextField[i][j].getBackground().equals(Color.ORANGE)){
                                    if(jTextField[i][j].getText().equals(num)){
                                        jTextField[i][j].setBackground(Color.WHITE);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }

        JButton remind = new JButton("HINT");
        remind.setBounds(460,250,100,50);
        remind.setVisible(false);
        remind.setBackground(Color.WHITE);
        container.add(remind);

        JButton janswer = new JButton("SHOW ANSWER");
        janswer.setBounds(460,350,100,50);
        janswer.setVisible(false);
        janswer.setBackground(Color.WHITE);
        container.add(janswer);

        remind.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                    for(int i = 0; i < 9; i++){
                        for (int j = 0; j < 9; j++) {
                            if(jTextField[i][j].getText().equals("")){
                            jTextField[i][j].setText(""+answer[i][j]);
                            return;
                            }
                        }
                    }
                }
        });
        janswer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(janswer.getText().equals("SHOW ANSWER")){
                    for(int i = 0; i < 9; i++){
                        for (int j = 0; j < 9; j++) {
                            jTextField[i][j].setText(""+answer[i][j]);
                        }
                    }
                }
            }
        });

        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (start.getText().equals("Start Game")) {
                    jPanel.setVisible(true);
                    remind.setVisible(true);
                    janswer.setVisible(true);
                    label.setVisible(false);
                    start.setText("START AGAIN");
                    if (jb.isSelected()) {
                        Difficulty = 2;
                    }
                    if (jb1.isSelected()) {
                        Difficulty = 5;
                    }
                    if (jb2.isSelected()) {
                        Difficulty = 7;
                    }
                    GenerateSudoku makeSudoku = new GenerateSudoku(Difficulty);
                    int check[][] = makeSudoku.board();
                    for (int i = 0; i < 9; i++) {
                        for (int j = 0; j < 9; j++) {
                             answer[i][j] = check[i][j];
                        }
                    }
                    for (int[] ints : check) {
                        makeSudoku.Randomblank(ints);
                    }
                    for (int i = 0; i < 9; i++) {
                        for (int j = 0; j < 9; j++) {
                            if(check[i][j] != 0){
                                jTextField[i][j].setText(""+check[i][j]);
                                jTextField[i][j].setBackground(Color.LIGHT_GRAY);
                                jTextField[i][j].setFocusable(false);
                            }else{
                                jTextField[i][j].setText("");
                            }
                        }

                    }
                }else{
                    if (jb.isSelected()) {
                        Difficulty = 2;
                    }
                    if (jb1.isSelected()) {
                        Difficulty = 5;
                    }
                    if (jb2.isSelected()) {
                        Difficulty = 7;
                    }

                    GenerateSudoku makeSudoku = new GenerateSudoku(Difficulty);
                    int check[][] = makeSudoku.board();
                    for (int i = 0; i < 9; i++) {
                        for (int j = 0; j < 9; j++) {
                            answer[i][j] = check[i][j];
                        }
                    }
                    for (int[] ints : check) {
                        makeSudoku.Randomblank(ints);
                    }
                    for (int i = 0; i < 9; i++) {
                        for (int j = 0; j < 9; j++) {
                            if(check[i][j] != 0){
                                jTextField[i][j].setText(""+check[i][j]);
                                jTextField[i][j].setBackground(Color.LIGHT_GRAY);
                                jTextField[i][j].setFocusable(false);
                            }else{
                                jTextField[i][j].setText("");
                                jTextField[i][j].setBackground(Color.WHITE);
                                jTextField[i][j].setFocusable(true);
                            }
                        }
                    }
                }
            }
        });

        rule.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Gamerule();
            }
        });
    }

    public boolean isRight(int[][] board) {

        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int curr = board[i][j];
                if(curr == 0) continue;

                int currIndex = curr - 1;

                int boxIndex = i / 3 * 3 + j / 3;

                if(row[i][currIndex]||col[j][currIndex]||box[boxIndex][currIndex]) return false;

                row[i][currIndex] = true;

                col[j][currIndex] = true;

                box[boxIndex][currIndex] = true;
            }
        }
        return true;
    }
    public int[][] Sudoku(){
        int[][] sudoku = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                String n = jTextField[i][j].getText();
                if (n.equals("")) {
                    n = "0";
                }
                try {
                    sudoku[i][j] = Integer.parseInt(n);
                } catch (NumberFormatException e) {
                    sudoku[i][j] = 0; // Default to 0 if parsing fails
                }
            }
        }
        return sudoku;
    }

    public boolean isGameOver(int[][] board){

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != answer[i][j]) return false;
            }
        }
        return true;
    }
}