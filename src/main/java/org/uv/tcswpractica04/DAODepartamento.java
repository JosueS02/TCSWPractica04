package org.uv.tcswpractica04;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author josue
 */
public class DAODepartamento implements IDAOGeneral<Departamentos, Long> {

    @Override
    public boolean guardar(Departamentos pojo) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();

        try {
            session.save(pojo);
            t.commit();
            return true;

        } catch (Exception e) {
            return false;

        } finally {
            session.close();

        }
    }

    @Override
    public Departamentos eliminar(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();

        try {
            Departamentos departamento = findByID(id);
            if (departamento != null) {
                session.delete(departamento);
                Departamentos dep = new Departamentos();
                dep.setClave(id);
                t.commit();
                return dep;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;

        } finally {
            session.close();
        }
    }

    @Override
    public Departamentos modificar(Departamentos pojo, Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();

        try {
            Departamentos departamentoExistente = findByID(id);
            if (departamentoExistente != null) {
                departamentoExistente.setNombre(pojo.getNombre());
                session.update(departamentoExistente);
                t.commit();
                return departamentoExistente;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;

        } finally {
            session.close();
        }
    }

    @Override
    public List<Departamentos> findAll() {
        Session session = HibernateUtil.getSession();
        try {
            List<Departamentos> departamentos = new ArrayList<>();
            departamentos = session.createQuery("FROM Departamento", Departamentos.class).list();
            return departamentos;
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
    }

    public Departamentos findByName(String name) {
        Session session = HibernateUtil.getSession();
        try {
            Departamentos departamento = session.createQuery(
                    "FROM Departamento d WHERE d.nombre = :name", Departamentos.class)
                    .setParameter("name", name).uniqueResult();
            return departamento;
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
    }

    //@Override
    public Departamentos findByID(Long id) {
        Session session = HibernateUtil.getSession();
        Departamentos departamento = null;
        try {
            departamento = session.get(Departamentos.class, id);
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
        return departamento;
    }

}
