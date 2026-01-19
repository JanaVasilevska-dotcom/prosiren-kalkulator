package Pkalkulator;
import java.util.Scanner;
import java.lang.Math;
public class Prosiren_kalkulator {
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        boolean working = true;
	        System.out.println("=== Добредојдовте во Напреден Калкулатор ===");
	        System.out.println("Операции што може да ги користите:");
	        System.out.println(" +  собирање");
	        System.out.println(" -  одземање");
	        System.out.println(" *  множење");
	        System.out.println(" /  делење");
	        System.out.println(" ^  степенување (a^b)");
	        System.out.println(" √  квадратен корен (√a)");
	        System.out.println(" %  остаток (a%b)");
	        System.out.println(" abs апсолутна вредност (abs a)");
	        System.out.println(" sin синус (sin a)");
	        System.out.println(" cos косинус (cos a)");
	        System.out.println(" tan тангенс (tan a)");      
	        while (working) {
	            System.out.print("\nВнесете операција: ");
	            String operacija = input.next();
	            if (operacija.equalsIgnoreCase("exit")) {
	                System.out.println("Излегувате од калкулаторот. Пријатен ден!");
	                break;
	            }
	            double a, b, rezultat;
	            if (operacija.equals("√") || operacija.equalsIgnoreCase("abs")
	                    || operacija.equalsIgnoreCase("sin")
	                    || operacija.equalsIgnoreCase("cos")
	                    || operacija.equalsIgnoreCase("tan")) {
	                System.out.print("Внесете број: ");
	                a = input.nextDouble();
	                switch (operacija) {
	                    case "√":
	                        rezultat = Math.sqrt(a);
	                        System.out.println("√" + a + " = " + rezultat);
	                        break;
	                    case "abs":
	                        rezultat = Math.abs(a);
	                        System.out.println("|" + a + "| = " + rezultat);
	                        break;
	                    case "sin":
	                        rezultat = Math.sin(Math.toRadians(a));
	                        System.out.println("sin(" + a + ") = " + rezultat);
	                        break;
	                    case "cos":
	                        rezultat = Math.cos(Math.toRadians(a));
	                        System.out.println("cos(" + a + ") = " + rezultat);
	                        break;
	                    case "tan":
	                        rezultat = Math.tan(Math.toRadians(a));
	                        System.out.println("tan(" + a + ") = " + rezultat);
	                        break;
	                }
	            } else {
	                System.out.print("Внесете го првиот број: ");
	                a = input.nextDouble();
	                System.out.print("Внесете го вториот број: ");
	                b = input.nextDouble();
	                switch (operacija) {
	                    case "+":
	                        rezultat = a + b;
	                        System.out.println(a + " + " + b + " = " + rezultat);
	                        break;
	                    case "-":
	                        rezultat = a - b;
	                        System.out.println(a + " - " + b + " = " + rezultat);
	                        break;
	                    case "*":
	                        rezultat = a * b;
	                        System.out.println(a + " * " + b + " = " + rezultat);
	                        break;
	                    case "/":
	                        if (b == 0) {
	                            System.out.println(" Грешка: не може да се дели со нула!");
	                        } else {
	                            rezultat = a / b;
	                            System.out.println(a + " / " + b + " = " + rezultat);
	                        }
	                        break;
	                    case "^":
	                        rezultat = Math.pow(a, b);
	                        System.out.println(a + " ^ " + b + " = " + rezultat);
	                        break;
	                    case "%":
	                        rezultat = a % b;
	                        System.out.println(a + " % " + b + " = " + rezultat);
	                        break;
	                    default:
	                        System.out.println(" Непозната операција: " + operacija);
	                        break;
	                }
	            }
	        }
	        input.close();
	    }
	}