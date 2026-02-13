package org.cuatroviento;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Blog blog = new Blog();
        Scanner console = new Scanner(System.in);

     
        for (int i = 0; i < 15; i++) {
            blog.addPost(new Post());
        }

        boolean continuar = true;

        while (continuar) {

            System.out.println("\n=== MENÚ DE ACTIVIDADES ===");
            System.out.println("1. Ejercicio 5 (addPost)");
            System.out.println("2. Ejercicio 6 (getPost + showPost)");
            System.out.println("3. Ejercicio 7 (comprobar y eliminar)");
            System.out.println("4. Ejercicio 8 (mostrar 10 primeros)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            int opcion;
            opcion=console.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("\nEjercicio 5:");
                    Post nuevo = new Post("Titulo creado", "Post creado desde Main");
                    blog.addPost(nuevo);
                    System.out.println("Post añadido al blog.");
                    break;

                case 2:
                    System.out.println("\nEjercicio 6:");
                    Post p = blog.getPost(1);
                    if (p != null) {
                        p.showPost();
                    } else {
                        System.out.println("No existe el post.");
                    }
                    break;

                case 3:
                    System.out.println("\nEjercicio 7:");
                    Post postAEliminar = blog.getPost(1);
                    if (postAEliminar != null) {
                        blog.removePost(1);
                        System.out.println("Post eliminado.");
                    } else {
                        System.out.println("No existe el post.");
                    }
                    break;

                case 4:
                    System.out.println("\nEjercicio 8:");
                    for (int i = 0; i < 10; i++) {
                        Post temp = blog.getPost(i);
                        if (temp != null) {
                            System.out.println(temp.toString());
                        }
                    }
                    break;

                case 0:
                    continuar = false;
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

      
    }
}
