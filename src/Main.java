import java.util.Scanner;
import java.util.Random;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Calculadora básica");
            System.out.println("2. Validación de contraseña");
            System.out.println("3. Número primo");
            System.out.println("4. Suma de números pares");
            System.out.println("5. Conversión de temperatura");
            System.out.println("6. Contador de vocales");
            System.out.println("7. Factorial");
            System.out.println("8. Juego de adivinanza");
            System.out.println("9. Intercambiar números");
            System.out.println("10. Tabla de multiplicar");
            System.out.println("0. Salir");

            opcion = leerEntero("Seleccione una opción: ");

            switch(opcion) {

                case 1:
                    calculadora();
                    break;

                case 2:
                    validarContrasena();
                    break;

                case 3:
                    numeroPrimo();
                    break;

                case 4:
                    sumaPares();
                    break;

                case 5:
                    conversionTemperatura();
                    break;

                case 6:
                    contadorVocales();
                    break;

                case 7:
                    factorial();
                    break;

                case 8:
                    juegoAdivinanza();
                    break;

                case 9:
                    intercambio();
                    break;

                case 10:
                    tablaMultiplicar();
                    break;

            }

        } while(opcion != 0);

        System.out.println("Programa finalizado.");
    }

    // VALIDAR NUMEROS CON TRY CATCH

    public static int leerEntero(String mensaje) {
        int numero = 0;
        boolean valido = false;

        while(!valido) {
            try {
                System.out.print(mensaje);
                numero = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch(Exception e) {
                System.out.println("Ingrese un número válido.");
            }
        }

        return numero;
    }

    // 1 CALCULADORA

    public static void calculadora() {

        int a = leerEntero("Ingrese primer número: ");
        int b = leerEntero("Ingrese segundo número: ");

        System.out.println("1 Suma");
        System.out.println("2 Resta");
        System.out.println("3 Multiplicación");
        System.out.println("4 División");

        int op = leerEntero("Seleccione operación: ");

        switch(op) {

            case 1:
                System.out.println("Resultado: " + (a+b));
                break;

            case 2:
                System.out.println("Resultado: " + (a-b));
                break;

            case 3:
                System.out.println("Resultado: " + (a*b));
                break;

            case 4:
                if(b != 0)
                    System.out.println("Resultado: " + (a/b));
                else
                    System.out.println("No se puede dividir entre cero");
                break;
        }
    }

    // 2 CONTRASEÑA

    public static void validarContrasena() {

        String pass;

        do {

            System.out.print("Ingrese contraseña: ");
            pass = sc.nextLine();

            if(!pass.equals("1234"))
                System.out.println("Contraseña incorrecta");

        } while(!pass.equals("1234"));

        System.out.println("Acceso concedido");
    }

    // 3 NUMERO PRIMO

    public static void numeroPrimo() {

        int n = leerEntero("Ingrese número: ");

        if(esPrimo(n))
            System.out.println("Es número primo");
        else
            System.out.println("No es primo");
    }

    public static boolean esPrimo(int n) {

        if(n <= 1) return false;

        for(int i=2; i<n; i++) {

            if(n % i == 0)
                return false;
        }

        return true;
    }

    // 4 SUMA PARES

    public static void sumaPares() {

        int suma = 0;
        int num;

        while(true) {

            num = leerEntero("Ingrese número (0 para salir): ");

            if(num == 0)
                break;

            if(num % 2 == 0)
                suma += num;
        }

        System.out.println("Suma de pares: " + suma);
    }

    // 5 TEMPERATURA

    public static void conversionTemperatura() {

        System.out.println("1 Celsius a Fahrenheit");
        System.out.println("2 Fahrenheit a Celsius");

        int op = leerEntero("Seleccione: ");

        double temp;

        System.out.print("Ingrese temperatura: ");
        temp = Double.parseDouble(sc.nextLine());

        if(op == 1)
            System.out.println("Resultado: " + (temp*9/5+32));

        else if(op == 2)
            System.out.println("Resultado: " + ((temp-32)*5/9));
    }

    // 6 VOCALES

    public static void contadorVocales() {

        System.out.print("Ingrese texto: ");
        String texto = sc.nextLine();

        int contador = 0;

        for(char c : texto.toLowerCase().toCharArray()) {

            if("aeiou".indexOf(c) != -1)
                contador++;
        }

        System.out.println("Vocales: " + contador);
    }

    // 7 FACTORIAL

    public static void factorial() {

        int n = leerEntero("Ingrese número: ");

        if(n < 0) {
            System.out.println("No puede ser negativo");
            return;
        }

        int fact = 1;

        for(int i=1;i<=n;i++)
            fact *= i;

        System.out.println("Factorial: " + fact);
    }

    // 8 ADIVINANZA

    public static void juegoAdivinanza() {

        Random r = new Random();
        int secreto = r.nextInt(100)+1;

        int intento;

        do {

            intento = leerEntero("Adivine el número (1-100): ");

            if(intento < secreto)
                System.out.println("Mayor");

            else if(intento > secreto)
                System.out.println("Menor");

        } while(intento != secreto);

        System.out.println("Correcto!");
    }

    // 9 PASO POR REFERENCIA

    static class Numero {
        int valor;
    }

    public static void intercambio() {

        Numero a = new Numero();
        Numero b = new Numero();

        a.valor = leerEntero("Ingrese número A: ");
        b.valor = leerEntero("Ingrese número B: ");

        System.out.println("Antes: A="+a.valor+" B="+b.valor);

        intercambiar(a,b);

        System.out.println("Después: A="+a.valor+" B="+b.valor);
    }

    public static void intercambiar(Numero x, Numero y) {

        int temp = x.valor;
        x.valor = y.valor;
        y.valor = temp;
    }

    // 10 TABLA

    public static void tablaMultiplicar() {

        int n = leerEntero("Ingrese número: ");

        for(int i=1;i<=10;i++)
            System.out.println(n + " x " + i + " = " + (n*i));
    }

}