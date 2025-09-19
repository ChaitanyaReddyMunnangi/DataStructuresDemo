package UiGames;

public class StackImpl {
    public static void main(String[] args) {
        StackCls stack = new StackCls(5);
        stack.push(10);
        stack.push(20);
        System.out.println(stack.size());
        System.out.println(stack.peak());
        stack.pop();
        System.out.println(stack.size());
        stack.push(30);
        stack.push(40);
        System.out.println(stack.size());
        stack.push(50);
        stack.push(60);
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}