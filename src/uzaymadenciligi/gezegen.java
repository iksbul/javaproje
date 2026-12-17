package uzaymadenciligi;

import java.util.Scanner;

public class gezegen {
    private String isim;
    private double mesafe;
    private String madenTuru;
    private double madenAgirligi;

    public gezegen(String isim, double mesafe, String madenTuru, double madenAgirligi) {
        this.isim = isim;
        this.mesafe = mesafe;
        this.madenTuru = madenTuru;
        this.madenAgirligi = madenAgirligi;
    }

    public String getIsim() {
        return isim;
    }

    public double getMesafe() {
        return mesafe;
    }

    public String getMadenTuru() {
        return madenTuru;
    }

    public double getMadenAgirligi() {
        return madenAgirligi;
    }

    public static void görevBaslat(gezegen[] gezegenler, uzayIstasyon uzayIstasyon, Scanner sc){
        if(uzayIstasyon.getAracSayisi()<=0){
            System.out.println("Görev yapacak araç yok!");
            return;
        }
        for(int i =0;i<gezegenler.length;i++){
            System.out.println("Göreve göndermek için geminizi seçin.\n");
            uzayIstasyon.aracGoruntule();
            int secim = sc.nextInt();
            uzayIstasyon.getAraclar()[secim].setGorevdeMi(true);

            System.out.println("Hangi gezegene göndermek istersiniz.\n");
            for(int j=0;j<gezegenler.length;j++){
                System.out.println(gezegenler[secim].getIsim() +"-> " +
                        "Maden türü:"+ gezegenler[secim].getMadenTuru()+" " +
                        "Mesafe: "+ gezegenler[secim].getMesafe());
            }
            int gezegenSecim = sc.nextInt();

        }

    }


}
