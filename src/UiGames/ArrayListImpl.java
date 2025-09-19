package UiGames;

public class ArrayListImpl {
    public static void main(String[] args) {
        ArrayList k = new ArrayList();
        k.add(33);
        k.add(34);
        System.out.println(k.size());
        System.out.println(k.get(1));
        k.remove(1);
        System.out.println(k.size());
        k.add(93);
        k.add(72);
        System.out.println(k.size());
        k.set(0,37);
        for (int i = 0; i< k.size(); i++){
            System.out.println(k.get(i));
        }
    }
}