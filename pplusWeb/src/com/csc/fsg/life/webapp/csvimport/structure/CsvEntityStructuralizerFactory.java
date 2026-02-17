package com.csc.fsg.life.webapp.csvimport.structure;

import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvEntityStructuralizerFactory
{
	/**
	 * A factory method used to create and return an array of all available
	 * classes implementing the interface <em>CsvEntityStructuralizer</em>.
	 */
	public static CsvEntityStructuralizer[] getStructuralizerChain()
	{
		CsvEntityStructuralizer[] chain = new CsvEntityStructuralizer[2];

		// An instance of every supported type of structuralizer must be created
		// here and added to chain.
		chain[0] = new CsvAgentPersonalStructuralizer();
		chain[1] = new CsvAgentCommissionStructuralizer();

		return chain;
	}
}
