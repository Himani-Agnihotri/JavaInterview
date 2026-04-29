package Immutable;

import java.util.ArrayList;
import java.util.List;

public class MyImmutableClassMain {
    public static void main(String args[]){
        List<Object> petnames = new ArrayList<>();
        petnames.add("sj");
        petnames.add("pj");

        MyImmutableClass obj = new MyImmutableClass("myname",petnames);
        obj.getPetnamelist().add("pt");
        System.out.println(obj.getPetnamelist());

    }
}
