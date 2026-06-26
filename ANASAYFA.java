package MYPACKAGE;
import java.util.Scanner;
//ELANUR USSEN
public class ANASAYFA {

	public static void main(String[] args) {
		
		System.out.println("🌸------- OTOMASYONUMA HOSGELDINIZ -------🌸\n");
		Scanner scan =new Scanner(System.in);
		
		System.out.print("🌸KAC TANE BOLUM GIRECEKSINIZ: ");
		int bolumsayisi;
		bolumsayisi=scan.nextInt();
		int b_no,ogr_sayisi = 0;
		String b_ad; 
		BOLUM[] bolum= new BOLUM[bolumsayisi];
		int ogrSinif;
		String ogrAd,ogrSoyad;
		System.out.println("🌸----------------------------------------------🌸");
		for (int i=0;i<bolumsayisi;i++)
		{
			System.out.print("🌸"+(i+1)+". BOLUMUN NUMARASINI GIRINIZ: "); 
			b_no=scan.nextInt();
			scan.nextLine();
			System.out.print("🌸BOLUM ADINI GIRINIZ: ");
			b_ad=scan.nextLine();
			bolum[i]= new BOLUM(b_no, b_ad);
			System.out.print("🌸BU BOLUME AIT KAC TANE OGRNECI GIRISINDE BULUNACAKSINIZ: ");
			ogr_sayisi=scan.nextInt();
			scan.nextLine();
			bolum[i].ogrenciler = new OGRENCI[ogr_sayisi];
			System.out.println();
			for (int j=0;j<ogr_sayisi;j++)
			{
				System.out.print("🌸"+(j+1)+". OGRENCININ ADI: ");
				ogrAd=scan.nextLine();
				System.out.print("🌸"+(j+1)+". OGRENCININ SOYADI: ");
				ogrSoyad=scan.nextLine();
				System.out.print("🌸"+(j+1)+". OGRENCININ SINIFI: ");
				ogrSinif=scan.nextInt();
				bolum[i].ogrenciler[j] = new OGRENCI(b_no, ogrAd, ogrSoyad, ogrSinif); 
				scan.nextLine();
				System.out.println();
			}
			System.out.print("🌸"+b_ad+" BOLUMU ICIN KAC ADET TEORIK DERS BULUNMAKTADIR: ");
			int teorik_sayisi,kredi;
			String ders_ad;
			teorik_sayisi=scan.nextInt();
			scan.nextLine();
			bolum[i].teorikdersler = new TEORIKDERS[teorik_sayisi];
			System.out.println();
			for (int j=0;j<teorik_sayisi;j++)
			{
				System.out.print("🌸"+(j+1)+". TEORIK DERSIN ADI: ");
				ders_ad=scan.nextLine();
				System.out.print("🌸"+(j+1)+". TEORIK DERSIN KREDISI: ");
				kredi=scan.nextInt();
                bolum[i].teorikdersler[j]=new TEORIKDERS(b_no, ders_ad, kredi);
                scan.nextLine();
                System.out.println();
			}
			
			System.out.print("🌸"+b_ad+" BOLUMU ICIN KAC ADET PRATIK DERS BULUNMAKTADIR: ");
			int pratik_s;
			pratik_s=scan.nextInt();
			scan.nextLine();
            bolum[i].pratikdersler = new PRATIKDERS[pratik_s];
            System.out.println();
			for (int j=0;j<pratik_s;j++)
			{
				System.out.print("🌸"+(j+1)+". PRATIK DERSIN ADI: ");
				ders_ad=scan.nextLine();
				System.out.print("🌸"+(j+1)+". PRATIK DERSIN KREDISI: ");
				kredi=scan.nextInt();
                bolum[i].pratikdersler[j]=new PRATIKDERS(b_no, ders_ad, kredi);
                scan.nextLine();
                System.out.println();
			}
		
		}
		System.out.println("🌸----------------------------------------------🌸");
		
		int secim = 0;
		do {
			System.out.println("\n🌸------------------------------------🌸");
			System.out.println("1-TUM BOLUMLERIN BILGILERINI LISTELE");
			System.out.println("2-OGRENCILERI LISTELE");
			System.out.println("3-TEORIK DERSLERI LISTELE");
			System.out.println("4-PPRATIK DERSLERI LISTELE");
			System.out.println("5-ARAMA YAP");
			System.out.println("6-CIKIS");
			System.out.println("🌸------------------------------------🌸");
			System.out.print("\n🌸LUTFEN YAPMAK ISTEDIGINIZ ISLEMIN NUMARASINI GIRINIZ: ");
			secim=scan.nextInt();
			scan.nextLine();
			if (secim==1)
			{
				System.out.println();
				System.out.println("🌸---------------------------------------🌸");
				System.out.println();
				for (int i=0;i<bolumsayisi;i++)
				{
					System.out.println("BOLUM NO: "+bolum[i].getBolNo()+"    BOLUM AD: "+bolum[i].getBolAd());
					System.out.println("OGRENCILER:");
					for (int j=0;j<bolum[i].ogrenciler.length;j++)
					{
						System.out.println("   "+(j+1)+". OGRENCI: "+bolum[i].ogrenciler[j].getOgrID()+" "+bolum[i].ogrenciler[j].getOgrAd()+" "+bolum[i].ogrenciler[j].getOgrSoyad()+" "+bolum[i].ogrenciler[j].getOgrSinif());
					}
					System.out.println();
					System.out.println("TEORIK DERSLER:");
					for (int j=0;j<bolum[i].teorikdersler.length;j++)
					{
						System.out.println("   "+(j+1)+". TEORIK DERS: "+bolum[i].teorikdersler[j].getDersID()+" "+bolum[i].teorikdersler[j].getDersAd()+" "+bolum[i].teorikdersler[j].getDersKredi());
					}
					System.out.println();
					System.out.println("PRATIK DERSLER:");
					for (int j=0;j<bolum[i].pratikdersler.length;j++)
					{
						System.out.println("   "+(j+1)+". PRATIK DERS: "+bolum[i].pratikdersler[j].getDersID()+" "+bolum[i].pratikdersler[j].getDersAd()+" "+bolum[i].pratikdersler[j].getDersKredi());
					}
					System.out.println();
				}
				System.out.println("🌸------------------------------------------🌸");
			}
			else if (secim==2)
			{
				//2 BOYUTLU DIZI KULLANARAK LISTELEME YAPTIRDIM  
				String[][] sinif_dizisi = new String[4][];
			    for (int i = 0; i < 4; i++) {
			        sinif_dizisi[i] = new String[10]; 
			    }
			    for (int i = 0; i < bolumsayisi; i++) 
			    {
			        for (int j = 0; j < bolum[i].ogrenciler.length; j++)
			        {
			            int sinif = bolum[i].ogrenciler[j].getOgrSinif();
			            String id = String.valueOf(bolum[i].ogrenciler[j].getOgrID());
			            
			             int index = 0; 
			             while (sinif_dizisi[sinif - 1][index] != null)
			             {
			                index++; 
			             }  
			               sinif_dizisi[sinif - 1][index] = id; 
			         }       
			    }
			    System.out.println("🌸------------------------------------------🌸");
			    System.out.println("TUM BOLUMLERDEKI OGRENCILER: \n");
			    for (int i = 0; i < 4; i++)
			    { 
			        int uzunluk=sinif_dizisi[i].length;
			        int ctrl=0;
			        for (int j = 0; j < uzunluk; j++)
			        {  
			            String ogrID = sinif_dizisi[i][j]; 
			            if (ogrID != null)
			            {
			                ctrl=1;
			                break; 
			            }
			            
			        }
			        if (ctrl==1)
			        {
			            System.out.println((i + 1) + ". SINIF OGRENCILER: ");
			            for (int j = 0; j < uzunluk; j++) {  
			                String ogrID = sinif_dizisi[i][j]; 
			                if (ogrID != null) 
			                {
			                    for(int a=0;a<bolumsayisi;a++)
			                    {
			                    	for (int b=0;b<bolum[a].ogrenciler.length;b++)
			                    	{
			                    		if (ogrID.equals(String.valueOf(bolum[a].ogrenciler[b].getOgrID())))
			                    		{
			                    			System.out.println("   "+ogrID+" "+bolum[a].ogrenciler[b].getOgrAd()+" "+bolum[a].ogrenciler[b].getOgrSoyad());
			                    		}
			                    	}
			                    }
			                } 
			            }
			            System.out.println();
			        
			    }
			}System.out.println("🌸------------------------------------------🌸");
		}
			else if (secim==3)
			{
				String[][] teorik_dizisi = new String[15][];
			    for (int i = 0; i < 15; i++) {
			        teorik_dizisi[i] = new String[15]; 
			    }
			    for (int i = 0; i < bolumsayisi; i++) 
			    {
			        for (int j = 0; j < bolum[i].teorikdersler.length; j++)
			        {
			            int kredi = bolum[i].teorikdersler[j].getDersKredi();
			            String id = String.valueOf(bolum[i].teorikdersler[j].getDersID());
			            
			             int index = 0; 
			             while (teorik_dizisi[kredi - 1][index] != null)
			             {
			                index++; 
			             }  
			               teorik_dizisi[kredi - 1][index] = id; 
			         }       
			    }
			    System.out.println("🌸------------------------------------------🌸");
			    System.out.println("TUM BOLUMLERDEKI TEORIK DERSLER: \n");
			    for (int i = 0; i < 15; i++)
			    { 
			        int uzunluk=teorik_dizisi[i].length;
			        int ctrl=0;
			        for (int j = 0; j < uzunluk; j++)
			        {  
			            String dersID = teorik_dizisi[i][j]; 
			            if (dersID != null)
			            {
			                ctrl=1;
			                break; 
			            }
			          
			        }
			        if (ctrl==1)
			        {
			            System.out.println((i + 1) + " KREDILI DERSLER: ");
			            for (int j = 0; j < uzunluk; j++) {  
			                String dersID = teorik_dizisi[i][j]; 
			                if (dersID != null) 
			                {
			                    for(int a=0;a<bolumsayisi;a++)
			                    {
			                    	for (int b=0;b<bolum[a].teorikdersler.length;b++)
			                    	{
			                    		if (dersID.equals(String.valueOf(bolum[a].teorikdersler[b].getDersID())))
			                    		{
			                    			System.out.println("   "+dersID+" "+bolum[a].teorikdersler[b].getDersAd());
			                    		}
			                    	}
			                    }
			                } 
			            }
			            System.out.println(); 
			    }
			}
			    System.out.println("🌸------------------------------------------🌸");
			}
			else if(secim==4)
			{
				String[][] pratik_dizisi = new String[15][];
			    for (int i = 0; i < 15; i++) {
			        pratik_dizisi[i] = new String[15]; 
			    }
			    for (int i = 0; i < bolumsayisi; i++) 
			    {
			        for (int j = 0; j < bolum[i].pratikdersler.length; j++)
			        {
			            int kredi = bolum[i].pratikdersler[j].getDersKredi();
			            String id = String.valueOf(bolum[i].pratikdersler[j].getDersID());
			            
			             int index = 0; 
			             while (pratik_dizisi[kredi - 1][index] != null)
			             {
			                index++; 
			             }  
			               pratik_dizisi[kredi - 1][index] = id; 
			         }       
			    }
			    System.out.println("🌸------------------------------------------🌸");
			    System.out.println("TUM BOLUMLERDEKI PRATIK DERSLER: \n");
			    for (int i = 0; i < 15; i++)
			    { 
			        int uzunluk=pratik_dizisi[i].length;
			        int ctrl=0;
			        for (int j = 0; j < uzunluk; j++)
			        {  
			            String dersID = pratik_dizisi[i][j]; 
			            if (dersID != null)
			            {
			                ctrl=1;
			                break; 
			            }
			            
			        }
			        if (ctrl==1)
			        {
			            System.out.println((i + 1) + " KREDILI DERSLER: ");
			            for (int j = 0; j < uzunluk; j++) {  
			                String dersID = pratik_dizisi[i][j]; 
			                if (dersID != null) 
			                {
			                    for(int a=0;a<bolumsayisi;a++)
			                    {
			                    	for (int b=0;b<bolum[a].pratikdersler.length;b++)
			                    	{
			                    		if (dersID.equals(String.valueOf(bolum[a].pratikdersler[b].getDersID()))) 
			                    		{
			                    			System.out.println("   "+dersID+" "+bolum[a].pratikdersler[b].getDersAd());
			                    		}
			                    	}
			                    }
			                } 
			            }
			            System.out.println(); 
			    }
			}
			    System.out.println("🌸------------------------------------------🌸");
		}
			else if (secim==5)
			{
				String aranan;
				System.out.print("🌸LUTFEN ARANACAK KELIMEYI GIRINIZ: ");
				aranan=scan.nextLine();
				int ctr=0;
				int ctr2=0;
				int ctr1=0;
				for (int i=0;i<bolumsayisi;i++)
				{
					for (int j=0;j<bolum[i].ogrenciler.length;j++)
					{
						if (aranan.equals((bolum[i].ogrenciler[j].getOgrAd())))
						{
							System.out.println("     ->"+bolum[i].getBolAd()+"  "+bolum[i].ogrenciler[j].getOgrID()+"  "+bolum[i].ogrenciler[j].getOgrAd()+"  "+bolum[i].ogrenciler[j].getOgrSoyad()+"  "+bolum[i].ogrenciler[j].getOgrSinif());
							ctr=1;
							
						}
						if (aranan.equals((bolum[i].ogrenciler[j].getOgrSoyad())))
						{
							System.out.println("     ->"+bolum[i].getBolAd()+"  "+bolum[i].ogrenciler[j].getOgrID()+"  "+bolum[i].ogrenciler[j].getOgrAd()+"  "+bolum[i].ogrenciler[j].getOgrSoyad()+"  "+bolum[i].ogrenciler[j].getOgrSinif());
							ctr=1;
						
						}
					}
					for (int j=0;j<bolum[i].teorikdersler.length;j++)
					{
						if (aranan.equals((bolum[i].teorikdersler[j].getDersAd())))
						{
							System.out.println("     ->"+bolum[i].getBolAd()+"  "+bolum[i].teorikdersler[j].getDersID()+"  "+bolum[i].teorikdersler[j].getDersAd()+"  "+bolum[i].teorikdersler[j].getDersKredi()+"  "+bolum[i].teorikdersler[j].getDurum());
							ctr1=1;
							
						}	
					}
					
					for (int j=0;j<bolum[i].pratikdersler.length;j++)
					{
						
						if (aranan.equals((bolum[i].pratikdersler[j].getDersAd())))
						{
							System.out.println("     ->"+bolum[i].getBolAd()+"  "+bolum[i].pratikdersler[j].getDersID()+"  "+bolum[i].pratikdersler[j].getDersAd()+"  "+bolum[i].pratikdersler[j].getDersKredi()+"  "+bolum[i].pratikdersler[j].getDurum());
							ctr2=1;
							
						}	
					}
				}
				System.out.println();
				if (ctr==0)
				{
					System.out.println("-ARANAN KELIME ILE ESLESEN HERHANGI BIR OGRENCI KAYDI BULUNAMADI!");
					
				}
				if (ctr1==0)
				{
					System.out.println("-ARANAN KELIME ILE ESLESEN HERHANGI BIR TEORIK DERS KAYDI BULUNAMADI!");
					
				}
				if (ctr2==0)
				{
					System.out.println("-ARANAN KELIME ILE ESLESEN HERHANGI BIR PRATIK DERS KAYDI BULUNAMADI!");
					
				}
				
			}
			else if (secim==6)
			{
				System.out.println("--PROGRAMDAN CIKIS YAPILIYOR...");
				return;
			}
			else
			{
				System.out.println("--YANLIS TUSLAMA YAPTINIZ LUTFEN TEKRAR DENEYINIZ!");
			}
			
		} while (secim!=6); 
		
	}

}
