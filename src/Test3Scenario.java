public class Test3Scenario {
    public static void main(String[] args){
        CancellationStack records=new CancellationStack();

        CancellationRecord record1=new CancellationRecord(1121,"Esra Erez",1100L);
        CancellationRecord record2=new CancellationRecord(1122,"Şefika Selin Taşdemir",1800L);
        CancellationRecord record3=new CancellationRecord(1123,"Büşra Oğuz",2330L);
        CancellationRecord record4=new CancellationRecord(1124,"Gökçesu Cirtil",1400L);
        CancellationRecord record5=new CancellationRecord(1127,"Theo James",1730L);
        records.push(record1);
        records.push(record2);
        records.push(record3);
        records.push(record4);
        records.push(record5);
        records.pop();
        records.pop();

    }
}
