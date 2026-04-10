package EqualsMethod.Comparable3;

import java.util.*;
public class TestCats 
{
    public static void main(String[] args) 
    {
        Cat lion    = new Cat("Lion:     ",  5);
        Cat leopard = new Cat("Leopard: " , 10);
        Cat tiger   = new Cat("Tiger:    ",  7);
        Cat jaguar  = new Cat("Jaguar:  " , 15);
        
        ArrayList<Cat> cats = new ArrayList<>();
        
        cats.add(lion   );
        cats.add(leopard);
        cats.add(tiger  );
        cats.add(jaguar );
        
        Collections.sort(cats);
        
        for (Cat cat: cats)
        {
            System.out.println(cat.toString());
        }
    }
}

class Cat implements Comparable
{
    String name;
    int   speed;
        
    public Cat(String name, int speed)
    {
        this.name  = name ;
        this.speed = speed;
    }
        
    public int compareTo(Object object)
    {
        Cat otherCat = (Cat)object;
            
        if(speed > otherCat.speed)
        {
            return -1;
        }
        else if(speed < otherCat.speed)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
        
    public String toString()
    {
        return name + speed + " km per hour";
    }
}