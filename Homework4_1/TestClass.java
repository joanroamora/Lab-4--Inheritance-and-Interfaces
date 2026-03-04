package Homework4_1;

public class TestClass {
    public static void main(String[] args) {
        Product pr = new Clothing("Jeans", 34.23, "Levis", 25);
        Product pc = new Electronics("Tablet", 231, 12, 55);
        Product pf = new Furniture("Chair", 57, "wood", 30);
        Product pg = new Clothing("Shoes", 120, "Adidas", 10);
        Product pl = new Electronics("MacBook", 550, 6, 67.9);


        Product [] prArr = {pr,pc,pf,pg,pl};

        for (Product p: prArr){
            System.out.println(p.toString());
        }

        System.out.println("Total price for our products:  "+ sumProducts(prArr));
        System.out.println("Total price for our products:  "+ sumProducts(null));
    }

    public static double sumProducts(Product[] col) {
        if(col == null){
            throw new NullPointerException(" Product is absent, please check!!!");
        }

        double sum = 0.0;
        for (Product p: col){
            sum = sum + p.getPrice();
        }
        return sum;
    }

}
