class AmazonM {
        static String kannada[] = {
            "Kantara","KGF Chapter 1","KGF Chapter 2","777 Charlie","Yuvarathnaa",
            "Kirik Party","Ugramm","Avane Srimannarayana","Dia","RangiTaranga",
            "Roberrt","Bell Bottom","Tagaru","Googly","Raajakumara",
            "Lucia","Love Mocktail","Vikrant Rona","Mufti","Sarkari Hi Pra Shaale",
            "Anjani Putra","Hebbuli","Ranna","Gaalipata","Mungaru Male",
            "Shivalinga","Kotigobba","Natasaarvabhowma","James","Arjun Reddy (Kannada Dub)"
        };
		 static String english[] = {
            "The Tomorrow War","The Idea of You","No Time to Die","Air","The Boys",
            "Extraction","Bird Box","The Irishman","Enola Holmes","The Adam Project",
            "Mission Impossible","Avengers Endgame","Interstellar","Inception","Titanic",
            "Gladiator","The Batman","Joker","Oppenheimer","Dune",
            "Top Gun Maverick","John Wick","The Matrix","Avatar","Deadpool",
            "Iron Man","Thor","Black Panther","Doctor Strange","The Conjuring"
        };

        static String tamil[] = {
            "Jai Bhim","Soorarai Pottru","Vikram","Asuran","Master",
            "Kaithi","Anniyan","Ghilli","Enthiran","Mersal",
            "Bigil","Thuppakki","96","Visaranai","Kabali",
            "Petta","Sivaji","Darbar","Theri","Beast",
            "Indian","Kaala","Ponniyin Selvan","Varisu","Doctor",
            "Love Today","Mark Antony","Maari","Ratsasan","Karnan"
        };

        static String hindi[] = {
            "Shershaah","Pathaan","Sardar Udham","Tumbbad","Bawaal",
            "Dangal","3 Idiots","PK","War","Kabir Singh",
            "Chhichhore","Bajrangi Bhaijaan","Drishyam","Andhadhun","Gully Boy",
            "Zindagi Na Milegi Dobara","Queen","Barfi","Raazi","Article 15",
            "URI","Don","Singham","Bhool Bhulaiyaa","Padmaavat",
            "Dil Chahta Hai","Swades","Lagaan","Krrish","Wanted"
        };

         static String telugu[] = {
            "Pushpa","RRR","Major","Eega","Ala Vaikunthapurramuloo",
            "Baahubali 1","Baahubali 2","Arjun Reddy","Magadheera","Rangasthalam",
            "Jersey","Srimanthudu","Pokiri","Athadu","Gabbar Singh",
            "Temper","Businessman","Mirchi","Geetha Govindam","Fidaa",
            "Bharat Ane Nenu","Sye","Kick","Ismart Shankar","Saaho",
            "Oopiri","Chatrapathi","Adhurs","Dhruva","Spyder"
        };

         static String korean[] = {
            "The Witch","Train to Busan","Parasite","The Handmaiden","Emergency Declaration",
            "Oldboy","I Saw the Devil","Snowpiercer","The Host","A Taxi Driver",
            "Burning","Memories of Murder","The Chaser","Peninsula","The Call",
            "Alive","The Wailing","Secretly Greatly","Time to Hunt","Silenced",
            "The Man from Nowhere","The Admiral","Confidential Assignment","New World","The Outlaws",
		 "Midnight Runners","Extreme Job"};
public static void main(String args[])
{
getkan();
System.out.println("\n");
geteng();
System.out.println("\n");
gettam();
System.out.println("\n");
gethind();
System.out.println("\n");
gettel();
}


static void getkan()
{
System.out.println("The kannada movies are:");
for(String kanl : kannada)
{
System.out.println(kanl);
}
}

static void geteng(){
	System.out.println("The english movies are:");
	for(String engs:english){
		System.out.println(engs);
	}
}
static void gettam(){
	System.out.println("the Tamil movies are:");
	for(String tami:tamil)
	{
		System.out.println(tami);
	}
}
static void gettel(){
	System.out.println("the telugu movies are:");
	for(String telu:telugu)
	{
		System.out.println(telu);
	}
}
static void gethind(){
	System.out.println("the Hindi movies are:");
	for(String hind:hindi)
	{
		System.out.println(hind);
	}
}
		 }
