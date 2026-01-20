package main;

import entidades.Departamento;
import entidades.Empleado;
import org.hibernate.Session;
import util.HibernateUtil;
import org.hibernate.query.Query;


import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=========== CONSULTAS HQL ==========\n");

        consulta01_ListarEmpleados();
        consulta02_NombresApellidos();
        consulta03_DepartamentosConUbicacion();
        consulta04_EmpleadosSalarioMayor2000();
        consulta05_EmpleadosOrdenFechaAltaDesc();
        consulta06_SalarioPromedio();
        consulta07_TotalEmpleados();
        consulta08_SalarioMaxMin();
        consulta09_TotalEmpleadosPorDepartamento();
        consulta10_SumaSalariosPorDepartamento();
        consulta11_ApellidoEmpiezaPorA();
        consulta12_DepartamentosSinEmpleados();
        consulta13_SalarioEntre1500y3000();
        consulta14_OficioDistintoProgramador();
        consulta15_ContratadosDespues2020();
        consulta16_EmpleadoConDepartamento();
        consulta17_EmpleadosDepartamentoVentas();
        consulta18_EmpleadoMejorPagadoPorDepartamento();
        consulta19_DepartamentosConMasDe5Empleados();
        consulta20_DepartamentosConNumeroEmpleados();

        HibernateUtil.shutdown();
    }

    // 1
    private static void consulta01_ListarEmpleados() {
        System.out.println("\n1) Listar todos los empleados");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> lista = s.createQuery("FROM Empleado", Empleado.class).list();
            lista.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 2
    private static void consulta02_NombresApellidos() {
        System.out.println("\n2) Nombres y apellidos");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    "SELECT e.nombre, e.apellido FROM Empleado e", Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + " " + f[1]));
        }
    }

    // 3
    private static void consulta03_DepartamentosConUbicacion() {
        System.out.println("\n3) Departamentos y ubicación");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Departamento> d = s.createQuery("FROM Departamento", Departamento.class).list();
            d.forEach(dep -> System.out.println(" • " + dep.getDnombre() + " (" + dep.getLoc() + ")"));
        }
    }

    // 4
    private static void consulta04_EmpleadosSalarioMayor2000() {
        System.out.println("\n4) Salario > 2000");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e WHERE e.salario > 2000", Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 5
    private static void consulta05_EmpleadosOrdenFechaAltaDesc() {
        System.out.println("\n5) Ordenados por fecha de alta desc");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e ORDER BY e.fechaAlt DESC", Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 6
    private static void consulta06_SalarioPromedio() {
        System.out.println("\n6) Salario promedio");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Double avg = s.createQuery(
                    "SELECT AVG(e.salario) FROM Empleado e", Double.class).getSingleResult();
            System.out.println(" → Media: " + avg);
        }
    }

    // 7
    private static void consulta07_TotalEmpleados() {
        System.out.println("\n7) Total empleados");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Long total = s.createQuery(
                    "SELECT COUNT(e) FROM Empleado e", Long.class).getSingleResult();
            System.out.println(" → Total: " + total);
        }
    }

    // 8
    private static void consulta08_SalarioMaxMin() {
        System.out.println("\n8) Salario máximo y mínimo");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Object[] r = s.createQuery(
                            "SELECT MAX(e.salario), MIN(e.salario) FROM Empleado e", Object[].class)
                    .getSingleResult();
            System.out.println(" → Máx: " + r[0] + " | Mín: " + r[1]);
        }
    }

    // 9
    private static void consulta09_TotalEmpleadosPorDepartamento() {
        System.out.println("\n9) Empleados por departamento");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    "SELECT d.dnombre, COUNT(e) FROM Empleado e JOIN e.departamentosByDeptNo d GROUP BY d.dnombre",
                    Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + ": " + f[1]));
        }
    }

    // 10
    private static void consulta10_SumaSalariosPorDepartamento() {
        System.out.println("\n10) Suma salarios por departamento");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    "SELECT d.dnombre, SUM(e.salario) FROM Empleado e JOIN e.departamentosByDeptNo d GROUP BY d.dnombre",
                    Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + ": " + f[1]));
        }
    }

    // 11
    private static void consulta11_ApellidoEmpiezaPorA() {
        System.out.println("\n11) Apellido empieza por A");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e WHERE e.apellido LIKE 'A%'", Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getApellido()));
        }
    }

    // 12
    private static void consulta12_DepartamentosSinEmpleados() {

        System.out.println("\n12) Departamentos sin empleados");

        try (Session s = HibernateUtil.getSessionFactory().openSession()) {

            String hql = """
            SELECT d
            FROM Departamento d
            LEFT JOIN Empleado e
                ON e.departamentosByDeptNo = d
            WHERE e.empNo IS NULL
        """;

            Query<Departamento> query = s.createQuery(hql, Departamento.class);
            List<Departamento> departamentos = query.getResultList();

            if (departamentos.isEmpty()) {
                System.out.println("  ✓ Todos los departamentos tienen empleados.");
            } else {
                departamentos.forEach(d ->
                        System.out.println("  • " + d.getDnombre())
                );
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }


    // 13
    private static void consulta13_SalarioEntre1500y3000() {
        System.out.println("\n13) Salario entre 1500 y 3000");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e WHERE e.salario BETWEEN 1500 AND 3000", Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 14
    private static void consulta14_OficioDistintoProgramador() {
        System.out.println("\n14) Oficio distinto de Programador");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e WHERE e.oficio <> 'Programador'", Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 15
    private static void consulta15_ContratadosDespues2020() {
        System.out.println("\n15) Contratados después de 2020");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                            "FROM Empleado e WHERE e.fechaAlt > :fecha", Empleado.class)
                    .setParameter("fecha", LocalDate.of(2020, 1, 1))
                    .list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 16
    private static void consulta16_EmpleadoConDepartamento() {
        System.out.println("\n16) Empleado con departamento");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    "SELECT e.nombre, d.dnombre FROM Empleado e JOIN e.departamentosByDeptNo d",
                    Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + " - " + f[1]));
        }
    }

    // 17
    private static void consulta17_EmpleadosDepartamentoVentas() {
        System.out.println("\n17) Empleados de Ventas");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Empleado> l = s.createQuery(
                    "FROM Empleado e WHERE e.departamentosByDeptNo.dnombre = 'Ventas'",
                    Empleado.class).list();
            l.forEach(e -> System.out.println(" • " + e.getNombre()));
        }
    }

    // 18
    private static void consulta18_EmpleadoMejorPagadoPorDepartamento() {
        System.out.println("\n18) Mejor pagado por departamento");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    """
                    SELECT e.nombre, d.dnombre
                    FROM Empleado e
                    JOIN e.departamentosByDeptNo d
                    WHERE e.salario = (
                        SELECT MAX(e2.salario)
                        FROM Empleado e2
                        WHERE e2.departamentosByDeptNo = d
                    )
                    """, Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + " (" + f[1] + ")"));
        }
    }

    // 19
    private static void consulta19_DepartamentosConMasDe5Empleados() {
        System.out.println("\n19) Departamentos con más de 5 empleados");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    """
                    SELECT d.dnombre, COUNT(e)
                    FROM Empleado e JOIN e.departamentosByDeptNo d
                    GROUP BY d.dnombre
                    HAVING COUNT(e) > 5
                    """, Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0]));
        }
    }

    // 20
    private static void consulta20_DepartamentosConNumeroEmpleados() {
        System.out.println("\n20) Departamentos con número de empleados");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> r = s.createQuery(
                    """
                    SELECT d.dnombre, COUNT(e)
                    FROM Empleado e JOIN e.departamentosByDeptNo d
                    GROUP BY d.dnombre
                    """, Object[].class).list();
            r.forEach(f -> System.out.println(" • " + f[0] + ": " + f[1]));
        }
    }
}
