
package uzaymadenciligi;

public abstract class uzayAraci {

    private final String model;
    private final String ad;
    private final double depoKapasitesi;
    private double madenMiktari = 0;
    private double yakitMiktari = 0;
    private final double yakitKapasitesi;
    private final double hiz;
    private boolean gorevdeMi;

    public uzayAraci(String model, String ad, double depoKapasitesi,
                     double yakitMiktari, double hiz, boolean gorevdeMi,
                     double yakitKapasitesi) {

        this.model = model;
        this.ad = ad;
        this.depoKapasitesi = depoKapasitesi;
        this.yakitMiktari = yakitMiktari;
        this.hiz = hiz;
        this.gorevdeMi = gorevdeMi;
        this.yakitKapasitesi = yakitKapasitesi;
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

    public double getYakitMiktari() {
        return yakitMiktari;
    }

    public double getYakitKapasitesi() {
        return yakitKapasitesi;
    }

    public void setMadenMiktari(double madenMiktari) {
        this.madenMiktari = madenMiktari;
    }

    public void setGorevdeMi(boolean gorevdeMi) {
        this.gorevdeMi = gorevdeMi;
    }

    public boolean madenEkle(double miktar) {
        if (madenMiktari + miktar > depoKapasitesi || miktar < 0) {
            return false;
        }

        madenMiktari += miktar;
        return true;
    }

    public boolean setYakitMiktari(double eklenenYakitMiktari) {
        if (eklenenYakitMiktari < 0 ||
                eklenenYakitMiktari > yakitKapasitesi - yakitMiktari) {
            return false;
        }

        yakitMiktari += eklenenYakitMiktari;
        return true;
    }

    public abstract void gorevYap();
}
