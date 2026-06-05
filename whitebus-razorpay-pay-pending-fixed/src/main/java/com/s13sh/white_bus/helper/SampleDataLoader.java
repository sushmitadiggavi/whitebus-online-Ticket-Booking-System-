package com.s13sh.white_bus.helper;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.s13sh.white_bus.dto.Bus;
import com.s13sh.white_bus.dto.Route;
import com.s13sh.white_bus.dto.Station;
import com.s13sh.white_bus.repository.BusRepository;
import com.s13sh.white_bus.repository.RouteRepository;
import com.s13sh.white_bus.repository.StationRepository;

@Component
public class SampleDataLoader implements CommandLineRunner {

	private final BusRepository busRepository;
	private final RouteRepository routeRepository;
	private final StationRepository stationRepository;

	public SampleDataLoader(BusRepository busRepository, RouteRepository routeRepository, StationRepository stationRepository) {
		this.busRepository = busRepository;
		this.routeRepository = routeRepository;
		this.stationRepository = stationRepository;
	}

	@Override
	public void run(String... args) {
		if (!stationRepository.findByNameIgnoreCase("Bagalkot").isEmpty())
			return;

		Bus bus = new Bus();
		bus.setName("WhiteBus Karnataka Express");
		bus.setAc(true);
		bus.setSleeper(false);
		bus.setSeat(45);
		bus.setRegno("KA01WB1234");
		bus.setImageLink("https://images.unsplash.com/photo-1544620347-c4fd4a3d5957?w=400");
		busRepository.save(bus);

		Route route = new Route();
		route.setBus(bus);
		route.setMonday(true);
		route.setTuesday(true);
		route.setWednesday(true);
		route.setThursday(true);
		route.setFriday(true);
		route.setSaturday(true);
		route.setSunday(true);

		List<String> districts = Arrays.asList("Bagalkot", "Ballari", "Belagavi", "Bengaluru Rural",
				"Bengaluru Urban", "Bidar", "Chamarajanagar", "Chikkaballapur", "Chikkamagaluru", "Chitradurga",
				"Dakshina Kannada", "Davanagere", "Dharwad", "Gadag", "Hassan", "Haveri", "Kalaburagi", "Kodagu",
				"Kolar", "Koppal", "Mandya", "Mysuru", "Raichur", "Ramanagara", "Shivamogga", "Tumakuru", "Udupi",
				"Uttara Kannada", "Vijayapura", "Yadgir");

		List<Station> stations = new ArrayList<Station>();
		for (int i = 0; i < districts.size(); i++) {
			stations.add(station(districts.get(i), LocalTime.of((6 + i) % 24, (i % 2) * 30), i * 120, route));
		}

		route.setStations(stations);
		routeRepository.save(route);

		bus.getRoutes().add(route);
		busRepository.save(bus);
	}

	private Station station(String name, LocalTime time, double price, Route route) {
		Station station = new Station();
		station.setName(name);
		station.setTime(time);
		station.setPrice(price);
		station.setRoute(route);
		return station;
	}
}
