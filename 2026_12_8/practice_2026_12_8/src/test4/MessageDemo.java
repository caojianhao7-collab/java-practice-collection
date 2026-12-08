package test4;


class Message<T> {
    private T message;

    public void setMessage(T message) {
        this.message = message;
    }

    public T getMessage() {
        return message;
    }
}



public class MessageDemo {
    public static void print(Message<?> message) {
        Object value = message.getMessage();
        System.out.println(value);
    }

    public static void main(String[] args) {
        Message<String> text = new Message<>();
        Message<Integer> num = new Message<>();
        text.setMessage("cc");
        num.setMessage(10);

        print(text);
        print(num);
    }
}
