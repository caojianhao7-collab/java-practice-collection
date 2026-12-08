package test3;

public class SwapDemo {

    public static <T> void swap(T[] array,int i,int j){
        T tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
