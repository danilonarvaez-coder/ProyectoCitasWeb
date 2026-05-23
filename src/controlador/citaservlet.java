package controlador;

import dao.CitaDAO;
import modelo.Cita;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class CitaServlet extends HttpServlet {

    CitaDAO dao = new CitaDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion.equals("listar")) {
            request.setAttribute("datos", dao.listar());
            request.getRequestDispatcher("listar.jsp").forward(request, response);
        }

        if (accion.equals("eliminar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("CitaServlet?accion=listar");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String paciente = request.getParameter("paciente");
        String medico = request.getParameter("medico");
        String fecha = request.getParameter("fecha");
        String motivo = request.getParameter("motivo");

        Cita c = new Cita(0, paciente, medico, fecha, motivo);
        dao.insertar(c);

        response.sendRedirect("CitaServlet?accion=listar");
    }
}