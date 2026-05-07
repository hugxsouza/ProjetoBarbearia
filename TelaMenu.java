package view;

import java.awt.Font;

import javax.swing.*;
import controller.Sistema;
public class TelaMenu extends JFrame {
	 
    public TelaMenu() {
 
        setTitle("FreshCutApp");
        setSize(500, 300);
        getContentPane().setLayout(null);
 
        JLabel lblUsuario = new JLabel("Bem-vindo, " + Sistema.clienteLogado.getNome() + "! Qual a boa de hoje?");
        lblUsuario.setBounds(122, 77, 352, 25);
        getContentPane().add(lblUsuario);
        //CRIEI UM JLABEL USUARIO QUE ELE CONSEGUE CAPTAR O NOME DO CLIENTE LOGO NO LOGGIN! ANTES O NOME ESTAVA MEIO QUE "INVISIVEL" 
       
        JLabel lblTitulo = new JLabel("Bem vindo ao FreshCutApp!");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTitulo.setBounds(140, 41, 203, 25);
        getContentPane().add(lblTitulo);
 
        JButton btnServico = new JButton("Serviços");
        btnServico.setBounds(99, 124, 120, 30);
        getContentPane().add(btnServico);
 
        JButton btnLocal = new JButton("Localidade");
        btnLocal.setBounds(270, 124, 120, 30);
        getContentPane().add(btnLocal);
 
        btnServico.addActionListener(e -> {
            new TelaServico();
            dispose();
        });
 
        btnLocal.addActionListener(e -> {
            new TelaLocalidade();
            dispose();
        });
 
        setVisible(true);
    }
}