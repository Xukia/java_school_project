import managing_staff.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class apucarsys {
  public static void main(String[] args) {
    Frame f = new Frame("APU Car System");
    f.setSize(500, 500);
    f.setResizable(true);
    f.setVisible(true);
    f.addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosing(WindowEvent e) {
        System.exit(0);
      }
    });
  }
}
