package stack;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.EmptyStackException;

public class Stack {
    int capacity;
    int[] arr;
    int top;
    Stack(){
        capacity=10;
        arr=new int[capacity];
        top=-1;
    }

    public void push(int num){
        if(top==capacity-1){
            int size=2*capacity;
            int[] arr1=new int[size];
            for(int i=0;i<capacity;i++){
                arr1[i]=arr[i];
            }
            arr=arr1;
        }
            arr[++top]=num;
    }
    public int pop(){
        if(top==-1){
            System.out.println("UnderFlow,Stack is empty");
            throw new EmptyStackException();
        }
           return arr[top--];

    }
    public int peek(){
        if(top==-1){
            System.out.println("UnderFlow,Stack is empty");
            throw new EmptyStackException();
        }
        return arr[top];
    }

    @Override
    public String toString() {
        StringBuilder str=new StringBuilder();
        str.append("[ ");
        for(int i=0;i<=top;i++){
            str.append(arr[i]);
            if(i<top) {
                str.append(", ");
            }
        }
        str.append(" ]");
        return str.toString();
    }
}

