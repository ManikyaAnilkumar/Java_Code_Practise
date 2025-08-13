package com.javaprogram.CollectionFramework;

import java.util.TreeSet;

public class TreeSetDemo {

    
    static class Person implements Comparable<Person> {
        String name;
        String address;

        public Person(String _name, String _address) {
            this.name = _name;
            this.address = _address;
        }

        @Override
        public int compareTo(Person o) {
            
            return this.name.compareTo(o.name);
        }
        
        @Override
        public String toString() {
        	// TODO Auto-generated method stub
        	return name + " " + address;
        }

        
    }

    public static void main(String[] args) {
        TreeSet<Person> personSet = new TreeSet<>();

        Person p1 = new Person("Manikya", "Daman");
        Person p2 = new Person("Ishika", "Raipur");
        Person p3 = new Person("Mansi", "Patna");

        personSet.add(p1);
       personSet.add(p2);
     personSet.add(p3);

        System.out.println(personSet);
    }
}
