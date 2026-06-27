//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.insert(12);
        list.insert(13);
        list.insert(14);
        list.insert(15);
        list.insert(16);
        list.insertAtBegining(06);
        list.insertAtEnd(25);
        list.insertATPosition(0,0);
        list.display();
        list.reverse();
        list.display();
    }
}