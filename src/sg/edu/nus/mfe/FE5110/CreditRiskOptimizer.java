package sg.edu.nus.mfe.FE5110;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import sg.edu.nus.mfe.FE5110.GA.Solver;
import sg.edu.nus.mfe.FE5110.creditriskplus.Obligor;
import sg.edu.nus.mfe.FE5110.creditriskplus.Portfolio;
import sg.edu.nus.mfe.FE5110.creditriskplus.Sector;
import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.utils.Configuration;

import au.com.bytecode.opencsv.CSVReader;

public class CreditRiskOptimizer {

	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
		CSVReader reader = null;
		try
		{
			reader = new CSVReader(new FileReader(args[1]));
		}
		catch (FileNotFoundException e) 
		{
		}

		Configuration conf = null;
		try 
		{
			conf = Configuration.getInstance();
		}
		catch (CreditRiskOptimizerException e1) 
		{
		}
		
		String[] nextLine = null;
		Portfolio portfolio = new Portfolio();
		try 
		{
			// first 2 lines are headers for Sectors
			// skip them
			reader.readNext();
			reader.readNext();
			while(((nextLine = reader.readNext()) != null) && (nextLine[0].compareTo("Obligors") != 0))
			{
				if (nextLine[0].compareTo("") == 0)
					continue;
				portfolio.addSector(new Sector(nextLine[0], Double.parseDouble(nextLine[1]), Double.parseDouble(nextLine[2]),
											   Double.parseDouble(nextLine[3]), Double.parseDouble(nextLine[4])));
			}
			
			// found Obligors header, skip next headers line 
			reader.readNext();
			double[] sectorsWeight = new double[conf.getMaxSectorsPerObligor()];
			while(((nextLine = reader.readNext()) != null) && (nextLine[0].compareTo("") != 0))
			{
				for(int i = 3; i < conf.getMaxSectorsPerObligor() + 3; i++)
				{
					sectorsWeight[i - 3] = 0;
					if (i < nextLine.length)
					{
						sectorsWeight[i - 3] = Double.parseDouble(nextLine[i]);
					}
				}
				portfolio.addObligor(
						new Obligor(nextLine[0], Double.parseDouble(nextLine[1]), Double.parseDouble(nextLine[2]), sectorsWeight));
			}
		}
		catch (IOException e)
		{
		}
		
		portfolio.normalizeExposures();
		try 
		{
			Solver solver = new Solver(portfolio, conf.getWorldNumber() == 0);
			solver.init();
			solver.run();
		}
		catch (CreditRiskOptimizerException e) 
		{
		}
	}

}
