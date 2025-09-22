package baitap;

import java.util.Scanner;

public class Baitap {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mã sản phẩm: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá gốc: ");
        double price = sc.nextDouble();

        System.out.print("Nhập % giảm giá: ");
        double discount = sc.nextDouble();
        
        Product product = new Product(id, name, price, discount);
        
        System.out.println("--- Thông tin sản phẩm ---");
        System.out.println("Mã: " + product.getId());
        System.out.println("Tên: " + product.getName());
        System.out.println("Giá gốc: " + product.getPrice());
        System.out.println("Giảm giá: " + product.getDiscount() + "%");
        System.out.println("Giá sau giảm: " + product.getFinalPrice());
        
        Product.storeInfo();
    }
    
}
