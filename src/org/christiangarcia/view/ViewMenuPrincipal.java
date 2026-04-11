package org.christiangarcia.view;

///<editor-fold defaultstate="collapsed" desc="ViewMenuPrincipal">
*
//</editor-fold>
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template

package org.christiangarcia.view;

import java.util.Scanner
/**
 *
 * @author informatica
 */
@SuppressWarnings("empty-statement")
public class ViewMenuPrincipal {
    //global
    int opcionMenu = 0;
    Scanner leer = new Scanner(System.in);
    
    public void mostrarMenu(){
            
        while (opcionMenu == 0){   
            System.out.println("Bienvenido, seleccione una opcion:");
            System.out.println("1. Operaciones matemáticas");
            System.out.println("2. Opciones de texto");
            System.out.println("3. Opciones lógicas");
            System.out.println("4. salir del sistema");
            opcionMenu = Integer.parseInt(leer.nextLine());
         
                  }      } while (opcionMenu != 4);
    } 
      
       
 
          
        do { public void mostrarMenuMatematica() {
        int opcionMatematica = 0;
         Scanner sc = new Scanner(System.in);
       
        do {
            System.out.println("MENÚ DE OPERACIONES MATEMÁTICAS");
            System.out.println("1. Calcular salario");
            System.out.println("2. Área de un Triángulo");
            System.out.println("3. Promedio Académico");
            System.out.println("4. Convertidor de Temperatura");
            System.out.println("5. Volumen de un Cilindro");
            System.out.println("6. Hipotenusa");
            System.out.println("7. Días a Minutos");
            System.out.println("8. Resto de División");
            System.out.println("9. Potencia al Cubo");
            System.out.println("0. Regresar al menú principal");
            System.out.print("Elija una opción: ");
                    }   
                   while (opcionMatematicas != 0);
 /*}*/
         
   do { public void mostrarMenuTexto() {
        int opcionTexto= 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("MENÚ DE TEXTO");
            System.out.println("1. Concatenador de Nombre");
            System.out.println("2. Contador de Longitud");
            System.out.println("3. Inversor de Texto");
            System.out.println("4. Detector de Vocales");
            System.out.println("5. Extractor de Iniciales");
            System.out.println("6. Normalizador a Mayúsculas");
            System.out.println("7. Conversor Binario");
            System.out.println("8. Repetidor de Palabras");
            System.out.println("9. Validador de Password");
            System.out.println("0. Generador de Email");
            System.out.print("Elija una opción: ");
                    }   
                while (opcionTexto != 0);  