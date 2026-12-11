package com.jdbc.model;

public class Prestamo {
    private int id;
    private int libro_id;
    private String lector;
    private String fecha;
    private int devuelto;

    public Prestamo(int libro_id, String lector, String fecha, int devuelto) {
        this.libro_id = libro_id;
        this.lector = lector;
        this.fecha = fecha;
        this.devuelto = devuelto;
    }

    public Prestamo(int id, int libro_id, String lector, String fecha, int devuelto) {
        this.id = id;
        this.libro_id = libro_id;
        this.lector = lector;
        this.fecha = fecha;
        this.devuelto = devuelto;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "id=" + id +
                ", libro_id=" + libro_id +
                ", lector='" + lector + '\'' +
                ", fecha='" + fecha + '\'' +
                ", devuelto=" + devuelto +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLibro_id() {
        return libro_id;
    }

    public void setLibro_id(int libro_id) {
        this.libro_id = libro_id;
    }

    public String getLector() {
        return lector;
    }

    public void setLector(String lector) {
        this.lector = lector;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getDevuelto() {
        return devuelto;
    }

    public void setDevuelto(int devuelto) {
        this.devuelto = devuelto;
    }
}
