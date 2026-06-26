package MYPACKAGE;
//ELANUR USSEN
public class PRATIKDERS extends DERS {

	private int dersID;
	private int dersKredi;
	private String durum;
	private static int syc=0;
	
	public PRATIKDERS(int bolNo, String dersAd,int dersKredi) {
		super(bolNo, dersAd);
		this.dersKredi=dersKredi;
		this.dersID=++syc;
		this.durum="PRATIK";
	}

	public int getDersID() {
		return dersID;
	}

	public void setDersID(int dersID) {
		this.dersID = dersID;
	}

	public int getDersKredi() {
		return dersKredi;
	}

	public void setDersKredi(int dersKredi) {
		this.dersKredi = dersKredi;
	}

	public String getDurum() {
		return durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}
	
	
	
	
}
