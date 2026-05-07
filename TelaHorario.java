package view;

import javax.swing.*;

import model.Agenda;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaHorario extends JFrame {

    public TelaHorario() {

        setTitle("FreshCutApp");
        setSize(500, 350);
        getContentPane().setLayout(null);

        //String d = dia;
        
        
        
        JComboBox comboBox = new JComboBox();
        comboBox.setModel(new DefaultComboBoxModel(new String[] {"", "9:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00"}));
        comboBox.setBounds(153, 123, 179, 22);
        getContentPane().add(comboBox);
        
        JLabel lblHorario = new JLabel("Escolha seu horario");
        lblHorario.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblHorario.setBounds(165, 36, 150, 30);
        getContentPane().add(lblHorario);
        
        JButton btn = new JButton("Salvar");
        btn.setBounds(343, 250, 120, 30);
        getContentPane().add(btn);
        
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	new TelaServico();
        	dispose();
        	
        	}
        });
        btnVoltar.setBounds(24, 254, 89, 23);
        getContentPane().add(btnVoltar);
        btn.addActionListener(e -> {
        	String valor = comboBox.getSelectedItem().toString();
        	Agenda.adicionarItem(valor);
        	Agenda.exibirItens();
            new TelaSucesso();
            dispose();
        });

        setVisible(true);
    }
}