package empresa.dao;

import empresa.model.database.ConexionBd;
import empresa.model.entidad.Empleado;
import empresa.model.entidad.Nomina;
import empresa.model.excepciones.DatosNoCorrectosException;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

//Esta clase contiene los metodos de los empleados que hagan uso de la BD
public class EmpleadosDAO {
    public ArrayList<Empleado> mostrarEmpleados() {
        ArrayList<Empleado> lista = new ArrayList<>();
        try (Connection conn = ConexionBd.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT Nombre,DNI,SEXO,categoria,años FROM empleados ");) {

            while (rs.next()) {
                char sexo = rs.getString(3).charAt(0);
                Empleado e = new Empleado(rs.getString("Nombre"),rs.getString("dni"),
                        sexo,rs.getInt("categoria"),rs.getInt("años"));
                lista.add(e);

            }


        } catch (Exception | DatosNoCorrectosException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }
    public Double mostrarSalarioEmpleado(String dni) {
        double sueldoDevuelto = 0;
        try (Connection conn = ConexionBd.getConnection();
             PreparedStatement ps = conn
                     .prepareStatement("SELECT sueldo FROM nominas where empleado = ?");) {

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                sueldoDevuelto = rs.getDouble(1);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sueldoDevuelto;
    }
    public Empleado buscarUnEmpleado(String dni) {
        String nombre = "";
        char sexo;
        int categoria;
        int anyos;
        Empleado e = null;

        try (Connection conn = ConexionBd.getConnection();
             PreparedStatement ps = conn
                     .prepareStatement("SELECT Nombre,SEXO,categoria,años FROM empleados where dni = ?");) {

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                nombre = rs.getString(1);
                sexo = rs.getString(2).trim().charAt(0);
                categoria = rs.getInt(3);
                anyos = rs.getInt(4);
                e = new Empleado(nombre,dni,sexo,categoria,anyos);
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } catch (DatosNoCorrectosException ex) {
            throw new RuntimeException(ex);
        }
        return e;
    }
    public void actualizarSueldoUnEmpleado(String dni) {
        int categoria = 0;
        int anyos = 0;
        Empleado e = null;
        Nomina n = new Nomina();

        try (Connection conn = ConexionBd.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT categoria, años FROM empleados WHERE dni = ?")) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    categoria = rs.getInt("categoria");
                    anyos = rs.getInt("años");
                    e = new Empleado(" ", dni, ' ', categoria, anyos);
                }
            } catch (DatosNoCorrectosException ex) {
                throw new RuntimeException(ex);
            }
            //Compruebo que el empleado exista
            if (e != null) {
                String update = "UPDATE nominas SET sueldo = ? WHERE empleado = ?";
                try (PreparedStatement ps2 = conn.prepareStatement(update)) {
                    ps2.setDouble(1, n.sueldo(e));
                    ps2.setString(2, dni);
                    ps2.executeUpdate();
                }
            } else {
                System.out.println("El empleado con dni "+dni+" no se encuentra en la BD");
            }

        } catch (Exception e2) {
            System.out.println( e2.getMessage());
        }
    }

