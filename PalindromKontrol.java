package javaders;
import java.util.Scanner;

public class PalindromKontrol {
	public static boolean isPalindrom(int input) {
		int tmp,tersSayi=0,kalan; // tmp :OLUŞTURULAN GEÇİCİ KOPYA , tersSayi:SAYININ TERSİ , kalan:HER SAYININ SON BASAMAĞINI TUTAR
		tmp=input; //İNPUTUN KOPYASI
		while(tmp!=0) {
			kalan=tmp%10; // SON BASAMAĞI VERİR
			tersSayi=tersSayi*10+kalan; // 
			tmp/=10;
		}
		return input==tersSayi;
			
	}
		
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Bir sayı giriniz: ");
		int sayi=scanner.nextInt();
		scanner.close();
		if(isPalindrom(sayi)) {
			System.out.println("BU BİR PALİNDROM SAYIDIR.");
			}
		else {
			System.out.println("BU BİR PALİNDROM SAYI DEĞİLDİR.");
		}

	}
	
	
}
