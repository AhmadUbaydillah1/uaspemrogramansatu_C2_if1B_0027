
import java.util.Scanner;

public class rental {
    Scanner scan = new Scanner(System. in);

    String[] nama = new String[2];
    String[] transportasi = {"motor", "mobil", "minibus"};
    int[] hariSewa = new int[2];
    boolean dataAda = true;

    public void inputData(){
        for (int i = 0; i < 2; i++) {
            System.out.print("masukan nama: ");
            nama[i] = scan.nextLine();
            System.out.print("pilih transportasi: ");
            transportasi[i] = scan.nextLine();
            System.out.print("masukan jumlah hari sewa: ");
            hariSewa[i] = scan.nextInt();
            scan.nextLine();

        dataAda = false;
        }
    }

    public void  hitungData(){

    }

    public void ringkasan(){

    }

    public void keluar(){
        System.out.println("anda keluar!");
    }

    public static void main(String[] args) {
        rental obj = new rental();
        String kondisi;

    do {
        System.out.println("== Pilihan Menu ==");
        System.out.println("1. Sewa Kendaraan");
        System.out.println("2. Tampilkan data penyewaan");
        System.out.println("3. Tampilkan ringkasan");
        System.out.println("4. keluar");
        System.out.println("Masukan pilihan anda");
        int pilihan = obj.scan.nextInt();
        obj.scan.nextLine();

        switch (pilihan) {
            case 1:
                obj.inputData();
                break;
            case 2:
                if (obj.dataAda == true) {
                    System.out.println("anda belum input data");
                }else{
                    obj.hitungData();
                }
                break;
            case 3:
                
                break;
            case 4:
                obj.keluar();
                break;
        
            default:
                break;
        }
            System.out.println("apakah anda ingin kembali ke menu?");
            kondisi = obj.scan.nextLine();
        } while (kondisi.equals("ya"));

    }
}
