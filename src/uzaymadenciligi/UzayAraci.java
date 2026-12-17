package uzaymadenciligi;

public class UzayAraci {
    private String model;
    private String ad;
    private double depoKapasitesi;
    private double madenMiktari = 0;
    private double yakitMiktari;
    private double yakitKapasitesi;

    private double hiz;
    private boolean gorevdeMi = false;



    public UzayAraci(String model, String ad, double depoKapasitesi, double yakitMiktari, double hiz, boolean gorevdeMi,double yakitKapasitesi) {
        model = model;
        ad = ad;
        depoKapasitesi = depoKapasitesi;
        yakitMiktari = yakitMiktari;
        hiz = hiz;
        gorevdeMi = gorevdeMi;
        yakitKapasitesi = yakitKapasitesi;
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

    public double getYakitMiktari() {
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

    public void setModel(String model) {
        this.model = model;
    }

    public void setGorevdeMi(boolean gorevdeMi) {
        this.gorevdeMi = gorevdeMi;
    }

    public boolean setYakitMiktari(double EklenenYakitMiktari) {
        if (EklenenYakitMiktari < 0 || EklenenYakitMiktari > yakitKapasitesi - yakitMiktari) {
            return false;
        }
        this.yakitMiktari += EklenenYakitMiktari;
        return true;
    }

    public static void goruntule() {

    }
}