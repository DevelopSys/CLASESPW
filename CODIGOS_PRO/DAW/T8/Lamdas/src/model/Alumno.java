package model;

public class Alumno {

    private String nombre, apellido, correo, dni;
    private double nota;

    public Alumno() {
    }

    public Alumno(String nombre, String apellido, String correo, String dni, double nota) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.dni = dni;
        this.nota = nota;
    }

    public void mostrarDatos(){
        System.out.println("nombre = " + nombre +" apellido = " + apellido +" correo = " + correo+" nota = "+nota);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
