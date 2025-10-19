public class TestNumber {
    public static void main(String[] args) {
        NumberStack<Double> ns = new NumberStack<Double>(5);

        ns.insert(10.5);
        ns.insert(20.75);
        ns.insert(30.2);
        ns.insert(40.9);
        ns.insert(50.0);

        ns.printData();

        System.out.println(ns.length() + " double values");
    }
}
