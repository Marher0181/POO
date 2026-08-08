/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.marher.poo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author m4
 */
public class Poo {


    public static void main(String[] args) {
        billetera billeteraAna = new billetera("Ana", 500.0);
        billetera billeteraLuis = new billetera("Luis", 300.0);
 
        List<metodoPago> carrito = new ArrayList<>();
        carrito.add(new pagoPayPal("Ana", billeteraAna, "ana@porfavorvuelve.com"));
        carrito.add(new pagoTarjeta("Luis", billeteraLuis, "4111111111111234"));
        carrito.add(new pagoTarjeta("Ana", billeteraAna, "5500000000000004"));
 
        double[] montos = {150.0, 80.0, 60.0};
 
        System.out.println("=== Iniciando cobro del carrito ===");
        for (int i = 0; i < carrito.size(); i++) {
            metodoPago metodo = carrito.get(i);
            metodo.procesarPago(montos[i]);
            System.out.println("-----");
        }
 
        try {
            carrito.get(0).procesarPago(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado No puede ser canchito: " + e.getMessage());
        }
    }

}
