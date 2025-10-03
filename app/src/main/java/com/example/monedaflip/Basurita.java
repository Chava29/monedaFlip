package com.example.monedaflip;

import java.util.ArrayList;

public class Basurita
{
    private ArrayList<String> cadenitas;

    //un contrscutor sirve para inicializar un objeto
    public Basurita(){
        cadenitas = new ArrayList<>();
        cadenitas.add("aguila");
        cadenitas.add("sol");
    }
    //lo regreso
    public ArrayList<String> regreso(){
        return cadenitas;
    }
}

