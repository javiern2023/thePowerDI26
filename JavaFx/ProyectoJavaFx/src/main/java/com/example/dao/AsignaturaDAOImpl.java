package com.example.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.example.model.Asignaturas;

public class AsignaturaDAOImpl implements AsignaturaDAO {
    private Session sn;
    private Transaction tn;

    private void abrirSesion() {
        sn = new Configuration().configure().buildSessionFactory().openSession();
        tn = sn.beginTransaction();
    }

    private void cerrarSesion() {
        tn.commit();
        sn.close();
    }

    @Override
    public List<Asignaturas> buscarPorProfesor(long id_profesor) {
        abrirSesion();
        Query<Asignaturas> query = sn.createQuery(
            "FROM Asignaturas a WHERE a.profesor.id_profesor = :id", Asignaturas.class);
        query.setParameter("id", id_profesor);
        List<Asignaturas> listaResultante = query.getResultList();
        cerrarSesion();
        return listaResultante;

    }
    
}
