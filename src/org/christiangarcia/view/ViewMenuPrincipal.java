/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.christiangarcia.view;

import java.util.Scanner;
/**
 *
 * @author informatica
 */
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
            
        }
    }

    public void mostrarMenuMatematica(){
        System.out.println("Menu de operaciones matemáticas");
    }
}
