/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecovelas2;

/**
 *
 * @author Fati
 */
public class VelaVainilla implements Fabricable, vendible {

    @Override
    public void fabricar() {
        System.out.println("Se fabricaron 60 velas de vainilla");
    }

    @Override
    public void vender() {
        System.out.println("Se vendieron 3 velas de vainilla");
    }
}