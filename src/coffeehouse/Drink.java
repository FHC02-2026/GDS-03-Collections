package coffeehouse;

import java.util.Objects;

public class Drink {
    private double price;
    private String name;
    private int serialnumber;
    private boolean withMilk;
    private int sugarAmount;
    private String size; // small, medium, large
    private static int counter = 0;

    public Drink(String name, double price, boolean withMilk, int sugarAmount, String size) {
        this.price = price;
        this.name = name;
        this.withMilk = withMilk;
        this.sugarAmount = sugarAmount;
        this.size = size;

        counter++;
        serialnumber = counter;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Drink drink = (Drink) o;
        return Objects.equals(name, drink.name) && Objects.equals(size, drink.size);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size);
    }

    public String toString() {
        return "Drink{" +
                "price=" + price +
                ", name='" + name + '\'' +
                ", serialnumber=" + serialnumber +
                ", withMilk=" + withMilk +
                ", sugarAmount=" + sugarAmount +
                ", size='" + size + '\'' +
                '}';
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getSerialnumber() {
        return serialnumber;
    }

    public boolean isWithMilk() {
        return withMilk;
    }

    public int getSugarAmount() {
        return sugarAmount;
    }

    public String getSize() {
        return size;
    }

    public static int getCounter() {
        return counter;
    }




}
