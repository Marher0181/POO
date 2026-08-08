/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.marher.poo;

/**
 *
 * @author m4
 */
public class pagoTarjeta extends pagoElectronico {

    private final String numeroTarjeta;

    public pagoTarjeta(String titular, billetera billetera, String numeroTarjeta) {
        super(titular, billetera); 
        if (numeroTarjeta == null || numeroTarjeta.length() < 4) {
            throw new IllegalArgumentException("Número de tarjeta inválido");
        }
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago(double monto) {
        validarMonto(monto);
        String enmascarada = "**** **** **** " + numeroTarjeta.substring(numeroTarjeta.length() - 4);
        System.out.println("Procesando pago con Tarjeta (" + enmascarada + ") para " + titular + "...");
        billetera.debitar(monto);
        System.out.printf("Pago de Q%.2f realizado con Tarjeta. Saldo restante: Q%.2f%n",
                monto, billetera.getSaldo(), "Buena onda canchito");
    }
}