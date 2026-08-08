/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.marher.poo;

/**
 *
 * @author m4
 */
public abstract class pagoElectronico implements metodoPago {
    protected final String titular;
    protected final billetera billetera;

    public pagoElectronico(String titular, billetera billetera) {
        
        if(titular == null || titular.isBlank()){
            throw new IllegalArgumentException("No puede ir vacio blondie");
        }
        
        if(billetera == null){
            throw new IllegalArgumentException("No puede ir vacio la billetera blondie");  
        }
        
        this.titular = titular;
        this.billetera = billetera;
        
    }
    
    protected void validarMonto(double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("Debe ser mayor a 0");
        }
    }
    
    
}
