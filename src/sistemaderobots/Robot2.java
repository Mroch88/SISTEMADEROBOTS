/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaderobots;

/**
 *
 * @author maria
 */
public class Robot2 extends Registro implements Sumergirse {

    public Robot2() {
    }

    public Robot2(String identificador, double nivel_bat) {
        super(identificador, nivel_bat);
    }

    @Override
    public void sumergirse() {

        System.out.println("ESTA SUMERGIENDOSE A GRAN PROFUNDIDAD");

    }

    @Override
    void tarea() {

        System.out.println("RECOGE MUESTRAS DEL FONDO MARINO");

    }

}
