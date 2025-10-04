/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.misnotas1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author leydiesfer-arch
 */
public class Misnotas1 {

    public static void main(String[] args) {
        String archivo ="mis_notas.txt"; // Nombre del archivo
        // Proceso de escritura
        try (BufferedWriter escritor= new BufferedWriter(new FileWriter(archivo))){
                escritor.write ("La semana siguiente es de examenes, tengo que estudiar mucho.");
                escritor.newLine();
                escritor.write("He aprendido muchas cosas estudiando en linea.");
                escritor.newLine();
                escritor.write("Voy a esforzarme mucho en la semana de examenes.");
                escritor.newLine();        
                System.out.println("El archivo se ha escrito correctamente");
         } catch (Exception error) {
           System.out.println("Hay un error en la escritura:"+error);     
    }
     // Proceso de lectura 
         try(BufferedReader lector= new BufferedReader (new FileReader(archivo))){
          String linea;
          
          while ((linea=lector.readLine())!=null){
             System.out.println(linea); 
         }
         } catch(IOException error){
         System.out.println("Hay un error en la escritura:"+error);
           }
  }
}
