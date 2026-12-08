package util;

import model.Product;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class CsvStorage {
    private File file;

    public CsvStorage(String filename) {
        file = new File(filename);
    }

    public ArrayList<Product> load() {
        ArrayList<Product> list = new ArrayList<Product>();
        if (!file.exists()) {
            return list;
        }

        try {
            Scanner sc = new Scanner(file);
            boolean first = true;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (first) { // header
                    first = false;
                    continue;
                }
                if (line.trim().equals("")) {
                    continue;
                }
                try {
                    Product p = Product.fromCsv(line);
                    if (p != null) {
                        list.add(p);
                    }
                } catch (NumberFormatException e) {
                    // skip broken row
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("couldn't read " + file.getName());
        }
        return list;
    }

    public void save(ArrayList<Product> list) {
        try {
            PrintWriter out = new PrintWriter(file);
            out.println("id,name,category,qty,price,minQty");
            for (int i = 0; i < list.size(); i++) {
                out.println(list.get(i).toCsv());
            }
            out.close();
        } catch (Exception e) {
            System.out.println("couldn't save csv: " + e.getMessage());
        }
    }
}
