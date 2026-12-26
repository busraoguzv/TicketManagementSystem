//konsol renklendirme,kutu çizimi ve doluluk çubuğu yardımcısı
public class ConsoleView {
    //ANSI renk ve biçimlendirmeyi sıfırlar
    public static final String RESET="\u001B[0m";
    //Dolu koltuklar ([X]) için kırmızı renk kodu
    public static final String RED="\u001B[31m";
    //uygun durumlar için yeşil renk kodu
    public static final String GREEN="\u001B[32m";
    //salon çevresi başlığı için camgöbeği renk kodu
    public static final String CYAN="\u001B[36m";
    //boş koltuklar ([_]) için soluk gri renk kodu
    public static final String DIM="\u001B[2m";

    public static final String BRIGHT_PINK="\u001B[95m";
    public static final String PINK="\u001B[35m";
    public static final String BRIGHT_YELLOW="\u001B[93m";
    public static final String MAGENTA = "\u001B[35m";

    //ANSI kaçış kodlarının aktif olup olmadığını tutar
    private final boolean colorEnabled;

    public void printBanner(){
        System.out.println();
        printLanternFlowerBand(this);
        System.out.println(this.colorize("                  N I G H T   O F   L A N T E R N S", BRIGHT_YELLOW));
        printLanternFlowerDivider(this,4);
        System.out.println();
    }
    public void printSectionHeader(String title){
        System.out.println();
        System.out.println(colorize("▶️"+title,BRIGHT_PINK));
        System.out.println(colorize(repeat("-",48),DIM));
    }
    public void printBoxRow(String label,String value){
        String text=String.format("| %-18s : %s",label,value);
        System.out.println(text);
    }

    //renkli veya renksiz konsol görünümünü seçer
    public ConsoleView(boolean colorEnabled) {
        //seçimi nesne alanına kaydeder
        this.colorEnabled = colorEnabled;

    }
    //verilen metni istenen ANSI rengine sarar
    public String colorize(String text,String color){
        //renk kapalıysa metni olduğu gibi döndürür
        if(!colorEnabled){
            //ham metin
            return text;
        }
        //renk kodu + metin + sıfırlama kodu birleştirir
        return color+text+RESET;
    }
    //bir karakteri belirten adet kadar tekrarlar
    public String repeat(String unit,int count){
        //collections kullanmadan metin birleştirmek için
        StringBuilder sb=new StringBuilder();
        //istenen tekrar sayısı kadar döner
        for(int i=0;i<count;i++){
            //parçayı sona ekler
            sb.append(unit);
        }
        //oluşanı döndür
        return sb.toString();
    }
    //Doluluk oranını ASCII çubuğa çevirir
    public String occupancyBar(int booked,int totalSeats,int width){
        //sıfıra bölmeyi engeller
        if(totalSeats<=0){
            //boş kapasite için
            return "["+repeat("_",width)+"]";
        }
        //dolu koltuk oranına göre dolu blok sayısı
        int filled=(booked*width)/totalSeats;
        //en az 1 bilet varsa çubuğun tamamen boş görünmesini engeller
        if(booked>0 && filled==0){
            //minimum 1 blok
            filled=1;
        }
        //taşma olursa eğer
        if(filled>width){
            //üst sınır
            filled=width;
        }
        //dolu ve boş kısmı birleştirir
        return "["+repeat("#",filled)+repeat("_",width-filled)+"]";
    }
    public static void printLanternFlowerDivider(ConsoleView view,int count){
        String lantern =view.colorize(" [ * ] ",ConsoleView.BRIGHT_YELLOW);
        String flower=view.colorize(" -(*)- ",ConsoleView.MAGENTA);

        StringBuilder sb=new StringBuilder("  ");
        for(int i=0;i<count;i++){
            sb.append(lantern);
            if(i<count-1){
                sb.append("  ").append(flower).append("  ");
            }
        }
        System.out.println(sb.toString());
    }
    public static void printLanternFlowerBand(ConsoleView view){
        if(view==null){
            return;
        }
        String lanternTop= view.colorize("+---+",DIM);
        String lanternMiddle= view.colorize("| * |",BRIGHT_YELLOW);
        String lanternBottom= view.colorize("+---+",DIM);


        String flowerTop=view.colorize(".-.   .-.",ConsoleView.BRIGHT_YELLOW);
        String flowerMid=view.colorize("(   ",ConsoleView.BRIGHT_YELLOW)+view.colorize("(*)",ConsoleView.MAGENTA)+view.colorize("   )",ConsoleView.BRIGHT_YELLOW);
        String flowerBottom=view.colorize("'-'   '-'",ConsoleView.BRIGHT_YELLOW);

        String topLine="  "+lanternTop+"    "+flowerTop+"    "+lanternTop+"    "+flowerTop+"    "+lanternTop+"    "+flowerTop;
        String midLine="  " + lanternMiddle + "   " + flowerMid + "   " + lanternMiddle + "   " + flowerMid + "   " + lanternMiddle+ "   " +flowerMid ;
        String bottomLine="  " + lanternBottom + "    " + flowerBottom + "    " + lanternBottom + "    " + flowerBottom + "    " + lanternBottom + "    "+flowerBottom ;
        System.out.println(topLine);
        System.out.println(midLine);
        System.out.println(bottomLine);

    }
    public void sleepSlowly(long time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
        public void playLanternIntro () {
            System.out.println();
            printLanternFlowerBand(this);

            String title = "N I G H T   O F   L A N T E R N S";
            System.out.print("              ");
            for (int i = 0; i < title.length(); i++) {
                System.out.print(colorize(String.valueOf(title.charAt(i)), ConsoleView.BRIGHT_YELLOW));
                System.out.flush();
                sleepSlowly(18);
            }
            System.out.println();
            printLanternFlowerDivider(this, 4);
            System.out.print("  Lantern rising");
            for (int i = 0; i < 3; i++) {
                sleepSlowly(180);
                System.out.print(colorize(".", BRIGHT_YELLOW));
                System.out.flush();
            }
            System.out.println("\n");
        }
    }
