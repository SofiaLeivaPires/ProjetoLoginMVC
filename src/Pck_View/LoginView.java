package Pck_View;

import javax.swing.*;
import java.awt.event.*;
import Pck_Control.UsuarioControl;

public class LoginView extends JFrame implements ActionListener {

    JTextField txtLogin;
    JPasswordField txtSenha;
    JButton btnLogin, btnIrCadastro;

    UsuarioControl control = new UsuarioControl();

    public LoginView() {
        setTitle("Login - Sistema MVC");
        setBounds(100, 100, 350, 220);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblLogin = new JLabel("Login:");
        lblLogin.setBounds(30, 30, 80, 20);
        add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(100, 30, 180, 20);
        add(txtLogin);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(30, 70, 80, 20);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(100, 70, 180, 20);
        add(txtSenha);

        btnLogin = new JButton("Entrar");
        btnLogin.setBounds(60, 120, 100, 25);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnIrCadastro = new JButton("Cadastrar");
        btnIrCadastro.setBounds(170, 120, 100, 25);
        btnIrCadastro.addActionListener(this);
        add(btnIrCadastro);
    }

    public void actionPerformed(ActionEvent e) {
        String login = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());

        if (e.getSource() == btnLogin) {
            if (login.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!!!");
                return;
            }

            if (control.fazerLogin(login, senha)) {
                JOptionPane.showMessageDialog(this, "Login efetuado com sucesso!!!");
            } else {
                JOptionPane.showMessageDialog(this, "Usuário não encontrado ou senha incorreta!!!");
            }

        } else if (e.getSource() == btnIrCadastro) {
            new CadastroView().setVisible(true);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new LoginView().setVisible(true);
    }
}
