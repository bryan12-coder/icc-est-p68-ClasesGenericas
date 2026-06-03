import models.Caja;
import models.Par;

public class App {
    public static void main(String[] args) throws Exception {
        
        Caja<Integer> t = new Caja<>();
        Caja<String> t2= new Caja<>();
        Caja<Double> t4=new Caja<>();
        Caja<Boolean> t3=new Caja();
        t.setObjeto(100);
        t2.setObjeto("Hola mundo");
        t4.setObjeto(9.75);
        t3.setObjeto(false);

        System.out.println("Caja de texto: " +  t2.getObjeto());
        System.out.println("Caja entero: " + t.getObjeto());
        System.out.println("Caja decima: " + t4.getObjeto());
        System.out.println("¿La caja de texto esta vacia?: " + t3.getObjeto());

        System.out.println();

        Par<Integer , String> n1= new Par<>();
        Par<String, Integer> n2= new Par<>();
        Par<String, Double> n3= new Par<>();
        n1.establecerClave(1);
        n1.establecerValor("Juan Perez");
        n2.establecerClave("Edad");
        n2.establecerValor(20);
        n3.establecerClave("Promedio");
        n3.establecerValor(8.75);
        System.out.println("Clave: " + n1.getClave() + "|  Valor " +  n1.getValor() );
        System.out.println("Clave: " + n2.getClave() +  "| Valor" + n2.getValor());
        System.out.println("Clave : " + n3.getClave() + " |  Valor" + n3.getValor());
        


    }
}
