package org.Demo;

public class Dev {
    Computer com;

    public void setCom(Computer com) {
        this.com = com;
    }

    void build(){
        com.type();
        System.out.println("Working on it......!");
    }
}
