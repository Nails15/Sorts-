/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sorts;

import java.util.*;
/**
 *
 * @author rnails
 */
public class Sort {
    private int[] numbers; 
    public int size;
    
    public Sort(){
        makedata();
        printinfo();
    }
    
    public Sort(int[] info){
        numbers = info; 
        size = info.length; 
    }
    
    public void printinfo(){
        System.out.print("Data : ");
        for (int num : numbers)
            System.out.print( num +", " );
        System.out.println();
    }
    
    public void makedata(){
        int[] arr = new int[100]; 
        Random rand = new Random();
        
        for (int i =0; i<arr.length; i++)
            arr[i] = rand.nextInt(1000); 
        size = arr.length; 
        numbers = arr;
    }
    
    public void insertsort(){
        int temp = 0;
        System.out.println(" Insertion Sort");
        System.out.println("----------------------");
        System.out.print("Original ");
        printinfo();
          
        for (int i = 1; i < size; i++){
            temp = numbers[i]; 
            int j; 
            for (j = i-1; j >=0; j--){
                if (numbers[j] < temp)
                    break;
                numbers[j+1] = numbers[j]; 
            }
            numbers[j+1] = temp; 
        }
        System.out.print("Sorted ");
        printinfo();
        
    }
    
    public void bubbleSort(){
        int temp, i, j;
        System.out.println(" Bubble Sort");
        System.out.println("----------------------");
        System.out.print("Original ");
        printinfo();
        for (i = 1; i < size; i++){
            for (j = size-1; j >=i; j--){
                if (numbers [j-1] > numbers[j]){
                    temp = numbers[j-1];
                    numbers[j-1] = numbers[j];
                    numbers[j] = temp; 
                }
            }
          }
        System.out.print("Sorted ");
        printinfo();
    }
    
    public void selectionsort(){
        int temp, i, j, min, minindex;
        System.out.println(" Selection Sort");
        System.out.println("----------------------");
        System.out.print("Original ");
        printinfo();
        for (i = 0; i<size; i++){
            min = numbers[i];
            minindex = i; 
            for (j= i+1; j < size; j++){
                if (numbers[j] < min){
                    min = numbers[j]; 
                    minindex = j; 
                }
            } 
            if (min < numbers[i]){
                temp = numbers[i];
                numbers[i] = min; 
                numbers[minindex] = temp; 
            }
        }
         System.out.print("Sorted ");
        printinfo();
    }
    
    public void mergesort(int first, int last){
        
        if (first < last){
        int middle = (first + last) / 2; 
        mergesort(first, middle);
        mergesort(middle +1, last);
        merge(first, middle, middle+1, last); 
        }
    }
    
    public void merge(int startA, int endA, int startB, int endB){
        
        int finalStart = startA; 
        int finalEnd = endB; 
        int indexC = 0; 
        int[] listC = new int[numbers.length]; 
        while (startA <= endA && startB <= endB){
            if (numbers[startA] < numbers[startB]){ 
                listC[indexC] = numbers[startA];
                startA = startA+ 1; 
            }
            else{ 
                listC[indexC] = numbers[startB]; 
                startB = startB +1; 
            }
            indexC = indexC+1;
        }
        
        if (startA <= endA){
            for (int i = startA; i <= endA; i++){
                listC[indexC] = numbers[i]; 
                indexC = indexC +1; 
            }     
        }
        else{
            for (int i = startB; i<= endB; i++){
                listC[indexC] = numbers[i]; 
                indexC = indexC +1; 
            }
        }
        
        indexC =0; 
        for (int i = finalStart; i <= finalEnd; i++){
            numbers[i] = listC[indexC]; 
            indexC = indexC+1; 
        }
    }
    
    public int partition(int left, int right){
        
         int pivot; 
         
         pivot = numbers[left]; 
         
         while (left < right){ 
              while (numbers[right] >= pivot && left <right)
                     right --; 
             
               if (right != left){ 
                 numbers[left] = numbers[right]; 
                 left++; 
               }
           
             while (numbers[left] <= pivot && left < right)
                 left++;
             
             if (right != left){ 
                 numbers[right] = numbers[left]; 
                 right--;
             }
       } 
         
         numbers[left] =  pivot;
         return left; 
    }
    
    public void quicksort(int lower, int upper){
        int pivot; 
        
        pivot = partition(lower, upper);
        
        if (lower < pivot)
            quicksort(lower, pivot-1);
        
        if (upper > pivot)
            quicksort(pivot+1, upper);
    }
    
    public int linearSearch(int target){ 
        int i; 
        
        for(i =0; i < size; i++){
            if(numbers[i] == target)
                return i;
        }
        System.out.println(target + " was not found in list.");
      return -1;       
    }
    
    public int binarySearch(int target){
        int left, right, mid; 
        left =0; 
        right = size - 1; 
        
        while (left <= right){
            mid = (int) ((left +right) / 2);
            
            if (target == numbers[mid])
                return mid; 
            else if (target > numbers[mid])
                left = mid +1; 
            else 
                right = mid -1;
        }
           System.out.println(target + " was not found in list.");
           return  - 1;
    } 
 }
