package com.cart.visitor;

import java.util.ArrayList;
import java.util.List;

interface ItemVisitor {
    void visit(Book book);
    void visit(Electronics electronics);
    void visit(Clothes clothes);
}

interface CartItem {
    int getQuantity();
    void accept(ItemVisitor visitor);
}

class Book implements CartItem {
    private String title;
    private double price;
    private int quantity;

    public Book(String title, double price, int quantity) {
        this.title = title; this.price = price; this.quantity = quantity;
    }
    public String getTitle() {
        return title;
    }
    public double getPrice() {
        return price;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void accept(ItemVisitor visitor) {
        visitor.visit(this);
    }
}

class Electronics implements CartItem {
    private String model;
    private double price;
    private int quantity;

    public Electronics(String model, double price, int quantity) {
        this.model = model; this.price = price; this.quantity = quantity;
    }
    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void accept(ItemVisitor visitor) {
        visitor.visit(this);
    }
}

class Clothes implements CartItem {
    private String type;
    private double price;
    private int quantity;
    private String size;

    public Clothes(String type, double price, int quantity, String size) {
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.size = size;
    }
    public String getType() {
        return type;
    }
    public double getPrice() {
        return price;
    }
    public String getSize() {
        return size;
    }

    @Override
    public int getQuantity() { return quantity; }
    @Override
    public void accept(ItemVisitor visitor) { visitor.visit(this); }
}

class PriceCalculatorVisitor implements ItemVisitor {
    private double totalPrice = 0;
    @Override
    public void visit(Book book) {
        totalPrice += book.getPrice() * book.getQuantity();
    }
    @Override
    public void visit(Electronics electronics) {
        totalPrice += electronics.getPrice() * electronics.getQuantity();
    }
    @Override
    public void visit(Clothes clothes) {
        totalPrice += clothes.getPrice() * clothes.getQuantity();
    }
    public double getTotalPrice() {
        return totalPrice;
    }
}

class DetailsPrinterVisitor implements ItemVisitor {
    @Override
    public void visit(Book book) {
        System.out.printf("  Item: Book, Title: %s, Price: Rs.%.2f, Quantity: %d\n", book.getTitle(), book.getPrice(), book.getQuantity());
    }
    @Override
    public void visit(Electronics electronics) {
        System.out.printf("  Item: Electronics, Model: %s, Price: Rs.%.2f, Quantity: %d\n", electronics.getModel(), electronics.getPrice(), electronics.getQuantity());
    }
    @Override
    public void visit(Clothes clothes) {
        System.out.printf("  Item: Clothes, Type: %s, Size: %s, Price: Rs.%.2f, Quantity: %d\n", clothes.getType(), clothes.getSize(), clothes.getPrice(), clothes.getQuantity());
    }
}

class DiscountVisitor implements ItemVisitor {
    private double totalDiscount = 0;
    @Override
    public void visit(Book book) {
        totalDiscount += (book.getPrice() * book.getQuantity()) * 0.10;
    }
    @Override
    public void visit(Electronics electronics) {
        totalDiscount += 500.00 * electronics.getQuantity();
    }
    @Override
    public void visit(Clothes clothes) {
        totalDiscount += (clothes.getPrice() * clothes.getQuantity()) * 0.20;
    }
    public double getTotalDiscount() {
        return totalDiscount;
    }
}

public class ShoppingCartApp {
    public static void main(String[] args) {
        List<CartItem> items = new ArrayList<>();
        items.add(new Book("JIAT Design Patterns", 1500.00, 2));
        items.add(new Electronics("Wireless HP Mouse", 4500.00, 1));
        items.add(new Clothes("UFC T-Shirt", 2000.00, 3, "L"));

        System.out.println("Item Details -");
        ItemVisitor detailsPrinter = new DetailsPrinterVisitor();
        for (CartItem item : items) {
            item.accept(detailsPrinter);
        }

        PriceCalculatorVisitor priceCalculator = new PriceCalculatorVisitor();
        for (CartItem item : items) {
            item.accept(priceCalculator);
        }
        double originalPrice = priceCalculator.getTotalPrice();
        System.out.printf("\nOriginal Total Price: Rs.%.2f\n", originalPrice);

        DiscountVisitor discountCalculator = new DiscountVisitor();
        for (CartItem item : items) {
            item.accept(discountCalculator);
        }
        double totalDiscount = discountCalculator.getTotalDiscount();
        System.out.printf("Total Discount: Rs.%.2f\n", totalDiscount);

        double finalPrice = originalPrice - totalDiscount;
        System.out.printf("Final Price after Discount: Rs.%.2f\n", finalPrice);
    }
}