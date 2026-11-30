package com.udh.creciendofutbol.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class ReglasAcceso {

    private ReglasAcceso() { }

    public static String validarCredenciales(String usuario, String clave) {
        if (usuario == null || usuario.trim().isEmpty()) {
            return "El usuario es obligatorio";
        }
        if (clave == null || clave.isEmpty()) {
            return "La contraseña es obligatoria";
        }
        return null;
    }

    /** SHA-256 en hexadecimal: la contraseña nunca se guarda en texto plano. */
    public static String hash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}