public class Main {

    public static void main(String[] args) {
        DatacenterConfig.printSop();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("D-01", 500);

        node1.togglePower();
        node2.togglePower();

        node1.allocateMemory(32);
        node2.allocateMemory(32);

        System.out.println(node1.generateHealthReport());
        System.out.println(node2.generateHealthReport());

        // polymorphism check
        CloudResource[] resources = { node1, node2 };
        for (int i = 0; i < resources.length; i++) {
            System.out.println("Uptime: " + resources[i].getUptime());
        }
    }
}
