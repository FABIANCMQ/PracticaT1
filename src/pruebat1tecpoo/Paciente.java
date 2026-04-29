/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebat1tecpoo;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author coolg
 */
public class Paciente {
    private String nombre;
    private String tipo_documento;
    private String nro_documento;
    private LocalDate fecha_nacimiento;
    private String tipo_sangre;
    private ArrayList<String> lista_alergias;
    private String telefono;
    private String correo;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_documento() {
        return tipo_documento;
    }

    public void setTipo_documento(String tipo_documento) {
        this.tipo_documento = tipo_documento;
    }

    public String getNro_documento() {
        return nro_documento;
    }

    public void setNro_documento(String nro_documento, String tipo_documento) {
        if (tipo_documento.equalsIgnoreCase("DNI") && nro_documento.length()==8) {
            this.nro_documento = nro_documento;
        }else if (tipo_documento.equalsIgnoreCase("CE") && nro_documento.length()==9) {
            this.nro_documento = nro_documento;
        }else{
            System.out.println("Tipo o Número de documento incorrecto.");
        }
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getTipo_sangre() {
        return tipo_sangre;
    }

    public void setTipo_sangre(String tipo_sangre) {
        this.tipo_sangre = tipo_sangre;
    }

    public ArrayList<String> getLista_alergias() {
        return lista_alergias;
    }

    public void setLista_alergias(ArrayList<String> lista_alergias) {
        this.lista_alergias = lista_alergias;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Paciente() {
    }

    public Paciente(String nombre, String tipo_documento, String nro_documento, LocalDate fecha_nacimiento, String tipo_sangre, ArrayList<String> lista_alergias, String telefono, String correo) {
        this.nombre = nombre;
        this.tipo_documento = tipo_documento;
        this.nro_documento = nro_documento;
        this.fecha_nacimiento = fecha_nacimiento;
        this.tipo_sangre = tipo_sangre;
        this.lista_alergias = lista_alergias;
        this.telefono = telefono;
        this.correo = correo;
    }
    
    public int calcularEdad(){
        int edadCalculada = LocalDate.now().getYear() - fecha_nacimiento.getYear();
        return edadCalculada;
    }
    
    public boolean validarIdentidad(){
        if (tipo_documento.equalsIgnoreCase("DNI") && nro_documento.length()==8) {
            return true;
        }else if (tipo_documento.equalsIgnoreCase("CE") && nro_documento.length() == 9) {
            return true;
        }else{
            return false;
        }
    }
    
    public void actualizarContacto(String telefonoNuevo, String correoNuevo){
        this.telefono = telefonoNuevo;
        this.correo = correoNuevo;
    }
    
    public void AlertasMedicas(){
        if (lista_alergias.size()==0) {
            System.out.println("El paciente "+this.nombre+ "no tiene alergias");
        }else{
            System.out.println("ALERTA MEDICA");
            System.out.println("Paciente: "+this.nombre);
            for (int i = 0; i < lista_alergias.size(); i++) {
                
            }
        }
    }
}
