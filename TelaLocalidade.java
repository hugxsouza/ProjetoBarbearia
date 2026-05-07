package view;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class TelaLocalidade extends JFrame {

    public TelaLocalidade() {

        setTitle("FreshCutApp");
        setSize(500, 300);
        getContentPane().setLayout(null);

        JLabel lblLocal = new JLabel("Localidade: Rua Boqueirão do Leão, 777");
        lblLocal.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblLocal.setBounds(109, 86, 300, 30);
        getContentPane().add(lblLocal);
        
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	new TelaMenu();
        	dispose();
        	
        	}
        	
        });
        btnVoltar.setBounds(20, 227, 89, 23);
        getContentPane().add(btnVoltar);

        setVisible(true);
    }
}