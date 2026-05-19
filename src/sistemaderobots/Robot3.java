/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaderobots;

/**
 *
 * @author maria
 */
public class Robot3 extends Registro implements EnviarDatos {

    public Robot3() {
    }

    public Robot3(String identificador, double nivel_bat) {
        super(identificador, nivel_bat);
    }

    @Override
    public void enviardatos() {

        System.out.println("ENVIA DATOS AL CENTRO DE CONTROL");

    }

    @Override
    void tarea() {

        System.out.println("ESCANEA LA ZONA DESDE EL AIRE");

    }

}
