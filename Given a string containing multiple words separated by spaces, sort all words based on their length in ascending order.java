//Given a string containing multiple words separated by spaces, sort all words based on their length in ascending order

// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;

class Main {
    public static void main(String[] args) {
       String str="Amit kumar Indrwati devi Yasha kumari gond village misirpatti post kathkuiyan";

       String st[]= str.split("\\s+");


        for(int i=0;i<st.length;i++)
            {
        for(int j=i+1;j<st.length;j++)

            {
                if(st[i].length()>st[j].length())
                {
                    String  temp=st[i];
                    st[i]=st[j];
                    st[j]=temp;
                    
                    
                }
            }
            }

        System.out.println(Arrays.toString(st));



        
    }
}
