package uzaymadenciligi;

public class uzayAraci {
    private String model;
    private String ad;
    private double depoKapasitesi;
    private double madenMiktari = 0;
    private static double yakitMiktari = 0;
    private double yakitKapasitesi;


    private double hiz;
    private boolean gorevdeMi = false;



    public uzayAraci(String model, String ad, double depoKapasitesi, double yakitMiktari, double hiz, boolean gorevdeMi,double yakitKapasitesi) {
        this.model = model;
        this.ad = ad;
        this.depoKapasitesi = depoKapasitesi;
        this.yakitMiktari = yakitMiktari;
        this.hiz = hiz;
        this.gorevdeMi = gorevdeMi;
        this.yakitKapasitesi = yakitKapasitesi;
    }

    public uzayAraci() {

    }

    public double getHiz() {
        return hiz;
    }

    public String getAd() {
        return ad;
    }

    public String getModel() {
        return model;
    }

    public boolean getGorevdeMi() {
        return gorevdeMi;
    }

    public double getDepoKapasitesi() {
        return depoKapasitesi;
    }

    public double getMadenMiktari() {
        return madenMiktari;
    }

    public  double getYakitMiktari() {
        return yakitMiktari;
    }

    public double getYakitKapasitesi() {
        return yakitKapasitesi;
    }

    public boolean setAd(String ad) {
        if (ad == null || ad.isBlank()) {
            return false;
        }
        this.ad = ad;
        return true;
    }

    public void setMadenMiktari(double madenMiktari) {
        this.madenMiktari = madenMiktari;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setGorevdeMi(boolean gorevdeMi) {
        this.gorevdeMi = gorevdeMi;
    }

    public boolean madenEkle(double miktar) {
        if (madenMiktari + miktar > depoKapasitesi) {
            return false;
        }

        madenMiktari += miktar;
        return true;
    }
    public boolean setYakitMiktari(double EklenenYakitMiktari) {
        if (EklenenYakitMiktari < 0 || EklenenYakitMiktari > yakitKapasitesi - yakitMiktari) {
            return false;
        }
        yakitMiktari += EklenenYakitMiktari;
        return true;
    }

    public static void goruntule() {

    }
}