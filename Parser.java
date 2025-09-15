package proj6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import static proj6.Code.*;

// Parses assembly commands. Extracts and returns necessary components of assembly commands.

public class Parser {
	private BufferedReader reader;
	private String currentCommand;

	public Parser(Reader input) {
		this.reader = new BufferedReader(input);
		this.currentCommand = null;
	}

	public boolean hasMoreCommands() throws IOException {
		return reader.ready();
	} 

	public void advance() throws IOException {
		if (hasMoreCommands()) {
			currentCommand = reader.readLine();
			
			// Remove comments and trim whitespace
			if (currentCommand != null) {
				int commentIndex = currentCommand.indexOf("//");
				if (commentIndex != -1) {
					currentCommand = currentCommand.substring(0, commentIndex).trim();
				} else {
					currentCommand = currentCommand.trim();
				}
			}
		}
	}

	public int commandType() {
		if (currentCommand == null || currentCommand.isEmpty()) {
			return -1; // Return an indicator for no command
		} else if (currentCommand.startsWith("@")) {
			return A_COMMAND;
		} else if (currentCommand.startsWith("(") && currentCommand.endsWith(")")) {
			return L_COMMAND;
		} else {
			return C_COMMAND;
		}
	}

	public String symbol() {
		if (commandType() == A_COMMAND) {
			return currentCommand.substring(1); // Extract Xxx from @Xxx or (Xxx)
		} else if (commandType() == L_COMMAND){
			return currentCommand.substring(1, currentCommand.length() - 1);
		} else {
			return null; // Not an A_COMMAND or L_COMMAND
		}
	}

    
	public String dest() {
		if (commandType() == C_COMMAND && currentCommand.contains("=")) {
			String dest = currentCommand.substring(0, currentCommand.indexOf("="));
			return matchString(dest, destinations);
		} else {
			return null;
		}
	}
    
	public String comp() {
		if (commandType() != C_COMMAND) {
			return null; // Not a C_COMMAND
		}

		// Extract the computation part
		String comp;
		if (currentCommand.indexOf("=") != -1) {
			if (currentCommand.indexOf(";") != -1) {
				comp = currentCommand.substring(currentCommand.indexOf("=") + 1, currentCommand.indexOf(";"));
			} else {
				comp = currentCommand.substring(currentCommand.indexOf("=") + 1);
			}
		} else {
			// If there's no '=', consider the entire command as computation
			if (currentCommand.indexOf(";") != -1) {
				comp = currentCommand.substring(0, currentCommand.indexOf(";"));
			} else {
				comp = currentCommand; // If no ';' either, the entire string is the comp part
			}
		}

		return matchString(comp.trim(), computations);
	}

	public String jump() {
		if ((commandType() == C_COMMAND) && (currentCommand.contains(";"))) {
			String jump = currentCommand.substring(currentCommand.indexOf(";") + 1);
			return matchString(jump, jumps);
		} else {
			return null;
		}
	}

    // Constants for command types
	static final int A_COMMAND = 0;
	static final int C_COMMAND = 1;
	static final int L_COMMAND = 2;
      
	public static String matchString(String currentCommand, HashMap<String, String> map) {
		if (map.containsKey(currentCommand)) {
			return currentCommand;
		}
		return null; // If no match is found
	}
}