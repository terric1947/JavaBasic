package com.try1;

import java.util.Arrays;

public class Main {

    public static void main ( String[] args ) {
        // first try
        System.out.print("hello world");


        //variables
        String name = "ayan gupta";
        int age = 30;
        String neighbour = "yashi";
        String friend = neighbour;

        // java types
        //byte - 1 [-128 to 127]
        //short - 2
        //int - 4 1,2,3
        //long - 8
        //float - 4 3.14
        //double - 8
        //char - 2 a/b/c
        //boolean - 1 true/flase
        byte smallage = 12;
        int phone = 123456790;
        long phone2 = 12345678900l;
        float pi = 3.14f;
        char letter = '@';
        boolean isadult = false;


        // non primitve types
        String name2 = "ayan";
        System.out.println(name2.length());


        //string
        //concatenate
        String name3 = "ay";
        String name4 = "an";
        String name5 = name3 + name4;
        System.out.println(name5);
        String name6 = name + " and " + neighbour;
        System.out.println(name6);

        //string
        //charAt
        String name7 = "hello world";
        System.out.println(name.charAt(0));
        System.out.println(name7.charAt(1));

        //string
        //replace
        String name8 =  "monika";
        String name9= name8.replace('a' ,'b');
        System.out.println(name9);

        //string
        //sub string
        String name10 = "Ayan and gupta";
        System.out.println(name10.substring(0, 9));
        //last index not included 0 to 9 "9 not included"


        //arrays
        int age3 = 19;
        int physics = 97;
        int chemistry = 98;
        int maths = 95;

        int[] marks = new int [3];
        marks[0] = 97;
        marks[1] = 98;
        marks[2] = 95;
        // 95 97 98

        System.out.println(marks[1]);


        //length
        System.out.println(marks.length);

        //sort
        System.out.println(marks[0]);
        Arrays.sort(marks);
        System.out.println(marks[0]);

        //ideal way
        int[] marks2 = {97, 90, 93};
        System.out.println(marks2[0]);
        Arrays.sort(marks2);
        System.out.println(marks2[0]);

        //storing 2 people marks just like matrices
        int[][] finalmarks = {{97,98,95}, {95,95,96}};
        System.out.println(finalmarks[1][2]);

        //casting
        double price = 100.00;
        double finalprice = price + 18;
        System.out.println(finalprice);

        //int p = 100.00;
        //int fp = p + 18;
       //this int type doesnt work becz int can only store integers not decimals we need double or float




    }
}