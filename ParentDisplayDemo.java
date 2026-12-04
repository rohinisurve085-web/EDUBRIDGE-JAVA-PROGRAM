class BaseMessage {
    void printMessage() {
        System.out.println("Message from the base class");
    }
}

class DerivedMessage extends BaseMessage {
    @Override
    void printMessage() {
        super.printMessage();
        System.out.println("Message from the derived class");
    }
}

public class ParentDisplayDemo {
    public static void main(String[] args) {
        DerivedMessage message = new DerivedMessage();
        message.printMessage();
    }
}
