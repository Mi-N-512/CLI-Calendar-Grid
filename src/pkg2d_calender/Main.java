/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2d_calender;

/**
 *
 * @author Contributor
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      String [][] arrstr = new String [7][7];
      Methods2d link = new Methods2d();
      
      link.InitArry();
      //populating the first row with days of the week
      link.arrstr [0][0] = "sunday";
      link.arrstr [0][1] = "monday";
      link.arrstr [0][2]= "tuesday";
      link.arrstr [0][3] = "wednesday";
      link.arrstr [0][4] = "thursday";
      link.arrstr [0][5] = "friday";
      link.arrstr [0][6] = "saturday";
      
      //output the arr
       
      link.Populate();
      link.Output();
      
    }//main
   
    
    
    
    
}
