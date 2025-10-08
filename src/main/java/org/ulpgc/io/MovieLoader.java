package org.ulpgc.io;

import org.ulpgc.model.Movie;

import java.util.List;

public interface MovieLoader {
    List<Movie> loadAll();
}
