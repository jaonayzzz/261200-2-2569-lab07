import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.Map ;

public class MaSet<E> implements Set<E> {
    private HashMap<E, Boolean> map = new HashMap<>();
    @Override public int size() { return map.size(); }
    @Override public boolean isEmpty() { return map.isEmpty(); }
    @Override public boolean contains(Object o) { return map.containsKey(o); }
    @Override public boolean add(E e) {
        if (!map.containsKey(e)) {
            map.put(e, true);
        }else{
            return false;
        }
        return true; }
    @Override public boolean remove(Object o) {
        if(map.containsKey(o)){
            return map.remove(o);
        }else return false;
         }
    @Override public void clear() { map.clear(); }
    @Override public Iterator<E> iterator() { return map.keySet().iterator(); }//มึงทำอาราย

    @Override public boolean containsAll(Collection<?> c) {
        for ( Object x : c) {
            if(!map.containsKey(x)){
                return false;
            }
        }
        return true;
    }
    @Override public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for ( E x : c){
            if(add(x)){
                changed = true;
            }
        }
        return changed;
    }
    @Override public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for( Object x : c){
            if(remove(x)){
                changed = true;
            }
        }
        return changed;
    }
    @Override public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = map.keySet().iterator();
        while(it.hasNext()){
            if ( !c.contains(it.next())){
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    // อาจารย์บอกว่าตัวที่ไม่ได้พูดถึง คืนค่า default ได้
    @Override public Object[] toArray() { return null; }
    @Override public <T> T[] toArray(T[] a) { return null; }
}
