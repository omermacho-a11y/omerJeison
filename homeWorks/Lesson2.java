import java.util.Scanner;

public class Lesson2 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter exercise number (1-10): ");
        int exercise = scanner.nextInt();


        if (exercise == 1) {
            f1();
        }

        else if (exercise == 2) {
            f2();
        }

        else if (exercise == 3) {
            f3();
        }

        else if (exercise == 4) {
            f4();
        }

        else if (exercise == 5) {
            f5();
        }

        else if (exercise == 6) {
            f6();
        }

        else if (exercise == 7) {
            f7();
        }

        else if (exercise == 8) {
            f8();
        }

        else if (exercise == 9) {
            f9();
        }

        else if (exercise == 10) {
            f10();
        }



    }

    public static void f1() {

        System.out.println("print ur first name: ");
        String name = scanner.nextLine();
        scanner.nextLine();

        System.out.println("print ur age: ");
        int age = scanner.nextInt();

        System.out.println("print ur Height in m: ");
        double height = scanner.nextDouble();

        System.out.println("print ur Last name initial: ");
        char lastNameInitial = scanner.next().charAt(0);

        System.out.println("Name: " + name + "\n" +
                "Age: " + age + "\n" +
                "Height: " + height + "\n" +
                "Last name initial: " + lastNameInitial + "\n" +
                "Age in 10 years:" + (age + 10) );



    }

    public static void f2() {

        System.out.println("Enter seconds: ");
        int sec = scanner.nextInt();
        System.out.println("Hours: " + (sec/3600) + "\n" +
                "Minutes: " + ((sec/60) - ((sec/3600)* 60)) + "\n" +
                "seconds: " + (sec % 60));

    }

    public static void f3() {
        System.out.println("Enter bill: ");
        double bill = scanner.nextInt();
        System.out.println("Tip percentage: ");
        double tip = scanner.nextInt();
        System.out.println("People: ");
        int people = scanner.nextInt();

        System.out.println("Tip: " + (bill*(tip/100)) + "\n" +
                "Total: " + (bill + (bill*(tip/100))) + "\n" +
                "Per person: " + (((bill + (bill*(tip/100)))/people)));



    }

    public static void f4() {
        System.out.println("prodect1 price: ");
        int prodect1 = scanner.nextInt();

        System.out.println("prodect1 units: ");
        int prodect1Units = scanner.nextInt();


        System.out.println("prodect2 price: ");
        int prodect2 = scanner.nextInt();

        System.out.println("prodect2 units: ");
        int prodect2Units = scanner.nextInt();


        System.out.println("prodect3 price: ");
        int prodect3 = scanner.nextInt();

        System.out.println("prodect3 units: ");
        int prodect3Units = scanner.nextInt();



        System.out.println("dis%: ");
        double dis = scanner.nextDouble();

        System.out.println("price b4 dis: " + ((prodect1*prodect1Units)+(prodect2*prodect2Units)+(prodect3*prodect3Units)) + "\n" +
                "price dis: " + (((prodect1*prodect1Units)+(prodect2*prodect2Units)+(prodect3*prodect3Units))*(dis/100)) + "\n" +
                "price aftre dis: " + (((prodect1*prodect1Units)+(prodect2*prodect2Units)+(prodect3*prodect3Units))-(((prodect1*prodect1Units)+(prodect2*prodect2Units)+(prodect3*prodect3Units))*(dis/100))) );


    }

    public static void f5() {

        System.out.println("km: ");
        int km = scanner.nextInt();

        System.out.println("min: ");
        int min = scanner.nextInt();

        System.out.println("time in h: " +((min/60)+(min%60.0)/60) );

        System.out.println("Average speed:: " + ((km)/((min/60)+(min%60.0)/60)) );

        if (min/60 < 1)
            System.out.println("Distance in one hour: " +km);
        else
            System.out.println("time in h: " + ((km)/((min/60)+(min%60.0)/60)) );


    }

    public static void f6() {
        System.out.println("works: ");
        int works = scanner.nextInt();

        System.out.println("exam: ");
        int exam = scanner.nextInt();

        System.out.println("final exam: ");
        int finalExam = scanner.nextInt();

        System.out.println("ur final score is: " + (works * 0.2 + exam * 0.3 + finalExam * 0.5));

        if ((works * 0.2 + exam * 0.3 + finalExam * 0.5)<60)
            System.out.println("fail");

        else
            System.out.println("pass");

    }

    public static void f7() {

        System.out.println("x: ");
        int x = scanner.nextInt();

        System.out.println("y: ");
        int y = scanner.nextInt();


        if (x == y)
            System.out.println("x and y r equals");

        else {
            System.out.println("the biger num is: ");

            if (x > y)
                System.out.println(x);

            else
                System.out.println(y);
        }
        if (x % 2 == 1)
            System.out.println("true");

        else
            System.out.println("false");


        if (y % 5 == 0)
            System.out.println("true");

        else
            System.out.println("false");

        System.out.println(x+y);


    }

    public static void f8() {

        System.out.println("age: ");
        int age = scanner.nextInt();

        if (age <= 6)
            System.out.println("the price is: " + 0);

        else if (age <= 17)
            System.out.println("the price is: " + 30);

        else if (age <= 64)
            System.out.println("the price is: " + 45);

        else
            System.out.println("the price is: " + 25);

    }

    public static void f9() {

        System.out.println("enter a word: ");
        scanner.nextLine();
        String str = scanner.nextLine();

        System.out.println("num of chars: " + str.length());

        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

        System.out.println(str.charAt(0));
        System.out.println(str.charAt(str.length()-1));




    }

    public static void f10() {

        //a
        int a = 7;
        int b = 2;

        System.out.println(a / b);
        System.out.println(a / 2.0);


        //b
        int num = 2147483647;

        System.out.println(num);
        System.out.println(num + 1);


        //c
        double x = 0.1;
        double y = 0.2;

        System.out.println(x + y);
        System.out.println(x + y == 0.3);


        //d
        float smallPrecision = 100000000.0f;
        double highPrecision = 100000000.0;

        System.out.println(smallPrecision + 1);
        System.out.println(highPrecision + 1);


    }



}