/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240106_kuiss;

/**
 *
 * @author Lab Informatika
 */
public class Kelasbeasiswa extends Mahasiswa implements Aktivitas {
    private int nilaii;
    
    public Kelasbeasiswa(int nilaii){
    super();
    this.nilaii=nilaii;
    }
    
    public int getNilaii(){
        return  nilaii;
    }
    
    public void setNilaii(int nilaii){
        this.nilaii = nilaii;
    }
    
    @Override
    public void tampilkanMahasiswa(String nama){
        super.namaMahasiswa = nama;
        System.out.println("Nama Mahasiswa : " + super.namaMahasiswa);
    }
    
    @Override
    public void InputNilai(int nilai) throws InvalidInput {
        if (nilai < 0 || nilai > 100){
        throw new InvalidInput("Input Nilai tidak Valid" + nilai);
    }else{
            System.out.println("nilai Awal      : " + getNilaii());
            System.out.println("Nilai : " + nilai);
            setNilaii(getNilaii()+ nilai);
            System.out.println("Nilai akhir :    " + getNilaii());
        }
    }
    

    
}
