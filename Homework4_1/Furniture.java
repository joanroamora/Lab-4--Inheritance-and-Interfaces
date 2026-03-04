package Homework4_1;

public class Furniture extends Product{
    String material;
    double shippingCost;

    public Furniture (String productName, double price, String material, double shippingCost){
        super(productName,price);
        this.material=material;
        this.shippingCost=shippingCost;
    }

    @Override
    public double getPrice() {
        return price+shippingCost;
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + " Product Name:" + productName + " Price:" + price + " Material: " + material + " Shipping Cost : " +  shippingCost;
    }
}
