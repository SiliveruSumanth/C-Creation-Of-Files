import java.io.File;

public class Creation2 {
   public static void main(String[] args) {
       String loc="C:\\Users\\18qp1\\OneDrive\\Desktop\\Java\\Exception and file handiling\\GFG Exercises on Files\\File Class\\f1.pdf";
       try {
           File f=new File(loc);
           if(f.createNewFile()){
                System.out.println("File created: " + f.getName());
           }
           else{
                System.out.println("File already exists.");
           }
       } catch (Exception e) {
            System.out.println(e.getMessage());
       }
   } 
}
