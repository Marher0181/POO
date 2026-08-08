/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.marher.poo;

/**
 *
 * @author m4
 */
public class pagoPayPal extends pagoElectronico {

    private final String email;

    public pagoPayPal(String titular, billetera billetera, String email) {
        super(titular, billetera);
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email de PayPal inválido");
        }
        this.email = email;
    }

    @Override
    public void procesarPago(double monto) {
        validarMonto(monto);
        System.out.println("Procesando pago vía PayPal (" + email + ") para " + titular + "...");
        billetera.debitar(monto);
        System.out.printf("Pago de Q%.2f realizado con PayPal. Saldo restante: Q%.2f%n",
                monto, billetera.getSaldo());
    }
}