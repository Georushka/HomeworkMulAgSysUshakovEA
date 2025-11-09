package TripletDeque;

import java.util.*;


public class TripletDeque<T> implements Deque<T> {
    private Container<T> head;
    private Container<T> edge;
    int maxElems = 1000;
    double maxConts = (double) maxElems /Container.size;
    int numberOfConts;

    public TripletDeque(){
        head = new Container<T>();
        edge = head;
        numberOfConts = 1;
    }
    public TripletDeque(T elem){
        head = new Container<T>(elem);
        edge = head;
        numberOfConts = 1;
    }

    @Override
    public void addFirst(T elem){
        if (elem == null){
            throw new NullPointerException();
        }
        if (this.size() >= maxElems){
            throw new IllegalStateException();
        }
        if (head.isFull()){
            if (numberOfConts<maxConts) {
                Container<T> newCon = new Container<T>(elem, head);
                head.setLeftCon(newCon);
                head = newCon;
                numberOfConts += 1;
            } else if (edge.isFull()){
                System.out.println("Количество элементов превысило максимально допустимое значение");
            } else {
                T last = elem;
                Container<T> current = head;
                while (!(last==null)) {
                    last = current.shiftDrifting(last, 0, false);
                    current = current.getRightCon();
                }
            }
        } else if (head.equals(edge)){
            head.addLeftWithMove(elem);
        } else {
            head.addLeft(elem);
        }
    }

    @Override
    public void addLast(T elem){
        if (elem == null){
            throw new NullPointerException();
        }
        if (this.size() >= maxElems){
            throw new IllegalStateException();
        }
        if (edge.isFull()){
            if (numberOfConts<maxConts){
                Container<T> newCon = new Container<T>(edge, elem);
                edge.setRightCon(newCon);
                edge = newCon;
                numberOfConts += 1;
            } else if (head.isFull()){
                System.out.println("Количество элементов превысило максимально допустимое значение");
            } else {
                T last = elem;
                Container<T> current = edge;
                while (!(last==null)){
                    last = current.shiftDrifting(last, 1, false);
                    current = current.getLeftCon();
                }
            }
        } else {
            edge.addRight(elem);
        }
    }


    @Override
    public boolean offerFirst(T elem) {
        if (elem == null){
            throw new NullPointerException();
        }
        if (this.size() >= maxElems){
            return false;
        }
        if (head.isFull()){
            if (numberOfConts<maxConts) {
                Container<T> newCon = new Container<T>(elem, head);
                head.setLeftCon(newCon);
                head = newCon;
                numberOfConts += 1;
            } else if (edge.isFull()){
                System.out.println("Количество элементов превысило максимально допустимое значение");
            } else {
                T last = elem;
                Container<T> current = head;
                while (!(last==null)) {
                    last = current.shiftDrifting(last, 0, false);
                    current = current.getRightCon();
                }
            }
        } else if (head.equals(edge)){
            head.addLeftWithMove(elem);
        } else {
            head.addLeft(elem);
        }
        return true;
    }

    @Override
    public boolean offerLast(T elem) {
        if (elem == null){
            throw new NullPointerException();
        }
        if (this.size() >= maxElems){
            return false;
        }
        if (edge.isFull()){
            if (numberOfConts<maxConts){
                Container<T> newCon = new Container<T>(edge, elem);
                edge.setRightCon(newCon);
                edge = newCon;
                numberOfConts += 1;
            } else if (head.isFull()){
                System.out.println("Количество элементов превысило максимально допустимое значение");
            } else {
                T last = elem;
                Container<T> current = edge;
                while (!(last==null)){
                    last = current.shiftDrifting(last, 1, false);
                    current = current.getLeftCon();
                }
            }
        } else {
            edge.addRight(elem);
        }
        return true;
    }

    @Override
    public T removeFirst() {
        T out = this.head.getFirstE();
        if (out == null){
            throw new NoSuchElementException();
        }
        head.removeFirst();
        if (head.isEmpty() && !head.equals(edge)){
            head.getRightCon().setLeftCon(null);
            head = head.getRightCon();
        } else if (head.equals(edge) && head.getLastE()!=null){
            head.shiftDriftingHeadEqualsEdge();
        }
        clearHeadEdge();
        return out;
    }

