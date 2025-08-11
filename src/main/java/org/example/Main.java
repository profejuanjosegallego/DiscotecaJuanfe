package org.example;


import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado= new Scanner(System.in);
        String verde="\u001B[32m";
        System.out.println(verde+"*** Discoteca Perro Negro ***");
        System.out.println("Bienvenido: 🐺");
        System.out.println("************************************");

        System.out.println("Gracias por visitarnos, comenzaremos la reserva: ");
        System.out.println("Digita tu documento de identidad: ");
        String documento=leerTeclado.nextLine();

        System.out.println("Digita el año de nacimiento: ");
        Integer año=leerTeclado.nextInt();
        System.out.println("Digita el mes de nacimiento: ");
        Integer mes=leerTeclado.nextInt();
        System.out.println("Digita el dia de nacimiento: ");
        Integer dia=leerTeclado.nextInt();

        //Programando fechas:
        LocalDate fechaNacimiento=LocalDate.of(2025,8,1);
        LocalDate fechaHoy=LocalDate.now();
        Long dias= ChronoUnit.DAYS.between(fechaNacimiento,fechaHoy);
        Long meses=ChronoUnit.MONTHS.between(fechaNacimiento,fechaHoy);
        Long años=ChronoUnit.YEARS.between(fechaNacimiento,fechaHoy);;

        System.out.println("Nacio en: "+fechaNacimiento);
        System.out.println("Hoy es: "+fechaHoy);
        System.out.println("En meses usted tiene: "+meses);
        System.out.println("En dias usted tiene: "+dias);
        System.out.println("En años usted tiene: "+años);


    }
}