import sun.font.CreatedFontTracker;

import java.util.LinkedList;

public class SmartList<E> {
    private LinkedList<E> items = new LinkedList<>();


    public void add(E item) {
        this.items.add(item);
    }
    public SmartList<E> sort(Sortable<E> s) {
        SmartList<E> dst = new SmartList<>();
        dst.items.addAll(items);
        for (int i = 0; i < dst.items.size(); i++) {
            E a = dst.items.get(i);
            for (int j = i + 1; j < dst.items.size(); j++) {
                E b = dst.items.get(j);
                int result = s.sort(a, b);
                if (result == 0) {      // a == b
                    continue;
                }
                if (result < 0) {       // a < b
                    E tmp = dst.items.get(i);
                    dst.items.set(i, dst.items.get(j));
                    dst.items.set(j, tmp);
                }
            }
        }
        return dst;
    }

    public SmartList<E> filter(Filterable<E> f) {
        SmartList<E> dst = new SmartList<>();
        for (E v : items) {
            if (f.filter(v)) {
                dst.items.add(v);
            }
        }
        return dst;
    }

    public <T> SmartList<T> map(Mappable<E,T> m) {   // так мы объявили дженерик Т не в классе (для всех), а только для данного метода (где он и нужен)
        SmartList<T> dst = new SmartList<>();
        for (E v : items) {
            dst.items.add(m.map(v));
        }
        return dst;
    }
}
