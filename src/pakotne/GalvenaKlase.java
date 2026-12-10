package pakotne;

import java.text.DecimalFormat;
import java.util.Scanner;

public class GalvenaKlase {
	public static String[] studenti = null;
	public static String[] kriteriji = null;
	public static int[] kriterijaSvars = null;
	public static int[][] kriterijaVertejums = null;
	public static double[] semestraVertejums = null;
	public static int studSk, kritSk, maxSvars, sk = 0;
	public static double atlSvars = 0;
	public static Scanner scan = new Scanner(System.in);
	public static DecimalFormat df = new DecimalFormat("0.#");
	
	// Audzēkņu skaita ievade un vārdu uzvārdu ievade
	public static void audzekni() {
		do {
			System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
			while(!scan.hasNextInt()) {
				System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
				scan.next();
			}
			studSk = scan.nextInt();
		}while(studSk<1);
		scan.nextLine();
		studenti = new String[studSk];
			for(int i=0; i<studenti.length; i++) {
				do {
					System.out.println("Ievadi "+(i+1)+". studentu");
					studenti[i] = scan.nextLine().trim();
				} while(!studenti[i].matches("^[\\p{L} ]+$"));
			}
	}
	// Vērtēšanas kritēriju skaita ievade un svaru definēšana
	public static void kriteriji() {
	do {
		System.out.println("Kāds būs kritēriju skaits?");
		while(!scan.hasNextInt()) {
			System.out.println("Kāds būs kritēriju skaits?");
			scan.next();
		}
		kritSk = scan.nextInt();
	}while(kritSk<1);
	kriteriji = new String[kritSk];
	kriterijaSvars = new int[kritSk];
	kriterijaVertejums = new int[studSk][kritSk];
	semestraVertejums = new double[studSk];
	
	scan.nextLine();
	maxSvars = 100;
	sk = 1;
	for(int i=0; i<kriteriji.length; i++) {
		do {
			System.out.println("Ievadi "+(i+1)+". kritēriju");
			kriteriji[i] = scan.nextLine().trim();
		} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
	}
		for(int i=0; i<kriteriji.length; i++) {
		do {
			System.out.println("Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")");
			while(!scan.hasNextInt()) {
				System.out.println("Ievadi "+(i+1)+". kritērija svaru");
				scan.next();
			}
			kriterijaSvars[i] = scan.nextInt();
			/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
			 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
			*/
			atlSvars = (maxSvars - kriterijaSvars[i]) / (double)(kriteriji.length - sk);
		} while(kriterijaSvars[i]>maxSvars || kriterijaSvars[i]<5 || 
			  (i != kriteriji.length-1 && kriterijaSvars[i] == maxSvars) ||
			  (i == kriteriji.length-1 && (maxSvars - kriterijaSvars[i])  > 0) 
			  || atlSvars < 5);
		maxSvars -= kriterijaSvars[i];
		sk++;
		}
		scan.nextLine();
	}
	public static void labotKritNosaukumu() {
		if(kriteriji == null) {
			System.out.println("Ievadi kritērijus!");
			return;
		}else
		for(int i=0; i<kriteriji.length; i++) {
			System.out.println((i+1) + ". "+ kriteriji[i]);
		}
		System.out.println("Kuru kritēriju vēlaties labot(skaitli)?");
		while(!scan.hasNextInt()) {
			System.out.println("Kuru kritēriju vēlaties labot(skaitli)?");
			scan.next();
		}
		sk = scan.nextInt();
		for(int i=0; i<kriteriji.length; i++) {
			do {
				System.out.println("Ievadi "+(sk)+". kritēriju");
				kriteriji[sk-1] = scan.nextLine().trim();
			} while(!kriteriji[sk-1].matches("^[\\p{L} ]+$"));
		}
	}
	public static void labotKritSvaru() {
		for(int i=0; i<kriteriji.length; i++) {
			do {
				System.out.println("Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")");
				while(!scan.hasNextInt()) {
					System.out.println("Ievadi "+(i+1)+". kritērija svaru");
					scan.next();
				}
				kriterijaSvars[i] = scan.nextInt();
				/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
				 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
				*/
				atlSvars = (maxSvars - kriterijaSvars[i]) / (double)(kriteriji.length - sk);
			} while(kriterijaSvars[i]>maxSvars || kriterijaSvars[i]<5 || 
				  (i != kriteriji.length-1 && kriterijaSvars[i] == maxSvars) ||
				  (i == kriteriji.length-1 && (maxSvars - kriterijaSvars[i])  > 0) 
				  || atlSvars < 5);
			maxSvars -= kriterijaSvars[i];
			sk++;
			}
			scan.nextLine();
		
	}
	// Norāda vērtējumu kādu ieguvis katrs audzēknis par katru kritēriju
	public static void studentuVertejumi() {
		if(studenti == null || kriteriji == null) {
			System.out.println("Ievadi kritērijus/studentus!");
			return;
		}else
		for(int i=0; i<kriterijaVertejums.length; i++) {
			for(int j=0; j<kriterijaVertejums[i].length; j++) {
				do {
					System.out.println("Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
					while(!scan.hasNextInt()) {
						System.out.println("Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
						scan.next();
					}
					kriterijaVertejums[i][j] = scan.nextInt();
				}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
			}
		}
	}
	public static void labotStVertejumu() {
		if(kriterijaVertejums == null) {
			System.out.println("Ievadi kritērijus/studentus!");
			return;
		}else
			for(int i=0; i<studenti.length; i++) {
				System.out.println(studenti[i]);
			}
		System.out.println("Kuru studentu vērtējumu vēlaties labot(skaitli)?");
		while(!scan.hasNextInt()) {
			System.out.println("Kuru studentu vērtējumu vēlaties labot(skaitli)?");
			scan.next();
		}
		sk = scan.nextInt();
			for(int i=0; i<kriterijaVertejums.length; i++) {
				for(int j=0; j<kriterijaVertejums[i].length; j++) {
					do {
						System.out.println("Ievadi "+studenti[sk]+" vērtējumu par kritēriju "+kriteriji[j]);
						while(!scan.hasNextInt()) {
							System.out.println("Ievadi "+studenti[sk]+" vērtējumu par kritēriju "+kriteriji[j]);
							scan.next();
						}
						kriterijaVertejums[i][j] = scan.nextInt();
					}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
				}
			}	
	}
	// Gala vērtējumu aprēķināšana un izvadīšana
	public static void galaVertejumi() {
		if(studenti == null || kriteriji == null) {
			System.out.println("Ievadi studentus/kritērijus!");
			return;
		}else if(kriterijaVertejums == null) {
			System.out.println("Izvadi studenta vērtējumus!");
			return;
		}else {
		double rezultats;
		for(int i=0; i<studenti.length; i++) {
			rezultats=0;
			for(int j=0; j<kriteriji.length; j++) {
				rezultats += ((double) kriterijaSvars[j]/100)*kriterijaVertejums[i][j];
			}
			semestraVertejums[i] = rezultats;
		}
				for(int i=0; i<studenti.length; i++) {	
					for(int j=0; j<kriteriji.length; j++) {
						System.out.println("Studenta "+studenti[i]+" vērtējums par kritēriju "+kriteriji[j]+" ir "+kriterijaVertejums[i][j]+", kura svars ir "+kriterijaSvars[j]);
					}
					System.out.println("Semestra vērtējums ir "+df.format(semestraVertejums[i])+" balles"
							+ "\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
				}
		}
	}
	
	
	public static void main(String[] args) {
		char izv;
		do {
			System.out.println("\nPieejamās darbības:\n" 
					+ "1 - Ievadīt audzēkņu vārdus\n" 
					+ "2 - Ievadīt kritērijus\n"
					+ "3 - Labot kritēriju nosaukumu\n"
					+ "4 - Labot kritēriju svaru\n"
					+ "5 - Izvadīt studentu vērtējumus\n"
					+ "6 - Labot studentu vērtējumu\n"
					+ "7 - Izvadīt skolēnu gala vērtējumus\n"
					+ "8 - Saglabāt failā"
					+ "9 - Nolasīt no faila"
					+ "x - Apturēt programmu\n");
					
			System.out.print("Tava izvēle: ");
			izv = scan.next().charAt(0);
			izv = Character.toLowerCase(izv);
			
			switch(izv) {
			case '1': audzekni(); break;
			case '2': kriteriji(); break;
			case '3': labotKritNosaukumu(); break;
			case '4': labotKritSvaru(); break;
			case '5': studentuVertejumi(); break;
			case '6': labotStVertejumu(); break;
			case '7': galaVertejumi(); break;
			case '8': DarbsArFailiem.saglabat();
			case '9': DarbsArFailiem.nolasit(semestraVertejums,);
			case 'x' :System.out.println("Programma apturēta!"); break;
			default: System.out.println("Darbība nepastāv!");
				
			}
		} while (izv != 'x');
		
		scan.close();
	}
}