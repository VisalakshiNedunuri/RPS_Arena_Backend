package com.games.rps_arena_backend.service;

import org.springframework.stereotype.Service;
import com.games.rps_arena_backend.dto.GameRequest;
import com.games.rps_arena_backend.dto.GameResponse;
import java.util.Random;

@Service
public class GameService {
	
	private final Random random = new Random();
	
	public GameResponse playGame(GameRequest request) {

	    GameResponse response = new GameResponse();
	    
	    String userChoice = request.getUserChoice();
	    
	    if (userChoice == null) {
	        throw new IllegalArgumentException("Please select a valid choice.");
	    }

	    userChoice = userChoice.trim().toUpperCase();
	    
	    if (!userChoice.equals("ROCK") &&
	    	    !userChoice.equals("PAPER") &&
	    	    !userChoice.equals("SCISSORS")) {

	    	    throw new IllegalArgumentException("Invalid choice! Select ROCK, PAPER, or SCISSORS.");
	    	}
	    
	    String[] choices = {"ROCK", "PAPER", "SCISSORS"};

	    String computerChoice = choices[random.nextInt(choices.length)];
	    
	    String result;
	    String message;

	    if(userChoice.equals("ROCK") && computerChoice.equals("ROCK")) {
	        result = "DRAW";
	        message = "It's a Draw!";

	    } else if(userChoice.equals("ROCK") && computerChoice.equals("PAPER")) {
	        result = "COMPUTER_WON";
	        message = "Computer wins!";

	    } else if(userChoice.equals("ROCK") && computerChoice.equals("SCISSORS")) {
	        result = "USER_WON";
	        message = "Congratulations! You won!";

	    } else if(userChoice.equals("PAPER") && computerChoice.equals("ROCK")) {
	        result = "USER_WON";
	        message = "Congratulations! You won!";

	    } else if(userChoice.equals("PAPER") && computerChoice.equals("PAPER")) {
	        result = "DRAW";
	        message = "It's a Draw!";

	    } else if(userChoice.equals("PAPER") && computerChoice.equals("SCISSORS")) {
	        result = "COMPUTER_WON";
	        message = "Computer wins!";

	    } else if(userChoice.equals("SCISSORS") && computerChoice.equals("ROCK")) {
	        result = "COMPUTER_WON";
	        message = "Computer wins!";

	    } else if(userChoice.equals("SCISSORS") && computerChoice.equals("PAPER")) {
	        result = "USER_WON";
	        message = "Congratulations! You won!";

	    } else {
	        result = "DRAW";
	        message = "It's a Draw!";
	    }
	    
	    response.setUserChoice(userChoice);
	    response.setComputerChoice(computerChoice);
	    response.setResult(result);
	    response.setMessage(message);
	    
	    
	    

	    return response;
	    
	    
	}

}
