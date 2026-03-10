/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg123240106_kuiss;


/**
 *
 * @author Lab Informatika
 */
public class Main {

    public static void main(String[] args) {
        try {
            KelasReguler reguler = new KelasReguler(89);
            Kelasbeasiswa beasiswa = new Kelasbeasiswa(89);
            
            System.out.println("-------------");
            System.out.println("Kelas Reguler");
            System.out.println("-----------------");
            reguler.tampilkanMahasiswa("Andi");
            try {
                System.out.println("Nilai");
                reguler.InputNilai(50);
            } catch (InvalidInput i) {
                System.out.println("Error : " + i.getMessage());
            }
            
            System.out.println(     "-------------");
            System.out.println("Kelas Beasiswa");
            System.out.println("-----------------");
            beasiswa.tampilkanMahasiswa("Nur");
            try {
                System.out.println("Nilai");
                beasiswa.InputNilai(70);
            } catch (InvalidInput i) {
                System.out.println("Error : " + i.getMessage());
            }
        
            
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("sistem nilai kelas");
        }
    }
    
}
