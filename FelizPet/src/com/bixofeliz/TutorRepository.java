package com.bixofeliz;

import java.util.*;

public class TutorRepository {
    private static final List<Tutor> tutors = new ArrayList<>();
    private static int nextId = 1;

    public static Tutor add(String name,String phone,String email,String address){
        Tutor t = new Tutor(nextId++, name, phone, email, address);
        tutors.add(t); return t;
    }
    public static List<Tutor> getAll(){ return new ArrayList<>(tutors); }
    public static Tutor findById(int id){ for(Tutor t: tutors) if(t.getId()==id) return t; return null; }
    public static void remove(Tutor t){ tutors.remove(t); }
    public static void clear(){ tutors.clear(); nextId = 1; }

    static int nextId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void addTutor(Tutor t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
