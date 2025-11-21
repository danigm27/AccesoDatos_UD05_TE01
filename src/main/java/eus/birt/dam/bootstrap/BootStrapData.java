package eus.birt.dam.bootstrap;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import eus.birt.dam.domain.Driver;
import eus.birt.dam.domain.Team;
import eus.birt.dam.repository.DriverRepository;
import eus.birt.dam.repository.TeamRepository;



@Component
public class BootStrapData implements CommandLineRunner{
	
	@Autowired
	private DriverRepository driverRepository;
	
	@Autowired
	private TeamRepository teamRepository;
	
	
	@Override
	public void run(String... arg0) throws Exception {
		
		Team team = new Team("Aston Martin","Silverstone", "UK", "Andy Cowell", 90, 0, 9);		
		teamRepository.save(team);
		Driver driver = new Driver("Fernando", "Alonso", LocalDate.parse("1981-07-29"), "España", 425, 32, 106);
		driver.setTeam(team);
		driverRepository.save(driver);
		
		team = new Team("Williams Racing","Grove", "UK", "James Vowles", 832, 114, 313);
		teamRepository.save(team);
		driver = new Driver("Carlos", "Sainz", LocalDate.parse("1994-09-01"), "España", 230, 4, 28);
		driver.setTeam(team);
		driverRepository.save(driver);

	}
	
}