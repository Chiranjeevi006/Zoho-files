package stack;



public class Main {
    public static void main(String[] args) {
        Stack stack=new Stack();
        stack.push(5);
        stack.push(4);
        stack.push(2);
        stack.push(1);
        stack.push(5);
        stack.push(1);
        stack.push(8);
        System.out.println(stack);
        System.out.println(stack.pop());
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack);
    }
}
