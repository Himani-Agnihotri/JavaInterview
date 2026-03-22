package Atomic;

public class SharedResource {

    int counter;

    public void increment(){
        counter++;
    }

    public int getCounter(){
        return counter;
    }

}
