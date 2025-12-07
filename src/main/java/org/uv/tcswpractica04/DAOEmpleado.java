package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class DAOEmpleado implements IDAOGeneral<Empleados, Long> {

    @Override
    public Empleados findById(Long id) {
        Session session = HibernateUtil.getSession();
        try {
            return session.get(Empleados.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Empleados> findAll() {
        Session session = HibernateUtil.getSession();
        try {
            return session.createQuery("FROM Empleados", Empleados.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean guardar(Empleados pojo) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();;
        try {
            session.save(pojo);
            t.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Empleados eliminar(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();;
        Empleados empleado = null;

        try {

            empleado = session.get(Empleados.class, id);
            if (empleado != null) {
                session.delete(empleado);
            }

            t.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return empleado;
    }

    @Override
    public Empleados modificar(Empleados pojo, Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();;
        Empleados actualizado = null;

        try {

            Empleados original = session.get(Empleados.class, id);
            if (original != null) {
                original.setNombre(pojo.getNombre());
                original.setDireccion(pojo.getDireccion());
                original.setTelefono(pojo.getTelefono());

                session.update(original);
                actualizado = original;
            }

            t.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return actualizado;
    }

}
