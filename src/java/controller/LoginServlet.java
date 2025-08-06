/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import BusinessEntity.MenuDTO;
import BusinessEntity.UsuarioBE;
import DataAccessObject.MenuDAO;
import DataAccessObject.UsuarioDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nicknameOrEmail = request.getParameter("username");
        String password = request.getParameter("password");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
         
                
           UsuarioBE  user =   usuarioDAO.login(nicknameOrEmail, password);

        
            HttpSession session = request.getSession();
           
            
            session.setAttribute("rolUsuario", user.role_name);
            session.setAttribute("rolUsuario", user.role_name);

            System.out.println("NOMBRE DE ROL: "+user.role_name);
            // Redirigir al menú principal (si Menu.jsp está en la raíz del contexto)
            response.sendRedirect("Prueba.jsp");

        

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
