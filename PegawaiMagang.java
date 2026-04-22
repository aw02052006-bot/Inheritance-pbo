/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas09;

/**
 *
 * @author VanZ
 */
public class PegawaiMagang extends PegawaiKontrak {
    double uangMakan;

    void hitungGaji() {
        gaji = gaji + bonus + uangMakan;
    }
}