    public void actualizaDatosEmpleado(Empleado e) {
        String update = "UPDATE empleados SET Nombre = ?, sexo= ?, años = ?, categoria = ? WHERE DNI = ?";
        try (Connection conn = ConexionBd.getConnection();
             Statement st = conn.createStatement();
             PreparedStatement ps = conn.prepareStatement(update)) {

            String sexo = String.valueOf(e.getSexo());

            ps.setString(1, e.getNombre());
            ps.setString(2, sexo);
            ps.setInt(3, e.getAnyos());
            ps.setInt(4, e.getCategoria());
            ps.setString(5, e.getDni());

            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        actualizarSueldoUnEmpleado(e.getDni());
    }
    /*public void actualizarEmpleados() {

        int opcion;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("MENÚ");
            System.out.println("0. Volver al inicio");
            System.out.println("1. Actualizar nombre");
            System.out.println("2. Actualizar dni");
            System.out.println("3. Actualizar sexo");
            System.out.println("4. Actualizar categoria");
            System.out.println("5. Actualizar años");

            System.out.println("------------------------------------------------------------------");
            System.out.println("Inserta un numero para elegir su opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo");
                    break;
                case 1:
                    System.out.println("Dime el dni del empleado a actualizar");
                    sc.nextLine();
                    String dni = sc.nextLine();
                    System.out.println("Dime el nombre nuevo del empleado a actualizar");
                    String nombre = sc.nextLine();
                    actualizaNombre(dni, nombre);
                    break;
                case 2:
                    System.out.println("Dime el dni del empleado a actualizar");
                    sc.nextLine();
                    String dniAnt = sc.nextLine();
                    System.out.println("Dime el dni nuevo del empleado a actualizar");
                    String dniNuv = sc.nextLine();
                    actualizaDni(dniAnt, dniNuv);
                    break;
                case 3:
                    dni = "";
                    System.out.println("Dime el dni del empleado a actualizar");
                    sc.nextLine();
                    dni = sc.nextLine();
                    System.out.println("Dime el sexo nuevo del empleado a actualizar");
                    String sexo = sc.nextLine();
                    actualizaSexo(dni, sexo);
                    break;
                case 4:
                    try {
                        dni = "";
                        Scanner scNum = new Scanner(System.in);
                        System.out.println("Dime el dni del empleado a actualizar");
                        sc.nextLine();
                        dni = sc.nextLine();
                        System.out.println("Dime la categoria nueva del empleado a actualizar");
                        int categoria = scNum.nextInt();
                        actualizaCategoria(dni, categoria);
                    } catch (DatosNoCorrectosException e) {
                        System.out.println("La categoria es entre 1 y 10");;
                    }
                    break;
                case 5:
                    try {
                        dni = "";
                        Scanner scNum2 = new Scanner(System.in);
                        System.out.println("Dime el dni del empleado a actualizar");
                        sc.nextLine();
                        dni = sc.nextLine();
                        System.out.println("Dime los años trabajados nuevos del empleado a actualizar");
                        int anyos = scNum2.nextInt();
                        actualizaAnyos(dni, anyos);
                    } catch (DatosNoCorrectosException e) {
                        System.out.println("Loa años deben ser positivos");;
                    }
                    break;

                default:
                    System.out.println("La opcion debe estar entre 0 y 5");
                    break;
            }
        } while (opcion != 0);
    }
    public void actualizaNombre(String dni, String nombre) {
        String update = "UPDATE empleados SET Nombre = ? WHERE DNI = ?";
        try (Connection conn = ConexionBd.getConnection();
             Statement st = conn.createStatement();
             PreparedStatement ps = conn.prepareStatement(update)) {

            ps.setString(1, nombre);
            ps.setString(2, dni);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void actualizaDni(String dni, String dniNuevo) {
        String update = "UPDATE empleados SET DNI = ? WHERE DNI = ?";
        try (Connection conn = ConexionBd.getConnection();
             Statement st = conn.createStatement();
             PreparedStatement ps = conn.prepareStatement(update)) {

            ps.setString(1, dniNuevo);
            ps.setString(2, dni);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void actualizaSexo(String dni, String sexo) {
        String update = "UPDATE empleados SET SEXO = ? WHERE DNI = ?";
        try (Connection conn = ConexionBd.getConnection();
             Statement st = conn.createStatement();
             PreparedStatement ps = conn.prepareStatement(update)) {

            ps.setString(1, sexo);
            ps.setString(2, dni);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void actualizaCategoria(String dni, int categoria) throws DatosNoCorrectosException {
        if(categoria >= 1 && categoria <= 10) {

            String update = "UPDATE empleados SET categoria = ? WHERE DNI = ?";
            try (Connection conn = ConexionBd.getConnection();
                 Statement st = conn.createStatement();
                 PreparedStatement ps = conn.prepareStatement(update)) {

                ps.setInt(1, categoria);
                ps.setString(2, dni);

                ps.executeUpdate();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            actualizarSueldoUnEmpleado(dni);
        }else{
            throw new DatosNoCorrectosException();
        }
    }

    public void actualizaAnyos(String dni, int anyos) throws DatosNoCorrectosException {
        if(anyos >0) {
            String update = "UPDATE empleados SET años = ? WHERE DNI = ?";
            try (Connection conn = ConexionBd.getConnection();
                 Statement st = conn.createStatement();
                 PreparedStatement ps = conn.prepareStatement(update)) {

                ps.setInt(1, anyos);
                ps.setString(2, dni);

                ps.executeUpdate();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            actualizarSueldoUnEmpleado(dni);
        }else{
            throw new DatosNoCorrectosException();
        }
    }*/
}
