package application;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Employee> listaFunc = new ArrayList<>();

        System.out.print("Diga o numero de funcionarios: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            System.out.println("Employee #" + i + "data: ");
            System.out.print("Outsourced (y/n): ");
            char ch = sc.next().charAt(0);
            System.out.print("Digite o nome");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Digite horas: ");
            int hours = sc.nextInt();
            System.out.print("Valor por hora: ");
            double valuePerHour = sc.nextDouble();

            if(ch == 'y'){
                System.out.print("Additional Charge:" );
                double additionalCharge = sc.nextDouble();
                listaFunc.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            } else {
                listaFunc.add(new Employee(name, hours, valuePerHour));
            }

        }
        System.out.println();
        System.out.println("PAYMENTS: ");
        for (Employee emp : listaFunc){
            System.out.println(emp.getName() + " - $" + emp.payment());
        }


        sc.close();
    }
}
