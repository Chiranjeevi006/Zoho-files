package Generics;

public class Gen<T> {
    Object[] arr=new Object[10];
    int i=0;
    T obj;
//    Gen(T obj){
//        this.obj=obj;
//    }
    public void add(T data){
        arr[i++]=data;
    }
    public void show(){
        for(int j=0;j<i;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();
    }

    public int getI(Gen<?> a) {
        return i;
    }

    public T get(int index){
        if(index>=i){
            throw new IndexOutOfBoundsException();
        }
        return (T)arr[index];
    }

    public void type(){
        System.out.println(obj.getClass());
    }
}
class main{
    public static void main(String[] args) {
        Gen<Integer> arr=new Gen();
        arr.add(10);
        arr.add(20);
        arr.getI(arr);
        Gen<?> a=new Gen<String>();
        //arr.add("Hii");
        //String a=(String)arr.get(2);
        arr.show();
        System.out.println(arr.getClass());
    }
}
