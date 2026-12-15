// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;

class Main {
    public static void main(String[] args) {
     String str = "Java Selenium Automation".toLowerCase();

    Character ch[]= new Character[str.length()];
    for(int i=0;i<ch.length;i++)
        {
            ch[i]=str.charAt(i);
        }

     Arrays.sort(ch,(a,b)->a-b);
     for(Character c:ch)
         {
             System.out.print(c);
         }
     Arrays.sort(ch,(a,b)->b-a);
          System.out.println("");
          for(Character c:ch)
         {
             System.out.print(c);
         }
     //System.out.println(new String(ch));
  
    }


        
}
