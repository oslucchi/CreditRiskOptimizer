package sg.edu.nus.mfe.FE5110.utils;

public abstract class QuickSort 
{
	public Pair[] sort(Pair[] inputArray, int last)
	{
		Pair pivot;
		if (last < 1)
			return(inputArray);
		int counterForLess = 0;
		int counterForMore = 0;
		int pivotPos = last / 2;
		pivot = inputArray[pivotPos] ;
		Pair[] lessThanPivotArray = new Pair[last + 1];
		Pair[] greaterThanPivotArray = new Pair[last + 1];

		for (int i = 0; i <= last; i++)
		{
			if (i != pivotPos)
			{
				if (compare(inputArray[i].getKey(), pivot.getKey()) < 0)
				{
					lessThanPivotArray [counterForLess] = inputArray[i];
					counterForLess = counterForLess + 1;
				}
				else 
				{
					greaterThanPivotArray[counterForMore] = inputArray[i];
					counterForMore = counterForMore + 1;
				}
			}
		}
		lessThanPivotArray = sort(lessThanPivotArray, counterForLess - 1);
		greaterThanPivotArray = sort(greaterThanPivotArray, counterForMore - 1);
		return(inputArray);
	}
	
	public abstract int compare(Object first, Object second);
}
