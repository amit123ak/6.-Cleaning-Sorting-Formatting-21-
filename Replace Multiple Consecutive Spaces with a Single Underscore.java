//Replace Multiple Consecutive Spaces with a Single Underscore

// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
     String str=" amit  kumar   Gond";
    StringBuilder sb =new StringBuilder();
    for(int i=0;i<str.length();i++)
        {
            char ch= str.charAt(i);
            if(ch==' ')
            {
                if(i==0||str.charAt(i-1)!=' ')
                {
                    sb.append("_");
                    
                }
                
            }else{

                sb.append(ch);
            }
            
        }
        System.out.println(sb);
    }
}
