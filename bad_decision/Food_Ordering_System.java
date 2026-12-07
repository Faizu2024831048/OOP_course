class Restaurant {
    protected String name;
    protected double foodPrice;

    Restaurant(String name, double foodPrice) {
        this.name = name;
        this.foodPrice = foodPrice;
    }

    double getTaxRate() {
        return 0.10;
    }

    double calculateTax() {
        return foodPrice * getTaxRate();
    }

    double calculateTotalBill() {
        return foodPrice + calculateTax();
    }

    int estimateDeliveryTime() {
        return 40;
    }

    String getType() {
        return "Restaurant";
    }

    void printOrder() {
        System.out.println("Restaurant    : " + name + " (" + getType() + ")");
        System.out.printf("Food Price    : %.2f%n", foodPrice);
        System.out.printf("Tax (%.0f%%)     : %.2f%n", getTaxRate() * 100, calculateTax());
        System.out.printf("Total Bill    : %.2f%n", calculateTotalBill());
        System.out.println("Delivery Time : " + estimateDeliveryTime() + " mins");
        System.out.println("----------------------------------------");
    }
}

class FastFoodRestaurant extends Restaurant {

    FastFoodRestaurant(String name, double foodPrice) {
        super(name, foodPrice);
    }

    @Override
    double getTaxRate() {
        return 0.15;
    }

    @Override
    int estimateDeliveryTime() {
        return 20;
    }

    @Override
    String getType() {
        return "Fast Food";
    }
}

class FineDiningRestaurant extends Restaurant {

    FineDiningRestaurant(String name, double foodPrice) {
        super(name, foodPrice);
    }

    @Override
    int estimateDeliveryTime() {
        return 60;
    }

    @Override
    String getType() {
        return "Fine Dining";
    }
}

public class Food_Ordering_System {

    public static void main(String[] args) {
        Restaurant[] orders = {
                new Restaurant("Kacchi Bhai", 1000),
                new FastFoodRestaurant("Burger Point", 1000),
                new FineDiningRestaurant("The Royal Table", 1000)
        };

        System.out.println("========== ONLINE FOOD ORDERS ==========");
        for (Restaurant r : orders) {
            r.printOrder();
        }
    }
}
