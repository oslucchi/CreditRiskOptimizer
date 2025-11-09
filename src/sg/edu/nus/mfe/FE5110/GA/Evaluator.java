package sg.edu.nus.mfe.FE5110.GA;

import sg.edu.nus.mfe.FE5110.creditriskplus.Portfolio;
import sg.edu.nus.mfe.FE5110.utils.Pair;
import sg.edu.nus.mfe.FE5110.utils.QuickSort;

public class Evaluator {
	private double capitaAtRisk = 0;
	
	private QuickSort sorter = new QuickSort() {
		
		@Override
		public int compare(Object first, Object second) {
			if((Double) first - (Double) second < 0)
				return(-1);
			else if((Double) first - (Double) second > 0)
				return(1);
			else
				return(0);
		}
	};
	
	public Evaluator()
	{
		return;
	}
	
	public Pair[] eval(Portfolio pt, byte[][] population)
	{
		Pair[] rank = new Pair[population.length];
		
		for(int i = 0; i < pt.getPtDefProbFFT().length; i++)
		{
			rank[i] = new Pair(i, pt.getPtDefProbFFT()[i].getReal() * pt.getObligors().get(i).getExposureNorm());
			capitaAtRisk += (Double) rank[i].getValue();
		}
		rank = sorter.sort(rank, rank.length);
		
		return(rank);
	}
	
	public double getCapitalAtRisk()
	{
		return(capitaAtRisk);
	}
}
