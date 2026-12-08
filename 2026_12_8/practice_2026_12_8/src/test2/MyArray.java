package test2;

public class MyArray< T extends Comparable<T> > {
    private Object[] array = new Object[10];

    public T max(T a,T b){
        if(a.compareTo(b) >= 0){
            return a;
        }

        return b;
    }

    public T getArrat(int pos){
        return (T)array[pos];
    }

    public void setArray(int pos,T value){
        array[pos] = value;
    }
}
