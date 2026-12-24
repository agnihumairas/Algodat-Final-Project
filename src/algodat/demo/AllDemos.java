package algodat.demo;

/**
 * Master runner executing every Algodat module demo sequentially.
 */
public final class AllDemos {
    private AllDemos() {
    }

    public static void main(String[] args) {
        LinkedListDemo.main(args);
        System.out.println();
        SortingDemo.main(args);
        System.out.println();
        StackDemo.main(args);
        System.out.println();
        QueueDemo.main(args);
        System.out.println();
        TreeDemo.main(args);
        System.out.println();
        GraphDemo.main(args);
        System.out.println();
        System.out.println("========================================");
        System.out.println("  ALL ALGODAT DEMOS PASSED SUCCESSFULLY");
        System.out.println("========================================");
    }
}
