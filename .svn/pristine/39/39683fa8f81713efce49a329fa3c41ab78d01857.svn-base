package com.csc.fsg.life.webapp.csvimport.driver;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.webapp.csvimport.exception.*;

/**
 * This class is used to parse a CSV-format string into a series of tokens, each
 * representing an individual input value.
 * <p>
 * The tokens are separated in the input string by the ',' character. This class
 * will treat every instance af this character as a token boundary, unless it's
 * part of a quoted string. In such case it would be treated as part of the
 * input value.
 * <p>
 * Quote characters, which are part of the input value must occur in pairs, for
 * example: "". Fields with embedded quotes should be surrounded by the quote
 * characters. Any such pair of quotes will be reduced to one quote character in
 * the corresponding returned token.
 */
public class CsvStringTokenizer
{
	/**
	 * Enumeration of all states, which the parser can assume in the course of
	 * processing the input string. <br>
	 * In the beginning of the parsing process, the state of BEGINNING is
	 * assumed, and the parsing is continued until one of two conditions are
	 * met:
	 * <ul>
	 * <li>The state of END is reached, at which point the content of
	 * <em>nextToken</em> is returned</li>
	 * <li>The state of ERROR is reached; this would cause a new instance of
	 * <code>CsvMalformedInputException</code> to be thrown.</li>
	 * </ul>
	 */
	private enum TokenizerState
	{
		BEGINNING, IN_VALUE, IN_QUOTED_VALUE, END_CANDIDATE1, END_CANDIDATE2, END, ERROR
	};

	private final static Integer SPACE = new Integer(' ');
	private final static Integer QUOTE = new Integer('"');
	private final static Integer COMMA = new Integer(',');
	private final static Integer ATEND = new Integer(-1);
	private final static Integer OTHER = null;

	private final static Map<TokenizerState, Map<Integer, TokenizerState>> transitionTable = buildTransitionTable();

	private StringReader csv = null;
	private TokenizerState currentState = null;
	private StringBuffer nextToken = null;

	/**
	 * Build the transition table used to determine new state of the parser
	 * based on the current state, and the next input character.
	 */
	private static Map<TokenizerState, Map<Integer, TokenizerState>> buildTransitionTable()
	{
		// Transitions from the state of BEGINNING
		Map<Integer, TokenizerState> beginningRouting = new HashMap<Integer, TokenizerState>();
		beginningRouting.put(SPACE, TokenizerState.BEGINNING);
		beginningRouting.put(QUOTE, TokenizerState.IN_QUOTED_VALUE);
		beginningRouting.put(COMMA, TokenizerState.END);
		beginningRouting.put(ATEND, TokenizerState.END);
		beginningRouting.put(OTHER, TokenizerState.IN_VALUE);

		// Transitions from the state of IN_VALUE
		Map<Integer, TokenizerState> inValueRouting = new HashMap<Integer, TokenizerState>();
		inValueRouting.put(COMMA, TokenizerState.END);
		inValueRouting.put(ATEND, TokenizerState.END);
		inValueRouting.put(OTHER, TokenizerState.IN_VALUE);

		// Transitions from the state of IN_QUOTED_VALUE
		Map<Integer, TokenizerState> inQuotedValueRouting = new HashMap<Integer, TokenizerState>();
		inQuotedValueRouting.put(QUOTE, TokenizerState.END_CANDIDATE1);
		inQuotedValueRouting.put(ATEND, TokenizerState.END);
		inQuotedValueRouting.put(OTHER, TokenizerState.IN_QUOTED_VALUE);

		// Transitions from the state of END_CANDIDATE1
		Map<Integer, TokenizerState> endCandidate1Routing = new HashMap<Integer, TokenizerState>();
		endCandidate1Routing.put(QUOTE, TokenizerState.IN_QUOTED_VALUE);
		endCandidate1Routing.put(COMMA, TokenizerState.END);
		endCandidate1Routing.put(ATEND, TokenizerState.END);
		endCandidate1Routing.put(SPACE, TokenizerState.END_CANDIDATE2);
		endCandidate1Routing.put(OTHER, TokenizerState.ERROR);

		// Transitions from the state of END_CANDIDATE2
		Map<Integer, TokenizerState> endCandidate2Routing = new HashMap<Integer, TokenizerState>();
		endCandidate2Routing.put(COMMA, TokenizerState.END);
		endCandidate2Routing.put(ATEND, TokenizerState.END);
		endCandidate2Routing.put(SPACE, TokenizerState.END_CANDIDATE2);
		endCandidate2Routing.put(OTHER, TokenizerState.ERROR);

		Map<TokenizerState, Map<Integer, TokenizerState>> transitions = new HashMap<TokenizerState, Map<Integer, TokenizerState>>();
		transitions.put(TokenizerState.BEGINNING, beginningRouting);
		transitions.put(TokenizerState.IN_VALUE, inValueRouting);
		transitions.put(TokenizerState.IN_QUOTED_VALUE, inQuotedValueRouting);
		transitions.put(TokenizerState.END_CANDIDATE1, endCandidate1Routing);
		transitions.put(TokenizerState.END_CANDIDATE2, endCandidate2Routing);

		return transitions;
	}

	/**
	 * Constructor.
	 */
	public CsvStringTokenizer(String csvString)
	{
		if (csvString == null)
			csvString = "";

		csv = new StringReader(csvString.trim());
	}

	/**
	 * Examine each incoming character, and keep applying transition changes
	 * prescribed in the transition table, until the entire token has been
	 * retrieved, or an error has been detected.
	 * 
	 * @return The next token extracted from the input string.
	 */
	public String nextToken()
		throws IOException, CsvMalformedInputException
	{
		currentState = TokenizerState.BEGINNING;
		nextToken = new StringBuffer();

		// If the reader has reached end of the input, then return null.
		csv.mark(1);
		if (csv.read() == ATEND.intValue())
			return null;

		// Otherwise retrieve the next token.
		csv.reset();
		while (currentState != TokenizerState.END)
		{
			Integer nextChar = new Integer(csv.read());
			Map<Integer, TokenizerState> transitions = transitionTable.get(currentState);

			TokenizerState newState = null;
			if (transitions.containsKey(nextChar))
				newState = transitions.get(nextChar);
			else
				newState = transitions.get(OTHER);

			if (newState == TokenizerState.ERROR)
				throw new CsvMalformedInputException();

			updateCurrentState(newState, nextChar);
		}

		return nextToken.toString().trim();
	}

	/**
	 * Update the current state of the parser to value obtained from the
	 * transition table, based on the current state, and the next input
	 * character.<br>
	 * When applicable, append the new character to the current token.
	 */
	private void updateCurrentState(TokenizerState newState, Integer nextChar)
	{
		if (currentState == TokenizerState.BEGINNING && newState == TokenizerState.IN_VALUE)
			nextToken.append((char) nextChar.intValue());

		else if (currentState == TokenizerState.IN_VALUE && newState == TokenizerState.IN_VALUE)
			nextToken.append((char) nextChar.intValue());

		else if (currentState == TokenizerState.IN_QUOTED_VALUE || currentState == TokenizerState.END_CANDIDATE1)
		{
			if (newState == TokenizerState.IN_QUOTED_VALUE)
				nextToken.append((char) nextChar.intValue());
		}

		currentState = newState;
	}
}
