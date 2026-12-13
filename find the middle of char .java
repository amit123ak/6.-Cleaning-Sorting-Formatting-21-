// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
        String st="";
        String str="amitk";
        
        if(str.length()%2==0)
        {
                    st= str.substring(str.length()/2-1,str.length()/2+1 );
      
            
        }else{


  st= String.valueOf(str.charAt(str.length()/2));
         
        }

        System.out.println(st);

    }
}
