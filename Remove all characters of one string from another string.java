// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;

class Main {
    public static void main(String[] args) {
       StringBuilder sb =new StringBuilder();
      String str = "programming";
      String remove = "aeiou";
     HashSet<Character> removed=new HashSet<>();
     for(int i=0;i<remove.length();i++)
         {

             removed.add(remove.charAt(i));
         }

        for(int i=0;i<str.length();i++)
            {


                if(!removed.contains(str.charAt(i)))
                   {
                    sb.append(str.charAt(i));
                   }
            }
        System.out.println(sb);
        

      
  
    }


        
}
