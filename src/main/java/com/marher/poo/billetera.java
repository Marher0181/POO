/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.marher.poo;

/**
 *
 * @author m4
 */
public class billetera {
    private final String titular;
    private double saldo;

    public billetera(String titular, double saldo) {
        if (titular == null || titular.isBlank()){
            throw new IllegalArgumentException("El titular no puede estar vacio, buena onda canche");
        }
        
        if (saldo < 0){
            throw new IllegalArgumentException("El saldo no puede ser menor a cero, buena onda canchito"); 
        }
        
        this.titular = titular;
        this.saldo = saldo;
    }
    
    public void debitar(double monto){
        if (monto < 0){
            throw new IllegalArgumentException("El monto no puede ser mayor a cero blondie");
        }
        
        double montoFinal = aplicarDescuento(monto);
        
        if(montoFinal > saldo){
            throw new IllegalArgumentException("Mucho descuento canchito");            
        }
        
    }
    
    private double aplicarDescuento(double monto){
        if(monto > 100){
            
            return monto * 0.95;
            
        }
        return monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    
    
}
