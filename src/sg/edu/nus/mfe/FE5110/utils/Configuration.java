package sg.edu.nus.mfe.FE5110.utils;

import java.io.File;
import java.io.IOException;

import org.ini4j.Ini;

import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;

public class Configuration {
	private boolean interconnectedUniverse = false;
	private int numberOfWorlds = 0;
	private String worldInterconGroupAddr = "";
	private int worldInterconGroupPort = 0;
	private String superWorldGroupAddr = "";
	private int superWorldGroupPort = 0;
	private int msgWaitTime = 0;
	private int worldNumber = 0;
	private int maxSectorsPerObligor = 5;
	private double percentageMutationsPerGene = 0.2; //
	// Each cycle promotes best fitting, mutated, crossed and newly generated items
	// sum of the percentages below show always sum to 1. By default, the newly generated ratio
	// will be the complement to 1 of the first 3 percentages below
	private double percentageMutate = 0.4; // how many genes to mutate over the entire population
	private double percentageCross = 0.2; // how many gene to cross among population
	private double percentagePromote = 0.1; // how many genes to promote straight
	private double percentageGenerateNew = 0.1; // how many new genes (over population size) to generate at each cycle 
	private double percentageInject = 0.1; // how many new genes to inject from other worlds 

	private int populationSize;
	private int resultStable;
	private double resultStableDelta;
	
	private static Configuration instance = null;
	
	private Configuration() throws CreditRiskOptimizerException
	{
		Ini ini = null;
		try
		{
			ini = new Ini(new File("Data/creditRiskOptimizer.ini"));
		}
		catch (IOException e)
		{
			throw new CreditRiskOptimizerException("Unable to open conf file", 
					CreditRiskOptimizerException.ERR_CONF_FILE_OPEN);
		}

		worldNumber = Integer.parseInt(ini.get("General", "worldNumber"));
		resultStable = Integer.parseInt(ini.get("General", "resultStable"));
		maxSectorsPerObligor = Integer.parseInt(ini.get("General", "maxSectorsPerObligor"));
		resultStableDelta = Double.parseDouble(ini.get("GA Parms", "resultStableDelta"));
		interconnectedUniverse = Boolean.parseBoolean(ini.get("General", "interconnectedUniverse"));
		
		percentageMutationsPerGene = Double.parseDouble(ini.get("GA Parms", "percentageMutationsPerGene"));
		if ((percentageMutationsPerGene > 1) || (percentageMutationsPerGene < 0))
			throw new CreditRiskOptimizerException("Percentage mutation has to be between 0 and 1",
					CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		percentageMutate = Double.parseDouble(ini.get("GA Parms", "percentageMutate"));
		if ((percentageMutate > 1) || (percentageMutate < 0))
			throw new CreditRiskOptimizerException("Percentage to mutate has to be between 0 and 1",
				CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		percentageCross = Double.parseDouble(ini.get("GA Parms", "percentageCross"));
		if ((percentageCross > 1) || (percentageCross < 0))
			throw new CreditRiskOptimizerException("Percentage to cross has to be between 0 and 1",
				CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		percentagePromote = Double.parseDouble(ini.get("GA Parms", "percentagePromote"));
		if ((percentagePromote > 1) || (percentagePromote < 0))
			throw new CreditRiskOptimizerException("Percentage to promote has to be between 0 and 1",
				CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		percentageGenerateNew = Double.parseDouble(ini.get("GA Parms", "percentageGenerateNew"));
		if ((percentageGenerateNew > 1) || (percentageGenerateNew < 0))
			throw new CreditRiskOptimizerException("Percentage to generate new has to be between 0 and 1",
				CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		percentageInject = Double.parseDouble(ini.get("GA Parms", "percentageInject"));
		if ((percentageInject > 1) || (percentageInject < 0))
			throw new CreditRiskOptimizerException("Percentage to inject has to be between 0 and 1",
				CreditRiskOptimizerException.ERR_VALUE_OUT_OF_RANGE);
		
		populationSize = Integer.parseInt(ini.get("GA Parms", "populationSize"));;
		if (populationSize < 10)
			populationSize = 10;

		if (!interconnectedUniverse)
		{
			// No extraworld injection, new genes should all be generated newly
			percentageGenerateNew += percentageInject;
			percentageInject = 0;
		}

		if (percentageCross + percentageGenerateNew + percentageInject +
				percentageMutate + percentagePromote != 1.0)
		{
			throw new CreditRiskOptimizerException("Percentages for population update do not sum to one",
					CreditRiskOptimizerException.ERR_WRONG_INITIAL_DATASET);
		}

		if (interconnectedUniverse)
		{
			numberOfWorlds = Integer.parseInt(ini.get("universe", "numberOfWorlds"));
			worldInterconGroupAddr = ini.get("universe", "worldInterconGroupAddr");
			worldInterconGroupPort = Integer.parseInt(ini.get("universe", "worldInterconGroupPort"));
			superWorldGroupAddr = ini.get("universe", "superWorldGroupAddr");
			superWorldGroupPort = Integer.parseInt(ini.get("universe", "superWorldGroupPort"));
			msgWaitTime = Integer.parseInt(ini.get("universe", "msgWaitTime"));;
		}
	}
	
	public static Configuration getInstance() throws CreditRiskOptimizerException
	{
		synchronized (instance) 
		{
			if (instance == null)
			{
				instance = new Configuration();
			}
		}
		return(instance);
	}
	
	public boolean isInterconnectedUniverse() {
		return interconnectedUniverse;
	}

	public String getWorldInterconGroupAddr() {
		return worldInterconGroupAddr;
	}

	public int getWorldInterconGroupPort() {
		return worldInterconGroupPort;
	}

	public String getSuperWorldGroupAddr() {
		return superWorldGroupAddr;
	}

	public int getSuperWorldGroupPort() {
		return superWorldGroupPort;
	}

	public int getNumberOfWorlds() {
		return numberOfWorlds;
	}

	public int getMsgWaitTime() {
		return msgWaitTime;
	}

	public int getWorldNumber() {
		return worldNumber;
	}

	public double getPercentageMutationsPerGene() {
		return percentageMutationsPerGene;
	}

	public double getPercentageMutate() {
		return percentageMutate;
	}

	public double getPercentageCross() {
		return percentageCross;
	}

	public double getPercentagePromote() {
		return percentagePromote;
	}

	public double getPercentageGenerateNew() {
		return percentageGenerateNew;
	}

	public double getPercentageInject() {
		return percentageInject;
	}

	public int getPopulationSize() {
		return populationSize;
	}

	public int getResultStable() {
		return resultStable;
	}

	public double getResultStableDelta() {
		return resultStableDelta;
	}

	public int getMaxSectorsPerObligor() {
		return maxSectorsPerObligor;
	}	

}
