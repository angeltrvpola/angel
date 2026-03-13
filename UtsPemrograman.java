 import java.util.Scanner;

class Matkul {

    String nama;
    int sks;
    String nilai;

    Matkul(String nama, int sks, String nilai){
        this.nama = nama;
        this.sks = sks;
        this.nilai = nilai;
    }

    double ubahNilai(){

        double bobot = 0;

        if(nilai.equalsIgnoreCase("A")){
            bobot = 4.0;
        } 
        else if(nilai.equalsIgnoreCase("A-")){
            bobot = 3.7;
        }
        else if(nilai.equalsIgnoreCase("B+")){
            bobot = 3.3;
        }
        else if(nilai.equalsIgnoreCase("B")){
            bobot = 3.0;
        }
        else if(nilai.equalsIgnoreCase("B-")){
            bobot = 2.7;
        }
        else if(nilai.equalsIgnoreCase("C+")){
            bobot = 2.3;
        }
        else if(nilai.equalsIgnoreCase("C")){
            bobot = 2.0;
        }
        else if(nilai.equalsIgnoreCase("D")){
            bobot = 1.0;
        }
        else if(nilai.equalsIgnoreCase("E")){
            bobot = 0.0;
        }

        return bobot;
    }

    double nilaiMutu(){
        return ubahNilai() * sks;
    }

}

public class UtsPemrograman {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung IPS ===");

        System.out.print("Jumlah Mata Kuliah : ");
        int jumlah = Integer.parseInt(input.nextLine());

        double totalMutu = 0;
        int totalSks = 0;

        for(int i=1; i<=jumlah; i++){

            System.out.println("\nMatakuliah ke-" + i);

            System.out.print("Nama Matkul : ");
            String nama = input.nextLine();

            System.out.print("SKS : ");
            int sks = Integer.parseInt(input.nextLine());

            System.out.print("Nilai Huruf : ");
            String nilai = input.nextLine();

            Matkul mk = new Matkul(nama, sks, nilai);

            totalMutu = totalMutu + mk.nilaiMutu();
            totalSks = totalSks + sks;
        }

        double ips = totalMutu / totalSks;

        System.out.println("\nTotal SKS : " + totalSks);
        System.out.println("IPS Semester : " + ips);
    }
}