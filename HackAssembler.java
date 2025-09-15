package proj6;

import java.io.*;

// Main hack assembler program. 

public class HackAssembler {
	public void assemble(String inputFile, String outputFile) {
		SymbolTable symbolTable = new SymbolTable();
		Parser parser;

		// First pass - iterates through lines and adds L commands to symbol table if detected, else count the line/address
		try (Reader fileReader = new FileReader(inputFile);
			BufferedReader bufferedReader = new BufferedReader(fileReader)) {

			parser = new Parser(bufferedReader);
			int address = 0;

			while (parser.hasMoreCommands()) {
				parser.advance();

				int commandType = parser.commandType();
				if (commandType == Parser.L_COMMAND) {
					String symbol = parser.symbol();
					symbolTable.addEntry(symbol, address);
				} else if (commandType == Parser.A_COMMAND || commandType == Parser.C_COMMAND) {
					address++;
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		// Second pass - translates parsed instructions into machine code and writes into output file
		try (Reader fileReader = new FileReader(inputFile);
			BufferedReader bufferedReader = new BufferedReader(fileReader);
			BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(outputFile))) {

			parser = new Parser(bufferedReader);
			Code code = new Code();
			int nextAddress = 16;

			while (parser.hasMoreCommands()) {
				parser.advance();

				int commandType = parser.commandType();
				if (commandType == Parser.A_COMMAND) {
					if (Character.isDigit(parser.symbol().charAt(0))) { // If A command is an integer
						bufferedWriter.write("0" + String.format("%15s", Integer.toBinaryString(Integer.parseInt(parser.symbol()))).replace(' ', '0') + "\n");
					} else { // Symbol handling
						int address;
						if (symbolTable.contains(parser.symbol())) {
							address = symbolTable.getAddress(parser.symbol());
						} else { // Assigns new RAM addresses to A commands not found in symbol table
							symbolTable.addEntry(parser.symbol(), nextAddress);
							address = nextAddress;
							nextAddress++;
						}
						bufferedWriter.write("0" + String.format("%15s", Integer.toBinaryString(address)).replace(' ', '0') + "\n");
					}
				} else if (commandType == Parser.C_COMMAND) { // Finds translation of C command components in Code class
					String dest = code.dest(parser.dest());
					String comp = code.comp(parser.comp());
					String jump = code.jump(parser.jump());
					bufferedWriter.write("111" + comp + dest + jump + "\n");
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
