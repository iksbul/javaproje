package uzaymadenciligi;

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

    public static void görevBaslat(gezegen[] gezegenler,uzayIstasyon uzayIstasyon,uzayAraci uzayAraci){
        if(arac)
        for(int i =0;i<gezegenler.length;i++){
            System.out.println("Göreve göndermek için geminizi seçin.\n");
            uzayIstasyon.aracGoruntule();
        }

    }

}
