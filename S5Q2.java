// Repository: https://github.com/Lepicman/DSA-Homeworks

import java.util.*;

public class S5Q2 {
    public static <T> List<T> finder(Stack<T> s, Queue<T> q){
        Stack<T> stemp = new Stack<>();
        List<T> list = new ArrayList<>();

        while (!s.isEmpty()) {
            T x = s.pop();
            stemp.push(x);

            if(list.contains(x))
                continue;

            boolean found = false;
            for (int i = 0; i < q.size(); i++) {
                T y = q.remove();
                if (Objects.equals(x, y))
                    found = true;
                q.add(y);
            }

            if (found)
                list.add(x);
        }

        while (!stemp.isEmpty())
            s.push(stemp.pop());

        return list;
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= 20; i++)
            s.push(i);
        for (int i = 1; i <= 20; i++)
            s.push(i);
        for (int i = 2; i <= 20; i += 2)
            q.add(i);

        System.out.println(finder(s, q));
    }
}