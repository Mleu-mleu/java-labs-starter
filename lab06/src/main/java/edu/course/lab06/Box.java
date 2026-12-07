package edu.course.lab06;

public class Box<T>{
    private T box;
    public Box(T box){
        this.box = box;
    }
    public T get(){
        return box;
    }
    public void set(T box){
        this.box = box;
    }
}
