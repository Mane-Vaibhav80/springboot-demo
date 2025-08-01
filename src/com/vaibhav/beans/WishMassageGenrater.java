package com.vaibhav.beans;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMassageGenrater {
	//make a target class
	@Autowired
	private LocalTime lt;

//return the generated massage
	public String genrateMassager(String str) {
		int hour = lt.getHour();

		if (hour < 12) {
			return "Good Moring all fo you " + str;
		} else if (hour < 16) {
			return "Good Aftarnono " + str;
		} else if (hour < 20) {
			return "Good Evening " + str;
		} else {
			return "Good Night " + str;
		}
	}
}
