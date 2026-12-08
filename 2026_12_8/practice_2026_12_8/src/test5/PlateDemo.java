package test5;

class Food {

}

class Fruit extends Food {

}

class Apple extends Fruit {

}

class Banana extends Fruit {

}

class Plate<T> {
    private T data;

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }
}

public class PlateDemo {
    public static void plate1(Plate<? extends Fruit> plate){//限制传过来的参数中的泛型类型是Fruit或Fruit的子类
        Fruit fruit = plate.getData();
    }

    public static void plate2(Plate<? super Fruit> plate){//限制传过来的参数中的泛型类型是Fruit或Fruit的父类
        plate.setData(new Apple());
        plate.setData(new Fruit());
    }

}
