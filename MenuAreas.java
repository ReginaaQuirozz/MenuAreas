import java.util.Scanner;
public class MenuAreas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char salir;
        do {
            System.out.println("--- Menu de Areas ---");
            System.out.println("1. Area del Cuadrado");
            System.out.println("2. Area del Triangulo");
            System.out.println("3. Area del Circulo");
            System.out.println("s. Salir");
            System.out.print("Seleccione una opcion: ");
            String opcion = sc. next();
            switch (opcion) {
                case "1":
                    System.out.print("ingrese el lado del cuadrado: ");
                    double lado = sc.nextDouble();
                    double areaCuadrado = lado * lado;
                    System.out.println("El area del cuadrado es: " + areaCuadrado);
                    break;
                case "2":
                    System.out.print("ingrese la base del triangulo: ");
                    double base = sc.nextDouble();
                    System.out.print("ingrese la altura del triangulo: ");
                    double altura = sc.nextDouble();
                    double areaTriangulo = (base * altura) / 2;
                    System.out.println("El area del triangulo es: " + areaTriangulo);
                    break;    
            }
        }
    }
    
}
