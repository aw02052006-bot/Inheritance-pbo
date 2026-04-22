/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas09;

/**
 *
 * @author VanZ
 */
public class Main {
    public static void main(String[] args) {

        PegawaiTetap pt = new PegawaiTetap();
        pt.nama = "Budi";
        pt.gaji = 5000000;
        pt.tunjangan = 1000000;
        pt.hitungGaji();
        pt.tampilData();

        System.out.println();

        PegawaiKontrak pk = new PegawaiKontrak();
        pk.nama = "Andi";
        pk.gaji = 3000000;
        pk.bonus = 500000;
        pk.hitungGaji();
        pk.tampilData();

        System.out.println();

        PegawaiMagang pm = new PegawaiMagang();
        pm.nama = "Rina";
        pm.gaji = 2000000;
        pm.bonus = 200000;
        pm.uangMakan = 300000;
        pm.hitungGaji();
        pm.tampilData();
    }
}
