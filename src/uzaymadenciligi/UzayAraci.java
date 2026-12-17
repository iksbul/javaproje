package uzaymadenciligi;

public class UzayAraci {
    private String Model;
    private String Ad;
    private double DepoKapasitesi;
    private double MadenMiktari = 0;
    private double YakitMiktari;
    private double YakitKapasitesi;

    private double Hiz;
    private boolean GorevdeMi = false;



    public UzayAraci(String model, String ad, double depoKapasitesi, double yakitMiktari, double hiz, boolean gorevdeMi,double yakitKapasitesi) {
        Model = model;
        Ad = ad;
        DepoKapasitesi = depoKapasitesi;
        YakitMiktari = yakitMiktari;
        Hiz = hiz;
        GorevdeMi = gorevdeMi;
        YakitKapasitesi = yakitKapasitesi;
    }

    public String GetAd() {
        return Ad;
    }

    public String GetModel() {
        return Model;
    }

    public boolean GetGorevdeMi() {
        return GorevdeMi;
    }

    public double GetDepoKapasitesi() {
        return DepoKapasitesi;
    }

    public double GetMadenMiktari() {
        return MadenMiktari;
    }

    public double GetYakitMiktari() {
        return YakitMiktari;
    }

    public double GetYakitKapasitesi() {
        return YakitKapasitesi;
    }

    public boolean SetAd(String Ad) {
        if (Ad == null || Ad.isBlank()) {
            return false;
        }
        this.Ad = Ad;
        return true;
    }

    public void SetModel(String Model) {
        this.Model = Model;
    }

    public void SetGorevdeMi(boolean GorevdeMi) {
        this.GorevdeMi = GorevdeMi;
    }

    public boolean SetYakitMiktari(double EklenenYakitMiktari) {
        if (EklenenYakitMiktari < 0 || EklenenYakitMiktari > YakitKapasitesi - YakitMiktari) {
            return false;
        }
        this.YakitMiktari += EklenenYakitMiktari;
        return true;
    }

    public static void Goruntule() {

    }
}