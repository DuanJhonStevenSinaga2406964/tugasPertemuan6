/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latihanobjekdankelasdijava;

public class LatihanObjekdanKelasdiJava {

    public static void main(String[] args) {
        
        PersegiPanjang objectPersegiPanjang1 = new PersegiPanjang(1, 1);

        System.out.println("Luas Persegi Panjang dengan panjang " + objectPersegiPanjang1.getPanjang() + 
                " dan lebar " + objectPersegiPanjang1.getLebar() + " adalah " + objectPersegiPanjang1.getLuas());

        System.out.println("Keliling Persegi Panjang dengan panjang " + objectPersegiPanjang1.getPanjang() + 
                " dan lebar " + objectPersegiPanjang1.getLebar() + " adalah " + objectPersegiPanjang1.getKeliling());
        
        PersegiPanjang objectPersegiPanjang2 = new PersegiPanjang(30, 40);

        System.out.println("\nLuas Persegi Panjang dengan panjang " + objectPersegiPanjang2.getPanjang() + 
                " dan lebar " + objectPersegiPanjang2.getLebar() + " adalah " + objectPersegiPanjang2.getLuas());

        System.out.println("Keliling Persegi Panjang dengan panjang " + objectPersegiPanjang2.getPanjang() + 
                " dan lebar " + objectPersegiPanjang2.getLebar() + " adalah " + objectPersegiPanjang2.getKeliling());
        
        PersegiPanjang objectPersegiPanjang3 = new PersegiPanjang(25, 35);

        System.out.println("\nLuas Persegi Panjang dengan panjang " + objectPersegiPanjang3.getPanjang() + 
                " dan lebar " + objectPersegiPanjang2.getLebar() + " adalah " + objectPersegiPanjang3.getLuas());

        System.out.println("Keliling Persegi Panjang dengan panjang " + objectPersegiPanjang3.getPanjang() + 
                " dan lebar " + objectPersegiPanjang3.getLebar() + " adalah " + objectPersegiPanjang3.getKeliling());
    }
}
