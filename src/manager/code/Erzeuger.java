package manager.code;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;

public class Erzeuger {
	private int passwortLaenge = 20;
	private String wofür = "";
	private String anmeldeName= "";
	private String generiertesPasswort = "";
	private String passwort = "Platzhalter";

	public Erzeuger() {
	}

	public Erzeuger(String dateiname) {
		if(dateiname!=null) {
//			if(dateiname.contains(",")) {
//				int x = dateiname.indexOf(",");
//				setWofür(dateiname.substring(0, x-1).trim()); 
//				setGeneriertesPasswort(dateiname.substring(x+2).trim());
//			} //Mit nur zwei teilen reicht das, aber weil ich das auf drei erweiter jetzt mit split()
			String [] teile = dateiname.split(",");
			if(teile.length == 2) {
				setWofür(teile[0]);
				setGeneriertesPasswort(teile[1]);
			}
			if(teile.length == 3) {
				setWofür(teile[0]);
				setAnmeldeName(teile[1]);
				setGeneriertesPasswort(teile[2]);
			}
			
		}
	}
	public Erzeuger(String grund,String anmeldeName, String generiertesPasswort) {
		if (grund.isBlank()) this.setWofür("Default");
		else this.setWofür(grund);
		
		if (anmeldeName.isBlank()) this.setAnmeldeName("Default");
		else this.setAnmeldeName(anmeldeName);

		if (generiertesPasswort.isBlank()) this.setGeneriertesPasswort("Default");
		else this.setGeneriertesPasswort(generiertesPasswort);	
	}

	public String erstelleSicheresPasswort(boolean mitSonderzeichen) {
		Random random = new Random();
		int min = 33;  // 33
		int max = 126; // 126

		String passwort = "Wenn du jemals dieses Passwort bekommst ist das Programm kaputt :)";
		StringBuilder strb = new StringBuilder();
		for(int b = 0; b < passwortLaenge; b++) {
			if(!mitSonderzeichen) {
				int[] ranges = {48,57,65,90,97,122};
				int rangeIndex = random.nextInt(ranges.length / 2) * 2;
				min = ranges[rangeIndex];
				max = ranges[rangeIndex+1];
			}

			int i = min + (int)(Math.random() * ((max - min) + 1));
			char c = (char) i;
			strb.append(c);
		}
		passwort = strb.toString();
		return passwort;
	}


	public boolean anmeldePasswortpruefen(String passwort, String anmeldePasswortPath) {
		anmeldePasswortLaden(anmeldePasswortPath, anmeldePasswortPath, "");
		return passwort.equals(passwortDecrypten(this.passwort));
	}
	public void anmeldePasswortSpeichern(String path, String passwort, LinkedList<Erzeuger> LL) {
		FileWriter writer = null;
		String sep = System.getProperty("line.separator");
		try {
			writer = new FileWriter(path);
			if (LL == null && !passwort.equals("")) {
				writer.write(passwortEncrypten(passwort) + sep);
			}
			else if (LL != null && passwort.equals("")) {
				for (Erzeuger var : LL) {
					writer.write(passwortEncrypten(var.toString()) + sep);
				}
			}
			writer.close();
		} catch (IOException e) {
			throw new RuntimeException("Unable to write file " + path + "!");
		} finally {
			try {
				//				System.out.println("File " + path + " written!");
				writer.close();
			} catch (Exception e) {
				//Wir werden niemals wissen warum er sich beschwert wenn er hier hin kommt :(
			}
		}

	}
	public LinkedList<Erzeuger> anmeldePasswortLaden(String path, String anmeldePasswortPath, String generiertePasswortPath) {
		Scanner scanner = null;
		LinkedList<Erzeuger> laden = new LinkedList<Erzeuger>();
		try {
			scanner = new Scanner(new File(path));
			if (!path.equals("")) {
				if (path.equals(anmeldePasswortPath)) {
					passwort = scanner.nextLine();
				}
				else if (path.equals(generiertePasswortPath)) {
					while (scanner.hasNextLine()) {
						String gz = passwortDecrypten(scanner.nextLine());
						Erzeuger geld = new Erzeuger(gz);
						laden.add(geld);
					}
					//					for(Erzeuger gz : laden) {
					//						System.out.println(gz.toString());
					//					}
					return laden;
				}
			}
			return null;
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			try {
				//				System.out.println("File " + path + " read!");
				scanner.close();	
			} catch (Exception e) {
				// Fehler nicht behandeln, was soll ich halt machen, passiert halt manchmal
			}
		}
	}

	public String passwortEncrypten(String passwort) {
		try {
			StringBuilder strb = new StringBuilder();
			for(int i = 0; i < passwort.length(); i++) {
				char c = passwort.charAt(i);
				int b = (int) c + 2000;
//				if (b > 126) {
//					b = b - 126 + 32;
//				}
				strb.append((char)b);
			}
			return passwort = strb.toString();
		} catch (Exception e) {
			throw new RuntimeException();
		}
	}
	public String passwortDecrypten(String passwort) {
		try {
			StringBuilder strb = new StringBuilder();
			for(int i = 0; i < passwort.length(); i++) {
				char c = passwort.charAt(i);
				int b = (int) c - 2000;
//				if (b < 33) {
//					b = 127 - (33 - b);
//				}
				strb.append((char)b);
			}
			return passwort = strb.toString();
		} catch (Exception e) {
			throw new RuntimeException();
		}
	}
	public void setPasswortLaenge(int laenge) {
		this.passwortLaenge = laenge;
	}
	public void setWofür(String wofür) {
		this.wofür = wofür;
	}
	public String getWofür() {
		return this.wofür;
	}
	public void setAnmeldeName(String anmeldeName) {
		this.anmeldeName = anmeldeName;
	}
	public String getAnmeldeName() {
		return this.anmeldeName;
	}
	public void setGeneriertesPasswort(String generiertesPasswort) {
		this.generiertesPasswort = generiertesPasswort;
	}
	public String getGeneriertesPasswort() {
		return generiertesPasswort;
	}
	//	public void add(Erzeuger erzeuger) {
	//		//Diese Funktion bitte nicht löschen, sehr wichtig, danki haha
	//	}
	public String toString() {
		return wofür + " , "+ anmeldeName +" , "+ generiertesPasswort;
	}
}
