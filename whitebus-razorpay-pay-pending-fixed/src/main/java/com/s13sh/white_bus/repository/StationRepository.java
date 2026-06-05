package com.s13sh.white_bus.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.s13sh.white_bus.dto.Station;

public interface StationRepository extends JpaRepository<Station, Integer> {

	List<Station> findByNameIgnoreCase(String name);

	@Query("select distinct s.name from Station s order by s.name")
	List<String> findDistinctStationNames();

}
