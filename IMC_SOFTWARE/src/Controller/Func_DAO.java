/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import static View.Inicio_GUI.ALTURA_TXT;
import static View.Inicio_GUI.IMG1_IMG;
import static View.Inicio_GUI.PESO_TXT;
import javax.swing.ImageIcon;


public class Func_DAO {
    public static double alt=0,peso=0,imc=0,res=0;
    public static  String caminhoImagem = "";
    
            public static void soma(){
   peso = Double.parseDouble(PESO_TXT.getText());
        alt = Double.parseDouble(ALTURA_TXT.getText());
       imc = (peso/(alt*alt));
       if(imc <= 18.5){
          caminhoImagem = "C:\\Users\\FF\\Documents\\NetBeansProjects\\Software\\Imagem\\IMG1.png";
       }
       else if(imc >= 18.5 && imc <= 24.9){
        caminhoImagem = "C:\\Users\\FF\\Documents\\NetBeansProjects\\Software\\Imagem\\IMG2.png";
       }
      else if (imc > 24.9 && imc <= 29.9){
       caminhoImagem = "C:\\Users\\FF\\Documents\\NetBeansProjects\\Software\\Imagem\\IMG3.png";
       }
      else if(imc > 30){
      caminhoImagem = "C:\\Users\\FF\\Documents\\NetBeansProjects\\Software\\Imagem\\IMG4.png";
}
      else{
    caminhoImagem = "C:\\Users\\FF\\Documents\\NetBeansProjects\\Software\\Imagem\\IMG5.png";
      }
         IMG1_IMG.setIcon(new ImageIcon(caminhoImagem));
        IMG1_IMG.setVisible(true);
  }    
            public static void limpar(){
            IMG1_IMG.setIcon(null);
            PESO_TXT.setText(" ");
            ALTURA_TXT.setText(" ");
            }
}
