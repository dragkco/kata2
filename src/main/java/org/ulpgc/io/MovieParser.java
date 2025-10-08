package org.ulpgc.io;

import org.ulpgc.model.Movie;

public interface MovieParser {
    Movie parse(String str);
}
