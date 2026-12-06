package com.hachi.api.Service;

import com.hachi.api.Entity.Usuario;

public class ResgateItemEvent {
    private final Usuario usuario;

    public ResgateItemEvent(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
