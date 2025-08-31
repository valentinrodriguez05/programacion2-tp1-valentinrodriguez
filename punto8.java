/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

import java.util.Scanner;

public class punto8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Ingrese dos numeros enteros: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        if (b == 0) {
            System.out.println("No se puede dividir por 0.");
        } else { 
            System.out.println("Division entera: " + (a / b));
            System.out.println("Divison real: " + ((double) a/b ));
        }
        sc.close();
    }
    
}
