package com.saude.poscirurgia.model.enums;

public enum Perfil {
    MEDICO,
    PACIENTE;

    public String getAuthority() {
        return this.name();
    }
}