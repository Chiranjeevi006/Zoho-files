package heap;

import java.util.ArrayList;
import java.util.Arrays;

public class Heap<T extends Comparable<T>> {

    private ArrayList<T> arr;

    Heap(){
        arr=new ArrayList<>();
    }

    public int left(int index){
        return index*2+1;
    }

    public int right(int index){
        return index*2+2;
    }

    public int parent(int index){
        return (index-1)/2;
    }

    public void insert(T data){
        arr.add(data);
        upHeap(arr.size()-1);
    }

    public T remove(){
        if(arr.size()==0){
            throw new NullPointerException("Empty heap");
        }
        T data=arr.get(0);
        if(arr.size()==1){
            arr.remove(0);
            return data;
        }
        arr.set(0,arr.remove(arr.size()-1));
        downHeap(0);
        return data;
    }

    public void upHeap(int n){
        if(n==0){
            return;
        }
        if(arr.get(n).compareTo(arr.get(parent(n)))<0){
            swap(n,parent(n));
            upHeap(parent(n));
        }
    }

    public void downHeap(int n){
        if(n>=arr.size()-1){
            return;
        }
        int left=left(n);
        int right=right(n);
        int min=n;
        if((left<arr.size())&&arr.get(min).compareTo(arr.get(left))>0){
            min=left;
        }
        if((right<arr.size())&&arr.get(min).compareTo(arr.get(right))>0){
            min=right;
        }
        if(min!=n){
            swap(n,min);
            downHeap(min);
        }
    }

    public void swap(int i,int j){
        T temp=arr.get(i);
        arr.set(i,arr.get(j));
        arr.set(j,temp);
    }

    public String toString(){
        return arr.toString();
    }
    //ArrayList<T> dummy=arr;
//    public ArrayList<T> minHeap(){
//        ArrayList<T> arr1=new ArrayList<>(arr);
//        ArrayList<T> sort=new ArrayList<>();
//        while(!arr1.isEmpty()){
//            sort.add(this.remove());
//        }
//        return sort;
//    }
    public ArrayList<T> minHeap() {
        Heap<T> temp = new Heap<>();

        // copy all elements into temp heap
        for (T val : this.arr) {
            temp.insert(val);
        }

        ArrayList<T> sorted = new ArrayList<>();

        while (temp.arr.size() > 0) {
            sorted.add(temp.remove());
        }

        return sorted;
    }
}
