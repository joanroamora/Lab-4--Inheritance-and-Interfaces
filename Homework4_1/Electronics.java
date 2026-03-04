package Homework4_1;

public class Electronics extends Product{
    int warranty;
    double warrantyCost;

    public Electronics(String productName, double price, int warranty, double warrantyCost){
        super(productName,price);
        this.warranty=warranty;
        this.warrantyCost=warrantyCost;
    }

    @Override
    public double getPrice() {
        return price+warranty;
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + " Product Name:" + productName + " Price:" + price + " Warranty: " + warranty + " Warranty Cost : " +  warrantyCost;
    }
}
