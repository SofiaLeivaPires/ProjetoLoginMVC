package Pck_View;

import javax.swing.*;
import java.awt.event.*;
import Pck_Control.UsuarioControl;

public class CadastroView extends JFrame implements ActionListener {

    JTextField txtLogin;
    JPasswordField txtSenha;
    JButton btnCadastrar, btnVoltar;
    UsuarioControl control = new UsuarioControl();

    public CadastroView() {
        setTitle("Cadastro de Usuário");
        setBounds(100, 100, 350, 220);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblLogin = new JLabel("Novo Login:");
        lblLogin.setBounds(30, 30, 80, 20);
        add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(120, 30, 180, 20);
        add(txtLogin);

        JLabel lblSenha = new JLabel("Nova Senha:");
        lblSenha.setBounds(30, 70, 80, 20);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(120, 70, 180, 20);
        add(txtSenha);

        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(60, 120, 100, 25);
        btnCadastrar.addActionListener(this);
        add(btnCadastrar);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(180, 120, 100, 25);
        btnVoltar.addActionListener(this);
        add(btnVoltar);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCadastrar) {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());

            if (login.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!!!");
                return;
            }

            if (control.fazerCadastro(login, senha)) {
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!!!");
                new LoginView().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar. Verifique se o login já existe!!! ");
            }
        } else if (e.getSource() == btnVoltar) {
            new LoginView().setVisible(true);
            this.dispose();
        }
    }
}
