class JioHotstar {
    public static void main(String[] movie) {

        // Kannada (30)
        String kannada[] = {
            "James","Roberrt","Yuvarathnaa","Raajakumara","Kotigobba 3",
            "Kantara","KGF 1","KGF 2","777 Charlie","Kirik Party",
            "Ugramm","Tagaru","Googly","Lucia","Mufti",
            "Ranna","Hebbuli","Gaalipata","Mungaru Male","Shivalinga",
            "Natasaarvabhowma","Vikrant Rona","Dia","Bell Bottom","Avane Srimannarayana",
            "Anjani Putra","Raambo 2","Masterpiece","Power","Drama"
        };

        // English (30)
        String english[] = {
            "Avatar","Avengers: Endgame","Titanic","The Lion King","Frozen",
            "Iron Man","Thor","Doctor Strange","Black Panther","Captain America",
            "Inception","Interstellar","Gladiator","Joker","The Batman",
            "Oppenheimer","Dune","Deadpool","John Wick","The Matrix",
            "Top Gun Maverick","Mission Impossible","Extraction","The Irishman","Bird Box",
            "Enola Holmes","The Adam Project","Air","No Time to Die","The Tomorrow War"
        };

        // Hindi (30)
        String hindi[] = {
            "Bajrangi Bhaijaan","Dangal","Super 30","Bhool Bhulaiyaa","Housefull",
            "3 Idiots","PK","War","Kabir Singh","Chhichhore",
            "Gully Boy","Queen","Barfi","Raazi","Article 15",
            "URI","Don","Singham","Padmaavat","Lagaan",
            "Swades","Krrish","Wanted","Pathaan","Shershaah",
            "Sardar Udham","Tumbbad","Dil Chahta Hai","Andhadhun","Drishyam"
        };

        // Korean (30)
        String korean[] = {
            "Extreme Job","The Flu","The Host","Confidential Assignment","Alive",
            "Train to Busan","Parasite","Oldboy","The Witch","Peninsula",
            "The Call","Snowpiercer","The Wailing","Burning","Broker",
            "Decision to Leave","The Chaser","New World","The Outlaws","Midnight Runners",
            "The Admiral","Silenced","A Taxi Driver","Memories of Murder","Time to Hunt",
            "Secretly Greatly","I Saw the Devil","The Age of Shadows","The Man from Nowhere","Emergency Declaration"
        };

        // Tamil (30)
        String tamil[] = {
            "Jailer","Annaatthe","Ponniyin Selvan","Mersal","Theri",
            "Master","Vikram","Asuran","Kaithi","Anniyan",
            "Ghilli","Enthiran","Bigil","Thuppakki","96",
            "Visaranai","Kabali","Petta","Sivaji","Darbar",
            "Beast","Indian","Kaala","Varisu","Doctor",
            "Love Today","Mark Antony","Maari","Ratsasan","Karnan"
        };

        // Telugu (30)
        String telugu[] = {
            "Baahubali","Baahubali 2","Sye","Athadu","Gabbar Singh",
            "Pushpa","RRR","Major","Eega","Magadheera",
            "Rangasthalam","Jersey","Pokiri","Temper","Businessman",
            "Mirchi","Fidaa","Kick","Saaho","Oopiri",
            "Chatrapathi","Adhurs","Dhruva","Spyder","Geetha Govindam",
            "Srimanthudu","Arjun Reddy","Ismart Shankar","Bharat Ane Nenu","Ala Vaikunthapurramuloo"
        };


        System.out.println("\nJioHotstar Kannada Movies");
		/*System.out.println(
		kannada[0]+"\n"+kannada[1]+"\n"+kannada[2]+"\n"+kannada[3]+"\n"+kannada[4]+"\n"+
		kannada[5]+"\n"+kannada[6]+"\n"+kannada[7]+"\n"+kannada[8]+"\n"+kannada[9]+"\n"+
		kannada[10]+"\n"+kannada[11]+"\n"+kannada[12]+"\n"+kannada[13]+"\n"+kannada[14]+"\n"+
		kannada[15]+"\n"+kannada[16]+"\n"+kannada[17]+"\n"+kannada[18]+"\n"+kannada[19]+"\n"+
		kannada[20]+"\n"+kannada[21]+"\n"+kannada[22]+"\n"+kannada[23]+"\n"+kannada[24]+"\n"+
		kannada[25]+"\n"+kannada[26]+"\n"+kannada[27]+"\n"+kannada[28]+"\n"+
		kannada[29]
		);*/

        /*String james = kannada[0];
        System.out.println(james);

        String roberrt = kannada[1];
        System.out.println(roberrt);

        String yuvarathnaa = kannada[2];
        System.out.println(yuvarathnaa);

        String raajakumara = kannada[3];
        System.out.println(raajakumara);

        String kotigobba3 = kannada[4];
        System.out.println(kotigobba3);

        String kantara = kannada[5];
        System.out.println(kantara);

        String kgf1 = kannada[6];
        System.out.println(kgf1);

        String kgf2 = kannada[7];
        System.out.println(kgf2);

        String charlie777 = kannada[8];
        System.out.println(charlie777);

        String kirikParty = kannada[9];
        System.out.println(kirikParty);

        String ugramm = kannada[10];
        System.out.println(ugramm);

        String tagaru = kannada[11];
        System.out.println(tagaru);

        String googly = kannada[12];
        System.out.println(googly);

        String lucia = kannada[13];
        System.out.println(lucia);

        String mufti = kannada[14];
        System.out.println(mufti);

        String ranna = kannada[15];
        System.out.println(ranna);

        String hebbuli = kannada[16];
        System.out.println(hebbuli);

        String gaalipata = kannada[17];
        System.out.println(gaalipata);

        String mungaruMale = kannada[18];
        System.out.println(mungaruMale);

        String shivalinga = kannada[19];
        System.out.println(shivalinga);

        String natasaarvabhowma = kannada[20];
        System.out.println(natasaarvabhowma);

        String vikrantRona = kannada[21];
        System.out.println(vikrantRona);

        String dia = kannada[22];
        System.out.println(dia);

        String bellBottom = kannada[23];
        System.out.println(bellBottom);

        String avaneSrimannarayana = kannada[24];
        System.out.println(avaneSrimannarayana);

        String anjaniPutra = kannada[25];
        System.out.println(anjaniPutra);

        String raambo2 = kannada[26];
        System.out.println(raambo2);

        String masterpiece = kannada[27];
        System.out.println(masterpiece);

        String power = kannada[28];
        System.out.println(power);

        String drama = kannada[29];
        System.out.println(drama);*/
		
		String james = "James";
String roberrt = "Roberrt";
String yuvarathnaa = "Yuvarathnaa";
String raajakumara = "Raajakumara";
String kotigobba3 = "Kotigobba 3";
String kantara = "Kantara";
String kgf1 = "KGF 1";
String kgf2 = "KGF 2";
String charlie777 = "777 Charlie";
String kirikParty = "Kirik Party";
String ugramm = "Ugramm";
String tagaru = "Tagaru";
String googly = "Googly";
String lucia = "Lucia";
String mufti = "Mufti";
String ranna = "Ranna";
String hebbuli = "Hebbuli";
String gaalipata = "Gaalipata";
String mungaruMale = "Mungaru Male";
String shivalinga = "Shivalinga";
String natasaarvabhowma = "Natasaarvabhowma";
String vikrantRona = "Vikrant Rona";
String dia = "Dia";
String bellBottom = "Bell Bottom";
String avaneSrimannarayana = "Avane Srimannarayana";
String anjaniPutra = "Anjani Putra";
String raambo2 = "Raambo 2";
String masterpiece = "Masterpiece";
String power = "Power";
String drama = "Drama";

String[] kannadaMovies = {
    james, roberrt, yuvarathnaa, raajakumara, kotigobba3,
    kantara, kgf1, kgf2, charlie777, kirikParty,
    ugramm, tagaru, googly, lucia, mufti,
    ranna, hebbuli, gaalipata, mungaruMale, shivalinga,
    natasaarvabhowma, vikrantRona, dia, bellBottom, avaneSrimannarayana,
    anjaniPutra, raambo2, masterpiece, power, drama
};

for (String moviek : kannadaMovies) {
    System.out.println(moviek);
}

		
		
		System.out.println("\nJioHotstar English Movies");
		/*System.out.println(
	english[0]+"\n"+english[1]+"\n"+english[2]+"\n"+english[3]+"\n"+english[4]+"\n"+
	english[5]+"\n"+english[6]+"\n"+english[7]+"\n"+english[8]+"\n"+english[9]+"\n"+
	english[10]+"\n"+english[11]+"\n"+english[12]+"\n"+english[13]+"\n"+english[14]+"\n"+
	english[15]+"\n"+english[16]+"\n"+english[17]+"\n"+english[18]+"\n"+english[19]+"\n"+
	english[20]+"\n"+english[21]+"\n"+english[22]+"\n"+english[23]+"\n"+english[24]+"\n"+
	english[25]+"\n"+english[26]+"\n"+english[27]+"\n"+english[28]+"\n"+
	english[29]
	);*/

        /*String avatar = english[0];
        System.out.println(avatar);

        String avengersEndgame = english[1];
        System.out.println(avengersEndgame);

        String titanic = english[2];
        System.out.println(titanic);

        String lionKing = english[3];
        System.out.println(lionKing);

        String frozen = english[4];
        System.out.println(frozen);

        String ironMan = english[5];
        System.out.println(ironMan);

        String thor = english[6];
        System.out.println(thor);

        String doctorStrange = english[7];
        System.out.println(doctorStrange);

        String blackPanther = english[8];
        System.out.println(blackPanther);

        String captainAmerica = english[9];
        System.out.println(captainAmerica);

        String inception = english[10];
        System.out.println(inception);

        String interstellar = english[11];
        System.out.println(interstellar);

        String gladiator = english[12];
        System.out.println(gladiator);

        String joker = english[13];
        System.out.println(joker);

        String batman = english[14];
        System.out.println(batman);

        String oppenheimer = english[15];
        System.out.println(oppenheimer);

        String dune = english[16];
        System.out.println(dune);

        String deadpool = english[17];
        System.out.println(deadpool);

        String johnWick = english[18];
        System.out.println(johnWick);

        String matrix = english[19];
        System.out.println(matrix);

        String topGunMaverick = english[20];
        System.out.println(topGunMaverick);

        String missionImpossible = english[21];
        System.out.println(missionImpossible);

        String extraction = english[22];
        System.out.println(extraction);

        String irishman = english[23];
        System.out.println(irishman);

        String birdBox = english[24];
        System.out.println(birdBox);

        String enolaHolmes = english[25];
        System.out.println(enolaHolmes);

        String adamProject = english[26];
        System.out.println(adamProject);

        String air = english[27];
        System.out.println(air);

        String noTimeToDie = english[28];
        System.out.println(noTimeToDie);

        String tomorrowWar = english[29];
        System.out.println(tomorrowWar);*/
		
		String avatar = "Avatar";
String avengersEndgame = "Avengers: Endgame";
String titanic = "Titanic";
String lionKing = "The Lion King";
String frozen = "Frozen";
String ironMan = "Iron Man";
String thor = "Thor";
String doctorStrange = "Doctor Strange";
String blackPanther = "Black Panther";
String captainAmerica = "Captain America";
String inception = "Inception";
String interstellar = "Interstellar";
String gladiator = "Gladiator";
String joker = "Joker";
String batman = "The Batman";
String oppenheimer = "Oppenheimer";
String dune = "Dune";
String deadpool = "Deadpool";
String johnWick = "John Wick";
String matrix = "The Matrix";
String topGunMaverick = "Top Gun Maverick";
String missionImpossible = "Mission Impossible";
String extraction = "Extraction";
String irishman = "The Irishman";
String birdBox = "Bird Box";
String enolaHolmes = "Enola Holmes";
String adamProject = "The Adam Project";
String air = "Air";
String noTimeToDie = "No Time to Die";
String tomorrowWar = "The Tomorrow War";

String[] englishMovies = {
    avatar, avengersEndgame, titanic, lionKing, frozen,
    ironMan, thor, doctorStrange, blackPanther, captainAmerica,
    inception, interstellar, gladiator, joker, batman,
    oppenheimer, dune, deadpool, johnWick, matrix,
    topGunMaverick, missionImpossible, extraction, irishman, birdBox,
    enolaHolmes, adamProject, air, noTimeToDie, tomorrowWar
};

for (String moviee : englishMovies) {
    System.out.println(moviee);
}

		
		System.out.println("\nJioHotstar Hindi Movies");
		/*System.out.println(
		hindi[0]+"\n"+hindi[1]+"\n"+hindi[2]+"\n"+hindi[3]+"\n"+hindi[4]+"\n"+
		hindi[5]+"\n"+hindi[6]+"\n"+hindi[7]+"\n"+hindi[8]+"\n"+hindi[9]+"\n"+
		hindi[10]+"\n"+hindi[11]+"\n"+hindi[12]+"\n"+hindi[13]+"\n"+hindi[14]+"\n"+
		hindi[15]+"\n"+hindi[16]+"\n"+hindi[17]+"\n"+hindi[18]+"\n"+hindi[19]+"\n"+
		hindi[20]+"\n"+hindi[21]+"\n"+hindi[22]+"\n"+hindi[23]+"\n"+hindi[24]+"\n"+
		hindi[25]+"\n"+hindi[26]+"\n"+hindi[27]+"\n"+hindi[28]+"\n"+
		hindi[29]
		);*/

        /*String bajrangiBhaijaan = hindi[0];
        System.out.println(bajrangiBhaijaan);

        String dangal = hindi[1];
        System.out.println(dangal);

        String super30 = hindi[2];
        System.out.println(super30);

        String bhoolBhulaiyaa = hindi[3];
        System.out.println(bhoolBhulaiyaa);

        String housefull = hindi[4];
        System.out.println(housefull);

        String threeIdiots = hindi[5];
        System.out.println(threeIdiots);

        String pk = hindi[6];
        System.out.println(pk);

        String war = hindi[7];
        System.out.println(war);

        String kabirSingh = hindi[8];
        System.out.println(kabirSingh);

        String chhichhore = hindi[9];
        System.out.println(chhichhore);

        String gullyBoy = hindi[10];
        System.out.println(gullyBoy);

        String queen = hindi[11];
        System.out.println(queen);

        String barfi = hindi[12];
        System.out.println(barfi);

        String raazi = hindi[13];
        System.out.println(raazi);

        String article15 = hindi[14];
        System.out.println(article15);

        String uri = hindi[15];
        System.out.println(uri);

        String don = hindi[16];
        System.out.println(don);

        String singham = hindi[17];
        System.out.println(singham);

        String padmaavat = hindi[18];
        System.out.println(padmaavat);

        String lagaan = hindi[19];
        System.out.println(lagaan);

        String swades = hindi[20];
        System.out.println(swades);

        String krrish = hindi[21];
        System.out.println(krrish);

        String wanted = hindi[22];
        System.out.println(wanted);

        String pathaan = hindi[23];
        System.out.println(pathaan);

        String shershaah = hindi[24];
        System.out.println(shershaah);

        String sardarUdham = hindi[25];
        System.out.println(sardarUdham);

        String tumbbad = hindi[26];
        System.out.println(tumbbad);

        String dilChahtaHai = hindi[27];
        System.out.println(dilChahtaHai);

        String andhadhun = hindi[28];
        System.out.println(andhadhun);

        String drishyam = hindi[29];
        System.out.println(drishyam);*/
		
		String bajrangiBhaijaan = "Bajrangi Bhaijaan";
String dangal = "Dangal";
String super30 = "Super 30";
String bhoolBhulaiyaa = "Bhool Bhulaiyaa";
String housefull = "Housefull";
String threeIdiots = "3 Idiots";
String pk = "PK";
String war = "War";
String kabirSingh = "Kabir Singh";
String chhichhore = "Chhichhore";
String gullyBoy = "Gully Boy";
String queen = "Queen";
String barfi = "Barfi";
String raazi = "Raazi";
String article15 = "Article 15";
String uri = "URI";
String don = "Don";
String singham = "Singham";
String padmaavat = "Padmaavat";
String lagaan = "Lagaan";
String swades = "Swades";
String krrish = "Krrish";
String wanted = "Wanted";
String pathaan = "Pathaan";
String shershaah = "Shershaah";
String sardarUdham = "Sardar Udham";
String tumbbad = "Tumbbad";
String dilChahtaHai = "Dil Chahta Hai";
String andhadhun = "Andhadhun";
String drishyam = "Drishyam";

String[] hindiMovies = {
    bajrangiBhaijaan, dangal, super30, bhoolBhulaiyaa, housefull,
    threeIdiots, pk, war, kabirSingh, chhichhore,
    gullyBoy, queen, barfi, raazi, article15,
    uri, don, singham, padmaavat, lagaan,
    swades, krrish, wanted, pathaan, shershaah,
    sardarUdham, tumbbad, dilChahtaHai, andhadhun, drishyam
};

for (String movieh : hindiMovies) {
    System.out.println(movieh);
}
		
		
		System.out.println("\nJioHotstar tamil Movies");
		/*System.out.println(
		tamil[0]+"\n"+tamil[1]+"\n"+tamil[2]+"\n"+tamil[3]+"\n"+tamil[4]+"\n"+
		tamil[5]+"\n"+tamil[6]+"\n"+tamil[7]+"\n"+tamil[8]+"\n"+tamil[9]+"\n"+
		tamil[10]+"\n"+tamil[11]+"\n"+tamil[12]+"\n"+tamil[13]+"\n"+tamil[14]+"\n"+
		tamil[15]+"\n"+tamil[16]+"\n"+tamil[17]+"\n"+tamil[18]+"\n"+tamil[19]+"\n"+
		tamil[20]+"\n"+tamil[21]+"\n"+tamil[22]+"\n"+tamil[23]+"\n"+tamil[24]+"\n"+
		tamil[25]+"\n"+tamil[26]+"\n"+tamil[27]+"\n"+tamil[28]+"\n"+
		tamil[29]
		);*/

        /*String jailer = tamil[0];
        System.out.println(jailer);

        String annaatthe = tamil[1];
        System.out.println(annaatthe);

        String ponniyinSelvan = tamil[2];
        System.out.println(ponniyinSelvan);

        String mersal = tamil[3];
        System.out.println(mersal);

        String theri = tamil[4];
        System.out.println(theri);

        String master = tamil[5];
        System.out.println(master);

        String vikram = tamil[6];
        System.out.println(vikram);

        String asuran = tamil[7];
        System.out.println(asuran);

        String kaithi = tamil[8];
        System.out.println(kaithi);

        String anniyan = tamil[9];
        System.out.println(anniyan);

        String ghilli = tamil[10];
        System.out.println(ghilli);

        String enthiran = tamil[11];
        System.out.println(enthiran);

        String bigil = tamil[12];
        System.out.println(bigil);

        String thuppakki = tamil[13];
        System.out.println(thuppakki);

        String ninetySix = tamil[14];
        System.out.println(ninetySix);

        String visaranai = tamil[15];
        System.out.println(visaranai);

        String kabali = tamil[16];
        System.out.println(kabali);

        String petta = tamil[17];
        System.out.println(petta);

        String sivaji = tamil[18];
        System.out.println(sivaji);

        String darbar = tamil[19];
        System.out.println(darbar);

        String beast = tamil[20];
        System.out.println(beast);

        String indian = tamil[21];
        System.out.println(indian);

        String kaala = tamil[22];
        System.out.println(kaala);

        String varisu = tamil[23];
        System.out.println(varisu);

        String doctor = tamil[24];
        System.out.println(doctor);

        String loveToday = tamil[25];
        System.out.println(loveToday);

        String markAntony = tamil[26];
        System.out.println(markAntony);

        String maari = tamil[27];
        System.out.println(maari);

        String ratsasan = tamil[28];
        System.out.println(ratsasan);

        String karnan = tamil[29];
        System.out.println(karnan);*/
		
		String jailer = "Jailer";
String annaatthe = "Annaatthe";
String ponniyinSelvan = "Ponniyin Selvan";
String mersal = "Mersal";
String theri = "Theri";
String master = "Master";
String vikram = "Vikram";
String asuran = "Asuran";
String kaithi = "Kaithi";
String anniyan = "Anniyan";
String ghilli = "Ghilli";
String enthiran = "Enthiran";
String bigil = "Bigil";
String thuppakki = "Thuppakki";
String movie96 = "96";
String visaranai = "Visaranai";
String kabali = "Kabali";
String petta = "Petta";
String sivaji = "Sivaji";
String darbar = "Darbar";
String beast = "Beast";
String indian = "Indian";
String kaala = "Kaala";
String varisu = "Varisu";
String doctor = "Doctor";
String loveToday = "Love Today";
String markAntony = "Mark Antony";
String maari = "Maari";
String ratsasan = "Ratsasan";
String karnan = "Karnan";

String[] tamilMovies = {
    jailer, annaatthe, ponniyinSelvan, mersal, theri,
    master, vikram, asuran, kaithi, anniyan,
    ghilli, enthiran, bigil, thuppakki, movie96,
    visaranai, kabali, petta, sivaji, darbar,
    beast, indian, kaala, varisu, doctor,
    loveToday, markAntony, maari, ratsasan, karnan
};

for (String moviet : tamilMovies) {
    System.out.println(moviet);
}
		
		System.out.println("\nJioHotstar telugu Movies");
		/*System.out.println(
		telugu[0]+"\n"+telugu[1]+"\n"+telugu[2]+"\n"+telugu[3]+"\n"+telugu[4]+"\n"+
		telugu[5]+"\n"+telugu[6]+"\n"+telugu[7]+"\n"+telugu[8]+"\n"+telugu[9]+"\n"+
		telugu[10]+"\n"+telugu[11]+"\n"+telugu[12]+"\n"+telugu[13]+"\n"+telugu[14]+"\n"+
		telugu[15]+"\n"+telugu[16]+"\n"+telugu[17]+"\n"+telugu[18]+"\n"+telugu[19]+"\n"+
		telugu[20]+"\n"+telugu[21]+"\n"+telugu[22]+"\n"+telugu[23]+"\n"+telugu[24]+"\n"+
		telugu[25]+"\n"+telugu[26]+"\n"+telugu[27]+"\n"+telugu[28]+"\n"+
		telugu[29]
		);*/

        /*String baahubali = telugu[0];
        System.out.println(baahubali);

        String baahubali2 = telugu[1];
        System.out.println(baahubali2);

        String sye = telugu[2];
        System.out.println(sye);

        String athadu = telugu[3];
        System.out.println(athadu);

        String gabbarSingh = telugu[4];
        System.out.println(gabbarSingh);

        String pushpa = telugu[5];
        System.out.println(pushpa);

        String rrr = telugu[6];
        System.out.println(rrr);

        String major = telugu[7];
        System.out.println(major);

        String eega = telugu[8];
        System.out.println(eega);

        String magadheera = telugu[9];
        System.out.println(magadheera);

        String rangasthalam = telugu[10];
        System.out.println(rangasthalam);

        String jersey = telugu[11];
        System.out.println(jersey);

        String pokiri = telugu[12];
        System.out.println(pokiri);

        String temper = telugu[13];
        System.out.println(temper);

        String businessman = telugu[14];
        System.out.println(businessman);

        String mirchi = telugu[15];
        System.out.println(mirchi);

        String fidaa = telugu[16];
        System.out.println(fidaa);

        String kick = telugu[17];
        System.out.println(kick);

        String saaho = telugu[18];
        System.out.println(saaho);

        String oopiri = telugu[19];
        System.out.println(oopiri);

        String chatrapathi = telugu[20];
        System.out.println(chatrapathi);

        String adhurs = telugu[21];
        System.out.println(adhurs);

        String dhruva = telugu[22];
        System.out.println(dhruva);

        String spyder = telugu[23];
        System.out.println(spyder);

        String geethaGovindam = telugu[24];
        System.out.println(geethaGovindam);

        String srimanthudu = telugu[25];
        System.out.println(srimanthudu);

        String arjunReddy = telugu[26];
        System.out.println(arjunReddy);

        String ismartShankar = telugu[27];
        System.out.println(ismartShankar);

        String bharatAneNenu = telugu[28];
        System.out.println(bharatAneNenu);

        String alaVaikunthapurramuloo = telugu[29];
        System.out.println(alaVaikunthapurramuloo);*/
		
		String baahubali = "Baahubali";
String baahubali2 = "Baahubali 2";
String sye = "Sye";
String athadu = "Athadu";
String gabbarSingh = "Gabbar Singh";
String pushpa = "Pushpa";
String rrr = "RRR";
String major = "Major";
String eega = "Eega";
String magadheera = "Magadheera";
String rangasthalam = "Rangasthalam";
String jersey = "Jersey";
String pokiri = "Pokiri";
String temper = "Temper";
String businessman = "Businessman";
String mirchi = "Mirchi";
String fidaa = "Fidaa";
String kick = "Kick";
String saaho = "Saaho";
String oopiri = "Oopiri";
String chatrapathi = "Chatrapathi";
String adhurs = "Adhurs";
String dhruva = "Dhruva";
String spyder = "Spyder";
String geethaGovindam = "Geetha Govindam";
String srimanthudu = "Srimanthudu";
String arjunReddy = "Arjun Reddy";
String ismartShankar = "Ismart Shankar";
String bharatAneNenu = "Bharat Ane Nenu";
String alaVaikunthapurramuloo = "Ala Vaikunthapurramuloo";

String[] teluguMovies = {
    baahubali, baahubali2, sye, athadu, gabbarSingh,
    pushpa, rrr, major, eega, magadheera,
    rangasthalam, jersey, pokiri, temper, businessman,
    mirchi, fidaa, kick, saaho, oopiri,
    chatrapathi, adhurs, dhruva, spyder, geethaGovindam,
    srimanthudu, arjunReddy, ismartShankar, bharatAneNenu, alaVaikunthapurramuloo
};

for (String movieu : teluguMovies) {
    System.out.println(movieu);
}
      
		System.out.println("\nJioHotstar korean Movies");
		/*System.out.println(
		korean[0]+"\n"+korean[1]+"\n"+korean[2]+"\n"+korean[3]+"\n"+korean[4]+"\n"+
		korean[5]+"\n"+korean[6]+"\n"+korean[7]+"\n"+korean[8]+"\n"+korean[9]+"\n"+
		korean[10]+"\n"+korean[11]+"\n"+korean[12]+"\n"+korean[13]+"\n"+korean[14]+"\n"+
		korean[15]+"\n"+korean[16]+"\n"+korean[17]+"\n"+korean[18]+"\n"+korean[19]+"\n"+
		korean[20]+"\n"+korean[21]+"\n"+korean[22]+"\n"+korean[23]+"\n"+korean[24]+"\n"+
		korean[25]+"\n"+korean[26]+"\n"+korean[27]+"\n"+korean[28]+"\n"+
		korean[29]
		);*/
        /*String extremeJob = korean[0];
        System.out.println(extremeJob);

        String theFlu = korean[1];
        System.out.println(theFlu);

        String theHost = korean[2];
        System.out.println(theHost);

        String confidentialAssignment = korean[3];
        System.out.println(confidentialAssignment);

        String alive = korean[4];
        System.out.println(alive);

        String trainToBusan = korean[5];
        System.out.println(trainToBusan);

        String parasite = korean[6];
        System.out.println(parasite);

        String oldboy = korean[7];
        System.out.println(oldboy);

        String theWitch = korean[8];
        System.out.println(theWitch);

        String peninsula = korean[9];
        System.out.println(peninsula);

        String theCall = korean[10];
        System.out.println(theCall);

        String snowpiercer = korean[11];
        System.out.println(snowpiercer);

        String theWailing = korean[12];
        System.out.println(theWailing);

        String burning = korean[13];
        System.out.println(burning);

        String broker = korean[14];
        System.out.println(broker);

        String decisionToLeave = korean[15];
        System.out.println(decisionToLeave);

        String theChaser = korean[16];
        System.out.println(theChaser);

        String newWorld = korean[17];
        System.out.println(newWorld);

        String theOutlaws = korean[18];
        System.out.println(theOutlaws);

        String midnightRunners = korean[19];
        System.out.println(midnightRunners);

        String theAdmiral = korean[20];
        System.out.println(theAdmiral);

        String silenced = korean[21];
        System.out.println(silenced);

        String taxiDriver = korean[22];
        System.out.println(taxiDriver);

        String memoriesOfMurder = korean[23];
        System.out.println(memoriesOfMurder);

        String timeToHunt = korean[24];
        System.out.println(timeToHunt);

        String secretlyGreatly = korean[25];
        System.out.println(secretlyGreatly);

        String iSawTheDevil = korean[26];
        System.out.println(iSawTheDevil);

        String ageOfShadows = korean[27];
        System.out.println(ageOfShadows);

        String manFromNowhere = korean[28];
        System.out.println(manFromNowhere);

        String emergencyDeclaration = korean[29];
        System.out.println(emergencyDeclaration);*/
		
		String extremeJob = "Extreme Job";
String theFlu = "The Flu";
String theHost = "The Host";
String confidentialAssignment = "Confidential Assignment";
String alive = "Alive";
String trainToBusan = "Train to Busan";
String parasite = "Parasite";
String oldboy = "Oldboy";
String theWitch = "The Witch";
String peninsula = "Peninsula";
String theCall = "The Call";
String snowpiercer = "Snowpiercer";
String theWailing = "The Wailing";
String burning = "Burning";
String broker = "Broker";
String decisionToLeave = "Decision to Leave";
String theChaser = "The Chaser";
String newWorld = "New World";
String theOutlaws = "The Outlaws";
String midnightRunners = "Midnight Runners";
String theAdmiral = "The Admiral";
String silenced = "Silenced";
String taxiDriver = "A Taxi Driver";
String memoriesOfMurder = "Memories of Murder";
String timeToHunt = "Time to Hunt";
String secretlyGreatly = "Secretly Greatly";
String iSawTheDevil = "I Saw the Devil";
String ageOfShadows = "The Age of Shadows";
String manFromNowhere = "The Man from Nowhere";
String emergencyDeclaration = "Emergency Declaration";

String[] koreanMovies = {
    extremeJob, theFlu, theHost, confidentialAssignment, alive,
    trainToBusan, parasite, oldboy, theWitch, peninsula,
    theCall, snowpiercer, theWailing, burning, broker,
    decisionToLeave, theChaser, newWorld, theOutlaws, midnightRunners,
    theAdmiral, silenced, taxiDriver, memoriesOfMurder, timeToHunt,
    secretlyGreatly, iSawTheDevil, ageOfShadows, manFromNowhere, emergencyDeclaration
};

for (String movieo : koreanMovies) {
    System.out.println(movieo);
}
	}
}



