package org.ulpgc.io;

import org.ulpgc.model.Movie;

public class TsvMovieParser implements MovieParser{
    @Override
    public Movie parse(String str) {
        return null;
    }

    private Movie parse(String[] split){
        return new Movie(split[2], toInt(split[7]));
    }

    private static int toInt(String s){
        if(s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
