import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;

public class PolyD extends DoubleCyclicLinkedList<polyUnit>  {  

   public PolyD (){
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
               addFirst(u);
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
         polyUnit val = get(i);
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
   public PolyD add(PolyD right){
      PolyD tmp = new PolyD();
      HashMap<Integer, Double> map = new HashMap<>();
      for(int i = 0; i < this.size(); i++){
         polyUnit val = get(i);
         map.put(val.exp, map.getOrDefault(val.exp, 0.0) + val.coeff);
      }
      for(int i = 0; i < right.size(); i++){
         polyUnit val = right.get(i);
         map.put(val.exp, map.getOrDefault(val.exp, 0.0) + val.coeff);
      }
      ArrayList<Integer> exps = new ArrayList<>(map.keySet());
      Collections.sort(exps);
      for(int exp : exps){
         double coeff = map.get(exp);
         if(coeff != 0){
            tmp.addLast(new polyUnit(coeff, exp));
         }
      }
      return tmp;     
   }     
   public static void main(String args[]){
      PolyD a = new PolyD ();
      PolyD b = new PolyD ();
      PolyD c = new PolyD ();
      a.initialization();
      b.initialization();
      c = a.add(b);
      System.out.println(a);
      System.out.println(b);
      System.out.println(c);
   }
}