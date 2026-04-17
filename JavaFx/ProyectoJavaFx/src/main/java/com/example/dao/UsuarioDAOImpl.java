package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.model.Usuario;


public class UsuarioDAOImpl implements UsuarioDAO {

    private Session sn;
    private Transaction tn;

    // Abro la sesión y la transacción
    private void abrirSesion() {
        sn = new Configuration().configure().buildSessionFactory().openSession();
        tn = sn.beginTransaction();
    }

    // Confirmo y cierro la sesión
    private void cerrarSesion() {
        tn.commit();
        sn.close();
    }

    @Override
    public boolean comprobarUsuarioAlumno(String id_usuario, String pass) {
        abrirSesion();
        try {
            Usuario u = sn.createQuery(
                "FROM Usuario u WHERE u.id_usuario = :id AND u.pass = :pass AND u.usuario_tipo = 'alumno'", Usuario.class)
                .setParameter("id", id_usuario)
                .setParameter("pass", pass)
                .getSingleResult();
            cerrarSesion();
            return u != null;
        } catch (Exception e) {
            sn.close();
            return false;
        }
    }

    @Override
    public boolean comprobarUsuarioProfesor(String id_usuario, String pass) {
        abrirSesion();
        try {
            Usuario u = sn.createQuery(
                "FROM Usuario u WHERE u.id_usuario = :id AND u.pass = :pass AND u.usuario_tipo = 'profesor'", Usuario.class)
                .setParameter("id", id_usuario)
                .setParameter("pass", pass)
                .getSingleResult();
            cerrarSesion();
            return u != null;
        } catch (Exception e) {
            sn.close();
            return false;
        }
    }
    
}
