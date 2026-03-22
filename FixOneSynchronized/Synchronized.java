package FixOneSynchronized;

public class Synchronized {

    public int counter;

    public synchronized void increment(){
        counter++;
    }

    public int getCounter(){
        return counter;
    }
}
