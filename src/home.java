import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class home extends JFrame implements ActionListener {
    JButton buy, sell;

    home(){

        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Home");

        JLabel heading = new JLabel("HOME");
        heading.setBounds(500,100,500,50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        buy = new JButton("BUY PAGE");
        buy.setBounds(450,250,150,30);
        buy.setBackground(Color.black);
        buy.setForeground(Color.white);
        buy.addActionListener(this);
        add(buy);

        sell = new JButton("SELL PAGE");
        sell.setBounds(450,300,150,30);
        sell.setBackground(Color.black);
        sell.setForeground(Color.white);
        sell.addActionListener(this);
        add(sell);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buy) {
            setVisible(false);
            new buy_page();
        } else if (e.getSource() == sell) {
            setVisible(false);
            new sell_page();
        }
    }
}

