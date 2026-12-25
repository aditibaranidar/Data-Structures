import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Scanner;

public class StackDemo {
   public static void main(String[] args) {
     //create new dequeue
     Deque<Character> characters = new ArrayDeque<>();
     //user input
     Scanner myObj = new Scanner(System.in); 
     System.out.println("Enter your characters");

     String characterSet = myObj.nextLine();
     //convert string input to character array
     String a = characterSet;
     boolean result = popAndCheck(a, characters);
   }
   public static <T> boolean popAndCheck(String newArray, Deque<Character> characters){
     char[] cArray = newArray.toCharArray();
     //for loop each element in array and add to a stack
     for(int i=0; i<cArray.length;i++){
       characters.push(cArray[i]);
       if(cArray[i] == ')' || cArray[i] == ']' || cArray[i] == '}'){
         if(cArray[i] == ')'){
           characters.pop(); 
           characters.push('(');
           Character top = characters.pop();
           Character second = characters.peek();
           characters.push(top);

           boolean equalOrNot = Objects.equals(top, second);
           if(equalOrNot == true){
             characters.pop();
             characters.pop();
           }
           else{
             System.out.println("You have errors in your code!");
             return false;
           }
         }
         else if(cArray[i] == ']'){
           characters.pop();  
           characters.push('[');
           Character topS = characters.pop();
           Character secondS = characters.peek();
           characters.push(topS);

           boolean equalOrNotS = Objects.equals(topS, secondS);
           if(equalOrNotS == true){
             characters.pop();
             characters.pop();
           }
           else{
             System.out.println("You have errors in your code!");
             return false;
           }
         }
         else{
           characters.pop();
           characters.push('{');
           Character topC = characters.pop();
           Character secondC = characters.peek();
           characters.push(topC); // Restore original order

           boolean equalOrNotC = Objects.equals(topC, secondC);
           if(equalOrNotC == true){
             characters.pop();
             characters.pop();
           }
           else{
             System.out.println("You have errors in your code!");
             return false;
           }
         }
    

       }
     }
     if(characters.isEmpty()){
       System.out.println("There are no errors in your code!");
       return true;
     }
     return false;
   }

}

// {[()]}, 
// {()[]},
// {}()[]










