public class Test3Scenario {
    public static void main(String[] args){
        ConsoleView view=new ConsoleView(true);

        //banner with theme
        view.printBanner();

        //records stack for cancellation
        CancellationStack records=new CancellationStack();

        //create 5 cancellation records
        CancellationRecord record1=new CancellationRecord(1121,"Esra Erez",1100L);
        CancellationRecord record2=new CancellationRecord(1122,"Selin Taşdemir",1800L);
        CancellationRecord record3=new CancellationRecord(1123,"Büşra Oğuz",2330L);
        CancellationRecord record4=new CancellationRecord(1124,"Gökçesu Cirtil",1400L);
        CancellationRecord record5=new CancellationRecord(1127,"Theo James",1730L);

        //add records into the stack
        records.push(record1);
        records.push(record2);
        records.push(record3);
        records.push(record4);
        records.push(record5);

        System.out.println();
        System.out.println(view.colorize("TASK 3 - CANCELLATION STACK",ConsoleView.BRIGHT_PINK));
        System.out.println(view.colorize(view.repeat(" -",25),ConsoleView.DIM));
        records.printStack();

        //remove and show 2 cancellation records from stack
        CancellationRecord removed1 =records.pop();
        CancellationRecord removed2 =records.pop();
        System.out.println(view.colorize("Popped Records:",ConsoleView.GREEN));
        if(removed1!=null){
            System.out.println(" "+view.colorize(removed1.toString(),ConsoleView.BRIGHT_YELLOW));
        }
        if(removed2!=null){
            System.out.println(" "+view.colorize(removed2.toString(),ConsoleView.BRIGHT_YELLOW));
        }

        //printing the remaining stack
        System.out.println();
        System.out.println(view.colorize("FINAL CANCELLATION STACK",ConsoleView.BRIGHT_PINK));
        System.out.println(view.colorize(view.repeat(" -", 25), ConsoleView.DIM));
        records.printStack();


        System.out.println();
        ConsoleView.printLanternFlowerDivider(view, 4);

    }
}
