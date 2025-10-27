package Pck_DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySql { 
	
	
	private  String sDriver;
	private  String sServidor; 
	private  String sBase;
		
	private  String connStr;
	
	static Connection conn;
	
	private static final String URL = "jdbc:mysql://localhost:3306/bd_login";
    private static final String login = "root";
    private static final String senha = "root";

	
	public ConexaoMySql()
	{
		
		this.sDriver 	= "com.mysql.cj.jdbc.Driver";
	    this.sServidor = "localhost";
	    this.connStr    = "jdbc:mysql://localhost:3306/bd_login";
	}
	
	public Connection getConexao(String login, String senha) throws SQLException {
		conn = null;
		try {
			Class.forName(sDriver);
			conn = DriverManager.getConnection(connStr, login, senha);
			System.out.println("Conectado");
			return conn;
		} 
		
		catch (ClassNotFoundException e) {
				String errorMsg = "Driver nao encontrado";
				throw new SQLException(errorMsg, e);
				} 
		catch (SQLException e) {
		String errorMsg = "Erro ao obter a conexao";
		throw new SQLException(errorMsg, e);
		}
	}

    public Connection getConexao() throws SQLException {
        conn = null;
        try {
            Class.forName(sDriver);
            conn = DriverManager.getConnection(URL, login, senha);
            System.out.println("Conectado!!");
            return conn;
        }
        catch (ClassNotFoundException e) {
            String errorMsg = "Driver nao encontrado";
            throw new SQLException(errorMsg, e);
        }
        catch (SQLException e) {
            String errorMsg = "Erro ao obter a conexao (Credenciais do BD ou URL erradas)";
            throw new SQLException(errorMsg, e);
        }
    }


	public void desconectar() {
		try {
			if (conn != null) {
				conn.close();
				System.out.print("Desconectado!!");
				}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}


}
