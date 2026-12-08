package test6;

class Node<T> {
    private T data;

    public void setData(T data) {
        this.data = data;
    }
}

class StringNode extends Node<String> {
    @Override
    public void setData(String data) {
        System.out.println("StringNode: " + data);
        super.setData(data);
    }
}

public class BridgeDemo {

}
