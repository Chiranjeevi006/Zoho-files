package heap;

public class Main {
    public static void main(String[] args) throws Exception {
        Heap<Integer> heap=new Heap<>();
        heap.insert(22);
        heap.insert(25);
        heap.insert(23);
        heap.insert(12);
        heap.insert(10);
        //System.out.println(heap.remove());
        heap.insert(5);
        heap.insert(2);
        heap.insert(0);
        heap.insert(1);
        System.out.println(heap);
        System.out.println(heap.minHeap());
        System.out.println(heap);
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println(heap);
        System.out.println(heap.remove());
        System.out.println(heap);
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println(heap.remove());
        System.out.println();
        //heap.minHeap();
    }
}
