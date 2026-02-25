package examen4.baraja;

import examen4.carta.Carta;
import examen4.enumerados.Palos;
import examen4.excepciones.ApuestaEnNegativo;

import javax.swing.*;
import java.util.Scanner;

public class Baraja {
    //Atributos
    Carta carta;
    int monedero = 10;

    //Constructor
    public Baraja() {
        System.out.print("BIENVENIDO AL JUEGO SIETE Y MEDIO\n" +
                "============================\n" +
                "* Baraja nueva creada\n" +
                "------------------------\n" +
                "* Se remuve la baraja\n" +
                "------------------------\n" +
                "* JUGADOR\n" +
                "-----------\n");
    }

    //Getters y setters

    //Métodos
    public void jugar(){
        int apuesta = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Dinero para apostar?:");
        apuesta = sc.nextInt();
        System.out.print("<> Jugada 1 - Monedero: "+monedero+"\n" +
                "~~~~~~~~~~~~~~~~~~~\n");
        try {
            do {
                if (apuesta>10)
                    System.out.println("Cantidad de apuesta superior a la del mondero.");
                else if (apuesta < 0) {
                    throw new ApuestaEnNegativo("APUESTA INFERIOR A 0€");
                }else{
                    System.out.println("Dinero a apostar: " + apuesta);
                    monedero -= apuesta;
                    getCarta();
                }
            }while (apuesta<monedero);
        }catch (ApuestaEnNegativo ane){
            System.out.println(ane.getMessage());
        }
    }

    private void getCarta(){
        int numero;
        numero = (int)(((Math.random()*(10+1)-1)+10));
        switch (numero){

        }
    }
}
