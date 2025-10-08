package org.ulpgc;

import org.ulpgc.io.RemoteMovieLoader;
import org.ulpgc.model.Movie;

import java.io.*;
import java.util.List;


public class Main {
    public static void main(String[] args) throws IOException {
        List<Movie> movies = new RemoteMovieLoader().loadAll();
        System.out.println(movies.size());
    }

}