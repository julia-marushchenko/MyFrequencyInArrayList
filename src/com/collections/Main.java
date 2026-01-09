/**
 * Java program to find how often is met a character in an ArrayList of characters.
 */

package com.collections;

import java.util.ArrayList;

/**
 * Main class.
 */
public class Main {
    public static void main(String[] args) {

        // Creating an ArrayList
        ArrayList<Character> myList = new ArrayList<>();

        // Adding elements to the myList
        myList.add('a');
        myList.add('w');
        myList.add('m');
        myList.add('f');
        myList.add('a');
        myList.add('r');
        myList.add('s');
        myList.add('k');
        myList.add('l');
        myList.add('w');
        myList.add('a');
        myList.add('w');
        myList.add('a');
        myList.add('n');

        // Calling method freq() to count how many times 'w' is in the list.
        MyList.freq(myList, 'w');

    }
}

/**
 *  MyList class.
 */

class MyList {

    // Function to count frequency of element.
    public static void freq(ArrayList<Character> clist, char c) {

        // Number of occurrences
        int number = 0;

        // Iterating through the clist
        for (int i = 0; i < clist.size(); i++) {

            char current = (char) clist.get(i);

            // Condition.
            if (current == c) {
                number++;
            }
        }

        // Condition.
        if (number > 0) {

            // Printing how many times was met character in the list.
            System.out.println(number);

        } else {

            // Printing -1 if character was not met even once to console.
            System.out.println(-1);

        }
    }
}