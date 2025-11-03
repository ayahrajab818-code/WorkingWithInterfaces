package com.pluralsight;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Person> myFamily = new ArrayList<Person>();

        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );
        myFamily.add( new Person("peter", "Aslan", 18) );
        myFamily.add( new Person("ali", "Aslan", 19) );
        System.out.println("\n Before sorting");

        for (Person p : myFamily){
            System.out.println(p);
        }
        Collections.sort(myFamily);

        System.out.println("\n After sorting");
        for (Person p : myFamily){
            System.out.println(p);
        }
    }
}