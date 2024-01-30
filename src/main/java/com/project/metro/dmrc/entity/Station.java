package com.project.metro.dmrc.entity;

import java.util.List;

import com.project.metro.dmrc.model.Lines;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
//@ToString
public class Station {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	public Integer id;
	public String name;
	public List<Lines> lines;
	
	@Override
	public String toString() {
		return "Station [id=" + id + ", name=" + name + ", lines=" + lines + "]";
	}
	
	
}
