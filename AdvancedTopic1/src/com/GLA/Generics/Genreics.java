package com.GLA;

import java.util.ArrayList;

public class Genreics {
    public  static void main(String[] args) {
        ArrayList list=new ArrayList();
        list.add(10);
        list.add("Priya");
        list.add(111.222);
        list.add("A");

        System.out.println(list);


       int index=(int)list.get(0);
        System.out.println("index 0 :-  "+index);
    }
}
