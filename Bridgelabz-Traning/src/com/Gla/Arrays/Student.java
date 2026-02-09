package com.Gla.Arrays;

public class Student {
int age;
int rollNo;
String name;

public void printInfo()
{
    System.out.println("Name : "+name);
    System.out.println("Age : "+age);
    System.out.println("Roll No : "+rollNo);
}
public static void main(String[] args) {
    Student s1=new Student();
    int a=s1.age=12;
    int r=s1.rollNo=1;
        String name=s1.name="Ram";
    s1.printInfo();
System.out.println("--------------------------------------------------");
    Student s2=new Student();
    int a1=s2.age=13;
    int r1 =s2.rollNo=2;
    String name1=s1.name="raju";
    s1.printInfo();
}
}
