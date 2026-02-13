package org.cuatroviento;

public class Post {
	

	    private String titulo;
	    private String contenido;

	    public Post(String titulo, String contenido) {
	        this.titulo = titulo;
	        this.contenido = contenido;
	    }

	    public Post() {
	        this.titulo = "Esto es el titulo";
	        this.contenido = "Esto es el contenido";
	    }

	    public String getTitulo() {
	        return titulo;
	    }

	    public String getContenido() {
	        return contenido;
	    }

	    public void showPost() {
	        System.out.println("Post #" + titulo + ": " + contenido);
	    }

	 
	    public String toString() {
	        return "Post #" + titulo + ": " + contenido;
	    }
	}
	
	

