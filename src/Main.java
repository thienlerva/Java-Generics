import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Test<String, Integer> generic = new Test<>("Anthony", 9);
        System.out.println(generic.getTObject() + " is: " + generic.getUObject());

        // UnboundedWild Card Parameter
        List<Integer> integerList = Arrays.asList(1, 2, 3);
        Test.printAllUnboundedWildCardParameter(integerList);

        List<Double> doubleList = Arrays.asList(1.2, 2.3, 3.5);
        Test.printAllUnboundedWildCardParameter(doubleList);

        // Upper Bounded Wildcard Parameter
        List<Integer> integerList2 = Arrays.asList(1, 2, 3);
        System.out.println("sum = " + Test.upperBoundedWildCardParameter(integerList2));

        List<Double> doubleList2 = Arrays.asList(1.2, 2.3, 3.5);
        System.out.println("sum = " + Test.upperBoundedWildCardParameter(doubleList2));

        // Lower bounded
        List<Animal> animalList= new ArrayList<Animal>();
        List<Cat> catList= new ArrayList<Cat>();
        List<RedCat> redCatList= new ArrayList<RedCat>();
        List<Dog> dogList= new ArrayList<Dog>();

        //add list of super class Animal of Cat class
        Test.addCat(animalList);

        //add list of Cat class
        Test.addCat(catList);

        //compile time error
        //can not add list of subclass RedCat of Cat class
        //addCat(redCatList);

        //compile time error
        //can not add list of subclass Dog of Superclass Animal of Cat class
        //addCat.addMethod(dogList);
    }
}

class Test<T, U> {
    T obj1;
    U obj2;

    public Test(T obj1, U obj2) {
        this.obj1 = obj1;
        this.obj2 = obj2;
    }

    public T getTObject() {
        return this.obj1;
    }

    public U getUObject() {
        return this.obj2;
    }

    public static void printAllUnboundedWildCardParameter(List<?> list) {
        for (Object item : list) {
            System.out.println(item + " ");
        }
    }

    /*
    The question mark (?), represents the wildcard, stands for unknown type in generics.
    There may be times when you'll want to restrict the kinds of types that are allowed to be passed to a type parameter.
    For example, a method that operates on numbers might only want to accept instances of Number or its subclasses.
     */
    public static double upperBoundedWildCardParameter(List<? extends Number> numberList) {
        double sum = 0.0;
        for(Number n : numberList) sum += n.doubleValue();
        return sum;
    }

    /*
    There may be times when you'll want to restrict the kinds of types that are allowed to be passed to a type parameter.
    For example, a method that operates on numbers might only want to accept instances of Integer or its superclasses like Number.
     */
    public static void addCat(List<? super Cat> catList) {
        catList.add(new RedCat());
        System.out.println("Cat Added");
    }
}

/*
Wildcards can be used in three ways −

Upper bound Wildcard − ? extends Type.

Lower bound Wildcard − ? super Type.

Unbounded Wildcard − ?
 */

/*
Guidelines for Wildcards.

Upper bound wildcard − If a variable is of in category, use extends keyword with wildcard.

Lower bound wildcard − If a variable is of out category, use super keyword with wildcard.

Unbounded wildcard − If a variable can be accessed using Object class method then use an unbound wildcard.

No wildcard − If code is accessing variable in both in and out category then do not use wildcards.
 */

class Animal {}

class Cat extends Animal {}

class RedCat extends Cat {}

class Dog extends Animal {}