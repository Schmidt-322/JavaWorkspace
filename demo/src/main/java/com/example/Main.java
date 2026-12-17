package com.example;

import java.util.HashSet;
import java.util.Set;

import com.example.KeyTrap.Point;

public class Main {
    public static void main(String[] args) 
    {
        Set<Point> set = new HashSet<>();
        set.add(new Point(1, 2));
        System.out.println(set.contains(new Point(1, 2))); // true
        
    }
}