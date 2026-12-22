package com.games.rps_arena_backend.dto;

public class GameResponse {
	private String userChoice;
	private String computerChoice;
	private String result;
	private String message;
	
	
	public String getUserChoice() {
		return userChoice;
	}
	public void setUserChoice(String userChoice) {
		this.userChoice = userChoice;
	}
	public String getComputerChoice() {
		return computerChoice;
	}
	public void setComputerChoice(String computerChoice) {
		this.computerChoice = computerChoice;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
