import java.util.*;

public class Msg {
    class MyHashMap {

        class Node {
            int key;
            int value;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        LinkedList<Node> ll = new LinkedList<Node>();

        public MyHashMap() {

        }

        public void put(int key, int value) {
            remove(key);
            ll.add(new Node(key, value));
        }

        public int get(int key) {
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    return ll.get(i).value;
                }
            }
            return -1;
        }

        public void remove(int key) {
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    ll.remove(i);
                }
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add("cae");
        a.add("lop");
        System.out.println(a);
    }
}
