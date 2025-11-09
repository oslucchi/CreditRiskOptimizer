package sg.edu.nus.mfe.FE5110.GA;

import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

import sg.edu.nus.mfe.FE5110.creditriskplus.Portfolio;
import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.utils.Configuration;
import sg.edu.nus.mfe.FE5110.utils.Pair;

public class Mutator {
	private Configuration conf;
	private Portfolio portfolio = null;
	private Random randomGen = null;

	public Mutator(Portfolio portfolio) throws CreditRiskOptimizerException 
	{
		conf = Configuration.getInstance();
		this.portfolio = portfolio;
		randomGen = new Random(new Date().getTime());
	}
	
	public ArrayList<byte[]> mutate(Pair[] rank, byte[][] problemSpace, int howMany)
	{
		ArrayList<byte[]> retVal = new ArrayList<byte[]>();
		for(int i = rank.length - 1; i > rank.length - howMany; i--)
		{
			byte[] newGene = problemSpace[(Integer) rank[i].getKey()];
			for(int y = 0; y < (int)(newGene.length * conf.getPercentageMutationsPerGene()); y++)
			{
				newGene[randomGen.nextInt((int)(newGene.length))] = 
						(byte) (randomGen.nextInt(1) * portfolio.getObligors().get(y).getExposureNorm()); 
			}
			retVal.add(newGene);
		}
		return(retVal);
	}
}
