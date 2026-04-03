class Ttwenty{
	public static void main(String[] crick){
		/*String GroupA[]={"India","United State of America","Pakistan","Netherlands","Namibia"};
		String GroupB[]={"Sri Lanka","Zimbabwe","Australia","Ireland","Oman"};
		String GroupC[]={"West Indies","England","Scotland","Italy","Nepal"};
		String GroupD[]={"South Africa","New Zealand","Afghanistan","United Arab Emirates","Canada"};/
		System.out.println("GroupA teams are");
		//System.out.println(GroupA[0]+"\n"+GroupA[1]+"\n"+GroupA[2]+"\n"+GroupA[3]+"\n"+GroupA[4]);
		System.out.println("GroupB teams are");
		//System.out.println(GroupB[0]+"\n"+GroupB[1]+"\n"+GroupB[2]+"\n"+GroupB[3]+"\n"+GroupB[4]);
		System.out.println("GroupC teams are");
		//System.out.println(GroupC[0]+"\n"+GroupC[1]+"\n"+GroupC[2]+"\n"+GroupC[3]+"\n"+GroupC[4]);
		System.out.println("GroupD teams are");
		//System.out.println(GroupD[0]+"\n"+GroupD[1]+"\n"+GroupD[2]+"\n"+GroupD[3]+"\n"+GroupD[4]);

        // Group A
        /*String india = GroupA[0];
        System.out.println(india);

        String usa = GroupA[1];
        System.out.println(usa);

        String pakistan = GroupA[2];
        System.out.println(pakistan);

        String netherlands = GroupA[3];
        System.out.println(netherlands);

        String namibia = GroupA[4];
        System.out.println(namibia);

        // Group B
        String sriLanka = GroupB[0];
        System.out.println(sriLanka);

        String zimbabwe = GroupB[1];
        System.out.println(zimbabwe);

        String australia = GroupB[2];
        System.out.println(australia);

        String ireland = GroupB[3];
        System.out.println(ireland);

        String oman = GroupB[4];
        System.out.println(oman);

        // Group C
        String westIndies = GroupC[0];
        System.out.println(westIndies);

        String england = GroupC[1];
        System.out.println(england);

        String scotland = GroupC[2];
        System.out.println(scotland);

        String italy = GroupC[3];
        System.out.println(italy);

        String nepal = GroupC[4];
        System.out.println(nepal);

        // Group D
        String southAfrica = GroupD[0];
        System.out.println(southAfrica);

        String newZealand = GroupD[1];
        System.out.println(newZealand);

        String afghanistan = GroupD[2];
        System.out.println(afghanistan);

        String uae = GroupD[3];
        System.out.println(uae);

        String canada = GroupD[4];
        System.out.println(canada);*/
		// Group A
String india = "India";
String usa = "United State of America";
String pakistan = "Pakistan";
String netherlands = "Netherlands";
String namibia = "Namibia";

String[] GroupA = { india, usa, pakistan, netherlands, namibia };

// Group B
String sriLanka = "Sri Lanka";
String zimbabwe = "Zimbabwe";
String australia = "Australia";
String ireland = "Ireland";
String oman = "Oman";

String[] GroupB = { sriLanka, zimbabwe, australia, ireland, oman };

// Group C
String westIndies = "West Indies";
String england = "England";
String scotland = "Scotland";
String italy = "Italy";
String nepal = "Nepal";

String[] GroupC = { westIndies, england, scotland, italy, nepal };

// Group D
String southAfrica = "South Africa";
String newZealand = "New Zealand";
String afghanistan = "Afghanistan";
String uae = "United Arab Emirates";
String canada = "Canada";

String[] GroupD = { southAfrica, newZealand, afghanistan, uae, canada };

// Print all groups
System.out.println("Group A:");
for (String team : GroupA) {
    System.out.println(team);
}

System.out.println("\nGroup B:");
for (String team : GroupB) {
    System.out.println(team);
}

System.out.println("\nGroup C:");
for (String team : GroupC) {
    System.out.println(team);
}

System.out.println("\nGroup D:");
for (String team : GroupD) {
    System.out.println(team);
}
		
	}
}