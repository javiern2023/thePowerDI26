package com.example.dao;

import com.example.model.Alumno;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class AlumnoDAOImpl implements AlumnoDAO {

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
    public Alumno buscarPorUsuario(String id_usuario) {
        abrirSesion();
        Query<Alumno> query = sn.createQuery(
            "FROM Alumno a WHERE a.id_usuario_alumno.id_usuario = :id", Alumno.class);
        query.setParameter("id", id_usuario);
        Alumno alumno = query.getSingleResult();
        cerrarSesion();
        return alumno;
    }

    @Override
    public List<Alumno> buscarPorAsignatura(long id_asignatura) {
        abrirSesion();
        Query<Alumno> query = sn.createQuery(
            "SELECT DISTINCT n.alumno FROM Nota n WHERE n.asignatura.id_asignatura = :id", Alumno.class);
        query.setParameter("id", id_asignatura);
        List<Alumno> listaResultante = query.getResultList();
        cerrarSesion();
        return listaResultante;
    }
}