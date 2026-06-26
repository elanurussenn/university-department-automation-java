package MYPACKAGE;
//ELANUR USSEN
public class BOLUM {
	
     private int bolNo;
     private String bolAd;
     public OGRENCI[] ogrenciler;
     public TEORIKDERS[] teorikdersler;
     public PRATIKDERS[] pratikdersler;
     
	 public BOLUM(int bolNo, String bolAd) {
		super();
		this.bolNo = bolNo;
		this.bolAd = bolAd;
	}
	 

	public int getBolNo() {
		return bolNo;
	}

	public void setBolNo(int bolNo) {
		this.bolNo = bolNo;
	}

	public String getBolAd() {
		return bolAd;
	}

	public void setBolAd(String bolAd) {
		this.bolAd = bolAd;
	}

	public OGRENCI[] getOgrenciler() {
		return ogrenciler;
	}

	public void setOgrenciler(OGRENCI[] ogrenciler) {
		this.ogrenciler = ogrenciler;
	}

	public TEORIKDERS[] getTeorikdersler() {
		return teorikdersler;
	}

	public void setTeorikdersler(TEORIKDERS[] teorikdersler) {
		this.teorikdersler = teorikdersler;
	}

	public PRATIKDERS[] getPratikdersler() {
		return pratikdersler;
	}

	public void setPratikdersler(PRATIKDERS[] pratikdersler) {
		this.pratikdersler = pratikdersler;
	}
    
	 
     
}
