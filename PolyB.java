import javax.swing.JOptionPane;
import java.util.*;
import java.io.*;

class polyUnit {
    double coeff;
    int exp;
    public polyUnit(double c, int e) {
        coeff = c;
        exp = e;
    }
}
public class PolyB extends SingleLinkedList<polyUnit>  {  
   public PolyB (){
      super();
   }
   public void initialization() {
      String filename = JOptionPane.showInputDialog("Enter the file name: ");
      File inputFile = new File (filename);
      try {
         Scanner input = new Scanner(inputFile);
         while(input.hasNext()){
            double  c = input.nextDouble();
            int e = input.nextInt();

            if(c != 0){
               polyUnit u = new polyUnit(c, e);
               add(u);
            }
         }
         input.close();
      }
      catch (FileNotFoundException e){
         System.out.println("file reading fails.");
      }
   }
   public String toString(){
      if(size() == 0) return "";
      String result = "";
      for(int i = size() - 1; i >= 0; i--){

         polyUnit val = element(i);

         if(!result.isEmpty() && val.coeff > 0){
            result += " + ";
         }
         if(val.exp == 0){
            result += val.coeff;
         }
         else if(val.exp == 1){
            result += val.coeff + "x";
         }
         else{
            result += val.coeff + "x^" + val.exp;
         }
      }
      return result;
   }   
   public PolyB add(PolyB right){
      PolyB tmp = new PolyB();
      HashMap<Integer, Double> map = new HashMap<>();
      for(int i = 0; i < this.size(); i++){
         polyUnit val = element(i);
         map.put(val.exp, map.getOrDefault(val.exp, 0.0) + val.coeff);
      }
      for(int i = 0; i < right.size(); i++){
         polyUnit val = right.element(i);
         map.put(val.exp, map.getOrDefault(val.exp, 0.0) + val.coeff);
      }
      ArrayList<Integer> exps = new ArrayList<>(map.keySet());
      Collections.sort(exps);
      for(int exp : exps){
         double coeff = map.get(exp);
         if(coeff != 0){
            tmp.add(new polyUnit(coeff, exp));
         }
      }
      return tmp;     
   }
   public static void main(String args[]){
      PolyB a = new PolyB ();
      PolyB b = new PolyB ();
      PolyB c = new PolyB ();
      a.initialization();
      b.initialization();
      c = a.add(b);
      System.out.println(a);
      System.out.println(b);
      System.out.println(c);
   }
}