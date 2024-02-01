package com.project.metro.dmrc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.metro.dmrc.entity.Station;

@Repository
public interface DMRCMetroRepository extends JpaRepository<Station, Integer>{
	
//	public Station save(Station station);
}
