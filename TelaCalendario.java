package view;

import javax.swing.*;

import model.Agenda;

public class TelaCalendario extends JFrame {

    public TelaCalendario() {

        setTitle("FreshCutApp");
        setSize(600, 400);
        setLayout(null);

        JLabel titulo = new JLabel("Agende seu horário:");
        titulo.setBounds(240, 50, 200, 25);
        add(titulo);

        int dia = 1;
        int y = 100;
        String escolha;

        for (int linha = 0; linha < 5; linha++) {
            int x = 80;

            for (int col = 0; col < 7; col++) {

                if (dia <= 31) {
                    
                	JButton btn = new JButton(String.valueOf(dia));
                    btn.setBounds(x, y, 50, 40);
                    add(btn);
                    
                    btn.addActionListener(e -> {
                 String valor = btn.getText();
                    	Agenda.adicionarItem(valor);
                    	//Agenda.exibirItens();
                    	//System.out.println(btn.getText());
                    	new TelaHorario();
                        dispose();
                    });

                    dia++;
                }

                x += 60;
            }
            y += 50;
          
        }
        
        setVisible(true);
    }
}