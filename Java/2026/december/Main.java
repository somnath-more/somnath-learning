import java.util.Arrays;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        System.out.println("December 2026 - Java Practice");

        // Q1:  1. How to find duplicate strings in a list of strings?
        List<String> strings = Arrays.asList("apple", "banana", "apple", "cherry", "banana");

        //  2. Write a program to find if a string is a palindrome string.  
        // String str = "racecar";
        // int n=str.length();
        // boolean isPalindrome=true;
        // for(int i=0;i<n/2;i++){
        //     if(str.charAt(i)!=str.charAt(n-i-1)){
        //         isPalindrome=false;
        //         break;
        //     }
        // }
        // System.out.println("Is Palindrome: " + isPalindrome);
        // by using Reverse method
        // String str = "racecar";
        // String reversed = new StringBuilder(str).reverse().toString();
        // boolean isPalindrome = str.equals(reversed);
        // System.out.println("Is Palindrome: " + isPalindrome);
        //  3. Missing integer in consecutive array.
        // int[] arr = {1, 2, 3, 5, 6};
        // int n = arr.length;
        // int expectedSum = (n + 1) * (n + 2) / 2; // Sum of first n+1 integers
        // int actualSum = 0;
        // for (int num : arr) {
        //     actualSum += num;
        // }
        // int missingInteger = expectedSum - actualSum;
        // System.out.println("Missing Integer: " + missingInteger);
        // 4. Move all zeroes to the end of an array.
        int [] arr2 = {0, 1, 0, 3, 12};
       
        int n3=arr2.length;
        int j=0;
        for(int i=0;i<n3;i++){
              if(arr2[i]!=0){
                // swap it
                int temp=arr2[j];
                 arr2[j]=arr2[i];
                 arr2[i]=temp;
                 j++;


              }
        }
        System.out.println("Array after moving zeroes to the end: " + Arrays.toString(arr2));

        // 5. Check if two strings are anagrams.

        // sort both strings and compare them
        String str1 = "listen";
        String str2 = "silent";
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        boolean areAnagrams = Arrays.equals(charArray1, charArray2);
        System.out.println("Are Anagrams: " + areAnagrams);

        // Hello
        

        


    }
}
