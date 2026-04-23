import java.awt.event.*;
import javax.swing.*;

class Guitest{
    public static void main(String[] args){
        try {
            UIManager.setLookAndFeel(
                UIManager.getCrossPlatformLookAndFeelClassName());
            
        } catch (Exception e) {
            System.exit(1);
        }
        JFrame vindu = new JFrame("Nesten minimalt vindu");

        vindu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();

        vindu.add(panel);
        String bruker = System.getProperty("User.name");
        JLabel hilsen = new JLabel("Hallo, " + bruker);

        panel.add(hilsen);

        JButton exitKnapp = new JButton("Avslutt");
        class Stopper implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent ae){
                System.out.println("Knappen er trykket");
            }
        }
        exitKnapp.addActionListener(new Stopper());
        panel.add(exitKnapp);

        vindu.pack();
        vindu.setLocationRelativeTo(null);
        vindu.setVisible(true);
    }
}