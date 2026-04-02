import javax.swing.JOptionPane;
import java.util.*;
import java.io.*;

public class PolyA extends SingleLinkedList<String>  {
   public PolyA (){
      super();
   }   
   public void initialization() {
      String filename = JOptionPane.showInputDialog("Enter the file name: ");
      File inputFile = new File(filename);
      try {
         Scanner input = new Scanner(inputFile);
         double c = input.nextDouble();
         int e = input.nextInt();
         int p_e = e - 1;         
         add("" + c);
         while(input.hasNext()){  
            c = input.nextDouble();
            e = input.nextInt();
         
            while(p_e > e){
               add("0");
               p_e--;
            }

            add("" + c);
            p_e = e - 1;
         }
         input.close();
      } 
      catch (FileNotFoundException e){
         System.out.println("file reading fails.");
      }
   }
   public String toString(){
      if (size() == 0) return "";
      String result = "";
      int maxExp = size() - 1;
      for (int i = maxExp; i >= 0; i--) {
         double coeff = Double.parseDouble(element(i));
         if (coeff == 0) continue;
         if (!result.isEmpty() && coeff > 0) {
            result += " + ";
         }
         if (i == 0) {
            result += coeff;
         } 
         else if (i == 1) {
            result += coeff + "x";
         } 
         else {
            result += coeff + "x^" + i;
         }
      }
      return result;
   }
   public PolyA add(PolyA right){
      PolyA tmp = new PolyA();
      int maxSize = Math.max(this.size(), right.size());
      for (int i = 0; i < maxSize; i++) {

         double a = (i < this.size()) ? Double.parseDouble(this.element(i)) : 0;
         double b = (i < right.size()) ? Double.parseDouble(right.element(i)) : 0;

         tmp.add("" + (a + b));
      }
      return tmp;     
   }   
   public static void main(String args[]){
      PolyA a = new PolyA ();
      PolyA b = new PolyA ();
      PolyA c = new PolyA ();

      a.initialization();
      b.initialization();

      c = a.add(b);

      System.out.println(a);
      System.out.println(b);
      System.out.println(c);
   }
}