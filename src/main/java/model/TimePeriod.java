package model;

public class TimePeriod {
    private int id;
    private String name;
    private String description;
    public TimePeriod(int id, String name, String description){
        this.id = id;
        this.name = name;
        this.description = description;
    }
    public int getId(){
        return id;
    }
}
