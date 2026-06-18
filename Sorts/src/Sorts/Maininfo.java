/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Sorts; 

/**
 *
 * @author rnails
 */

import java.io.*;
import java.util.*;
 

public class Maininfo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("Original Data");      
        Sort numsrt = new Sort();  
        System.out.println();
        
        // Insertion Sort
        numsrt.insertsort();
        System.out.println();
        
       // Bubble sort
        numsrt.makedata(); 
        numsrt.bubbleSort();
        System.out.println();
        
        //selection Sort
        numsrt.makedata();
        numsrt.selectionsort(); 
        System.out.println();
        
        // merge sort
        numsrt.makedata();
        System.out.println(" Merge Sort");
        System.out.println("----------------------");
        System.out.print("Original ");
        numsrt.printinfo();
        numsrt.mergesort(0, numsrt.size-1);
        System.out.print("Sorted ");
        numsrt.printinfo();
        System.out.println();
        
        // quick sort
        numsrt.makedata();
        System.out.println(" Quick Sort");
        System.out.println("----------------------");
        System.out.print("Original ");
        numsrt.printinfo();
        numsrt.quicksort(0, numsrt.size-1);
        System.out.print("Sorted ");
        numsrt.printinfo();
        System.out.println();
        
        // Searches
        System.out.println(" Linear Search");
        System.out.println("----------------------");
        System.out.print("Original ");
        numsrt.printinfo();
        int index = numsrt.linearSearch(37);
        if (index != -1)
            System.out.println("number found at index #"  + index);
        
        System.out.println();
        System.out.println(" Binary Search");
        System.out.println("----------------------");
        System.out.print("Original ");
        numsrt.printinfo();
        index = numsrt.binarySearch(55);
        if (index != -1)
            System.out.println("number found at index #"  + index);
    }
    
}
