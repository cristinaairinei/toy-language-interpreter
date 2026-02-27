package model.adt;

import model.values.StringValue;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

public class MyFileTable implements MyIFileTable {
    //numele fișierului -> readerul cu care citim
    private final Map<StringValue, BufferedReader> fileTable;


    public MyFileTable() { //in constr->open files
        this.fileTable = new HashMap<>();
    }

    // Vf dacă un fisier este deja deschis
    @Override
    public boolean isDefined(StringValue key) {
        return fileTable.containsKey(key);
    }

    // reader-ul asociat unui fișier
    @Override
    public BufferedReader lookup(StringValue key) {
        return fileTable.get(key);
    }

    // add un fișier nou  dupa ce il deschidem
    @Override
    public void put(StringValue key, BufferedReader value) {
        fileTable.put(key, value);
    }

    // delete file dupa ce il inchidem
    @Override
    public void remove(StringValue key) {
        fileTable.remove(key);
    }


    @Override
    public Map<StringValue, BufferedReader> getContent() {
        return fileTable;
    }

    @Override
    public String toString() {
        return fileTable.toString();
    }
}
