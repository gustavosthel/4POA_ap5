package controller;

import java.io.IOException;
import java.sql.Connection; 

import configBD.ConexaoBD;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/teste")
public class TesteConexaoController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Connection conexao = ConexaoBD.conectar();
        if (conexao != null) {
            request.setAttribute("mensagem", "Conexão bem-sucedida!");
        } else {
            request.setAttribute("mensagem", "Falha na conexão.");
        }
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
