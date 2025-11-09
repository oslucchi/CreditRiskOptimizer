package sg.edu.nus.mfe.FE5110.GA;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;


import sg.edu.nus.mfe.FE5110.creditriskplus.Obligor;
import sg.edu.nus.mfe.FE5110.creditriskplus.Portfolio;
import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.utils.Configuration;
import sg.edu.nus.mfe.FE5110.utils.Pair;

public class Solver {
	private Portfolio portfolio;
	private byte[][] problemSpace = null;
	private Random randomGen;
	private boolean shutdownRequest = false;
	private Configuration conf = null;
	private double previousEvaluation = 0;
	private int stableCounter = 0;
	private int populationSize = 0;
	private boolean isStable = false;
	
	public Solver(Portfolio pt, boolean superWorld) throws CreditRiskOptimizerException 
	{
		portfolio = pt;
		conf = Configuration.getInstance();
	}

	public void shutdown()
	{
		shutdownRequest = true;
	}
	
	public void init() throws CreditRiskOptimizerException
	{
		randomGen = new Random(new Date().getTime());
		for(int i = 0; i < populationSize; i++)
		{
			problemSpace[i] = new byte[portfolio.getObligors().size()];
			for(int y = 0; y < portfolio.getObligors().size(); y++)
			{
				// An obligor is either part of the optimised portfolio or not
				// the correspondent chromosome then should be either 0 or the exposure normalised band
				problemSpace[i][y] = (byte) (randomGen.nextInt(1) * portfolio.getObligors().get(y).getExposureNorm()); 
			}
		}		
	}
	
	public void run() throws CreditRiskOptimizerException
	{
		Evaluator evaluator = new Evaluator();
		Mutator mutator = new Mutator(portfolio);
		Crosser crosser = new Crosser();
		Publisher publisher = new Publisher(portfolio.getObligors().size());
		Pair[] populationRank = new Pair[populationSize];
		ArrayList<byte[]> newIndividuals = null;
		SimpleDateFormat formatter = new SimpleDateFormat("hh:MM:ss:ccc");
		
		while(!shutdownRequest)
		{
			populationRank = evaluator.eval(portfolio, problemSpace);
			if (Math.abs(previousEvaluation - evaluator.getCapitalAtRisk()) < conf.getResultStableDelta())
			{
				previousEvaluation = evaluator.getCapitalAtRisk();
				if (stableCounter++ > conf.getResultStable())
				{
					if (!isStable)
					{
						System.out.println(formatter.format(new Date()) + ": Problem is stable. Optimal portfolio is:");
						for(int i = 0; i < portfolio.getObligors().size(); i++)
						{
							Obligor o = portfolio.getObligors().get(i);
							System.out.println(
								"Obligor: " + o.getName() + 
								" optimal exposure: " + o.getExposure() * (Double) populationRank[i].getValue());
						}
						isStable = true;
					}
				}
			}
			else
			{
				isStable = false;
				stableCounter = 0;
			}
			publisher.publish(problemSpace);
			newIndividuals = new ArrayList<byte[]>(); 
			newIndividuals.addAll(publisher.getIndividualsFromOtherWorlds());
			int howManyToGenerate = (int)(populationSize * (conf.getPercentageInject() + conf.getPercentageGenerateNew()));
			for(int i = 0; i < howManyToGenerate - newIndividuals.size(); i++)
			{
				byte[] newGene = new byte[portfolio.getObligors().size()];
				for(int y = 0; y < portfolio.getObligors().size(); y++)
				{
					newGene[y] = (byte) (randomGen.nextInt(1) * portfolio.getObligors().get(y).getExposureNorm());
				}
				newIndividuals.add(newGene);
			}
			newIndividuals.addAll(mutator.mutate(populationRank, problemSpace, (int)(populationSize * conf.getPercentageMutate())));
			newIndividuals.addAll(crosser.cross(populationRank, problemSpace, (int)(populationSize * conf.getPercentageCross())));
		}
		publisher.shutdown();
	}
}
