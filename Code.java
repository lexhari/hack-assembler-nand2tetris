package proj6;

import java.util.HashMap;

// Translates C commands.

public class Code{
	
	public static HashMap<String, String> destinations = new HashMap<>();
	public static HashMap<String, String> computations = new HashMap<>();
	public static HashMap<String, String> jumps = new HashMap<>();
    
	static {
		destinations.put("M", "001");
		destinations.put("D", "010");
		destinations.put("MD", "011");
		destinations.put("A", "100");
		destinations.put("AM", "101");
		destinations.put("AD", "110");
		destinations.put("AMD", "111");
		
		computations.put("0", "0101010");
		computations.put("1", "0111111");
		computations.put("-1", "0111010");
		computations.put("D", "0001100");
		computations.put("A", "0110000");
		computations.put("!D", "0001101");
		computations.put("!A", "0110001");
		computations.put("-D", "0001111");
		computations.put("-A", "0110011");
		computations.put("D+1", "0011111");
		computations.put("1+D", "0011111");
		computations.put("A+1", "0110111");
		computations.put("1+A", "0110111");
		computations.put("D-1", "0001110");
		computations.put("A-1", "0110010");
		computations.put("D+A", "0000010");
		computations.put("A+D", "0000010");
		computations.put("D-A", "0010011");
		computations.put("A-D", "0000111");
		computations.put("D&A", "0000000");
		computations.put("A&D", "0000000");
		computations.put("D|A", "0010101");
		computations.put("A|D", "0010101");
		computations.put("M", "1110000");
		computations.put("!M", "1110001");
		computations.put("-M", "1110011");
		computations.put("M+1", "1110111");
		computations.put("1+M", "1110111");
		computations.put("M-1", "1110010");
		computations.put("D+M", "1000010");
		computations.put("M+D", "1000010");
		computations.put("D-M", "1010011");
		computations.put("M-D", "1000111");
		computations.put("D&M", "1000000");
		computations.put("M&D", "1000000");
		computations.put("D|M", "1010101");
		computations.put("M|D", "1010101");
		
		jumps.put("JGT", "001");
		jumps.put("JEQ", "010");
		jumps.put("JGE", "011");
		jumps.put("JLT", "100");
		jumps.put("JNE", "101");
		jumps.put("JLE", "110");
		jumps.put("JMP", "111");
    }
    
	public String dest(String dest) {
		if (dest == null) {
			return "000";
		} else {
			return destinations.get(dest);
		}
	}
	
	public String comp(String comp) {
		if (comp == null) {
			throw new UnsupportedOperationException("Unrecognized");
		} else {
			return computations.get(comp);
		}
	}
	
	public String jump(String jump) {
		if (jump == null) {
			return "000";
		} else {
			return jumps.get(jump);
		}
	}
}
