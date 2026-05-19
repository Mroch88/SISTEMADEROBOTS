/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaderobots;

/**
 *
 * @author maria
 */
public class Robot1 extends Registro implements Volar {

    public Robot1() {
    }

    public Robot1(String identificador, double nivel_bat) {
        super(identificador, nivel_bat);
    }

    @Override
    public void volar() {

        System.out.println("ESTA VOLANDO SOBRE LA ZONA DE EXPLORACION");

    }
    
     @Override
    void tarea() {

        System.out.println("ANALIZA EL TERRENO CON SUS SENSORES");

    }
    
}
