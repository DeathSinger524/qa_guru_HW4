package ru.ninelifecat;

public class Main {
    public static void main(String[] args) {
        int numberOne = 22;
        int numberTwo = 23;
        double doubleOne = 1.2;

        int max = Integer.MAX_VALUE;
        int result = max + 1;

        //Операции с типом данных int
        System.out.println(numberOne + numberTwo);
        System.out.println(numberOne - numberTwo);
        System.out.println(numberOne * numberTwo);
        System.out.println(numberOne / numberTwo);

        //Операции с разными типами данных
        System.out.println(numberOne + numberTwo - doubleOne);

        //Логические операции
        System.out.println(numberOne > numberTwo);
        System.out.println(numberOne <= numberTwo);

        //Переполнение
        System.out.println(result);

    }

}