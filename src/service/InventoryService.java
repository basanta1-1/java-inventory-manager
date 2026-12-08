package service;

import model.Product;
import util.CsvStorage;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private ArrayList<Product> items = new ArrayList<Product>();
    private CsvStorage file;

    public InventoryService(String filename) {
        file = new CsvStorage(filename);
        items = file.load();
        if (items.size() == 0) {
            // first run, dump a few sample rows so the list isn't empty
            add(new Product("p1", "usb mouse", "peripherals", 12, 980, 3));
            add(new Product("p2", "hdmi cable", "cables", 2, 650, 5));
            add(new Product("p3", "a4 paper 500", "office", 8, 420, 2));
            add(new Product("p4", "aa batteries (pack)", "office", 1, 380, 4));
        }
    }

    public boolean add(Product p) {
        if (find(p.getId()) != null) {
            return false;
        }
        items.add(p);
        file.save(items);
        return true;
    }

    public boolean changeQty(String id, int delta) {
        Product p = find(id);
        if (p == null) {
            return false;
        }
        int next = p.getQty() + delta;
        if (next < 0) {
            return false;
        }
        p.setQty(next);
        file.save(items);
        return true;
    }

    public boolean delete(String id) {
        Product p = find(id);
        if (p == null) {
            return false;
        }
        items.remove(p);
        file.save(items);
        return true;
    }

    public List<Product> getAll() {
        return items;
    }

    public List<Product> search(String q) {
        q = q.toLowerCase().trim();
        ArrayList<Product> out = new ArrayList<Product>();
        for (int i = 0; i < items.size(); i++) {
            Product p = items.get(i);
            if (p.getId().toLowerCase().contains(q)
                    || p.getName().toLowerCase().contains(q)
                    || p.getCategory().toLowerCase().contains(q)) {
                out.add(p);
            }
        }
        return out;
    }

    public List<Product> lowStock() {
        ArrayList<Product> out = new ArrayList<Product>();
        for (Product p : items) {
            if (p.lowStock()) {
                out.add(p);
            }
        }
        return out;
    }

    public double totalValue() {
        double sum = 0;
        for (Product p : items) {
            sum += p.lineTotal();
        }
        return sum;
    }

    private Product find(String id) {
        for (Product p : items) {
            if (p.getId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        return null;
    }
}
