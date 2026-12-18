package uzaymadenciligi;

import java.util.Scanner;

public class Arayuz {
    public static void ui(uzayIstasyon uzayistasyon1,uzayAraci uzayAraci){

        Scanner sc = new Scanner(System.in);

        int secim = -1;

        while(secim!=8){
            System.out.println(
                    "-------------------------\n" +
                    "-UZAY MADENCİLİĞİ PANELİ-" +
                    "-------------------------\n" +
                    "\n 1-)Araçları görüntüle."+
                    "\n 2-)Depoyu görüntüle."+
                    "\n 3-)Maden görevi başlat."+
                    "\n 4-)Yeni araç ekle."+
                    "\n 5-)Gezegenleri görüntüle."+
                    "\n 6-)Maden sat."+
                    "\n 7-)Çıkış yap.");

            secim = sc.nextInt();

            switch (secim){

                case 1: System.out.println("Araçlar görüntüleniyor!");
                    uzayistasyon1.aracGoruntule();
                    uzayistasyon1.aracSecimiVeIslemMenusu();
                    break;

                case 2: System.out.println("Depo görüntüleniyor!");
                    break;

                case 3: System.out.println("Yeni maden görevi başlatın!");
                    gezegen.görevBaslat(uzayistasyon1.getGezegenler(), uzayistasyon1,sc);
                    break;

                case 4: System.out.println("Yeni araç ekleyin!");
                    uzayistasyon1.aracEkle();
                    break;

                case 5: System.out.println("Gezegenler görüntüleniyor!");
                    break;

                case 6: System.out.println("Maden satın!");
                    break;

                default: System.out.println("Geçersiz İşlem!");
                    break;
            }
        }
    }

}

