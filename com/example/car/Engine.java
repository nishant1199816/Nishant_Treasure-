package com.example.car;

import java.util.zip.CheckedOutputStream;

public class Engine {
    private int horsePower;

    public Engine(int horsePower){
        this.horsePower=horsePower;
    }
    public void start(){
        System.out.println("engine horsePower is : "+ horsePower);
    }
}
