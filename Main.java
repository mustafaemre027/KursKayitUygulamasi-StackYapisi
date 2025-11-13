import java.util.Scanner;

class kursNode{
    String tc;
    String ad;
    String soyad;
    String mezunBolum;
    kursNode next;

    public kursNode(String tc, String ad, String soyad, String mezunBolum) {
        this.tc = tc;
        this.ad = ad;
        this.soyad = soyad;
        this.mezunBolum = mezunBolum;
        next=null;
    }
}

class kursStack{
    Scanner scanner=new Scanner(System.in);
    kursNode top;
    int kontenjan;
    int sayac;

    public kursStack(int kontenjan) {
        this.kontenjan = kontenjan;
        sayac=0;
        top=null;
    }
    String tc;
    String ad;
    String soyad;
    String mezunBolum;

    void ekle(){
        System.out.println("Kursa kayıt edilecek kişi bilgileri");
        System.out.print("TC no: ");tc=scanner.nextLine();
        System.out.println("AD: ");ad=scanner.nextLine();
        System.out.println("Soyad: ");soyad=scanner.nextLine();
        System.out.println("Mezun olduğunuz bölüm: ");mezunBolum=scanner.nextLine();

        kursNode eleman=new kursNode(tc,ad,soyad,mezunBolum);

        if (isFull()){
            System.out.println("Kurs kontenjanı dolu,Yeni kayıt alınmaz");
        }else{
            if (isEmpty()){
                top=eleman;
                System.out.println(top.tc+" numaralı kişi kursa ilk kayıt olarak eklendi");

            }else {
                eleman.next=top;
                top=eleman;
                System.out.println(top.tc+" numaralı kişi kursa eklendi");
            }
            sayac++;
        }}
    void sil() {
            if (isEmpty()){
                System.out.println("Kursta kayıtlı kimse yok");
            }else {
                System.out.println(top.tc+" numaralı kişi silindi");
                top=top.next;
                sayac--;
            }

        }
    void yazdır(){
        if (isEmpty()) {
            System.out.println("Kursta kayıtlı kimse yok");
        }else {
            kursNode temp=top;
            System.out.println("Kursta kayıtlı kişi listesi");
            System.out.println("TCNo\tAd\tSoyad\tMezun Bölüm");
            while (temp!=null){
                System.out.println(temp.tc+"\t"+temp.ad+"\t"+temp.soyad+"\t"+temp.mezunBolum);
                temp=temp.next;
            }
        }
    }
    void enSonKayıt(){
        if (isEmpty()) {
            System.out.println("Kursta kayıtlı kimse yok");
        }else {
            System.out.println("Kursa en son kayıt olan kişi \n");
            System.out.println(top.tc+"\t"+top.ad+"\t"+top.soyad+"\t"+top.mezunBolum);
        }


    }
    void kalanKontenjan(){
        System.out.println("Toplam kayıtlı kişi sayısı: "+sayac);
        System.out.println("Kalan kontenjan sayısı: "+(kontenjan-sayac));
    }
    boolean isFull(){
        return sayac==kontenjan;
    }
    boolean isEmpty(){
        return sayac==0;
    }

}
public class Main {
    public static void main(String[] args) {
Scanner scanner=new Scanner(System.in);
int n,secim=-1;
        System.out.print("Kursa kayıt edilecek kişi sayısı: "); n=scanner.nextInt();

        kursStack stack=new kursStack(n);
        while (secim !=0){
            System.out.println("1-Kursa yeni kayıt");
            System.out.println("2- En son kaydı sil");
            System.out.println("3- Kursa kayıtlı kişiler");
            System.out.println("4-En son kayıtlı kişi");
            System.out.println("5- Kalan kontenjan bilgileri");
            System.out.println("0-Çıkış");
            System.out.print("seçiminiz: ");secim=scanner.nextInt();

            switch (secim){
                case 1:stack.ekle();break;
                case 2:stack.sil();break;
                case 3:stack.yazdır();break;
                case 4:stack.enSonKayıt();break;
                case 5:stack.kalanKontenjan();break;
                case 0:
                    System.out.println("Çıkış yaptınız ");break;
                default:
                    System.out.println("Hatalı seçim yaptınız [0-5]");
            }

        }

    }
}