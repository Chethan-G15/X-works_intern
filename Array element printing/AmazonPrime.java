class AmazonPrime {
    public static void main(String[] movie) {

        String kannada[] = {
            "Kantara","KGF Chapter 1","KGF Chapter 2","777 Charlie","Yuvarathnaa",
            "Kirik Party","Ugramm","Avane Srimannarayana","Dia","RangiTaranga",
            "Roberrt","Bell Bottom","Tagaru","Googly","Raajakumara",
            "Lucia","Love Mocktail","Vikrant Rona","Mufti","Sarkari Hi Pra Shaale",
            "Anjani Putra","Hebbuli","Ranna","Gaalipata","Mungaru Male",
            "Shivalinga","Kotigobba","Natasaarvabhowma","James","Arjun Reddy (Kannada Dub)"
        };

        String english[] = {
            "The Tomorrow War","The Idea of You","No Time to Die","Air","The Boys",
            "Extraction","Bird Box","The Irishman","Enola Holmes","The Adam Project",
            "Mission Impossible","Avengers Endgame","Interstellar","Inception","Titanic",
            "Gladiator","The Batman","Joker","Oppenheimer","Dune",
            "Top Gun Maverick","John Wick","The Matrix","Avatar","Deadpool",
            "Iron Man","Thor","Black Panther","Doctor Strange","The Conjuring"
        };

        String tamil[] = {
            "Jai Bhim","Soorarai Pottru","Vikram","Asuran","Master",
            "Kaithi","Anniyan","Ghilli","Enthiran","Mersal",
            "Bigil","Thuppakki","96","Visaranai","Kabali",
            "Petta","Sivaji","Darbar","Theri","Beast",
            "Indian","Kaala","Ponniyin Selvan","Varisu","Doctor",
            "Love Today","Mark Antony","Maari","Ratsasan","Karnan"
        };

        String hindi[] = {
            "Shershaah","Pathaan","Sardar Udham","Tumbbad","Bawaal",
            "Dangal","3 Idiots","PK","War","Kabir Singh",
            "Chhichhore","Bajrangi Bhaijaan","Drishyam","Andhadhun","Gully Boy",
            "Zindagi Na Milegi Dobara","Queen","Barfi","Raazi","Article 15",
            "URI","Don","Singham","Bhool Bhulaiyaa","Padmaavat",
            "Dil Chahta Hai","Swades","Lagaan","Krrish","Wanted"
        };

        String telugu[] = {
            "Pushpa","RRR","Major","Eega","Ala Vaikunthapurramuloo",
            "Baahubali 1","Baahubali 2","Arjun Reddy","Magadheera","Rangasthalam",
            "Jersey","Srimanthudu","Pokiri","Athadu","Gabbar Singh",
            "Temper","Businessman","Mirchi","Geetha Govindam","Fidaa",
            "Bharat Ane Nenu","Sye","Kick","Ismart Shankar","Saaho",
            "Oopiri","Chatrapathi","Adhurs","Dhruva","Spyder"
        };

        String korean[] = {
            "The Witch","Train to Busan","Parasite","The Handmaiden","Emergency Declaration",
            "Oldboy","I Saw the Devil","Snowpiercer","The Host","A Taxi Driver",
            "Burning","Memories of Murder","The Chaser","Peninsula","The Call",
            "Alive","The Wailing","Secretly Greatly","Time to Hunt","Silenced",
            "The Man from Nowhere","The Admiral","Confidential Assignment","New World","The Outlaws",
            "Midnight Runners","Extreme Job","The Age of Shadows","Broker","Decision to Leave"
        };

        // Kannada
        System.out.println("\nAmazon Prime Kannada Movies");
		/*System.out.println(
		kannada[0]+"\n"+kannada[1]+"\n"+kannada[2]+"\n"+kannada[3]+"\n"+kannada[4]+"\n"+
		kannada[5]+"\n"+kannada[6]+"\n"+kannada[7]+"\n"+kannada[8]+"\n"+kannada[9]+"\n"+
		kannada[10]+"\n"+kannada[11]+"\n"+kannada[12]+"\n"+kannada[13]+"\n"+kannada[14]+"\n"+
		kannada[15]+"\n"+kannada[16]+"\n"+kannada[17]+"\n"+kannada[18]+"\n"+kannada[19]+"\n"+
		kannada[20]+"\n"+kannada[21]+"\n"+kannada[22]+"\n"+kannada[23]+"\n"+kannada[24]+"\n"+
		kannada[25]+"\n"+kannada[26]+"\n"+kannada[27]+"\n"+kannada[28]+"\n"+
		kannada[29]
		);*/

        /*String kantara = kannada[0];                    
        System.out.println(kantara);

        String kgf1 = kannada[1];
        System.out.println(kgf1);

        String kgf2 = kannada[2];
        System.out.println(kgf2);

        String charlie = kannada[3];
        System.out.println(charlie);

        String yuvarathnaa = kannada[4];
        System.out.println(yuvarathnaa);

        String kirikParty = kannada[5];
        System.out.println(kirikParty);

        String ugramm = kannada[6];
        System.out.println(ugramm);

        String avane = kannada[7];
        System.out.println(avane);

        String dia = kannada[8];
        System.out.println(dia);

        String rangiTaranga = kannada[9];
        System.out.println(rangiTaranga);

        String roberrt = kannada[10];
        System.out.println(roberrt);

        String bellBottom = kannada[11];
        System.out.println(bellBottom);

        String tagaru = kannada[12];
        System.out.println(tagaru);

        String googly = kannada[13];
        System.out.println(googly);

        String raajakumara = kannada[14];
        System.out.println(raajakumara);

        String lucia = kannada[15];
        System.out.println(lucia);

        String loveMocktail = kannada[16];
        System.out.println(loveMocktail);

        String vikrantRona = kannada[17];
        System.out.println(vikrantRona);

        String mufti = kannada[18];
        System.out.println(mufti);

        String sarkari = kannada[19];
        System.out.println(sarkari);

        String anjaniPutra = kannada[20];
        System.out.println(anjaniPutra);

        String hebbuli = kannada[21];
        System.out.println(hebbuli);

        String ranna = kannada[22];
        System.out.println(ranna);

        String gaalipata = kannada[23];
        System.out.println(gaalipata);

        String mungaruMale = kannada[24];
        System.out.println(mungaruMale);

        String shivalinga = kannada[25];
        System.out.println(shivalinga);

        String kotigobba = kannada[26];
        System.out.println(kotigobba);

        String natasaarvabhowma = kannada[27];
        System.out.println(natasaarvabhowma);

        String james = kannada[28];
        System.out.println(james);

        String arjunReddyDub = kannada[29];
        System.out.println(arjunReddyDub);*/
		
String kantara = "Kantara";
String kgf1 = "KGF Chapter 1";
String kgf2 = "KGF Chapter 2";
String charlie = "777 Charlie";
String yuvarathnaa = "Yuvarathnaa";
String kirikParty = "Kirik Party";
String ugramm = "Ugramm";
String avane = "Avane Srimannarayana";
String dia = "Dia";
String rangiTaranga = "RangiTaranga";
String roberrt = "Roberrt";
String bellBottom = "Bell Bottom";
String tagaru = "Tagaru";
String googly = "Googly";
String raajakumara = "Raajakumara";
String lucia = "Lucia";
String loveMocktail = "Love Mocktail";
String vikrantRona = "Vikrant Rona";
String mufti = "Mufti";
String sarkari = "Sarkari Hi Pra Shaale";
String anjaniPutra = "Anjani Putra";
String hebbuli = "Hebbuli";
String ranna = "Ranna";
String gaalipata = "Gaalipata";
String mungaruMale = "Mungaru Male";
String shivalinga = "Shivalinga";
String kotigobba = "Kotigobba";
String natasaarvabhowma = "Natasaarvabhowma";
String james = "James";
String arjunReddyDub = "Arjun Reddy (Kannada Dub)";

String kannadaMovies[] = {
    kantara, kgf1, kgf2, charlie, yuvarathnaa,
    kirikParty, ugramm, avane, dia, rangiTaranga,
    roberrt, bellBottom, tagaru, googly, raajakumara,
    lucia, loveMocktail, vikrantRona, mufti, sarkari,
    anjaniPutra, hebbuli, ranna, gaalipata, mungaruMale,
    shivalinga, kotigobba, natasaarvabhowma, james, arjunReddyDub
};

for (String moviel : kannadaMovies) {
    System.out.println(moviel);
}


        // English
        System.out.println("\nAmazon Prime English Movies");
		/*System.out.println(
		english[0]+"\n"+english[1]+"\n"+english[2]+"\n"+english[3]+"\n"+english[4]+"\n"+
		english[5]+"\n"+english[6]+"\n"+english[7]+"\n"+english[8]+"\n"+english[9]+"\n"+
		english[10]+"\n"+english[11]+"\n"+english[12]+"\n"+english[13]+"\n"+english[14]+"\n"+
		english[15]+"\n"+english[16]+"\n"+english[17]+"\n"+english[18]+"\n"+english[19]+"\n"+
		english[20]+"\n"+english[21]+"\n"+english[22]+"\n"+english[23]+"\n"+english[24]+"\n"+
		english[25]+"\n"+english[26]+"\n"+english[27]+"\n"+english[28]+"\n"+
		english[29]
		);*/

        /*String tomorrowWar = english[0];                          
        System.out.println(tomorrowWar);

        String ideaOfYou = english[1];
        System.out.println(ideaOfYou);

        String noTimeToDie = english[2];
        System.out.println(noTimeToDie);

        String air = english[3];
        System.out.println(air);

        String theBoys = english[4];
        System.out.println(theBoys);

        String extraction = english[5];
        System.out.println(extraction);

        String birdBox = english[6];
        System.out.println(birdBox);

        String irishman = english[7];
        System.out.println(irishman);

        String enolaHolmes = english[8];
        System.out.println(enolaHolmes);

        String adamProject = english[9];
        System.out.println(adamProject);

        String missionImpossible = english[10];
        System.out.println(missionImpossible);

        String avengersEndgame = english[11];
        System.out.println(avengersEndgame);

        String interstellar = english[12];
        System.out.println(interstellar);

        String inception = english[13];
        System.out.println(inception);

        String titanic = english[14];
        System.out.println(titanic);

        String gladiator = english[15];
        System.out.println(gladiator);

        String batman = english[16];
        System.out.println(batman);

        String joker = english[17];
        System.out.println(joker);

        String oppenheimer = english[18];
        System.out.println(oppenheimer);

        String dune = english[19];
        System.out.println(dune);

        String topGunMaverick = english[20];
        System.out.println(topGunMaverick);

        String johnWick = english[21];
        System.out.println(johnWick);

        String matrix = english[22];
        System.out.println(matrix);

        String avatar = english[23];
        System.out.println(avatar);

        String deadpool = english[24];
        System.out.println(deadpool);

        String ironMan = english[25];
        System.out.println(ironMan);

        String thor = english[26];
        System.out.println(thor);

        String blackPanther = english[27];
        System.out.println(blackPanther);

        String doctorStrange = english[28];
        System.out.println(doctorStrange);

        String conjuring = english[29];
        System.out.println(conjuring);*/
		
		String tomorrowWar = "The Tomorrow War";
String ideaOfYou = "The Idea of You";
String noTimeToDie = "No Time to Die";
String air = "Air";
String theBoys = "The Boys";
String extraction = "Extraction";
String birdBox = "Bird Box";
String irishman = "The Irishman";
String enolaHolmes = "Enola Holmes";
String adamProject = "The Adam Project";
String missionImpossible = "Mission Impossible";
String avengersEndgame = "Avengers Endgame";
String interstellar = "Interstellar";
String inception = "Inception";
String titanic = "Titanic";
String gladiator = "Gladiator";
String batman = "The Batman";
String joker = "Joker";
String oppenheimer = "Oppenheimer";
String dune = "Dune";
String topGunMaverick = "Top Gun Maverick";
String johnWick = "John Wick";
String matrix = "The Matrix";
String avatar = "Avatar";
String deadpool = "Deadpool";
String ironMan = "Iron Man";
String thor = "Thor";
String blackPanther = "Black Panther";
String doctorStrange = "Doctor Strange";
String conjuring = "The Conjuring";

String[] englishMovies = {
    tomorrowWar, ideaOfYou, noTimeToDie, air, theBoys,
    extraction, birdBox, irishman, enolaHolmes, adamProject,
    missionImpossible, avengersEndgame, interstellar, inception, titanic,
    gladiator, batman, joker, oppenheimer, dune,
    topGunMaverick, johnWick, matrix, avatar, deadpool,
    ironMan, thor, blackPanther, doctorStrange, conjuring
};

for (String moviee : englishMovies) {
    System.out.println(moviee);
}
  

        // Tamil
        System.out.println("\nAmazon Prime Tamil Movies");
		System.out.println("\nAmazon Prime Tamil Movies");
		/*System.out.println(
		tamil[0]+"\n"+tamil[1]+"\n"+tamil[2]+"\n"+tamil[3]+"\n"+tamil[4]+"\n"+
		tamil[5]+"\n"+tamil[6]+"\n"+tamil[7]+"\n"+tamil[8]+"\n"+tamil[9]+"\n"+
		tamil[10]+"\n"+tamil[11]+"\n"+tamil[12]+"\n"+tamil[13]+"\n"+tamil[14]+"\n"+
		tamil[15]+"\n"+tamil[16]+"\n"+tamil[17]+"\n"+tamil[18]+"\n"+tamil[19]+"\n"+
		tamil[20]+"\n"+tamil[21]+"\n"+tamil[22]+"\n"+tamil[23]+"\n"+tamil[24]+"\n"+
		tamil[25]+"\n"+tamil[26]+"\n"+tamil[27]+"\n"+tamil[28]+"\n"+
		tamil[29]
		);*/

        /*String jaiBhim = tamil[0];
        System.out.println(jaiBhim);

        String sooraraiPottru = tamil[1];
        System.out.println(sooraraiPottru);

        String vikram = tamil[2];
        System.out.println(vikram);

        String asuran = tamil[3];
        System.out.println(asuran);

        String master = tamil[4];
        System.out.println(master);

        String kaithi = tamil[5];
        System.out.println(kaithi);

        String anniyan = tamil[6];
        System.out.println(anniyan);

        String ghilli = tamil[7];
        System.out.println(ghilli);

        String enthiran = tamil[8];
        System.out.println(enthiran);

        String mersal = tamil[9];
        System.out.println(mersal);

        String bigil = tamil[10];
        System.out.println(bigil);

        String thuppakki = tamil[11];
        System.out.println(thuppakki);

        String ninetySix = tamil[12];
        System.out.println(ninetySix);

        String visaranai = tamil[13];
        System.out.println(visaranai);

        String kabali = tamil[14];
        System.out.println(kabali);

        String petta = tamil[15];
        System.out.println(petta);

        String sivaji = tamil[16];
        System.out.println(sivaji);

        String darbar = tamil[17];
        System.out.println(darbar);

        String theri = tamil[18];
        System.out.println(theri);

        String beast = tamil[19];
        System.out.println(beast);

        String indian = tamil[20];
        System.out.println(indian);

        String kaala = tamil[21];
        System.out.println(kaala);

        String ponniyinSelvan = tamil[22];
        System.out.println(ponniyinSelvan);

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
		
		String jaiBhim = "Jai Bhim";
String sooraraiPottru = "Soorarai Pottru";
String vikram = "Vikram";
String asuran = "Asuran";
String master = "Master";
String kaithi = "Kaithi";
String anniyan = "Anniyan";
String ghilli = "Ghilli";
String enthiran = "Enthiran";
String mersal = "Mersal";
String bigil = "Bigil";
String thuppakki = "Thuppakki";
String movie96 = "96";
String visaranai = "Visaranai";
String kabali = "Kabali";
String petta = "Petta";
String sivaji = "Sivaji";
String darbar = "Darbar";
String theri = "Theri";
String beast = "Beast";
String indian = "Indian";
String kaala = "Kaala";
String ponniyinSelvan = "Ponniyin Selvan";
String varisu = "Varisu";
String doctor = "Doctor";
String loveToday = "Love Today";
String markAntony = "Mark Antony";
String maari = "Maari";
String ratsasan = "Ratsasan";
String karnan = "Karnan";

String[] tamilMovies = {
    jaiBhim, sooraraiPottru, vikram, asuran, master,
    kaithi, anniyan, ghilli, enthiran, mersal,
    bigil, thuppakki, movie96, visaranai, kabali,
    petta, sivaji, darbar, theri, beast,
    indian, kaala, ponniyinSelvan, varisu, doctor,
    loveToday, markAntony, maari, ratsasan, karnan
};

for (String moviet : tamilMovies) {
    System.out.println(moviet);
}



        // Hindi
        System.out.println("\nAmazon Prime Hindi Movies");
		/*System.out.println(
		hindi[0]+"\n"+hindi[1]+"\n"+hindi[2]+"\n"+hindi[3]+"\n"+hindi[4]+"\n"+
		hindi[5]+"\n"+hindi[6]+"\n"+hindi[7]+"\n"+hindi[8]+"\n"+hindi[9]+"\n"+
		hindi[10]+"\n"+hindi[11]+"\n"+hindi[12]+"\n"+hindi[13]+"\n"+hindi[14]+"\n"+
		hindi[15]+"\n"+hindi[16]+"\n"+hindi[17]+"\n"+hindi[18]+"\n"+hindi[19]+"\n"+
		hindi[20]+"\n"+hindi[21]+"\n"+hindi[22]+"\n"+hindi[23]+"\n"+hindi[24]+"\n"+
		hindi[25]+"\n"+hindi[26]+"\n"+hindi[27]+"\n"+hindi[28]+"\n"+
		hindi[29]
		);*/

        /*String shershaah = hindi[0];
        System.out.println(shershaah);

        String pathaan = hindi[1];
        System.out.println(pathaan);

        String sardarUdham = hindi[2];
        System.out.println(sardarUdham);

        String tumbbad = hindi[3];
        System.out.println(tumbbad);

        String bawaal = hindi[4];
        System.out.println(bawaal);

        String dangal = hindi[5];
        System.out.println(dangal);

        String threeIdiots = hindi[6];
        System.out.println(threeIdiots);

        String pk = hindi[7];
        System.out.println(pk);

        String war = hindi[8];
        System.out.println(war);

        String kabirSingh = hindi[9];
        System.out.println(kabirSingh);

        String chhichhore = hindi[10];
        System.out.println(chhichhore);

        String bajrangiBhaijaan = hindi[11];
        System.out.println(bajrangiBhaijaan);

        String drishyam = hindi[12];
        System.out.println(drishyam);

        String andhadhun = hindi[13];
        System.out.println(andhadhun);

        String gullyBoy = hindi[14];
        System.out.println(gullyBoy);

        String zindagiNaMilegiDobara = hindi[15];
        System.out.println(zindagiNaMilegiDobara);

        String queen = hindi[16];
        System.out.println(queen);

        String barfi = hindi[17];
        System.out.println(barfi);

        String raazi = hindi[18];
        System.out.println(raazi);

        String article15 = hindi[19];
        System.out.println(article15);

        String uri = hindi[20];
        System.out.println(uri);

        String don = hindi[21];
        System.out.println(don);

        String singham = hindi[22];
        System.out.println(singham);

        String bhoolBhulaiyaa = hindi[23];
        System.out.println(bhoolBhulaiyaa);

        String padmaavat = hindi[24];
        System.out.println(padmaavat);

        String dilChahtaHai = hindi[25];
        System.out.println(dilChahtaHai);

        String swades = hindi[26];
        System.out.println(swades);

        String lagaan = hindi[27];
        System.out.println(lagaan);

        String krrish = hindi[28];
        System.out.println(krrish);

        String wanted = hindi[29];
        System.out.println(wanted);*/
		
		String shershaah = "Shershaah";
String pathaan = "Pathaan";
String sardarUdham = "Sardar Udham";
String tumbbad = "Tumbbad";
String bawaal = "Bawaal";
String dangal = "Dangal";
String threeIdiots = "3 Idiots";
String pk = "PK";
String war = "War";
String kabirSingh = "Kabir Singh";
String chhichhore = "Chhichhore";
String bajrangiBhaijaan = "Bajrangi Bhaijaan";
String drishyam = "Drishyam";
String andhadhun = "Andhadhun";
String gullyBoy = "Gully Boy";
String zindagiNaMilegiDobara = "Zindagi Na Milegi Dobara";
String queen = "Queen";
String barfi = "Barfi";
String raazi = "Raazi";
String article15 = "Article 15";
String uri = "URI";
String don = "Don";
String singham = "Singham";
String bhoolBhulaiyaa = "Bhool Bhulaiyaa";
String padmaavat = "Padmaavat";
String dilChahtaHai = "Dil Chahta Hai";
String swades = "Swades";
String lagaan = "Lagaan";
String krrish = "Krrish";
String wanted = "Wanted";

String[] hindiMovies = {
    shershaah, pathaan, sardarUdham, tumbbad, bawaal,
    dangal, threeIdiots, pk, war, kabirSingh,
    chhichhore, bajrangiBhaijaan, drishyam, andhadhun, gullyBoy,
    zindagiNaMilegiDobara, queen, barfi, raazi, article15,
    uri, don, singham, bhoolBhulaiyaa, padmaavat,
    dilChahtaHai, swades, lagaan, krrish, wanted
};

for (String movieh : hindiMovies) {
    System.out.println(movieh);
}



        // Telugu
        System.out.println("\nAmazon Prime Telugu Movies");
		/*System.out.println(
		telugu[0]+"\n"+telugu[1]+"\n"+telugu[2]+"\n"+telugu[3]+"\n"+telugu[4]+"\n"+
		telugu[5]+"\n"+telugu[6]+"\n"+telugu[7]+"\n"+telugu[8]+"\n"+telugu[9]+"\n"+
		telugu[10]+"\n"+telugu[11]+"\n"+telugu[12]+"\n"+telugu[13]+"\n"+telugu[14]+"\n"+
		telugu[15]+"\n"+telugu[16]+"\n"+telugu[17]+"\n"+telugu[18]+"\n"+telugu[19]+"\n"+
		telugu[20]+"\n"+telugu[21]+"\n"+telugu[22]+"\n"+telugu[23]+"\n"+telugu[24]+"\n"+
		telugu[25]+"\n"+telugu[26]+"\n"+telugu[27]+"\n"+telugu[28]+"\n"+
		telugu[29]
		);*/

        /*String pushpa = telugu[0];
        System.out.println(pushpa);

        String rrr = telugu[1];
        System.out.println(rrr);

        String major = telugu[2];
        System.out.println(major);

        String eega = telugu[3];
        System.out.println(eega);

        String alaVaikunthapurramuloo = telugu[4];
        System.out.println(alaVaikunthapurramuloo);

        String baahubali1 = telugu[5];
        System.out.println(baahubali1);

        String baahubali2 = telugu[6];
        System.out.println(baahubali2);

        String arjunReddy = telugu[7];
        System.out.println(arjunReddy);

        String magadheera = telugu[8];
        System.out.println(magadheera);

        String rangasthalam = telugu[9];
        System.out.println(rangasthalam);

        String jersey = telugu[10];
        System.out.println(jersey);

        String srimanthudu = telugu[11];
        System.out.println(srimanthudu);

        String pokiri = telugu[12];
        System.out.println(pokiri);

        String athadu = telugu[13];
        System.out.println(athadu);

        String gabbarSingh = telugu[14];
        System.out.println(gabbarSingh);

        String temper = telugu[15];
        System.out.println(temper);

        String businessman = telugu[16];
        System.out.println(businessman);

        String mirchi = telugu[17];
        System.out.println(mirchi);

        String geethaGovindam = telugu[18];
        System.out.println(geethaGovindam);

        String fidaa = telugu[19];
        System.out.println(fidaa);

        String bharatAneNenu = telugu[20];
        System.out.println(bharatAneNenu);

        String sye = telugu[21];
        System.out.println(sye);

        String kick = telugu[22];
        System.out.println(kick);

        String ismartShankar = telugu[23];
        System.out.println(ismartShankar);

        String saaho = telugu[24];
        System.out.println(saaho);

        String oopiri = telugu[25];
        System.out.println(oopiri);

        String chatrapathi = telugu[26];
        System.out.println(chatrapathi);

        String adhurs = telugu[27];
        System.out.println(adhurs);

        String dhruva = telugu[28];
        System.out.println(dhruva);

        String spyder = telugu[29];
        System.out.println(spyder);*/
		
		String pushpa = "Pushpa";
String rrr = "RRR";
String major = "Major";
String eega = "Eega";
String alaVaikunthapurramuloo = "Ala Vaikunthapurramuloo";
String baahubali1 = "Baahubali 1";
String baahubali2 = "Baahubali 2";
String arjunReddy = "Arjun Reddy";
String magadheera = "Magadheera";
String rangasthalam = "Rangasthalam";
String jersey = "Jersey";
String srimanthudu = "Srimanthudu";
String pokiri = "Pokiri";
String athadu = "Athadu";
String gabbarSingh = "Gabbar Singh";
String temper = "Temper";
String businessman = "Businessman";
String mirchi = "Mirchi";
String geethaGovindam = "Geetha Govindam";
String fidaa = "Fidaa";
String bharatAneNenu = "Bharat Ane Nenu";
String sye = "Sye";
String kick = "Kick";
String ismartShankar = "Ismart Shankar";
String saaho = "Saaho";
String oopiri = "Oopiri";
String chatrapathi = "Chatrapathi";
String adhurs = "Adhurs";
String dhruva = "Dhruva";
String spyder = "Spyder";

String[] teluguMovies = {
    pushpa, rrr, major, eega, alaVaikunthapurramuloo,
    baahubali1, baahubali2, arjunReddy, magadheera, rangasthalam,
    jersey, srimanthudu, pokiri, athadu, gabbarSingh,
    temper, businessman, mirchi, geethaGovindam, fidaa,
    bharatAneNenu, sye, kick, ismartShankar, saaho,
    oopiri, chatrapathi, adhurs, dhruva, spyder
};

for (String moviet : teluguMovies) {
    System.out.println(moviet);
}



        // Korean
        System.out.println("\nAmazon Prime Korean Movies");
		/*System.out.println(
		korean[0]+"\n"+korean[1]+"\n"+korean[2]+"\n"+korean[3]+"\n"+korean[4]+"\n"+
		korean[5]+"\n"+korean[6]+"\n"+korean[7]+"\n"+korean[8]+"\n"+korean[9]+"\n"+
		korean[10]+"\n"+korean[11]+"\n"+korean[12]+"\n"+korean[13]+"\n"+korean[14]+"\n"+
		korean[15]+"\n"+korean[16]+"\n"+korean[17]+"\n"+korean[18]+"\n"+korean[19]+"\n"+
		korean[20]+"\n"+korean[21]+"\n"+korean[22]+"\n"+korean[23]+"\n"+korean[24]+"\n"+
		korean[25]+"\n"+korean[26]+"\n"+korean[27]+"\n"+korean[28]+"\n"+
		korean[29]
		);*/

        /*String theWitch = korean[0];
        System.out.println(theWitch);

        String trainToBusan = korean[1];
        System.out.println(trainToBusan);

        String parasite = korean[2];
        System.out.println(parasite);

        String handmaiden = korean[3];
        System.out.println(handmaiden);

        String emergencyDeclaration = korean[4];
        System.out.println(emergencyDeclaration);

        String oldboy = korean[5];
        System.out.println(oldboy);

        String iSawTheDevil = korean[6];
        System.out.println(iSawTheDevil);

        String snowpiercer = korean[7];
        System.out.println(snowpiercer);

        String theHost = korean[8];
        System.out.println(theHost);

        String taxiDriver = korean[9];
        System.out.println(taxiDriver);

        String burning = korean[10];
        System.out.println(burning);

        String memoriesOfMurder = korean[11];
        System.out.println(memoriesOfMurder);

        String chaser = korean[12];
        System.out.println(chaser);

        String peninsula = korean[13];
        System.out.println(peninsula);

        String theCall = korean[14];
        System.out.println(theCall);

        String alive = korean[15];
        System.out.println(alive);

        String theWailing = korean[16];
        System.out.println(theWailing);

        String secretlyGreatly = korean[17];
        System.out.println(secretlyGreatly);

        String timeToHunt = korean[18];
        System.out.println(timeToHunt);

        String silenced = korean[19];
        System.out.println(silenced);

        String manFromNowhere = korean[20];
        System.out.println(manFromNowhere);

        String theAdmiral = korean[21];
        System.out.println(theAdmiral);

        String confidentialAssignment = korean[22];
        System.out.println(confidentialAssignment);

        String newWorld = korean[23];
        System.out.println(newWorld);

        String outlaws = korean[24];
        System.out.println(outlaws);

        String midnightRunners = korean[25];
        System.out.println(midnightRunners);

        String extremeJob = korean[26];
        System.out.println(extremeJob);

        String ageOfShadows = korean[27];
        System.out.println(ageOfShadows);

        String broker = korean[28];
        System.out.println(broker);

        String decisionToLeave = korean[29];
        System.out.println(decisionToLeave);*/
		
		String theWitch = "The Witch";
String trainToBusan = "Train to Busan";
String parasite = "Parasite";
String handmaiden = "The Handmaiden";
String emergencyDeclaration = "Emergency Declaration";
String oldboy = "Oldboy";
String iSawTheDevil = "I Saw the Devil";
String snowpiercer = "Snowpiercer";
String theHost = "The Host";
String taxiDriver = "A Taxi Driver";
String burning = "Burning";
String memoriesOfMurder = "Memories of Murder";
String theChaser = "The Chaser";
String peninsula = "Peninsula";
String theCall = "The Call";
String alive = "Alive";
String theWailing = "The Wailing";
String secretlyGreatly = "Secretly Greatly";
String timeToHunt = "Time to Hunt";
String silenced = "Silenced";
String manFromNowhere = "The Man from Nowhere";
String theAdmiral = "The Admiral";
String confidentialAssignment = "Confidential Assignment";
String newWorld = "New World";
String theOutlaws = "The Outlaws";
String midnightRunners = "Midnight Runners";
String extremeJob = "Extreme Job";
String ageOfShadows = "The Age of Shadows";
String broker = "Broker";
String decisionToLeave = "Decision to Leave";

String[] koreanMovies = {
    theWitch, trainToBusan, parasite, handmaiden, emergencyDeclaration,
    oldboy, iSawTheDevil, snowpiercer, theHost, taxiDriver,
    burning, memoriesOfMurder, theChaser, peninsula, theCall,
    alive, theWailing, secretlyGreatly, timeToHunt, silenced,
    manFromNowhere, theAdmiral, confidentialAssignment, newWorld, theOutlaws,
    midnightRunners, extremeJob, ageOfShadows, broker, decisionToLeave
};

for (String moviek : koreanMovies) {
    System.out.println(moviek);
}



    }
}




 