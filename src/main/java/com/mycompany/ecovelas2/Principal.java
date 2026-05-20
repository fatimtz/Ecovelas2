/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecovelas2;

/**
 *
 * @author Fati
 */
public class Principal {

    public static void main(String[] args) {

        Ecovelas2 a = new Ecovelas2();

        a.fabricar();
        a.vender();


        System.out.println("-------");

        VelaVainilla m = new VelaVainilla();

        m.fabricar();
        m.vender();
    }
}
