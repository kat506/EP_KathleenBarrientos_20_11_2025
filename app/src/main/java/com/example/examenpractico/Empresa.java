package com.example.examenpractico;

public class Empresa {
    private int id;

    private String nombre;
    private String telefonos;

    private String domicilios;
    private String observaciones;
    private String contacto;
    private String abreviatura;

    public Empresa(int id, String nombre, String telefonos, String domicilios, String observaciones, String contacto, String abreviatura) {
        this.id = id;
        this.nombre = nombre;
        this.telefonos = telefonos;
        this.domicilios = domicilios;
        this.observaciones = observaciones;
        this.contacto = contacto;
        this.abreviatura = abreviatura;
    }

    public Empresa() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(String telefonos) {
        this.telefonos = telefonos;
    }

    public String getDomicilios() {
        return domicilios;
    }

    public void setDomicilios(String domicilios) {
        this.domicilios = domicilios;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }
}
