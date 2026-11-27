package a14_08_tax2;
public class Tax {
    public static final float TAX = 21.0f;
    
    public static float tax(float price){
        return price * TAX / 100;
    }
    public static float priceWithTax(float price){
        return price + tax(price);
    }
    public static float getTaxFromPrice(float price){
        return price * TAX / (100 + TAX);
    }
}
