package uzaymadenciligi;

public class tasimaGemisi extends uzayAraci {
    public tasimaGemisi(String model, String ad, double depoKapasitesi,
                       double yakitMiktari, double hiz, boolean gorevdeMi,
                       double yakitKapasitesi) {

        super(model, ad, depoKapasitesi, yakitMiktari,
                hiz, gorevdeMi, yakitKapasitesi);
    }

    @Override
    public void gorevYap() {
        System.out.println(getAd() + " maden çıkarma görevine başladı.");
        setGorevdeMi(true);
    }
}
