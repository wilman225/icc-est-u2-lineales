package lineales;

import java.util.Stack;

public class StackEjemplos {
     public StackEjemplos(){
        runEjemplo1();
        runEjemplo2();
    }

    private void runEjemplo1() {
        System.out.println("E1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;
        
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;


        //Elemento que esta en el peek
        System.out.println("Top" + stack[size-1]);

        //Pop
        int value = stack[--size];
        System.out.println("Saque el numero" + value );
        System.out.println("Nuevo valor" + stack[size-1] );
        System.out.println("Tamaño" + size );
        System.out.println("Tamaño" + stack.length );

        
    }

    private void runEjemplo2(){
        System.out.println("\nE2 ->  Stakc");
        
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack );

        //Para bajar complejidad de un metodo crear una varieable y retornar la variable 

    }
    
}

    

