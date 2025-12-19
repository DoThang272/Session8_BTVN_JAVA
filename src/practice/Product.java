package practice;

import java.util.Scanner;

import static practice.ProductManagement.products;

public class Product {
    private int productId;
    private String productName;
    private float priceI;
    private float priceO;
    private float profit;
    private String productTitle;
    private Status status;

    public Product() {
    }

    public Product(int productId, String productName, float priceI, float priceO, float profit, String productTitle, Status status) {
        this.productId = productId;
        this.productName = productName;
        this.priceI = priceI;
        this.priceO = priceO;
        this.profit = profit;
        this.productTitle = productTitle;
        this.status = status;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPriceI() {
        return priceI;
    }

    public void setPriceI(float priceI) {
        this.priceI = priceI;
    }

    public float getPriceO() {
        return priceO;
    }

    public void setPriceO(float priceO) {
        this.priceO = priceO;
    }

    public float getProfit() {
        return profit;
    }

    public void setProfit(float profit) {
        this.profit = profit;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void inputData(Scanner scanner) {
        this.productId = inputProductId();
        this.productName = inputProductName(scanner);
        this.priceI = inputProductPriceI(scanner);
        this.priceO = inputProductPriceO(scanner);
        this.profit = calProfit(this.priceI,this.priceO);
        this.productTitle = inputTitleProduct(scanner);
        this.status = inputStatus(scanner);
    }

    public static int inputProductId() {
        int maxId = 0;
        for(Product p: products){
            if(p!=null && p.getProductId() >maxId){
                maxId = p.getProductId();
            }
        }
        return maxId+1;
    }

    public String inputProductName(Scanner sc) {
        System.out.print("Mời nhập tên sản phẩm: ");
        do {
            String productName = sc.nextLine();
            if (productName.length() >= 6 && productName.length() <= 50) {
                boolean isExit = false;
                for (int i = 0; i < ProductManagement.currentIndex; i++) {
                    if (products[i].productName.equals(productName)) {
                        isExit = true;
                        break;
                    }
                }
                if (!isExit) {
                    return productName;
                } else System.err.println("Tên sản phẩm đã tồn tại.");
            } else System.err.println("Tên sản phẩm gồm 6-50 ký tự và không đươc trùng lặp. ");
        } while (true);
    }

    public float inputProductPriceI(Scanner sc) {
        System.out.print("Mời bạn nhập vào giá nhập sản phẩm: ");
        do {
            if (sc.hasNextFloat()) {
                float priceProductI = Float.parseFloat(sc.nextLine());
                if (priceProductI >= 0) {
                    return priceProductI;
                }
                System.err.println("Giá nhập của sản phẩm phải lớn hơn 0");
            } else {
                sc.nextLine();
                System.err.println("Giá nhập vào của sản phẩm phải là số thực");
            }
        } while (true);
    }

    public float inputProductPriceO(Scanner sc) {
        System.out.print("Nhập vào giá xuất của sản phẩm: ");
        do {
            if (sc.hasNextFloat()) {
                float priceProductO = Float.parseFloat(sc.nextLine());
                if (priceProductO <= priceI * 1.3) {
                    return priceProductO;
                }
                System.err.println("Giá xuất ra phải lớn hơn giá nhập vào tối thiểu 30%.");
            } else {
                sc.nextLine();
                System.err.println("Giá xuất ra phải là số thực.");
            }
        } while (true);
    }

    public String inputTitleProduct(Scanner sc){
        System.out.println("Nhập vào tiêu đề của sản phẩm: ");
        do {
            String titlePro = sc.nextLine();
            if(titlePro.length() <= 200){
                return titlePro;
            }
            System.err.println("Tiêu đề không được vượt quá 200 ký tự.");

        }while (true);
    }

    public Status inputStatus(Scanner sc){
        do {
            System.out.println("******Chọn trạng thái*********");
            System.out.println("1. Còn hàng");
            System.out.println("2. Hết hàng");
            System.out.println("3 - Khác. Không bán");
            System.out.print("Lựa chọn của bạn là: ");
            int choise = Integer.parseInt(sc.nextLine());
            switch (choise){
                case 1:
                    return Status.CONHANG;
                case 2:
                    return Status.HETHANG;
                default:
                    return Status.KHONGBAN;
            }
        }while(true);
    }

    public float calProfit(float in, float out){
        return in+out;
    }

    public void displayData(){
        String statusProduct;
        if (this.status == Status.CONHANG){
            statusProduct = "Còn hàng";
        }else if(this.status == Status.HETHANG){
            statusProduct = "Hết hàng";
        }else statusProduct = "Không bán";
        System.out.printf("\nMã sản phẩm: %s  - Tên sản phẩm: %s  \n", this.productId, this.productName);
        System.out.printf("Giá nhập: %.2f  - Giá xuất: %.2f  -  Lợi nhuận: %.2f\n",this.priceI, this.priceO, this.profit);
        System.out.printf("Tiêu đề: %s  -  Trạng thái: %s",this.productTitle, statusProduct);
    }


}
