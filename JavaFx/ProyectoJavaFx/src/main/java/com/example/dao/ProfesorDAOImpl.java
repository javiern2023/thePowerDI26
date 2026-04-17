package com.example.dao;

import com.example.model.Profesor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ProfesorDAOImpl implements ProfesorDAO {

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
    public Profesor buscarPorUsuario(String id_usuario) {
        abrirSesion();
        Query<Profesor> query = sn.createQuery(
            "FROM Profesor p WHERE p.id_usuario_profesor.id_usuario = :id", Profesor.class);
        query.setParameter("id", id_usuario);
        Profesor profesor = query.getSingleResult();
        cerrarSesion();
        return profesor;
    }
}
