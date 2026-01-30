package model;

public class Timemachine {
    private int id;
    private String name;
    private int capacity;
    private boolean status;
    public Timemachine(int id, String name, int capacity, boolean status){
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.status = status;
    }
    public int getId(){
        return id;
    }
}
