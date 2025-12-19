package btvn;

import java.util.Scanner;

public class CurrencyConverter {
    private static float rate;

    public static void setRate(float r) {
        CurrencyConverter.rate = r;
    }

    public static float toUSD(int vnd){
        return (vnd / rate);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CurrencyConverter.setRate(26330);
        System.out.print("Moi ban nhap tien viet muon doi: ");
        int vnd = Integer.parseInt(sc.nextLine());
        float usd1 =  toUSD(vnd);
        System.out.printf("USD: %.2f",usd1);

    }
}
