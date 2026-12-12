// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;

class Main {
    public static void main(String[] args) {
     // covert  number to number 
    String str = "amit kumar gond";

     String st[]= str.split("\\s+");
    StringBuilder sb=new StringBuilder();
     
     for(int i=0;i<st.length;i++)
         {

          String word= st[i];

            for(int j=0;j<word.length();j++)
                {
                     char ch= word.charAt(j);
                     if(j==0)
                     {
                         sb.append(Character.toUpperCase(word.charAt(0)));
                     }else if(j==word.length()-1)
                     {
                         sb.append(Character.toUpperCase(word.charAt(word.length()-1)));
                     }else{
                          sb.append(ch);
                     }
                        
                }
             sb.append(" ");
            
          
             
         }
        System.out.println(sb);
    
        
          
    


    }
}
