package com.hemanth;




public class Dev {

    private  Computer comp;
    private int age ;
    public Dev(){
        System.out.println("DEC");
    }
//    public Dev(Laptop laptop) {
//        this.laptop =  laptop;
////        this.age = age;
//        System.out.println("con");
//    }

//    public int getAge() {
//        return age;
//    }
//
////    public Laptop getLaptop() {
////        return laptop;
////    }
////
////    public void setLaptop(Laptop laptop) {
////        this.laptop = laptop;
////    }
////
//    public void setAge(int age) {
//        this.age = age;
//    }

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public void build(){


        System.out.println("Working on Project");
        comp.complie();
    }
}
