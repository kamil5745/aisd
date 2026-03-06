public class CustomLinkedList {
    private LinkedNode start;

    public CustomLinkedList(int someValue) {
        start = new LinkedNode(someValue);
    }

    public void addToStart(int someValue){
        if (start == null){
            start = new LinkedNode(someValue);
        } else {
            LinkedNode newNode = new LinkedNode(someValue);
            newNode.nextNode = start;
            start.prevNode = newNode;
            start = newNode;
        }
    }
    public void deleteFromStart() {
        if (start != null){
            start = start.nextNode;
            if (start != null) {
                start.prevNode = null;
            }
        } else {
            System.out.println("List is empty");
        }
    }
    public void addToEnd(int someValue){
        if (start == null) {
            addToEnd(someValue);
            return;
        }
        LinkedNode pointer = start;
        while (pointer.nextNode != null) {
            pointer = pointer.nextNode;
        }
        LinkedNode newNode = new LinkedNode(someValue);
        pointer.nextNode = newNode;
        newNode.prevNode = pointer;
    }
    public void deleteFromEnd(){
        if (start == null){
            System.out.println("List is empty");
            return;
        }
        if (start.nextNode == null){
            start = null;
            return;
        }
        LinkedNode pointer = start;
        while (pointer.nextNode.nextNode != null){
            pointer = pointer.nextNode;
        }
        pointer.nextNode.prevNode = null;
        pointer.nextNode = null;
    }
    
}