    @Override
    public T removeLast() {
        T out = this.edge.getLastE();
        if (out == null){
            throw new NoSuchElementException();
        }
        edge.removeLast();
        if (edge.isEmpty() && !head.equals(edge)){
            edge.getLeftCon().setRightCon(null);
            edge = edge.getLeftCon();
        }
        clearHeadEdge();
        return out;
    }

    @Override
    public T pollFirst() {
        T out = this.head.getFirstE();
        head.removeFirst();
        if (head.isEmpty() && !head.equals(edge)){
            head.getRightCon().setLeftCon(null);
            head = head.getRightCon();
        } else if (head.equals(edge) && head.getLastE()!=null){
            head.shiftDriftingHeadEqualsEdge();
        }
        clearHeadEdge();
        return out;
    }

    @Override
    public T pollLast() {
        T out = this.edge.getLastE();
        if (out == null){
            throw new NoSuchElementException();
        }
        edge.removeLast();
        if (edge.isEmpty() && !head.equals(edge)){
            edge.getLeftCon().setRightCon(null);
            edge = edge.getLeftCon();
        }
        clearHeadEdge();
        return out;
    }

    @Override
    public T getFirst() {
        T out = head.getFirstE();
        if (out == null){
            throw new NoSuchElementException();
        }
        return out;
    }

    @Override
    public T getLast() {
        T out = edge.getLastE();
        if (out == null){
            throw new NoSuchElementException();
        }
        return out;}

    @Override
    public T peekFirst() {
        return edge.getFirstE();
    }

    @Override
    public T peekLast() {
        return edge.getLastE();
    }

    @Override
    public boolean removeFirstOccurrence(Object o) {
        boolean out = this.remove(o);
        this.clearHeadEdge();
        return out;
    }

    @Override
    public boolean removeLastOccurrence(Object o) {
        boolean out = false;
        int index;
        if (head.equals(edge)){
            index = 4;
        } else {
            index = edge.getContainer().lastIndexOf(null) - 1;
        }
        Container<T> current = edge;
        for (T item: this){
            if (item.equals(o)) {
                out = true;
                Container<T> curr = head;
                current.remove(o);
                T last = curr.shiftDrifting(null, 1, false);
                while (!(last==null)){
                    last = curr.shiftDrifting(last, 1, false);
                    curr = curr.getRightCon();
                }
                break;
            }
            if (index>0) {
                index--;
            } else {
                index = 4;
                current = current.getLeftCon();
            }
        }
        this.clearHeadEdge();
        return out;
    }

    @Override
    public boolean add(T o) {
        this.addLast(o);
        return true;
    }

    @Override
    public boolean offer(T o) {
        boolean out = this.offerLast(o);
        return out;
    }

    @Override
    public T remove() {
        T out = this.head.getFirstE();
        this.remove(0);
        clearHeadEdge();
        return out;
    }

    @Override
    public T poll() {
        return pollFirst();
    }

    @Override
    public T element() {
        return getFirst();
    }

    @Override
    public T peek() {
        return peekFirst();
    }

    @Override
    public boolean addAll(Collection c) {
        for (Object elem: c){
            this.add((T) elem);
        }
        return true;
    }

    @Override
    public void clear() {
        head = new Container<T>();
        edge = head;
        numberOfConts = 1;
    }

    @Override
    public boolean retainAll(Collection c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection c) {
        return false;
    }

    @Override
    public void push(T o) {
        this.addFirst(o);
    }

    @Override
    public T pop() {
        return this.removeFirst();
    }


    @Override
    public boolean remove(Object o) {
        boolean out = false;
        int index;
        if (head.equals(edge)){
            index = 0;
        } else {
            index = head.getContainer().lastIndexOf(null) + 1;
        }
        Container<T> current = head;
        for (T item: this){
            if (item.equals(o)) {
                out = true;
                Container<T> curr = edge;
                current.remove(o);
                T last = curr.shiftDrifting(null, 1, false);
                while (!(last==null)){
                    last = curr.shiftDrifting(last, 1, false);
                    curr = curr.getLeftCon();
                }
                break;
            }
            if (index<4) {
                index++;
            } else {
                index = 0;
                current = current.getRightCon();
            }
        }
        clearHeadEdge();
        return out;
    }

