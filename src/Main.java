public class Main {
    public static void main(String[] args) {
        double itemPrice = 7.59;
        double TAX_PERCENT = 0.05;
        double totalSaleTax = 0.0;
        totalSaleTax = itemPrice * TAX_PERCENT;
        System.out.println("With the item costing " + itemPrice + " and the tax percent being " + TAX_PERCENT + ", the 5% sales tax ends up being " + totalSaleTax);
    }
}