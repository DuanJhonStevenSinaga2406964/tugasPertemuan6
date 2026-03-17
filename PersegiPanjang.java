/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.latihanobjekdankelasdijava;

/**
 *
 * @author Dell
 */
public class PersegiPanjang {

    // atribut
    int panjang;
    int lebar;

    // constructor tanpa parameter
    public PersegiPanjang() {
    }

    // constructor dengan parameter
    public PersegiPanjang(int panjangBaru, int lebarBaru) {
        this.panjang = panjangBaru;
        this.lebar = lebarBaru;
    }

    // method menghitung luas
    public int getLuas() {
        return panjang * lebar;
    }

    // method menghitung keliling
    public int getKeliling() {
        return 2 * (panjang + lebar);
    }

    // getter panjang
    public int getPanjang() {
        return panjang;
    }

    // getter lebar
    public int getLebar() {
        return lebar;
    }

    // setter panjang
    public void setPanjang(int panjangBaru) {
        this.panjang = panjangBaru;
    }

    // setter lebar
    public void setLebar(int lebarBaru) {
        this.lebar = lebarBaru;
    }
}
