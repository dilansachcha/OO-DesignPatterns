package restaurantmenucomposite;

import java.util.ArrayList;
import java.util.List;

interface MenuComponent {
    String getName();
    double getPrice();
    void print(String indent);
}

class MenuItem implements MenuComponent {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void print(String indent) {
        System.out.println(indent + "- " + name + " (Rs." + price + ")");
    }
}

class Menu implements MenuComponent {
    private String name;
    private List<MenuComponent> items = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(MenuComponent component) {
        items.add(component);
    }

    public void remove(MenuComponent component) {
        items.remove(component);
    }//for further dev

    public String getName() {
        return name;
    }

    public double getPrice() {
        double total = 0;
        for (MenuComponent item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void print(String indent) {
        System.out.println(indent + "+ " + name + " (Total: Rs." + getPrice() + ")");
        for (MenuComponent item : items) {
            item.print(indent + "  ");
        }
    }
}

public class RestaurantMenu {
    public static void main(String[] args) {
        MenuComponent pizza = new MenuItem("Pizza", 1200);
        MenuComponent burger = new MenuItem("Burger", 900);
        MenuComponent drink = new MenuItem("Drink", 250);
        MenuComponent iceCream = new MenuItem("Ice Cream", 300);
        MenuComponent cake = new MenuItem("Cake", 450);

        Menu lunchMenu = new Menu("Lunch Menu");
        lunchMenu.add(pizza);
        lunchMenu.add(burger);

        Menu dessertMenu = new Menu("Dessert Menu");
        dessertMenu.add(iceCream);
        dessertMenu.add(cake);

        Menu mainMenu = new Menu("Main Menu");
        mainMenu.add(lunchMenu);
        mainMenu.add(drink);
        mainMenu.add(dessertMenu);

        //entire menu
        mainMenu.print("");

        //total cost
        System.out.println("Total Order Cost: Rs." + mainMenu.getPrice());
    }
}
