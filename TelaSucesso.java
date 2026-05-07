package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import model.Agenda;

import java.awt.Color;

public class TelaSucesso extends JFrame {

	public TelaSucesso() {
		getContentPane().setBackground(new Color(174, 87, 0));
		 
        setTitle("FreshCutApp");
        setSize(500, 300);
        getContentPane().setLayout(null);
 
        JLabel lblMensagem = new JLabel("Seu serviço foi agendado com sucesso!");
        
        lblMensagem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblMensagem.setBounds(102, 48, 300, 30);
        getContentPane().add(lblMensagem);
        
        String result = Agenda.getAgendaLista().toString();
        //JUNTO COM NOSSA SAUDOSA PROFESSORA, CRIAMOS ESSA STRING ACIMA 'result', PARA MOSTRAR OS RESULTADOS DAS ESCOLHAS...
        //...CLIENTE NA TELA 'SUCESSO'. ELA ADCIONOU EM UM JLANEL.
        
        
        //EU FIZ MUDANÇAS E ALTEREI PARA UM TEXTAREA, FICA MELHOR VISIVELMENTE E MAIS ORGANIZADO.
        JTextArea txtArea = new JTextArea(result);
        txtArea.setEditable(false);
        txtArea.setBounds(102, 89, 222, 70);
        getContentPane().add(txtArea);
     
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	
        	//BOTAO VOLTAR ADCIONADO NO CODIGO
        	new TelaHorario();
        	dispose();
        	}
        });
        btnVoltar.setBounds(26, 220, 120, 30);
        getContentPane().add(btnVoltar);
 
        setVisible(true);
    }
}