package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 *
 * @author josue
 */
public class TCSWPractica04 {

    public static void main(String[] args) {

        Departamentos dep = new Departamentos();
        dep.setNombre("Administrador");
        dep.setClave(1l);

        Empleados emp = new Empleados();
        emp.setNombre("Gabriel");
        emp.setDireccion("Av.1");
        emp.setTelefono("44444");
        emp.setDepto(dep);

        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        session.save(emp);

        t.commit();
        System.out.println("Se guardo");
       
    }
}
