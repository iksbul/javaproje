package uzaymadenciligi;

import java.util.Scanner;

public class Arayuz {
    public static void ui(uzayIstasyon uzayistasyon1){

        gezegen[] gezegenler = uzayistasyon1.getGezegenler();
        Scanner sc = new Scanner(System.in);


        int secim = -1;

        while(secim!=7){
            System.out.println(
                    "\n-------------------------\n" +
                    "-UZAY MADENCİLİĞİ PANELİ-" +
                    "\n-------------------------\n" +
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
                    System.out.println("Depoda "+uzayistasyon1.getIstasyonDepo() +" ton maden bulunuyor.");
                    break;

                case 3: System.out.println("Yeni maden görevi başlatın!");
                    gezegen.görevBaslat(uzayistasyon1.getGezegenler(), uzayistasyon1,sc);
                    break;

                case 4: System.out.println("Yeni araç ekleyin!");

                    uzayistasyon1.aracEkle();
                    break;

                case 5: System.out.println("Gezegenler görüntüleniyor!");
                    System.out.println("Hangi gezegene göndermek istersiniz.\n");
                    for(int j=0;j<gezegenler.length;j++){
                        System.out.println(gezegenler[j].getIsim() +"-> " +
                                "Maden türü:"+ gezegenler[j].getMadenTuru()+" " +
                                "Mesafe: "+ gezegenler[j].getMesafe());
                    }
                    break;

                case 6: System.out.println("Maden satın!");
                    break;

                default: System.out.println("Geçersiz İşlem!");
                    break;
            }
        }
    }

}

