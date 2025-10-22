import javax.swing.*;
import java.awt.*;

class Gamerule extends JDialog {
    public static final int width = 610;
    public static final int height = 560;
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public Gamerule() {
        Container container = this.getContentPane();
        int x = (screenSize.width-width)/2;
        int y = (screenSize.height-height)/2;
        this.setTitle("Sudoku Rules");
        this.setVisible(true);
        this.setBounds(x,y,width,height);
        JTextArea textArea = new JTextArea(20,50);
        textArea.setText("In a 9×9 large square, there are 9 small 3×3 squares.\n" +
                "You can see that each row, each column, and each small square has 9 empty spaces.\n" +
                "The requirement is to use only numbers 1 to 9 to fill all 81 empty spaces in the large square, while satisfying:\n" +
                "In each column of 9 empty spaces, fill in 1~9 respectively, and each number can only appear once in this column;\n" +
                "In each row of 9 empty spaces, fill in 1~9 respectively, and each number can only appear once in this row;\n" +
                "In each small square of 9 empty spaces, fill in 1~9 respectively, and each number can only appear once in this square;");
        textArea.setFont(new Font("Arial", Font.ROMAN_BASELINE,16));

        JScrollPane scrollPane = new JScrollPane(textArea);
        container.add(scrollPane);
    }
}
