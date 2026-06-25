package com.mycompany.tugaspbo01;

import AkademiK.MataKuliah;

public class Main {
    public static void main(String[] args) {
        
        Mahasiswa mhs = new Mahasiswa("2410010197", "Jhon Hartman Benigno Tambun", 3.85, 4);
        
        MataKuliah mk = new MataKuliah("IF201", "Pemrograman Berorientasi Objek");

        mhs.tampilkanData();
        System.out.println(); 
        mk.tampilkanData();
    }
}