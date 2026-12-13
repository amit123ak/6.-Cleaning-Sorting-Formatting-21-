// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
        String str="OracleDBA";
        StringBuilder sb=new StringBuilder();
        sb.append(str.charAt(0));
        for(int i=1;i<str.length();i++)
            {

                if(Character.isLowerCase(str.charAt(i-1))&& Character.isUpperCase(str.charAt(i)))
                {

                    sb.append("_").append(str.charAt(i));
                }else{

                    sb.append(str.charAt(i));
                }

                    
            }
        System.out.print(sb);
            
        
    }
}
