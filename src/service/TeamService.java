package service;
import entity.Team;

import repository.TeamRepository;

public class TeamService {
	
	public void printTeamDetails() {
		Team team1 = TeamRepository.getMITeamDetails();	
		System.out.println(team1.getId());
		System.out.println(team1.getTeamName());
		System.out.println(team1.getCaptainName());
		System.out.println(team1.getCoachName());
		System.out.println(team1.getnRR());
		System.out.println(team1.isQualified());
		
	Team team2 = TeamRepository.getCSKTeamDetails();	
	System.out.println(team2.getId());
	System.out.println(team2.getTeamName());
	System.out.println(team2.getCaptainName());
	System.out.println(team2.getCoachName());
	System.out.println(team2.getnRR());
	System.out.println(team2.isQualified());
	
	Team team3 = TeamRepository.getRCBTeamDetails();	
	System.out.println(team3.getId());
	System.out.println(team3.getTeamName());
	System.out.println(team3.getCaptainName());
	System.out.println(team3.getCoachName());
	System.out.println(team3.getnRR());
	System.out.println(team3.isQualified());
}
}

