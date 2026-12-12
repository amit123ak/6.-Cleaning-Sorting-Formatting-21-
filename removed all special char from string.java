// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;

class Main {
    public static void main(String[] args) {
     // covert  number to number 
    String str = "Hello@123 #Java! Selenium$ 2026";
    String st="";

    for(int i=0;i<str.length();i++)
        {
         char ch= str.charAt(i);

         if(Character.isDigit(ch) ||Character.isLetter(ch)||Character.isWhitespace(ch))

         {

             st=st+ch;
         }
            
        }

        System.out.println(st);
   
          
        
          
    


    }
}
