/*Km birim fiyatı=0.10$
 * 12 yaşından küçükse toplam fiyata %50 indirim
 * 12 ve 24 yaş arasındaysa %10 indirim
 * 65 yaşından büyükse %30 indirim
 * Gidiş dönüş alırsa %20 indirim
 * Bu koşullara göre uçak bileti hesaplayan program
 */

import java.util.Scanner;

public class UcakBiletiHesaplama {
    public static void main(String[] args) {
        int yas,tip;
        double km,normalFiyat ,yasİndirimi,tipİndirimi;
        Scanner scan=new Scanner(System.in);
        System.out.print("Lütfen Gideceğiniz Mesafeyi Giriniz: ");
        km=scan.nextDouble();

        System.out.print("Lütfen Yaşınızı Girizniz:");
        yas=scan.nextInt();
        System.out.print("Lütfen Bilet Türünü Giriniz: 1-Tek Yön ||| 2- Gidiş/Dönüş : ");
        tip=scan.nextInt();

        if(km>0 && yas>0 && (tip==1 || tip==2)){
            System.out.println("Girdiler Doğru İşleme Devam Ediliyor...");
            normalFiyat=km*0.10;
            if(yas<12){
                yasİndirimi=normalFiyat*0.5;
            }else if(yas >=12 && yas<=24){
                yasİndirimi=normalFiyat*0.10;
            }else if( yas>65){
                yasİndirimi=normalFiyat*0.30;
            }else {
                yasİndirimi=0;
            }normalFiyat -=yasİndirimi;

            if(tip==2){
                tipİndirimi=normalFiyat*0.20;
                normalFiyat =(normalFiyat- tipİndirimi) * 2;
            }
            System.out.println("Bilet Tutarınız: " + normalFiyat + " $");
         } else{
            System.out.println("Girdiler Yanlış! Kontrol Edip Lütfen Tekrar Deneyiniz.");
        }
    }
    
}
