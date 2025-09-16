/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treesetexample;
import java.util.TreeSet;
/**
 *
 * @author anzoh
 */
public class TreeSetExample {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //Create a TreeSet of integers
        TreeSet<Integer> numbers = new TreeSet<>();
        
        
        // Add numbers (some duplicates)
        numbers.add(5);
        numbers.add(2);
        numbers.add(1);
        numbers.add(9);
        numbers.add(5);
        
        
        // 3. Print (will be sorted automatically)
        System.out.println("Sorted numbers: " + numbers);
        
         // 4. Add more numbers
        numbers.add(4);
        numbers.add(7);
        
         // 5. Print again
        System.out.println("Sorted numbers after adding more: " + numbers);
        
        
        // 6. Get the smallest and largest values
        System.out.println("Smallest number: " + numbers.first());
        System.out.println("Largest number: " + numbers.last());
        
        
        // 7. Loop through all numbers
        System.out.println("All numbers listed:");
        for(int num : numbers){
        System.out.println(num);
        }
        
    }
    
}
