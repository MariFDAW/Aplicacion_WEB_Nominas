package empresa.controller;

import empresa.dao.EmpleadosDAO;
import empresa.model.entidad.Empleado;
import empresa.model.excepciones.DatosNoCorrectosException;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * Servlet implementation class ProductoController
 */
//Clase que se encarga de administrar las peticiones del servidor
@WebServlet(description = "administra peticiones para la tabla empleados", urlPatterns = { "/empresa" })
public class EmpleadoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public EmpleadoController() {
        super();
        // TODO Auto-generated constructor stub
    }




    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        //Recogemos la opcion
        String opcion = request.getParameter("opcion");
        RequestDispatcher requestDispatcher;
        switch (opcion) {
            case "listar":
                System.out.println("Usted a presionado la opcion crear");
                EmpleadosDAO empleadosDAO = new EmpleadosDAO();
                List<Empleado> lista = new ArrayList<>();
                try {
                    lista = empleadosDAO.mostrarEmpleados();
                    for (Empleado e : lista) {
                        System.out.println(e);
                    }
                    request.setAttribute("listaEmpleados", lista);
                    requestDispatcher = request.getRequestDispatcher("/views/listar.jsp");
                    requestDispatcher.forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("error", e.getMessage());
                    requestDispatcher = request.getRequestDispatcher("/views/Error.jsp");
                    requestDispatcher.forward(request, response);
                }
                break;

            case "salario":
                System.out.println("Usted a presionado la opcion salario");
                requestDispatcher = request.getRequestDispatcher("/views/salario.jsp");
                requestDispatcher.forward(request, response);
                break;

            case "modificar":
                System.out.println("Usted a presionado la opcion modificar");
                requestDispatcher = request.getRequestDispatcher("/views/modificar.jsp");
                requestDispatcher.forward(request, response);
                break;
            default:
                System.out.println("Usted a presionado una opcion incorrecta");
                break;

        }
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String opcion = request.getParameter("opcion");
        RequestDispatcher requestDispatcher;
        switch (opcion) {
            //Salario
            case "buscar":

                EmpleadosDAO empleadosDAO = new EmpleadosDAO();
                String dni = request.getParameter("dniBuscado");

                double sueldoObtenido = empleadosDAO.mostrarSalarioEmpleado(dni);

                request.setAttribute("sueldoEmpleado", sueldoObtenido);
                request.setAttribute("dni", dni);

                System.out.println(dni);
                System.out.println(sueldoObtenido);

                requestDispatcher = request.getRequestDispatcher("/views/salario.jsp");
                requestDispatcher.forward(request, response);
                break;
                //Buscar empleado
            case "buscarModificar":
                EmpleadosDAO empleadosDAOModificar = new EmpleadosDAO();
                String dniAModificar = request.getParameter("dniAModificar");
                Empleado devuelto = empleadosDAOModificar.buscarUnEmpleado(dniAModificar);

                request.setAttribute("empleadoDevuelto", devuelto);

                requestDispatcher = request.getRequestDispatcher("/views/modificar.jsp");
                requestDispatcher.forward(request, response);
                break;
            //Modificar empleado
            case "modificar":
                System.out.println("Usted a presionado la opcion modificar");
                EmpleadosDAO empleadoModificado = new EmpleadosDAO();
                Empleado empOr = empleadoModificado.buscarUnEmpleado(request.getParameter("dni"));


                String nombre = request.getParameter("nombreIntroducido");
                String sexo = request.getParameter("sexoIntroducido");
                String anyosRecogido =  request.getParameter("anyoIntroducido");
                String categoriaRecogido =request.getParameter("categoriaIntroducido");

                int anyosParse;
                int categoriaParse;

                if(nombre == null || nombre.isEmpty()) {
                    nombre = empOr.getNombre();
                }
                if(sexo == null || sexo.isEmpty()) {
                    sexo = String.valueOf(empOr.getSexo());
                }
                if(anyosRecogido == null || anyosRecogido.isEmpty()) {
                    anyosParse = empOr.getAnyos();
                }else{
                    anyosParse = Integer.parseInt(anyosRecogido);
                }
                if(categoriaRecogido == null || categoriaRecogido.isEmpty()) {
                    categoriaParse = empOr.getCategoria();
                }else{
                    categoriaParse = Integer.parseInt(categoriaRecogido);
                }
                try {
                    Empleado empActualizado = new Empleado(nombre,empOr.getDni(),sexo.charAt(0),categoriaParse,anyosParse);
                    empleadoModificado.actualizaDatosEmpleado(empActualizado);
                } catch (DatosNoCorrectosException e) {
                    throw new RuntimeException(e);
                }


                requestDispatcher = request.getRequestDispatcher("/views/modificar.jsp");
                requestDispatcher.forward(request, response);
                break;
        }
    }
        /**
         * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
         *      response)
         */

        /*if (opcion.equals("crear")) {
            System.out.println("Usted a presionado la opcion crear");
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/crear.jsp");
            requestDispatcher.forward(request, response);
        } else if (opcion.equals("listar")) {

            ProductoDAO productoDAO = new ProductoDAO();
            List<Producto> lista = new ArrayList<>();
            try {
                lista = productoDAO.obtenerProductos();
                for (Producto producto : lista) {
                    System.out.println(producto);
                }

                request.setAttribute("lista", lista);
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/listar.jsp");
                requestDispatcher.forward(request, response);

            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            System.out.println("Usted a presionado la opcion listar");
        } else if (opcion.equals("meditar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            System.out.println("Editar id: " + id);
            ProductoDAO productoDAO = new ProductoDAO();
            Producto p = new Producto();
            try {
                p = productoDAO.obtenerProducto(id);
                System.out.println(p);
                request.setAttribute("producto", p);
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/views/editar.jsp");
                requestDispatcher.forward(request, response);

            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        } else if (opcion.equals("eliminar")) {
            ProductoDAO productoDAO = new ProductoDAO();
            int id = Integer.parseInt(request.getParameter("id"));
            try {
                productoDAO.eliminar(id);
                System.out.println("Registro eliminado satisfactoriamente...");
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/index.jsp");
                requestDispatcher.forward(request, response);
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }
        // response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    /*protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        String opcion = request.getParameter("opcion");
        Date fechaActual = new Date();

        if (opcion.equals("guardar")) {
            ProductoDAO productoDAO = new ProductoDAO();
            Producto producto = new Producto();
            producto.setNombre(request.getParameter("nombre"));
            producto.setCantidad(Double.parseDouble(request.getParameter("cantidad")));
            producto.setPrecio(Double.parseDouble(request.getParameter("precio")));
            producto.setFechaCrear(new java.sql.Date(fechaActual.getTime()));
            try {
                productoDAO.guardar(producto);
                System.out.println("Registro guardado satisfactoriamente...");
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/index.jsp");
                requestDispatcher.forward(request, response);

            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        } else if (opcion.equals("editar")) {
            Producto producto = new Producto();
            ProductoDAO productoDAO = new ProductoDAO();

            producto.setId(Integer.parseInt(request.getParameter("id")));
            producto.setNombre(request.getParameter("nombre"));
            producto.setCantidad(Double.parseDouble(request.getParameter("cantidad")));
            producto.setPrecio(Double.parseDouble(request.getParameter("precio")));
            producto.setFechaActualizar(new java.sql.Date(fechaActual.getTime()));
            try {
                productoDAO.editar(producto);
                System.out.println("Registro editado satisfactoriamente...");
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("/index.jsp");
                requestDispatcher.forward(request, response);
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }*/

        // doGet(request, response);
    }


