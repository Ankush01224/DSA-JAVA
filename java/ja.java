
import javax.swing.JFrame;

public class ja{
    public static void main(String[] args){
        // System.out.println("hello word");
        JFrame myframe = new JFrame();
        String myTitle = "black Frame";
        myframe.setTitle(myTitle);
        myframe.setSize(400,300);
        myframe.setVisible(true);
        myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}