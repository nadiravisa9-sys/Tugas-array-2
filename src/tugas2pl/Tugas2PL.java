/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas2pl;

/**
 *
 * @author NADIRA
 */
public class Tugas2PL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String data [][] = {
            {"ABDUL", "\t0895646668991", "Kediri"},
            {"KUSNO", "0895646668992", "Trenggalek"},
            {"PONTRAN", "0895646668999", "Bojonegoro"}};
        
        System.out.println("NAMA\t\tAlamat\t\tTELEPON");
        
        for (int i=0; i < data.length; i++){
            System.out.println(data[i][0]+ "\t\t"+ data[i][2]+ "\t" + data[i][1]);
        }
        }
    }
    

