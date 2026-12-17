package uzaymadenciligi;

import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        uzayIstasyon uzayistasyon1 = new uzayIstasyon();
        uzayAraci uzayAraci1 = new uzayAraci();

        uzayAraci uzayAraci = null;
        Arayuz.ui(uzayistasyon1,uzayAraci);
    }
}
