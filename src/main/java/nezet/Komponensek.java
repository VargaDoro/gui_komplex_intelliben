package nezet;

import javax.swing.*;
import java.awt.*;

public class Komponensek extends JFrame {
    private JButton btnFelvesz, btnMozgat;
    private JTextField txtSzoveg;
    private JComboBox<String> cmbElemek;
    private JList<String> ltElemek;

    public Komponensek(){
        setTitle("Komponensek");
        setSize(400, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //komponensek letrehozasa
        ini();
        //CSAK a komponensek letrehozasa utan
//        add(btnMasol, BorderLayout.EAST);
//        add(btnMozgat, BorderLayout.WEST);
//        add(cmbElemek, BorderLayout.NORTH);
//        add(txtSzoveg, BorderLayout.CENTER);
        JPanel pnlFent = new JPanel(new FlowLayout());
        pnlFent.add(new JLabel("új elem"));
        pnlFent.add(txtSzoveg);
        pnlFent.add(btnFelvesz);
        add(pnlFent, BorderLayout.NORTH);
        JPanel pnlBal = new JPanel(new FlowLayout());
        pnlBal.add(cmbElemek);
        cmbElemek.setSelectedIndex(-1);
        add(pnlBal, BorderLayout.WEST);
        add(btnMozgat, BorderLayout.EAST);
        add(ltElemek, BorderLayout.CENTER);
    }

    private void ini() {
        btnFelvesz = new JButton("Másol");
        btnMozgat = new JButton("Mozgat");
        txtSzoveg = new JTextField(15);
        cmbElemek = new JComboBox<>(new String[]{"elem 1", "elem 2", "elem 3"});
        
        ltElemek = new JList<>();
    }
}
