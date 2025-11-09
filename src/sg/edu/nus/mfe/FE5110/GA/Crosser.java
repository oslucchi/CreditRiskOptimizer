package sg.edu.nus.mfe.FE5110.GA;

import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

import sg.edu.nus.mfe.FE5110.utils.Pair;

public class Crosser {
	private Random randomGen = null;

	public Crosser()
	{
		randomGen = new Random(new Date().getTime());
	}
	
	public ArrayList<byte[]> cross(Pair[] rank, byte[][] problemSpace, int howMany)
	{
		ArrayList<byte[]> retVal = new ArrayList<byte[]>();
		howMany /= 2;
		for(int i = 0; i < howMany; i++)
		{
			byte[] newGene1 = problemSpace[(Integer) rank[rank.length - 1 - randomGen.nextInt(howMany)].getKey()];
			byte[] newGene2 = problemSpace[(Integer) rank[rank.length - 1 - howMany - randomGen.nextInt(rank.length - howMany)].getKey()];
			int crossAt = randomGen.nextInt(newGene1.length);
			for(int y = 0; y < crossAt; y++)
			{
				byte temp = newGene1[y];
				newGene1[y] = newGene2[y];
				newGene2[y] = temp;
			}
			retVal.add(newGene1);
			retVal.add(newGene2);
		}
		return(retVal);
	}

}
