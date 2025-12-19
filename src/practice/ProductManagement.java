package practice;

import java.util.Scanner;

public class ProductManagement {
//    public static Product products = new Product();
    public static Product[] products = new Product[100];
    public static int currentIndex = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        inputDa(sc);
        displayDa();
    }
    public static void inputDa(Scanner sc){
        products[currentIndex] = new Product();
        products[currentIndex].inputData(sc);
        currentIndex++;
    }
    public static void displayDa(){
        for (int i = 0; i < currentIndex; i++) {
            products[i].displayData();
        }
    }
}
