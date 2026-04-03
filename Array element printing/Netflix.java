class Netflix {
    public static void main(String[] movie) {

        String kannada[] = {
        "KGF Chapter 1","KGF Chapter 2","Kantara","Ugramm","RangiTaranga",
        "Avane Srimannarayana","Bell Bottom","Gaalipata","Kirik Party","777 Charlie",
        "Raajakumara","Yuvarathnaa","Tagaru","Mufti","Lucia",
        "Dia","Googly","Paramathma","Hebbuli","Roberrt",
        "James","Vikrant Rona","Mr. and Mrs. Ramachari","Godhi Banna Sadharana Mykattu",
        "Pogaru","Anjani Putra","Bhajarangi","Natasaarvabhowma","Victory","Gaalipata 2"
        };

        String english[] = {
        "Extraction","Inception","Interstellar","The Dark Knight","The Revenant",
        "The Social Network","Avengers: Endgame","Titanic","Gladiator","Jurassic Park",
        "The Lion King","Frozen","Harry Potter and the Sorcerer’s Stone","Spider-Man: No Way Home",
        "The Matrix","Mission: Impossible – Fallout","Joker","Oppenheimer","Barbie",
        "The Conjuring","A Quiet Place","The Nun","Deadpool","Logan",
        "Top Gun: Maverick","Fast & Furious 7","Avatar","The Shawshank Redemption",
        "Doctor Strange","Black Panther"
        };

        String hindi[] = {
        "Dangal","PK","3 Idiots","Bajrangi Bhaijaan","Pathaan",
        "Jawan","War","Tiger Zinda Hai","Kabir Singh","Andhadhun",
        "Article 15","Queen","Chhichhore","Raazi","Drishyam",
        "Zindagi Na Milegi Dobara","Dilwale Dulhania Le Jayenge","Sholay","Lagaan","Gully Boy",
        "Barfi!","Uri: The Surgical Strike","Tanu Weds Manu","Padmaavat","Bhool Bhulaiyaa",
        "Dhoom 3","Sanju","Bajirao Mastani","Don","Swades"
        };

        String korean[] = {
        "Train to Busan","Parasite","The Host","Oldboy","Memories of Murder",
        "The Man from Nowhere","Peninsula","Snowpiercer","The Wailing","The Handmaiden",
        "Burning","A Taxi Driver","Veteran","I Saw the Devil","The Call",
        "Forgotten","The Outlaws","Extreme Job","Miracle in Cell No. 7",
        "Along with the Gods: The Two Worlds","The Admiral: Roaring Currents",
        "The Age of Shadows","Silenced","New World","Midnight Runners",
        "#Alive","The Chaser","Decision to Leave","Mother","The Villainess"
        };

        String tamil[] = {
        "Jailer","Leo","Vikram","Master","Theri",
        "Mersal","Bigil","Kaithi","Viswasam","Petta",
        "Enthiran","Sivaji","Anniyan","Ghilli","Soorarai Pottru",
        "Jai Bhim","Asuran","Karnan","96","Doctor",
        "Beast","Don","Thuppakki","Varisu","Valimai",
        "Darbar","Kabali","Lingaa","Pudhupettai","Thani Oruvan"
        };

        String telugu[] = {
        "RRR","Baahubali: The Beginning","Baahubali: The Conclusion","Pushpa: The Rise","Ala Vaikunthapurramuloo",
        "Arjun Reddy","Rangasthalam","Magadheera","Jersey","Pokiri",
        "Eega","Maharshi","Srimanthudu","Athadu","Temper",
        "Dhruva","Fidaa","Sye","Chatrapathi","Mirchi",
        "Bheemla Nayak","Acharya","Sarkaru Vaari Paata","Major","Agent Sai Srinivasa Athreya",
        "Uppena","Geetha Govindam","Indra","Simhadri","Adhurs"
        };

        System.out.println("\nNetflix Kannada Movies are");
        /*System.out.println(
        kannada[0]+"\n"+kannada[1]+"\n"+kannada[2]+"\n"+kannada[3]+"\n"+kannada[4]+"\n"+
        kannada[5]+"\n"+kannada[6]+"\n"+kannada[7]+"\n"+kannada[8]+"\n"+kannada[9]+"\n"+
        kannada[10]+"\n"+kannada[11]+"\n"+kannada[12]+"\n"+kannada[13]+"\n"+kannada[14]+"\n"+
        kannada[15]+"\n"+kannada[16]+"\n"+kannada[17]+"\n"+kannada[18]+"\n"+kannada[19]+"\n"+
        kannada[20]+"\n"+kannada[21]+"\n"+kannada[22]+"\n"+kannada[23]+"\n"+kannada[24]+"\n"+
        kannada[25]+"\n"+kannada[26]+"\n"+kannada[27]+"\n"+kannada[28]+"\n"+kannada[29]
        );*/
		
        /*String kgf1 = kannada[0];
        System.out.println(kgf1);

        String kgf2 = kannada[1];
        System.out.println(kgf2);

        String kantara = kannada[2];
        System.out.println(kantara);

        String ugramm = kannada[3];
        System.out.println(ugramm);

        String rangiTaranga = kannada[4];
        System.out.println(rangiTaranga);

        String avaneSrimannarayana = kannada[5];
        System.out.println(avaneSrimannarayana);

        String bellBottom = kannada[6];
        System.out.println(bellBottom);

        String gaalipata = kannada[7];
        System.out.println(gaalipata);

        String kirikParty = kannada[8];
        System.out.println(kirikParty);

        String charlie777 = kannada[9];
        System.out.println(charlie777);

        String raajakumara = kannada[10];
        System.out.println(raajakumara);

        String yuvarathnaa = kannada[11];
        System.out.println(yuvarathnaa);

        String tagaru = kannada[12];
        System.out.println(tagaru);

        String mufti = kannada[13];
        System.out.println(mufti);

        String lucia = kannada[14];
        System.out.println(lucia);

        String dia = kannada[15];
        System.out.println(dia);

        String googly = kannada[16];
        System.out.println(googly);

        String paramathma = kannada[17];
        System.out.println(paramathma);

        String hebbuli = kannada[18];
        System.out.println(hebbuli);

        String roberrt = kannada[19];
        System.out.println(roberrt);

        String james = kannada[20];
        System.out.println(james);

        String vikrantRona = kannada[21];
        System.out.println(vikrantRona);

        String ramachari = kannada[22];
        System.out.println(ramachari);

        String godhiBanna = kannada[23];
        System.out.println(godhiBanna);

        String pogaru = kannada[24];
        System.out.println(pogaru);

        String anjaniPutra = kannada[25];
        System.out.println(anjaniPutra);

        String bhajarangi = kannada[26];
        System.out.println(bhajarangi);

        String natasaarvabhowma = kannada[27];
        System.out.println(natasaarvabhowma);

        String victory = kannada[28];
        System.out.println(victory);

        String gaalipata2 = kannada[29];
        System.out.println(gaalipata2);*/
		
		String kgf1 = "KGF Chapter 1";
String kgf2 = "KGF Chapter 2";
String kantara = "Kantara";
String ugramm = "Ugramm";
String rangiTaranga = "RangiTaranga";
String avaneSrimannarayana = "Avane Srimannarayana";
String bellBottom = "Bell Bottom";
String gaalipata = "Gaalipata";
String kirikParty = "Kirik Party";
String charlie777 = "777 Charlie";
String raajakumara = "Raajakumara";
String yuvarathnaa = "Yuvarathnaa";
String tagaru = "Tagaru";
String mufti = "Mufti";
String lucia = "Lucia";
String dia = "Dia";
String googly = "Googly";
String paramathma = "Paramathma";
String hebbuli = "Hebbuli";
String roberrt = "Roberrt";
String james = "James";
String vikrantRona = "Vikrant Rona";
String mrMrsRamachari = "Mr. and Mrs. Ramachari";
String godhiBanna = "Godhi Banna Sadharana Mykattu";
String pogaru = "Pogaru";
String anjaniPutra = "Anjani Putra";
String bhajarangi = "Bhajarangi";
String natasaarvabhowma = "Natasaarvabhowma";
String victory = "Victory";
String gaalipata2 = "Gaalipata 2";

String[] kannadaMovies = {
    kgf1, kgf2, kantara, ugramm, rangiTaranga,
    avaneSrimannarayana, bellBottom, gaalipata, kirikParty, charlie777,
    raajakumara, yuvarathnaa, tagaru, mufti, lucia,
    dia, googly, paramathma, hebbuli, roberrt,
    james, vikrantRona, mrMrsRamachari, godhiBanna, pogaru,
    anjaniPutra, bhajarangi, natasaarvabhowma, victory, gaalipata2
};

for (String moviek : kannadaMovies) {
    System.out.println(moviek);
}

        System.out.println("\nNetflix English Movies are");
        /*System.out.println(
        english[0]+"\n"+english[1]+"\n"+english[2]+"\n"+english[3]+"\n"+english[4]+"\n"+
        english[5]+"\n"+english[6]+"\n"+english[7]+"\n"+english[8]+"\n"+english[9]+"\n"+
        english[10]+"\n"+english[11]+"\n"+english[12]+"\n"+english[13]+"\n"+english[14]+"\n"+
        english[15]+"\n"+english[16]+"\n"+english[17]+"\n"+english[18]+"\n"+english[19]+"\n"+
        english[20]+"\n"+english[21]+"\n"+english[22]+"\n"+english[23]+"\n"+english[24]+"\n"+
        english[25]+"\n"+english[26]+"\n"+english[27]+"\n"+english[28]+"\n"+english[29]
        );*/
		/*String extraction = english[0];
        System.out.println(extraction);

        String inception = english[1];
        System.out.println(inception);

        String interstellar = english[2];
        System.out.println(interstellar);

        String darkKnight = english[3];
        System.out.println(darkKnight);

        String revenant = english[4];
        System.out.println(revenant);

        String socialNetwork = english[5];
        System.out.println(socialNetwork);

        String avengersEndgame = english[6];
        System.out.println(avengersEndgame);

        String titanic = english[7];
        System.out.println(titanic);

        String gladiator = english[8];
        System.out.println(gladiator);

        String jurassicPark = english[9];
        System.out.println(jurassicPark);

        String lionKing = english[10];
        System.out.println(lionKing);

        String frozen = english[11];
        System.out.println(frozen);

        String harryPotter = english[12];
        System.out.println(harryPotter);

        String spiderManNoWayHome = english[13];
        System.out.println(spiderManNoWayHome);

        String matrix = english[14];
        System.out.println(matrix);

        String missionImpossibleFallout = english[15];
        System.out.println(missionImpossibleFallout);

        String joker = english[16];
        System.out.println(joker);

        String oppenheimer = english[17];
        System.out.println(oppenheimer);

        String barbie = english[18];
        System.out.println(barbie);

        String conjuring = english[19];
        System.out.println(conjuring);

        String quietPlace = english[20];
        System.out.println(quietPlace);

        String nun = english[21];
        System.out.println(nun);

        String deadpool = english[22];
        System.out.println(deadpool);

        String logan = english[23];
        System.out.println(logan);

        String topGunMaverick = english[24];
        System.out.println(topGunMaverick);

        String fastFurious7 = english[25];
        System.out.println(fastFurious7);

        String avatar = english[26];
        System.out.println(avatar);

        String shawshankRedemption = english[27];
        System.out.println(shawshankRedemption);

        String doctorStrange = english[28];
        System.out.println(doctorStrange);

        String blackPanther = english[29];
        System.out.println(blackPanther);*/
		
		String extraction = "Extraction";
String inception = "Inception";
String interstellar = "Interstellar";
String darkKnight = "The Dark Knight";
String revenant = "The Revenant";
String socialNetwork = "The Social Network";
String avengersEndgame = "Avengers: Endgame";
String titanic = "Titanic";
String gladiator = "Gladiator";
String jurassicPark = "Jurassic Park";
String lionKing = "The Lion King";
String frozen = "Frozen";
String harryPotter = "Harry Potter and the Sorcerer’s Stone";
String spiderManNoWayHome = "Spider-Man: No Way Home";
String matrix = "The Matrix";
String missionImpossibleFallout = "Mission: Impossible – Fallout";
String joker = "Joker";
String oppenheimer = "Oppenheimer";
String barbie = "Barbie";
String conjuring = "The Conjuring";
String quietPlace = "A Quiet Place";
String nun = "The Nun";
String deadpool = "Deadpool";
String logan = "Logan";
String topGunMaverick = "Top Gun: Maverick";
String fastFurious7 = "Fast & Furious 7";
String avatar = "Avatar";
String shawshankRedemption = "The Shawshank Redemption";
String doctorStrange = "Doctor Strange";
String blackPanther = "Black Panther";

String[] englishMovies = {
    extraction, inception, interstellar, darkKnight, revenant,
    socialNetwork, avengersEndgame, titanic, gladiator, jurassicPark,
    lionKing, frozen, harryPotter, spiderManNoWayHome, matrix,
    missionImpossibleFallout, joker, oppenheimer, barbie, conjuring,
    quietPlace, nun, deadpool, logan, topGunMaverick,
    fastFurious7, avatar, shawshankRedemption, doctorStrange, blackPanther
};

for (String moviee : englishMovies) {
    System.out.println(moviee);
}

		
		System.out.println("\nNetflix Tamil Movies are");
		/*System.out.println(
		tamil[0]+"\n"+tamil[1]+"\n"+tamil[2]+"\n"+tamil[3]+"\n"+tamil[4]+"\n"+
		tamil[5]+"\n"+tamil[6]+"\n"+tamil[7]+"\n"+tamil[8]+"\n"+tamil[9]+"\n"+
		tamil[10]+"\n"+tamil[11]+"\n"+tamil[12]+"\n"+tamil[13]+"\n"+tamil[14]+"\n"+
		tamil[15]+"\n"+tamil[16]+"\n"+tamil[17]+"\n"+tamil[18]+"\n"+tamil[19]+"\n"+
		tamil[20]+"\n"+tamil[21]+"\n"+tamil[22]+"\n"+tamil[23]+"\n"+tamil[24]+"\n"+
		tamil[25]+"\n"+tamil[26]+"\n"+tamil[27]+"\n"+tamil[28]+"\n"+tamil[29]
		);*/
		/*String jailer = tamil[0];
        System.out.println(jailer);

        String leo = tamil[1];
        System.out.println(leo);

        String vikram = tamil[2];
        System.out.println(vikram);

        String master = tamil[3];
        System.out.println(master);

        String theri = tamil[4];
        System.out.println(theri);

        String mersal = tamil[5];
        System.out.println(mersal);

        String bigil = tamil[6];
        System.out.println(bigil);

        String kaithi = tamil[7];
        System.out.println(kaithi);

        String viswasam = tamil[8];
        System.out.println(viswasam);

        String petta = tamil[9];
        System.out.println(petta);

        String enthiran = tamil[10];
        System.out.println(enthiran);

        String sivaji = tamil[11];
        System.out.println(sivaji);

        String anniyan = tamil[12];
        System.out.println(anniyan);

        String ghilli = tamil[13];
        System.out.println(ghilli);

        String sooraraiPottru = tamil[14];
        System.out.println(sooraraiPottru);

        String jaiBhim = tamil[15];
        System.out.println(jaiBhim);*/
		
		String dangal = "Dangal";
String pk = "PK";
String threeIdiots = "3 Idiots";
String bajrangiBhaijaan = "Bajrangi Bhaijaan";
String pathaan = "Pathaan";
String jawan = "Jawan";
String war = "War";
String tigerZindaHai = "Tiger Zinda Hai";
String kabirSingh = "Kabir Singh";
String andhadhun = "Andhadhun";
String article15 = "Article 15";
String queen = "Queen";
String chhichhore = "Chhichhore";
String raazi = "Raazi";
String drishyam = "Drishyam";
String zindagiNaMilegiDobara = "Zindagi Na Milegi Dobara";
String ddlj = "Dilwale Dulhania Le Jayenge";
String sholay = "Sholay";
String lagaan = "Lagaan";
String gullyBoy = "Gully Boy";
String barfi = "Barfi!";
String uri = "Uri: The Surgical Strike";
String tanuWedsManu = "Tanu Weds Manu";
String padmaavat = "Padmaavat";
String bhoolBhulaiyaa = "Bhool Bhulaiyaa";
String dhoom3 = "Dhoom 3";
String sanju = "Sanju";
String bajiraoMastani = "Bajirao Mastani";
String don = "Don";
String swades = "Swades";

String[] hindiMovies = {
    dangal, pk, threeIdiots, bajrangiBhaijaan, pathaan,
    jawan, war, tigerZindaHai, kabirSingh, andhadhun,
    article15, queen, chhichhore, raazi, drishyam,
    zindagiNaMilegiDobara, ddlj, sholay, lagaan, gullyBoy,
    barfi, uri, tanuWedsManu, padmaavat, bhoolBhulaiyaa,
    dhoom3, sanju, bajiraoMastani, don, swades
};

for (String movieh : hindiMovies) {
    System.out.println(movieh);
}
		
		System.out.println("\nNetflix Telugu Movies are");
		/*System.out.println(
		telugu[0]+"\n"+telugu[1]+"\n"+telugu[2]+"\n"+telugu[3]+"\n"+telugu[4]+"\n"+
		telugu[5]+"\n"+telugu[6]+"\n"+telugu[7]+"\n"+telugu[8]+"\n"+telugu[9]+"\n"+
		telugu[10]+"\n"+telugu[11]+"\n"+telugu[12]+"\n"+telugu[13]+"\n"+telugu[14]+"\n"+
		telugu[15]+"\n"+telugu[16]+"\n"+telugu[17]+"\n"+telugu[18]+"\n"+telugu[19]+"\n"+
		telugu[20]+"\n"+telugu[21]+"\n"+telugu[22]+"\n"+telugu[23]+"\n"+telugu[24]+"\n"+
		telugu[25]+"\n"+telugu[26]+"\n"+telugu[27]+"\n"+telugu[28]+"\n"+telugu[29]
		);*/

        /*String rrr = telugu[0];
        System.out.println(rrr);

        String baahubaliBeginning = telugu[1];
        System.out.println(baahubaliBeginning);

        String baahubaliConclusion = telugu[2];
        System.out.println(baahubaliConclusion);

        String pushpaRise = telugu[3];
        System.out.println(pushpaRise);

        String alaVaikunthapurramuloo = telugu[4];
        System.out.println(alaVaikunthapurramuloo);

        String arjunReddy = telugu[5];
        System.out.println(arjunReddy);

        String rangasthalam = telugu[6];
        System.out.println(rangasthalam);

        String magadheera = telugu[7];
        System.out.println(magadheera);

        String jersey = telugu[8];
        System.out.println(jersey);

        String pokiri = telugu[9];
        System.out.println(pokiri);

        String eega = telugu[10];
        System.out.println(eega);

        String maharshi = telugu[11];
        System.out.println(maharshi);

        String srimanthudu = telugu[12];
        System.out.println(srimanthudu);

        String athadu = telugu[13];
        System.out.println(athadu);

        String temper = telugu[14];
        System.out.println(temper);

        String dhruva = telugu[15];
        System.out.println(dhruva);

        String fidaa = telugu[16];
        System.out.println(fidaa);

        String sye = telugu[17];
        System.out.println(sye);

        String chatrapathi = telugu[18];
        System.out.println(chatrapathi);

        String mirchi = telugu[19];
        System.out.println(mirchi);

        String bheemlaNayak = telugu[20];
        System.out.println(bheemlaNayak);

        String acharya = telugu[21];
        System.out.println(acharya);

        String sarkaruVaariPaata = telugu[22];
        System.out.println(sarkaruVaariPaata);

        String major = telugu[23];
        System.out.println(major);

        String agentSai = telugu[24];
        System.out.println(agentSai);

        String uppena = telugu[25];
        System.out.println(uppena);

        String geethaGovindam = telugu[26];
        System.out.println(geethaGovindam);

        String indra = telugu[27];
        System.out.println(indra);

        String simhadri = telugu[28];
        System.out.println(simhadri);

        String adhurs = telugu[29];
        System.out.println(adhurs);*/
		
		String jailer = "Jailer";
String leo = "Leo";
String vikram = "Vikram";
String master = "Master";
String theri = "Theri";
String mersal = "Mersal";
String bigil = "Bigil";
String kaithi = "Kaithi";
String viswasam = "Viswasam";
String petta = "Petta";
String enthiran = "Enthiran";
String sivaji = "Sivaji";
String anniyan = "Anniyan";
String ghilli = "Ghilli";
String sooraraiPottru = "Soorarai Pottru";
String jaiBhim = "Jai Bhim";
String asuran = "Asuran";
String karnan = "Karnan";
String movie96 = "96";
String doctor = "Doctor";
String beast = "Beast";
String done = "Don";
String thuppakki = "Thuppakki";
String varisu = "Varisu";
String valimai = "Valimai";
String darbar = "Darbar";
String kabali = "Kabali";
String lingaa = "Lingaa";
String pudhupettai = "Pudhupettai";
String thaniOruvan = "Thani Oruvan";

String[] tamilMovies = {
    jailer, leo, vikram, master, theri,
    mersal, bigil, kaithi, viswasam, petta,
    enthiran, sivaji, anniyan, ghilli, sooraraiPottru,
    jaiBhim, asuran, karnan, movie96, doctor,
    beast, done, thuppakki, varisu, valimai,
    darbar, kabali, lingaa, pudhupettai, thaniOruvan
};

for (String moviet : tamilMovies) {
    System.out.println(moviet);
}
		
		System.out.println("\nNetflix Korean Movies are");
		/*System.out.println(
		korean[0]+"\n"+korean[1]+"\n"+korean[2]+"\n"+korean[3]+"\n"+korean[4]+"\n"+
		korean[5]+"\n"+korean[6]+"\n"+korean[7]+"\n"+korean[8]+"\n"+korean[9]+"\n"+
		korean[10]+"\n"+korean[11]+"\n"+korean[12]+"\n"+korean[13]+"\n"+korean[14]+"\n"+
		korean[15]+"\n"+korean[16]+"\n"+korean[17]+"\n"+korean[18]+"\n"+korean[19]+"\n"+
		korean[20]+"\n"+korean[21]+"\n"+korean[22]+"\n"+korean[23]+"\n"+korean[24]+"\n"+
		korean[25]+"\n"+korean[26]+"\n"+korean[27]+"\n"+korean[28]+"\n"+korean[29]
		);*/
		String trainToBusan = korean[0];
        System.out.println(trainToBusan);

        String parasite = korean[1];
        System.out.println(parasite);

        String theHost = korean[2];
        System.out.println(theHost);

        String oldboy = korean[3];
        System.out.println(oldboy);

        String memoriesOfMurder = korean[4];
        System.out.println(memoriesOfMurder);

        String manFromNowhere = korean[5];
        System.out.println(manFromNowhere);

        String peninsula = korean[6];
        System.out.println(peninsula);

        String snowpiercer = korean[7];
        System.out.println(snowpiercer);

        String theWailing = korean[8];
        System.out.println(theWailing);

        String handmaiden = korean[9];
        System.out.println(handmaiden);

        String burning = korean[10];
        System.out.println(burning);

        String taxiDriver = korean[11];
        System.out.println(taxiDriver);

        String veteran = korean[12];
        System.out.println(veteran);

        String iSawTheDevil = korean[13];
        System.out.println(iSawTheDevil);

        String theCall = korean[14];
        System.out.println(theCall);

        String forgotten = korean[15];
        System.out.println(forgotten);

        String outlaws = korean[16];
        System.out.println(outlaws);

        String extremeJob = korean[17];
        System.out.println(extremeJob);

        String miracleCell7 = korean[18];
        System.out.println(miracleCell7);

        String alongWithGods = korean[19];
        System.out.println(alongWithGods);

        String admiralRoaringCurrents = korean[20];
        System.out.println(admiralRoaringCurrents);

        String ageOfShadows = korean[21];
        System.out.println(ageOfShadows);

        String silenced = korean[22];
        System.out.println(silenced);

        String newWorld = korean[23];
        System.out.println(newWorld);

        String midnightRunners = korean[24];
        System.out.println(midnightRunners);

        String alive = korean[25];
        System.out.println(alive);

        String chaser = korean[26];
        System.out.println(chaser);

        String decisionToLeave = korean[27];
        System.out.println(decisionToLeave);

        String mother = korean[28];
        System.out.println(mother);

        String villainess = korean[29];
        System.out.println(villainess);

    }
}
