package Pck_Persistencia;

import java.sql.*;
import Pck_Model.UsuarioModel;
import Pck_DAO.ConexaoMySql;

import javax.swing.*;

public class UsuarioDAO {

    ConexaoMySql conexao = new ConexaoMySql();


    public boolean validarLogin(UsuarioModel user) {
        try {
            Connection con = conexao.getConexao();
            CallableStatement stmt = con.prepareCall("CALL PROC_LOGIN(?,?)");

            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getSenha());

            ResultSet rs = stmt.executeQuery();

            boolean resultado = rs.next();
            conexao.desconectar();
            return resultado;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean cadastrarUsuario(UsuarioModel user) {
        try {
            Connection con = conexao.getConexao();

            PreparedStatement psCheck = con.prepareStatement("SELECT * FROM usuarios WHERE login = ?");
            psCheck.setString(1, user.getLogin());
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Usuário já cadastrado");
                conexao.desconectar();
                return false;
            }

            CallableStatement stmt = con.prepareCall("CALL PROC_CADASTRO(?,?)");
            stmt.setString(1, user.getLogin());
            stmt.setString(2, user.getSenha());
            stmt.executeUpdate();

            conexao.desconectar();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
