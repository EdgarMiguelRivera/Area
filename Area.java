package Area;
import java.util.Scanner;
public class Area {
    public static void main(String[] args){
        Scanner sca = new Scanner(System.in);
        double radio;
        final double Pi=3.1416;
        System.out.println("Ingrese el radio de su circulo");
        radio= sca.nextDouble();
        double total=(radio*radio)*Pi;
        System.out.println("El area es: "+total);

}
}
