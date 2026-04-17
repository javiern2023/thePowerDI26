package com.example.dao;

import com.example.model.Nota;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class NotaDAOImpl implements NotaDAO {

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
    public List<Nota> buscarPorAlumno(long id_alumno) {
        abrirSesion();
        Query<Nota> query = sn.createQuery(
            "FROM Nota n WHERE n.alumno.id_alumno = :id", Nota.class);
        query.setParameter("id", id_alumno);
        List<Nota> listaResultante = query.getResultList();
        cerrarSesion();
        return listaResultante;
    }

    @Override
    public List<Nota> buscarPorAlumnoYAsignatura(long id_alumno, long id_asignatura) {
        abrirSesion();
        Query<Nota> query = sn.createQuery(
            "FROM Nota n WHERE n.alumno.id_alumno = :idA AND n.asignatura.id_asignatura = :idAsig", Nota.class);
        query.setParameter("idA", id_alumno);
        query.setParameter("idAsig", id_asignatura);
        List<Nota> listaResultante = query.getResultList();
        cerrarSesion();
        return listaResultante;
    }

    @Override
    public List<Nota> buscarPorAsignatura(long id_asignatura) {
        abrirSesion();
        Query<Nota> query = sn.createQuery(
            "FROM Nota n WHERE n.asignatura.id_asignatura = :id", Nota.class);
        query.setParameter("id", id_asignatura);
        List<Nota> listaResultante = query.getResultList();
        cerrarSesion();
        return listaResultante;
    }

    @Override
    public void guardarNota(Nota nota) {
        abrirSesion();
        sn.merge(nota);
        cerrarSesion();
    }
}