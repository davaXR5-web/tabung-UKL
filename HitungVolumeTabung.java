import java.util.Scanner;
import javax.management.ConstructorParameters;

public class HitungVolumeTabung {
    public static final double PI = Math.PI; 
    /**
     * @param jariJari
     * @param tinggi
     * @return
     */
    public static double hitungVolume(double jariJari, double tinggi) {
        double luasAlas = PI * jariJari * jariJari;
        double volume = luasAlas * tinggi;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        System.out.println("menghiyung volume tabung");
        System.out.print("Masukkan jari-jari tabung berdasarkan (CM): ");
        double r = input.nextDouble();
        System.out.print("Masukkan tinggi tabung berdasarkan (CM): ");
        double t = input.nextDouble();
        double hasilVolume = hitungVolume(r, t);
        System.out.printf("Jari-jari (r) = %.2f %s\n", r, "CM");
        System.out.printf("Tinggi (t) = %.2f %s\n", t, "CM");
        System.out.printf("Volume Tabung = Pi * %.2f^2 * %.2f\n", r, t);
        System.out.printf("Volume Tabung adalah: %.4f %s\n", hasilVolume, "CM^3");
        input.close();
    }
}