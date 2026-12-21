import java.util.Scanner;

public class Calculadora {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: No se puede dividir por cero.");
        }
        return a / b;
    }

    public static double potencia(double a, double b) {
        if (a < 0 && b != Math.floor(b)) {
            throw new ArithmeticException("Error: Base negativa no admite exponente fraccionario.");
        }
        return Math.pow(a, b);
    }

    public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        
        System.out.print("Ingresa el primer número: ");
		double num1 = scanner.nextDouble();
        
        System.out.print("Ingresa el segundo número: ");
		double num2 = scanner.nextDouble();
        
        System.out.print("Elige la operación (+, -, *, /, ^): ");
        String operacion = scanner.next();
        
        double resultado = 0;
        boolean error = false;

        switch (operacion) {
            case "+":
                resultado = sumar(num1, num2);
                break;
            case "-":
                resultado = restar(num1, num2);
                break;
            case "*":
                resultado = multiplicar(num1, num2);
                break;
            case "/":
                try {
                    resultado = dividir(num1, num2);
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                    error = true;
                }
                break;
            case "^":
                try {
                    resultado = potencia(num1, num2);
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                    error = true;
                }
                break;
            default:
         		System.out.println("Operación no valida.");
				error = true;
                break;
        }

        if (!error) {
            System.out.println("El resultado es: " + resultado);
        }
        
        scanner.close();
    }
}
