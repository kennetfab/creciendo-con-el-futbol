package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Usuario;
import com.udh.creciendofutbol.model.UsuarioDao;

public class AuthService {

    private final UsuarioDao dao;

    public AuthService(UsuarioDao dao) {
        this.dao = dao;
    }

    public void sembrarSiVacio() {
        if (dao.contar() == 0) {
            dao.insertar(new Usuario("admin", ReglasAcceso.hash("admin123"), Usuario.ADMIN));
            dao.insertar(new Usuario("delegado", ReglasAcceso.hash("delegado123"), Usuario.DELEGADO));
        }
    }

    public Usuario autenticar(String usuario, String clave) {
        Usuario u = dao.buscar(usuario.trim());
        if (u == null || !u.getClaveHash().equals(ReglasAcceso.hash(clave))) {
            return null;
        }
        return u;
    }
}