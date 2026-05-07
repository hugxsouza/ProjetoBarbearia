package view;

import javax.swing.*;
import controller.Sistema;
import model.Cliente;
import java.awt.Color;

public class TelaCadastro extends JFrame {

    public TelaCadastro() {
    	getContentPane().setBackground(new Color(0, 0, 240));

        setTitle("Cadastro");
        setSize(502, 305);
        getContentPane().setLayout(null);
        
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setForeground(new Color(255, 255, 255));
        lblNome.setBounds(80, 20, 80, 25);
        getContentPane().add(lblNome);
        
        JTextField txtNome = new JTextField();
        txtNome.setBounds(197, 20, 150, 25);
        getContentPane().add(txtNome);
        
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(new Color(255, 255, 255));
        lblEmail.setBounds(80, 50, 80, 25);
        getContentPane().add(lblEmail);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(197, 50, 150, 25);
        getContentPane().add(txtEmail);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setForeground(new Color(255, 255, 255));
        lblSenha.setBounds(80, 86, 80, 25);
        getContentPane().add(lblSenha);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(197, 86, 150, 25);
        getContentPane().add(txtSenha);

        JLabel lblRep = new JLabel("Repete:");
        lblRep.setForeground(new Color(255, 255, 255));
        lblRep.setBounds(80, 130, 80, 25);
        getContentPane().add(lblRep);

        JPasswordField txtRep = new JPasswordField();
        txtRep.setBounds(197, 130, 150, 25);
        getContentPane().add(txtRep);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\o-email.png"));
        lblNewLabel.setBounds(22, 39, 32, 36);
        getContentPane().add(lblNewLabel);
        
        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\senha.png"));
        lblNewLabel_1.setBounds(22, 86, 46, 30);
        getContentPane().add(lblNewLabel_1);
        
        JLabel lblNewLabel_2 = new JLabel("");
        lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\senha.png"));
        lblNewLabel_2.setBounds(22, 130, 48, 30);
        getContentPane().add(lblNewLabel_2);
        
        JButton btn = new JButton("Cadastrar");
        btn.setBounds(196, 214, 120, 30);
        getContentPane().add(btn);
        
        JPanel panel = new JPanel();
        panel.setBounds(330, 164, 126, 66);
        getContentPane().add(panel);
        btn.addActionListener(e -> {
          
        	try {
        		String nome = txtNome.getText();
        		
        		//CRIEI UM JLABEL ACIMA PARA O USUARIO DIGITAR SEU NOME
        		//AQUI EM BAIXO NESSA PARTE EU APENAS ADICIONEI A STRING NOME PARA FICAR SALVO NO BOTAO CADASTRAR
                
        		String email = txtEmail.getText();
                String senha = new String(txtSenha.getPassword());
                String rep = new String(txtRep.getPassword());

                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                    throw new Exception("Preencha tudo!");
                }

                if (!senha.equals(rep)) {
                    throw new Exception("Senhas diferentes!");
                }
                
                
                Sistema.clienteLogado = new Cliente(nome, email, senha);
                
                //AQUI ANTES ERA 'Cliente("Cliente", email, senha);
                //ASSIM TODO CLIENTE IRIA TER NOME DE CLIENTE, ENTAO MUDEI PARA 'NOME', ASSIM IRA PUXAR O NOME DO CLIENTE.
               
                JOptionPane.showMessageDialog(null, "Cadastro realizado!");

                new TelaMenu();
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        
        ImageIcon imagem = new ImageIcon(getClass().getResource("logo.png"));
        JLabel lblImagem = new JLabel (imagem);
        lblImagem.setBounds(360, 20, 100, 100);
        getContentPane().add(lblImagem);
        
        setVisible(true);
    
        
    }
}