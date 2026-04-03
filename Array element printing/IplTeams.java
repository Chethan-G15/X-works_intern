class IplTeams{
	public static void main(String[] team){
		//String cricketTeams[]={"Chennai Super Kings","Mumbai Indians","Royal Challengers Bengaluru","Kolkata Knight Riders","Delhi Capitals","Rajasthan Royals","Sunrisers Hyderabad","Punjab Kings","Gujarat Titans","Lucknow Super Giants"};
		System.out.println("IPL TEAMS ARE");
		//System.out.println(cricketTeams[0]+"\n"+cricketTeams[1]+"\n"+cricketTeams[2]+"\n"+cricketTeams[3]+"\n"+cricketTeams[4]+"\n"+cricketTeams[5]+"\n"+cricketTeams[6]+"\n"+cricketTeams[7]+"\n"+cricketTeams[8]+"\n"+cricketTeams[9]+"\n");
		
        /*String csk = cricketTeams[0];
        System.out.println(csk);

        String mi = cricketTeams[1];
        System.out.println(mi);

        String rcb = cricketTeams[2];
        System.out.println(rcb);

        String kkr = cricketTeams[3];
        System.out.println(kkr);

        String dc = cricketTeams[4];
        System.out.println(dc);

        String rr = cricketTeams[5];
        System.out.println(rr);

        String srh = cricketTeams[6];
        System.out.println(srh);

        String pbks = cricketTeams[7];
        System.out.println(pbks);

        String gt = cricketTeams[8];
        System.out.println(gt);

        String lsg = cricketTeams[9];
        System.out.println(lsg);*/
		
		String chennaiSuperKings = "Chennai Super Kings";
String mumbaiIndians = "Mumbai Indians";
String royalChallengersBengaluru = "Royal Challengers Bengaluru";
String kolkataKnightRiders = "Kolkata Knight Riders";
String delhiCapitals = "Delhi Capitals";
String rajasthanRoyals = "Rajasthan Royals";
String sunrisersHyderabad = "Sunrisers Hyderabad";
String punjabKings = "Punjab Kings";
String gujaratTitans = "Gujarat Titans";
String lucknowSuperGiants = "Lucknow Super Giants";

String[] cricketTeams = {
    chennaiSuperKings, mumbaiIndians, royalChallengersBengaluru,
    kolkataKnightRiders, delhiCapitals, rajasthanRoyals,
    sunrisersHyderabad, punjabKings, gujaratTitans, lucknowSuperGiants
};

for (String teams : cricketTeams) {
    System.out.println(teams);
}
	}
}
