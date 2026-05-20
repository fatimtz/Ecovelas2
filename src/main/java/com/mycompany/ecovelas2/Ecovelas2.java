/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecovelas2;

/**
 *
 * @author Fati
 */
public class Ecovelas2 implements vendible, Fabricable {

    @Override
    public void vender() {
        System.out.println("Se han vendido 20 velas");
    }

    @Override
    public void fabricar() {
        System.out.println("Se han fabricado 50 velas");
    }

}