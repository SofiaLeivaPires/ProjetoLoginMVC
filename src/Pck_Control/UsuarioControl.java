package Pck_Control;

import Pck_Model.UsuarioModel;
import Pck_Persistencia.UsuarioDAO;

public class UsuarioControl {

    UsuarioModel model = new UsuarioModel();
    UsuarioDAO dao = new UsuarioDAO();

    public boolean fazerLogin(String login, String senha) {
        model.setLogin(login);
        model.setSenha(senha);
        return dao.validarLogin(model);
    }

    public boolean fazerCadastro(String login, String senha) {
        model.setLogin(login);
        model.setSenha(senha);
        return dao.cadastrarUsuario(model);
    }
}