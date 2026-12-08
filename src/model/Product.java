package model;

public class Product {
    private String id;
    private String name;
    private String category;
    private int qty;
    private double price;
    private int minQty; // warn if we go down to this

    public Product(String id, String name, String category, int qty, double price, int minQty) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.qty = qty;
        this.price = price;
        this.minQty = minQty;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getPrice() {
        return price;
    }

    public int getMinQty() {
        return minQty;
    }

    public boolean lowStock() {
        return qty <= minQty;
    }

    public double lineTotal() {
        return qty * price;
    }

    // commas in names would break the csv so just strip them
    public String toCsv() {
        String n = name.replace(",", " ");
        String c = category.replace(",", " ");
        return id + "," + n + "," + c + "," + qty + "," + price + "," + minQty;
    }

    public static Product fromCsv(String line) {
        String[] p = line.split(",");
        if (p.length < 6) {
            return null;
        }
        return new Product(
                p[0].trim(),
                p[1].trim(),
                p[2].trim(),
                Integer.parseInt(p[3].trim()),
                Double.parseDouble(p[4].trim()),
                Integer.parseInt(p[5].trim())
        );
    }

    public String toString() {
        String extra = "";
        if (lowStock()) {
            extra = "  << low";
        }
        return id + "  " + name + " (" + category + ")  qty=" + qty
                + "  " + price + " yen  worth=" + lineTotal() + extra;
    }
}
