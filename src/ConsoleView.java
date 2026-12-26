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
    public static final String DIM="\u001B[90m";

    public static final String BRIGHT_PINK="\u001B[95m";
    public static final String PINK="\u001B[35m";

    //ANSI kaçış kodlarının aktif olup olmadığını tutar
    private final boolean colorEnabled;

    public void printBanner(String title){
        int width =Math.max(48,title.length()+6);
        String border="+"+repeat("-",width)+"+";
        System.out.println(colorize(border,BRIGHT_PINK));
        System.out.println(colorize("| "+title+repeat(" ",Math.max(0,width-title.length()-2))+"|",BRIGHT_PINK));
        System.out.println(colorize(border,PINK));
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
}
