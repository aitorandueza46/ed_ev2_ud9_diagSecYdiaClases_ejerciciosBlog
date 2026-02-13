package org.cuatroviento;
import java.util.ArrayList;

public class Blog {
	


	    private ArrayList<Post> posts;

	    public Blog() {
	        posts = new ArrayList<>();
	    }

	    public void addPost(Post post) {
	        posts.add(post);
	    }

	    public Post getPost(int index) {
	        if (index >= 0 && index < posts.size()) {
	            return posts.get(index);
	        }
	        return null;
	    }

	    public void removePost(int index) {
	        if (index >= 0 && index < posts.size()) {
	            posts.remove(index);
	        }
	    }

	    public int size() {
	        return posts.size();
	    }
	}

