import java.util.Scanner;

public class ucak_bileti {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mesafe, yas, tip;
        double normalTutar, yasIndirimi = 0, indirimliTutar, tipIndirimi, toplamTutar;
        boolean isEntryValid = false;


        while (!isEntryValid) {


            System.out.print("Mesafeyi giriniz: ");
            mesafe = input.nextInt();
            System.out.print("Yaşınızı giriniz: ");
            yas = input.nextInt();
            System.out.print("Tipi giriniz (1 veya 2): ");
            tip = input.nextInt();


            if (mesafe > 0 && yas > 0 && (tip == 1 || tip == 2)) {

                normalTutar = mesafe * 0.10;

                if (yas < 12) {
                    yasIndirimi = normalTutar * 0.50;
                } else if (yas >= 12 && yas <= 24) {
                    yasIndirimi = normalTutar * 0.10;
                } else if (yas > 65) {
                    yasIndirimi = normalTutar * 0.30;
                } else {
                    yasIndirimi = 0;
                }

                indirimliTutar = normalTutar - yasIndirimi;

                if (tip == 2) {
                    tipIndirimi = indirimliTutar * 0.20;
                    toplamTutar = (indirimliTutar - tipIndirimi) * 2;
                    System.out.println("Toplam Tutar : " + toplamTutar + " TL");
                } else {
                    System.out.println("Toplam Tutar : " + indirimliTutar + " TL");
                }


                isEntryValid = true;

            } else {

                System.out.println("Hatalı Veri Girdiniz ! Lütfen tekrar deneyin.");


            }
        }
    }
}
