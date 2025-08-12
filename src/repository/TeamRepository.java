package repository;
import entity.Team;

public class TeamRepository {
	
	public static Team getMITeamDetails() {
	   Team team = new Team();
		team.setId(101);
		team.setTeamName("Mumbai Indians");
		team.setCaptainName("Hardik Pandya");
		team.setCoachName("Jaywardhan");
		team.setQualified(true);
		team.setnRR(2.3f);
		

		return team;
	}
	// add similar methods for remaining 9 teams
	
	public static Team getCSKTeamDetails() {
		   Team team = new Team();
			team.setId(102);
			team.setTeamName("Chennai Super Kings");
			team.setCaptainName("MS Dhoni");
			team.setCoachName("Stephan Flaming");
			team.setQualified(true);
			team.setnRR(2.3f);
			

			return team;
	}
	public static Team getRCBTeamDetails() {
		   Team team = new Team();
			team.setId(103);
			team.setTeamName("Royal Challengers Banglore");
			team.setCaptainName("Virat Kohli");
			team.setCoachName("Andy Flower");
			team.setQualified(true);
			team.setnRR(2.4f);
			

			return team;
	}
}
