package Homework4_1;

public class Clothing extends Product{
    String brand;
    double discountValue;

    public Clothing(String productName, double price, String brand, double discountValue){
        super(productName,price);
        this.brand = brand;
        this.discountValue = discountValue;
    }

    @Override
    public double getPrice (){
        return price - ((discountValue / 100)*price);
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + " Product Name:" + productName + " Price:" + price + " Brand: " + brand + " Discount Value: " +  discountValue;
    }

}
