package Immutable;

import java.util.ArrayList;
import java.util.List;

final class MyImmutableClass {
    private final String name;
    private final List<Object> petnamelist;


    public String getName() {
        return name;
    }

    public List<Object> getPetnamelist() {
        return new ArrayList<>(petnamelist);
    }

    MyImmutableClass(String name, List<Object> petnamelist) {
        this.name = name;
        this.petnamelist = petnamelist;
    }
}
