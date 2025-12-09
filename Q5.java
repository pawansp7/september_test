/*OOPs Problem
Library Management (Inheritance + Polymorphism)
Create an abstract class LibraryItem with fields: title, id.
Add an abstract method calculateLateFee(int daysLate).
Create two subclasses:
Book: Late fee = ₹2 per day.
DVD: Late fee = ₹5 per day.
In main, create a list of LibraryItem references (both Book and DVD objects), loop through them, and print late fees using polymorphism*/


import java.util.*;

abstract class Library{
    String title;
    String id;

    public Library(String title, String id){
        this.title = title;
        this.id = id;
    }
    public void display(){
        System.out.println("id "+id+ " titile "+title);
    }

    abstract int calculateLateFee(int daysLate);
}
class Book extends Library{
    Book(String title, String id){
        super(title, id);
    }
    public int calculateLateFee(int daysLate){
        return daysLate * 2;
    }
}
class DVD extends Library{
    DVD(String title, String id){
        super(title, id);
    }
    public int calculateLateFee(int daysLate){
        return daysLate * 5;
    }
}
class Test{
        public static void main(String args[]){
            ArrayList<Library> list = new  ArrayList<>();

            int daysLate = 4;

            Book b = new Book("rich dad", "123");
            Book b1 = new Book("discipline", "456");

            list.add(b);
            list.add(b1);
            

            DVD d = new DVD("doremon", "1");
            DVD d1 = new DVD("sinchan", "2");
            list.add(d);
            list.add(d1);
            
            for(Library lib : list){
                lib.display();
                System.out.println("late fess "+lib.calculateLateFee(daysLate));
            }
            
        }
}
