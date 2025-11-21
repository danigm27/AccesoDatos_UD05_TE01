package eus.birt.dam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import eus.birt.dam.repository.DriverRepository;
import eus.birt.dam.repository.TeamRepository;


@Controller
public class MainController {
	
	@Autowired
   	private DriverRepository driverRepository;
	@Autowired
   	private TeamRepository teamRepository;
	
	@GetMapping ({"/","/welcome"})
	public String welcome() {
		return "index";
	}
	
	@GetMapping ({"/drivers"})
	public String getDrivers(Model model) {
		model.addAttribute("drivers", driverRepository.findAll());
		return "drivers";
	}
	
	@GetMapping ({"/teams"})
	public String getTeams(Model model) {
		model.addAttribute("teams", teamRepository.findAll());
		return "teams";
	}

}
