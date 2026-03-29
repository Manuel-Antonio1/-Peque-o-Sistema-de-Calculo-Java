/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tarea_1;

/**
 *
 * @author User
 */
public class Docente {

    private String codigo;
    private String nombre;
    private String categoria;
    private int a_antiguedad;
    private int horas;
    private String e_post;

    public Docente() {
    }
    // iniciando las atributos 
    public Docente(String codigo, String nombre, String categoria, int a_antiguedades, int horas, String e_post) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.e_post = e_post;

        this.a_antiguedad = a_antiguedad;
        this.horas = horas;
    }
/////////////////////////////////////
    private double pago_hora() {
        double pa_ho = 0;
        if (this.categoria.equals("Principal")) {
            pa_ho = 25.00;
        } else if (this.categoria.equals("Asociado")) {
            pa_ho = 18.00;
        } else if (this.categoria.equals("Auxiliar")) {
            pa_ho = 15.00;
        }
        return pa_ho;
    }

    public double pago_parcial() {
        double pago = this.horas * pago_hora();
        return pago;
    }

    public double bonificacion() {
        double por = 0;
        if (this.categoria.equals("Principal")) {

            if (this.e_post.equals("Doctorado")) {
                por = 0.20;
            } else if (this.e_post.equals("Maestria")) {
                por = 0.17;
            } else {
                por = 0.25;
            }

        } else if (this.categoria.equals("Asociado")) {

            if (this.e_post.equals("Doctorado")) {
                por = 0.15;
            } else if (this.e_post.equals("Maestria")) {
                por = 0.10;
            } else {
                por = 0.20;
            }

        } else if (this.categoria.equals("Auxiliar")) {
            if (this.e_post.equals("Doctorado")) {
                por = 0.12;
            } else if (this.e_post.equals("Maestria")) {
                por = 0.08;
            } else {
                por = 0.17;
            }
        }
        return pago_parcial() * por;
    }

    public double Sbruto() {
        return pago_parcial() + bonificacion();
    }

    public double descu() {
        if (this.a_antiguedad < 7) {
            return Sbruto() * 0.05;
        } else {
            return Sbruto() * 0.04;
        }

    }

    public double neto() {
        return Sbruto() - descu();

    }

}

class Main {

    public static void main(String[] args) {
        Docente obj = new Docente("a100", "maria", "Principal", 5, 100, "Doctorado");
        System.out.println("El pago parcial es:" + obj.pago_parcial());
        System.out.println("la bonificacion  es:" + obj.bonificacion());
        System.out.println("Sueldo bruto es:" + obj.Sbruto());
        System.out.println("El descuento es:" + obj.descu());
        System.out.println("El sueldo neto es:" + obj.neto());
    }
}
