package com.bixofeliz;

import java.util.*;

public class ProductRepository {
    private static final List<Toy> products = new ArrayList<>();
    private static int nextId = 1;

    static {
        products.add(new Toy(nextId++, "Bolinha de Borracha", "Bolinha resistente para brincar", 9.90, "/com/bixofeliz/resources/images/toy1.png"));
        products.add(new Toy(nextId++, "Arranhador", "Arranhador para gatos", 79.90, "/com/bixofeliz/resources/images/toy2.png"));
        products.add(new Toy(nextId++, "Cordinha", "Cordinha de sisal", 14.50, "/com/bixofeliz/resources/images/toy3.png"));
    }

    public static List<Toy> getAll(){ return new ArrayList<>(products); }
    public static Toy findById(int id){ for(Toy t: products) if(t.getId()==id) return t; return null; }
    public static void add(Toy toy){ products.add(toy); }
    public static void clear(){ products.clear(); nextId = 1; }
}
