package com.shpp.p2p.cs.vyukhnenko.assignment7;

/*
 * File: NameSurferDataBase.java
 * -----------------------------
 * This class keeps track of the complete database of names.
 * The constructor reads in the database from a file, and
 * the only public method makes it possible to look up a
 * name and get back the corresponding NameSurferEntry.
 * Names are matched independent of case, so that "Eric"
 * and "ERIC" are the same names.
 */

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;

public class NameSurferDataBase implements NameSurferConstants {
    private final HashMap<String , NameSurferEntry> dataFromFile = new HashMap<>();


	/* Constructor: NameSurferDataBase(filename) */

    /**
     * Creates a new NameSurferDataBase and initializes it using the
     * data in the specified file.  The constructor throws an error
     * exception if the requested file does not exist or if an error
     * occurs as the file is being read.
     */
    public NameSurferDataBase(String filename) {
        if(filename != null){
            try (BufferedReader br = new BufferedReader(new FileReader(filename))){
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.isBlank()) continue;
                    NameSurferEntry nse = new NameSurferEntry(line);
                    String nameNormalized = nse.getName().toLowerCase(Locale.ROOT);
                    dataFromFile.put(nameNormalized, nse);
                }
            } catch (IOException e) {
                throw new RuntimeException("Error reading database file: " + filename, e);
            }
        }
    }

	/* Method: findEntry(name) */

    /**
     * Returns the NameSurferEntry associated with this name, if one
     * exists.  If the name does not appear in the database, this
     * method returns null.
     */
    public NameSurferEntry findEntry(String name) {
        if (name != null){
            return dataFromFile.get(name.trim().toLowerCase(Locale.ROOT));
        }else{
            return null;
        }
    }
}

