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
public class Methods2d {

    String[][] arrstr = new String[7][7];

    public void InitArry() {
        for (int i = 1; i < 7; i++) {
            for (int j = 0; j < 7; j++) {

                arrstr[i][j] = "";
            }
            System.out.println("");
        }
    }

    public void Output() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(arrstr[i][j] + "   ");
            }
            System.out.println("");
        }
    }

    public void Populate() {
        int num = 1;
        for (int i = 1; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (num < 32) {
                    arrstr[i][j] = num + "";
                    num++;
                }
            }
            System.out.println("");
        }
    }

}