    public boolean remove(int indexToRemove) {
        boolean out = false;
        int index;
        if (head.equals(edge)){
            index = 0;
        } else {
            index = head.getContainer().lastIndexOf(null) + 1;
        }
        int counter = 0;
        Container<T> current = head;
        for (T item : this){
            if (counter==indexToRemove) {
                out = true;
                if (head.equals(edge)){
                    current.remove(index);
                    head.shiftDriftingHeadEqualsEdge();
                    break;
                } else{
                    Container<T> curr = edge;
                    current.remove(index);
                    T last = curr.shiftDrifting(null, 1, true);
                    curr = curr.getLeftCon();
                    while (!(last==null)){
                        last = curr.shiftDrifting(last, 1, false);
                        curr = curr.getLeftCon();
                    }
                    break;
                }
            }
            counter++;
            if (index<4) {
                index++;
            } else {
                index = 0;
                current = current.getRightCon();
            }
        }
        clearHeadEdge();
        return out;
    }

    @Override
    public boolean containsAll(Collection c) {
        return false;
    }

    @Override
    public boolean contains(Object o) {
        boolean out = false;
        for (T item: this){
            if (item.equals(o)) {
                out = true;
                break;
            }
        }
        return out;
    }

    @Override
    public int size() {
        int count = 0;
        for (T item: this){
            count++;
        }
        return count;
    }

    @Override
    public boolean isEmpty() {
        if (!head.equals(edge)){
            return false;    
        } else if (head.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new MyIterator();
    }

    @Override
    public T[] toArray() {
        return (T[]) new Object[0];
    }

    @Override
    public T[] toArray(Object[] a) {
        return (T[]) new Object[0];
    }

    @Override
    public Iterator descendingIterator() {
        throw new UnsupportedOperationException();
    }



    @Override
    public String toString() {
        String out = "";
        Container<T> current = head;
        int i = 1;
        while (!current.equals(edge)){
            //System.out.println(current.getContainer());
            out = out + "Контейнер " + i + "\n" + current.getContainer().toString() + "\n";
            current = current.getRightCon();
            i++;
        }
        //System.out.println(current.getContainer());
        out = out + "Контейнер " + i + "\n" + current.getContainer().toString() + "\n";
        return out;
    }

    public List<T> getContainerByIndex(int index) {
        if (index == 0){
            return head.getContainer();
        } else {
            Container<T> current = head.getRightCon();
            int count = 0;
            while (!current.equals(edge)){
                count++;
                if (count == index){
                    return current.getContainer();
                }
                current = current.getRightCon();
            }
            count++;
            if (count == index){
                return current.getContainer();
            } else {
                return null;
            }
        }
    }


    private class MyIterator implements Iterator<T> {
        private int index;
        private Container<T> current;

        public MyIterator(){
            if (head.equals(edge)){
                this.index = 0;
            } else {
                this.index = head.getContainer().lastIndexOf(null) + 1;
            }
            current =  head;
        }

        @Override
        public boolean hasNext() {
            if (index<4) {
                return current.getE(index)!=null;
            } else return !current.equals(edge);
        }

        @Override
        public T next() {
            if (!hasNext()){
                throw new NoSuchElementException("Нет следующего элемента");
            }
            T elem = current.getE(index);
            if (index<4) {
                index++;
            } else {
                index = 0;
                current = current.getRightCon();
            }
            return elem;
        }
    }

    private void clearHeadEdge(){
        if (head.isEmpty() && !edge.isEmpty()){
            head = head.getRightCon();
            head.setLeftCon(null);
        }
        if (edge.isEmpty() && !head.isEmpty()){
            edge = edge.getLeftCon();
            edge.setRightCon(null);
        }
    }
}
