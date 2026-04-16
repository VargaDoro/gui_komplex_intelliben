package nezet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class Esemenyek extends JFrame {

    private JLabel lbl;
    private JTextField txt;
    private JButton btn;

    public Esemenyek(){
        formBeallitasok();
        komponensBeallitasok();
    }

    private void formBeallitasok(){
        setTitle("esemenyek");
        setSize(400, 240);

        //kilepes X-re
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                String m = "BIZTOSAN?????";
                String c = "KLÉPÉS";
                int t = JOptionPane.YES_NO_OPTION;
                super.windowClosing(e);
                int v = JOptionPane.showConfirmDialog(Esemenyek.this, m, c, t);
                if (v == JOptionPane.YES_OPTION){
                    super.windowClosing(e);
                    System.exit(0);
                }
            }
        });

        setLocationRelativeTo(null);
        //több komponenshez, de amugy is legyen
        setLayout(new FlowLayout());
        //más
        //setLayout(new GridLayout());
        //rács
        //setLayout(new GridLayout(1,0,2,3));

    }


    private void komponensBeallitasok() {
        lbl = new JLabel("Írj ide vmit");
        add(lbl);
        txt = new JTextField(15);
        add(txt);
        btn = new JButton("klikk");
        add(btn);
        btn.addActionListener(e -> onKlikk());
    }

    private void onKlikk() {
        String s = txt.getText();
        JOptionPane.showMessageDialog(this, "szia " + s);
    }


}
