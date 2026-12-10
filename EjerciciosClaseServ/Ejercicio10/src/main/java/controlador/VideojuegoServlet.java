package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.entidad.Videojuego;
import modelo.persistencia.VideojuegoDAO;

import java.io.IOException;

@WebServlet("/videojuegos/*")
public class VideojuegoServlet extends HttpServlet {
    private VideojuegoDAO videojuegoDAO ;

    public void init() {
        try {
            videojuegoDAO = new VideojuegoDAO();
        } catch (RuntimeException e) {
            throw new RuntimeException("No se pudo iniciar JPA",e);
        }
    }
    @Override
    public void destroy() {
        if (videojuegoDAO != null) {
            videojuegoDAO.close();
        }
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String ruta = req.getPathInfo();
        if (ruta == null || "/".equals(ruta)) {
            req.setAttribute("videojuegos",videojuegoDAO.listarVideojuegos());
            mostrar(req,resp, "listado.jsp");
        } else if ("/nuevo".equals(ruta)) {
            req.setAttribute("accion","nuevo");
            mostrar(req, resp,"formulario.jsp");
        } else if ("/editar".equals(ruta)) {
            Long id = leerId(req, resp);
            if (id == null) return;
            Videojuego videojuego = videojuegoDAO.buscarVideojuego(id);
            if (videojuego == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("accion","editar");
            req.setAttribute("idFormulario",videojuego.getId());
            req.setAttribute("nombreFormulario",videojuego.getNombre());
            req.setAttribute("notaFormulario",videojuego.getNota());
            req.setAttribute("precioFormulario",videojuego.getPrecio());
            mostrar(req,resp,"formulario.jsp");
        }else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String ruta = req.getPathInfo();
        if ("/nuevo".equals(ruta) ||  "/editar".equals(ruta)) {

        }
    }

    private void guardar( HttpServletRequest req, HttpServletResponse resp, String ruta )
        throws ServletException, IOException {
        boolean edicion = "/editar".equals(ruta);
        Long id = edicion ? leerId(req, resp) : null;
        if (edicion && id == null) return;
        String nombre = req.getParameter("nombre");
        String notaTexto = req.getParameter("nota");
        String precioTexto = req.getParameter("precio");
        try {
            int nota = Integer.parseInt(notaTexto);
            double precio = Double.parseDouble(precioTexto);
            validar(nombre,nota,precio);
        }
    }

    private void validar(String nombre,int nota,double precio) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 80
                || nota <0 || nota > 10 || precio < 0 || !Double.isFinite(precio) ){
            throw new IllegalArgumentException("Introduce un nombre, una nota entre 0 y 10 y un precio positivo.");
        }
    }

    private Long leerId (HttpServletRequest req, HttpServletResponse resp) throws IOException{
        try {
            long id = Long.parseLong(req.getParameter("id"));
            if (id > 0) {
                return id;
            }
        } catch (NumberFormatException ignored) {}
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "El Id debe ser un número positivo.")
            return null;

    }


    private void mostrar(HttpServletRequest req, HttpServletResponse resp, String vista)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/vistas/" + vista).forward(req, resp);
    }
}
