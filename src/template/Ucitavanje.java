package template;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;


public class Ucitavanje {
	

	public static void prebaciSve(String ulaznif) throws Exception {
		List<String[]> instance=ucitajPodatke(ulaznif);
		kreirajNoviOriginalniFajl("chess_krk_original.arff",instance);
		kreirajNoviJednimNovim("chess_krk_jedan_atribut.arff",instance);
		kreirajNiviViseNovih("chess_krk_svi_atributi.arff",instance);
		kreirajNoviDvaNovim("chess_krk_dva_atribut.arff", instance);
		kreirajNoviTriNovih("chess_krk_tri_atribut.arff", instance);
		kreirajNoviCetiriNovih("chess_krk_cetiri_atribut.arff", instance);
		kreirajNoviNajboljiAtributi("chess_krk_najbolji_atribut.arff", instance);
	}
	private static void kreirajNoviNajboljiAtributi(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_svi_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute kraljevi_udaljenost numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute top_crni_kralj_udaljenost numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,kraljevi_udaljenost,crni_kralj_ivica_udaljenost,top_crni_kralj_udaljenost,rezultat");
		
        for(String[] instanca : instance) {
            int beli_kralj_file = Integer.parseInt(instanca[0]);
            int beli_kralj_rank = Integer.parseInt(instanca[1]);
            int beli_top_file = Integer.parseInt(instanca[2]);
            int beli_top_rank = Integer.parseInt(instanca[3]);
            int crni_kralj_file = Integer.parseInt(instanca[4]);
            int crni_kralj_rank = Integer.parseInt(instanca[5]);
            String rezultat = instanca[6];
            
            int kraljevi_udaljesnot = izracunajUdaljenostKraljeva(beli_kralj_file, beli_kralj_rank, crni_kralj_file, crni_kralj_rank);
            int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
            int top_crni_kralj_udaljenost = izracunajUdaljenostTopa(beli_top_file, beli_top_rank, crni_kralj_file, crni_kralj_rank);
            in.println( beli_kralj_file + "," + beli_kralj_rank + "," + beli_top_file + "," +
            			beli_top_rank + "," + crni_kralj_file + "," + crni_kralj_rank + "," +
            			kraljevi_udaljesnot + "," + crni_kralj_ivica_udaljenost+ "," + 
            			top_crni_kralj_udaljenost + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa svim novim atributima"+izlaznif);
		
	}

	private static void kreirajNiviViseNovih(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_svi_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute kraljevi_udaljenost numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute crni_kralj_korner numeric");
        in.println("@attribute top_crni_kralj_udaljenost numeric");
        in.println("@attribute kraljevi_susedni numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,kraljevi_udaljenost,crni_kralj_ivica_udaljenost,crni_kralj_korner,top_crni_kralj_udaljenost,kraljevi_susedni,rezultat");
		
        for(String[] instanca : instance) {
            int beli_kralj_file = Integer.parseInt(instanca[0]);
            int beli_kralj_rank = Integer.parseInt(instanca[1]);
            int beli_top_file = Integer.parseInt(instanca[2]);
            int beli_top_rank = Integer.parseInt(instanca[3]);
            int crni_kralj_file = Integer.parseInt(instanca[4]);
            int crni_kralj_rank = Integer.parseInt(instanca[5]);
            String rezultat = instanca[6];
            
            int kraljevi_udaljesnot = izracunajUdaljenostKraljeva(beli_kralj_file, beli_kralj_rank, crni_kralj_file, crni_kralj_rank);
            int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
            int crni_kralj_korner = crniKraljKorner(crni_kralj_file, crni_kralj_rank);
            int top_crni_kralj_udaljenost = izracunajUdaljenostTopa(beli_top_file, beli_top_rank, crni_kralj_file, crni_kralj_rank);
            int kraljevi_susedni = KraljeviSusedni(beli_kralj_file, beli_kralj_rank,crni_kralj_file, crni_kralj_rank);
            in.println( beli_kralj_file + "," + beli_kralj_rank + "," + beli_top_file + "," +
            			beli_top_rank + "," + crni_kralj_file + "," + crni_kralj_rank + "," +
            			kraljevi_udaljesnot + "," + crni_kralj_ivica_udaljenost+ "," + 
            			crni_kralj_korner+ "," + top_crni_kralj_udaljenost + "," +
            			kraljevi_susedni + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa svim novim atributima"+izlaznif);
		
	}

	private static int KraljeviSusedni(int beli_kralj_file, int beli_kralj_rank, int crni_kralj_file,
			int crni_kralj_rank) {
		// TODO Auto-generated method stub
		int razlikaPoKolonoma=Math.abs(beli_kralj_file-crni_kralj_file);
		int razlikaPoVrstama=Math.abs(beli_kralj_rank - crni_kralj_rank);
		return (Math.max(razlikaPoKolonoma,razlikaPoVrstama) == 1) ? 1 : 0;
	}

	private static int izracunajUdaljenostTopa(int beli_top_file, int beli_top_rank, int crni_kralj_file,
			int crni_kralj_rank) {
		// TODO Auto-generated method stub
		int razlikaPoKolonama=Math.abs(beli_top_file-crni_kralj_file);
		int razlikaPoVrstama=Math.abs(beli_top_rank-crni_kralj_rank);
		return Math.max(razlikaPoKolonama,razlikaPoVrstama);
	}

	private static int crniKraljKorner(int crni_kralj_file, int crni_kralj_rank) {
		// TODO Auto-generated method stub
		return ((crni_kralj_file == 1 || crni_kralj_file == 8) && (crni_kralj_rank == 1 || crni_kralj_rank == 8)) ? 1 : 0;
	}

	private static int izracunajUdaljenostKraljeva(int beli_kralj_file, int beli_kralj_rank, int crni_kralj_file,
			int crni_kralj_rank) {
		// TODO Auto-generated method stub
		int razlikaPoKolonma=Math.abs(beli_kralj_file-crni_kralj_file);
		int razlikaPoVrstama=Math.abs(beli_kralj_rank-crni_kralj_rank);
		return Math.max(razlikaPoKolonma,razlikaPoVrstama);
	}

	private static void kreirajNoviJednimNovim(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_jedan_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,crni_kralj_ivica_udaljenost,rezultat");
		
        for(String[] instanca:instance) {
        	 int beli_kralj_file = Integer.parseInt(instanca[0]);
             int beli_kralj_rank = Integer.parseInt(instanca[1]);
             int beli_top_file = Integer.parseInt(instanca[2]);
             int beli_top_rank = Integer.parseInt(instanca[3]);
             int crni_kralj_file = Integer.parseInt(instanca[4]);
             int crni_kralj_rank = Integer.parseInt(instanca[5]);
             String rezultat=instanca[6];
             int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
             
             in.println(beli_kralj_file + "," + beli_kralj_rank + "," + 
                       beli_top_file + "," + beli_top_rank + "," + 
                       crni_kralj_file + "," + crni_kralj_rank + "," + 
                       crni_kralj_ivica_udaljenost + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa jednim novim atributom :"+izlaznif);
	}
	private static void kreirajNoviDvaNovim(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_jedan_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute kraljevi_susedni numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,crni_kralj_ivica_udaljenost,kraljevi_susedni,rezultat");
		
        for(String[] instanca:instance) {
        	 int beli_kralj_file = Integer.parseInt(instanca[0]);
             int beli_kralj_rank = Integer.parseInt(instanca[1]);
             int beli_top_file = Integer.parseInt(instanca[2]);
             int beli_top_rank = Integer.parseInt(instanca[3]);
             int crni_kralj_file = Integer.parseInt(instanca[4]);
             int crni_kralj_rank = Integer.parseInt(instanca[5]);
             String rezultat=instanca[6];
             int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
             int kraljevi_susedni = KraljeviSusedni(beli_kralj_file, beli_kralj_rank,crni_kralj_file, crni_kralj_rank);
             in.println(beli_kralj_file + "," + beli_kralj_rank + "," + 
                       beli_top_file + "," + beli_top_rank + "," + 
                       crni_kralj_file + "," + crni_kralj_rank + "," + 
                       crni_kralj_ivica_udaljenost + "," + kraljevi_susedni + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa dva nova atributa :"+izlaznif);
	}
	private static void kreirajNoviTriNovih(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_svi_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute kraljevi_udaljenost numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute kraljevi_susedni numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,kraljevi_udaljenost,crni_kralj_ivica_udaljenost,kraljevi_susedni,rezultat");
		
        for(String[] instanca : instance) {
            int beli_kralj_file = Integer.parseInt(instanca[0]);
            int beli_kralj_rank = Integer.parseInt(instanca[1]);
            int beli_top_file = Integer.parseInt(instanca[2]);
            int beli_top_rank = Integer.parseInt(instanca[3]);
            int crni_kralj_file = Integer.parseInt(instanca[4]);
            int crni_kralj_rank = Integer.parseInt(instanca[5]);
            String rezultat = instanca[6];
            
            int kraljevi_udaljesnot = izracunajUdaljenostKraljeva(beli_kralj_file, beli_kralj_rank, crni_kralj_file, crni_kralj_rank);
            int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
            int kraljevi_susedni = KraljeviSusedni(beli_kralj_file, beli_kralj_rank,crni_kralj_file, crni_kralj_rank);
            in.println( beli_kralj_file + "," + beli_kralj_rank + "," + beli_top_file + "," +
            			beli_top_rank + "," + crni_kralj_file + "," + crni_kralj_rank + "," +
            			kraljevi_udaljesnot + "," + crni_kralj_ivica_udaljenost+ "," + 
            			kraljevi_susedni + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa tri nova atributa"+izlaznif);
		
	}
	private static void kreirajNoviCetiriNovih(String izlaznif, List<String[]> instance) throws IOException {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		in.println("@relation chess_krk_svi_dodatni");
        in.println();
        in.println("@attribute beli_kralj_file numeric");
        in.println("@attribute beli_kralj_rank numeric");
        in.println("@attribute beli_top_file numeric");
        in.println("@attribute beli_top_rank numeric");
        in.println("@attribute crni_kralj_file numeric");
        in.println("@attribute crni_kralj_rank numeric");
        in.println("@attribute kraljevi_udaljenost numeric");
        in.println("@attribute crni_kralj_ivica_udaljenost numeric");
        in.println("@attribute crni_kralj_korner numeric");
        in.println("@attribute kraljevi_susedni numeric");
        in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
        in.println();
        in.println("@data");
        in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,kraljevi_udaljenost,crni_kralj_ivica_udaljenost,crni_kralj_korner,kraljevi_susedni,rezultat");
		
        for(String[] instanca : instance) {
            int beli_kralj_file = Integer.parseInt(instanca[0]);
            int beli_kralj_rank = Integer.parseInt(instanca[1]);
            int beli_top_file = Integer.parseInt(instanca[2]);
            int beli_top_rank = Integer.parseInt(instanca[3]);
            int crni_kralj_file = Integer.parseInt(instanca[4]);
            int crni_kralj_rank = Integer.parseInt(instanca[5]);
            String rezultat = instanca[6];
            
            int kraljevi_udaljesnot = izracunajUdaljenostKraljeva(beli_kralj_file, beli_kralj_rank, crni_kralj_file, crni_kralj_rank);
            int crni_kralj_ivica_udaljenost = izracunajUdaljenostOdIvice(crni_kralj_file, crni_kralj_rank);
            int crni_kralj_korner = crniKraljKorner(crni_kralj_file, crni_kralj_rank);
            int kraljevi_susedni = KraljeviSusedni(beli_kralj_file, beli_kralj_rank,crni_kralj_file, crni_kralj_rank);
            in.println( beli_kralj_file + "," + beli_kralj_rank + "," + beli_top_file + "," +
            			beli_top_rank + "," + crni_kralj_file + "," + crni_kralj_rank + "," +
            			kraljevi_udaljesnot + "," + crni_kralj_ivica_udaljenost+ "," + 
            			crni_kralj_korner+ "," +kraljevi_susedni + "," + rezultat);
        }
        in.close();
        System.out.println("Kreiran je fajl sa cetiri nova atributa"+izlaznif);
		
	}

	private static int izracunajUdaljenostOdIvice(int crni_kralj_file, int crni_kralj_rank) {
		// TODO Auto-generated method stub
		int udaljenost_po_sirini=Math.min(crni_kralj_file-1, 8-crni_kralj_file);
		int udaljenost_po_visini=Math.min(crni_kralj_file-1, 8- crni_kralj_rank);
		return Math.min(udaljenost_po_sirini, udaljenost_po_visini);
	}

	private static void kreirajNoviOriginalniFajl(String izlaznif, List<String[]> instance) throws Exception {
		// TODO Auto-generated method stub
		PrintWriter in=new PrintWriter(new FileWriter(izlaznif));
		 in.println("@relation chess_krk");
		 in.println();
		 in.println("@attribute beli_kralj_file numeric\t% Kolona belog kralja (1-8)");
		 in.println("@attribute beli_kralj_rank numeric\t% Red belog kralja (1-8)");
		 in.println("@attribute beli_top_file numeric\t% Kolona belog topa (1-8)");
		 in.println("@attribute beli_top_rank numeric\t% Red belog topa (1-8)");
		 in.println("@attribute crni_kralj_file numeric\t% Kolona crnog kralja (1-8)");
		 in.println("@attribute crni_kralj_rank numeric\t% Red crnog kralja (1-8)");
		 in.println("@attribute rezultat {draw,zero,one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen}");
		 in.println();
		 in.println("@data");
		 in.println("% beli_kralj_file,beli_kralj_rank,beli_top_file,beli_top_rank,crni_kralj_file,crni_kralj_rank,rezultat");
		 
		 for(String[] instanci:instance) {
			 in.println(String.join(",",instanci));
		 }
		 in.close();
		 System.out.println("Originalni fajl je kreiran:"+izlaznif);
	}
	

	private static List<String[]> ucitajPodatke(String ulaznif) throws Exception {
		// TODO Auto-generated method 
		List<String[]> instance=new ArrayList<>();
		BufferedReader in=new BufferedReader(new FileReader(ulaznif));
		String linija;
		int brojac=0;
		while((linija=in.readLine())!=null) {
			linija=linija.trim();
			if(!linija.isEmpty()) {
				String[] tokens=linija.split(",");
				if(tokens.length==7) {
					String[] prebaci=new String[7];
					prebaci[0]=String.valueOf(slovaUBroj(tokens[0]));
					prebaci[1]=tokens[1];
					prebaci[2]=String.valueOf(slovaUBroj(tokens[2]));
					prebaci[3]=tokens[3];
					prebaci[4]=String.valueOf(slovaUBroj(tokens[4]));
					prebaci[5]=tokens[5];
					prebaci[6]=tokens[6];
					instance.add(prebaci);
					brojac++;
				}
			}
		}
		in.close();
		System.out.println("Uspenso smo ucitali"+brojac+"pozicija");

		return instance;
	}

	private static int slovaUBroj(String slovo) {
		// TODO Auto-generated method stub
		switch(slovo.toLowerCase()) {
		case "a":return 1;
		case "b":return 2;
		case "c":return 3;
		case "d":return 4;
		case "e":return 5;
		case "f":return 6;
		case "g":return 7;
		case "h":return 8;
		default:
			try {
				return Integer.parseInt(slovo);
			}catch (NumberFormatException e) {
				// TODO: handle exception
				System.err.println("Nepostoji kordinata"+slovo);
				return 0;
			}
		
		}
	}
	public static void main (String[] a) {
		try {
			String ulaznif="C:\\Users\\Acim\\eclipse-workspace\\Projekat\\src\\krkopt.data";
			prebaciSve(ulaznif);
			
		} catch (Exception e) {
			// TODO: handle exception
			System.err.println("Greska u prebacivanju:"+e.getMessage());
		}
	}
}
