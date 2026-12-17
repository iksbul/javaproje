package uzaymadenciligi;

import java.util.Scanner;

public class Arayuz {
    public static void ui(UzayIstasyon uzayistasyon1,UzayAraci uzayAraci){

        Scanner sc = new Scanner(System.in);

        int secim = -1;

        while(secim!=8){
            System.out.println("-UZAY MADENCİLİĞİ PANELİ-" +
                    "\n 1-)Araçları görüntüle."+
                    "\n 2-)Depoyu görüntüle."+
                    "\n 3-)Maden görevi başlat."+
                    "\n 4-)Yeni araç ekle."+
                    "\n 5-)Yakıt satın al."+
                    "\n 6-)Gezegenleri görüntüle."+
                    "\n 7-)Maden sat."+
                    "\n 8-)Çıkış yap.");

            secim = sc.nextInt();

            switch (secim){

                case 1: System.out.println("Araçlar görüntüleniyor!");
                    uzayistasyon1.AracGoruntule();
                    uzayistasyon1.AracSecimiVeIslemMenusu(sc);
                    break;

                case 2: System.out.println("Depo görüntüleniyor!");
                    break;

                case 3: System.out.println("Yeni maden görevi başlatın!");

                    break;

                case 4: System.out.println("Yeni araç ekleyin!");
                    uzayistasyon1.AracEkle();
                    break;

                case 5: System.out.println("Yakıt satın alın!");
                    uzayAraci.SetYakitMiktari(sc.nextDouble());
                    break;

                case 6: System.out.println("Gezegenler görüntüleniyor!");
                    break;

                case 7: System.out.println("Maden satın!");
                    break;

                default: System.out.println("Geçersiz İşlem!");
                    break;
            }
        }
    }

}

