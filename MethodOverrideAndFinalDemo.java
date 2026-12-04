class Appliance {
    void showType() {
        System.out.println("This is an electrical appliance.");
    }

    final void safetyNotice() {
        System.out.println("Switch off the power before servicing.");
    }
}

class Fan extends Appliance {
    @Override
    void showType() {
        super.showType();
        System.out.println("This appliance is a fan.");
    }
}

public class MethodOverrideAndFinalDemo {
    public static void main(String[] args) {
        Fan ceilingFan = new Fan();
        ceilingFan.showType();
        ceilingFan.safetyNotice();
    }
}
