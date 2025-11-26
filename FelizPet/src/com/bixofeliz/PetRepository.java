package com.bixofeliz;

import java.util.ArrayList;
import java.util.List;

public class PetRepository {
    private static PetRepository instance;
    private final List<Pet> pets = new ArrayList<>();

    private PetRepository(){}

    public static PetRepository getInstance(){
        if(instance == null) instance = new PetRepository();
        return instance;
    }

    public void addPet(Pet p){ pets.add(p); }
    public List<Pet> listAll(){ return pets; }
}
