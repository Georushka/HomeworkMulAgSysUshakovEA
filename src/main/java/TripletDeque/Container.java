package TripletDeque;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class Container<T> {
    private List<T> container;
    @Setter
    @Getter
    private Container<T> leftCon;
    @Setter
    @Getter
    private Container<T> rightCon;
    public static final int size = 5;

    public Container(){
        container = new ArrayList<T>();
        for (int i = 0; i < this.size; i++) {
            container.add(null);
        }
        leftCon = null;
        rightCon = null;
    }
    public Container(T elem){
        container = new ArrayList<T>();
        container.add(elem);
        for (int i = 0; i < this.size-1; i++) {
            container.add(null);
        }
        leftCon = null;
        rightCon = null;
    }
    public Container(Container<T> left,T elem){
        container = new ArrayList<T>();
        //this.addLast(elem);
        container.add(elem);
        for (int i = 0; i < this.size-1; i++) {
            container.add(null);
        }
        leftCon = left;
        rightCon = null;
    }
    public Container(T elem, Container<T> right){
        container = new ArrayList<T>();
        //this.addFirst(elem);
        for (int i = 0; i < this.size-1; i++) {
            container.add(null);
        }
        container.add(elem);
        leftCon = null;
        rightCon = right;
    }

    public List<T> getContainer(){
        return (List<T>) container;
    }


    public T getE(int index){
        return container.get(index);
    }
    public T getFirstE(){
        if (this.isFull()) {
            return container.getFirst();
        } else if (container.getFirst()==null){
            if (container.getLast()==null){
                return null;
            } else {
                return container.get(container.lastIndexOf(null) + 1);
            }
        } else {
            return container.getFirst();
        }
    }
    public T getLastE(){
        if (this.isFull()) {
            return container.getLast();
        } else if (container.getLast()==null){
            if (container.getFirst()==null){
                return null;
            } else {
                return container.get(container.indexOf(null) - 1);
            }
        } else {
            return container.getLast();
        }
    }
    public void addRight(T elem){
        container.set(container.indexOf(null), elem);
    }
    public void addLeft(T elem){
        container.set(container.lastIndexOf(null), elem);
    }
    public void addLeftWithMove(T elem){
        T last = elem;
        for (int i = 0; i <= container.indexOf(null); i++) {
            T current = container.get(i);
            container.set(i, last);
            last = current;
        }
    }
    public boolean isFull(){
        return !container.contains(null);
    }
    public boolean isEmpty(){
        for (T item: container){
            if (item!=null){
                return false;
            }
        }
        return true;
    }
    public boolean isHeadEdge(){
        boolean isH = false;
        int count = 0;
        for (int i = 0; i < size-1; i++){
            if ((container.get(i) == null) && !(container.get(i+1) == null)){
                isH = ! isH;
                count++;
            }
        }
        if (count> 1){isH=false;}
        return isH;
    }


    public void shiftDriftingHeadEqualsEdge() {
        if (container.contains(null)) {
            for (int i = container.indexOf(null); i < size - 1; i++) {
                T current = container.get(i + 1);
                container.set(i, current);
            }
            if (this.isFull()){
                container.set(size-1, null);
            }
        }
    }

    /**
    Смещает элементы в контейнере, вставляя элемент elem в соответствующую сторону
    0 - смещение вправо, вставка в начало; 1 - смещение влево, вставка в конец
    Если контейнер полный, возвращает крайний смещённый элемент.
    Если в контейнере был null, элементы сместятся до него.
     */
    public T shiftDrifting(T elem, int where, boolean headEdge){ //0 - смещение вправо, вставка в начало; 1 - смещение влево, вставка в конец
        T out = null;
        T last = elem;
        switch (where){
            case 0:
                if (this.isFull() || headEdge) {
                    //out = container.getFirst();
                    for (int i = 0; i < size; i++) {
                        T current = container.get(i);
                        container.set(i, last);
                        last = current;
                    }
                    out = last;
                } else {
                    for (int i = 0; i <= container.indexOf(null); i++) {
                        T current = container.get(i);
                        container.set(i, last);
                        last = current;
                    }
                    //out = null;
                }
                break;
            case 1:
                if (this.isFull() || headEdge) {
                    //out = container.getFirst();
                    for (int i = size-1; i >= 0; i--) {
                        T current = container.get(i);
                        container.set(i, last);
                        last = current;
                    }
                    out = last;
                } else {
                    int indexTo = container.indexOf(null);
                    for (int i = size-1; i >= indexTo; i--) {
                        T current = container.get(i);
                        container.set(i, last);
                        last = current;
                    }
                    //out = null;
                }
                break;
        }
        return out;
    }

    @Override
    public String toString() {
        String out = "";
        for (int i = 0; i < size; i++) {
            out = out + container.get(i).toString();
        }
        return out;
    }

    public void remove(Object o){
        container.set(container.indexOf(o), null);
    }
    public void remove(int index){
        container.set(index, null);
    }
    public void removeFirst(){
        if (this.isFull()){
            container.set(0, null);
        } else if (this.container.getLast()==null) {
            container.set(0, null);
            this.shiftDriftingHeadEqualsEdge();
        } else {
            container.set(container.lastIndexOf(null)+1, null);
        }
    }
    public void removeLast(){
        if (this.isFull()){
            container.set(size - 1, null);
        } else {
            container.set(container.indexOf(null)-1, null);
        }
    }

}
