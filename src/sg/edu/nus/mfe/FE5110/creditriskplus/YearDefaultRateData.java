package sg.edu.nus.mfe.FE5110.creditriskplus;

import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;

public class YearDefaultRateData 
{
	// Standard & Poor rating adopted
	// Investment grades
	static final int DEF_RATING_AAA = 0; // AAA: Extremely strong capacity to meet its financial commitments. 
	static final int DEF_RATING_AA_P = 1; // AA+: High quality, with very low credit risk, but susceptible to long-term risks
	static final int DEF_RATING_AA = 2; // AA
	static final int DEF_RATING_AA_M = 3; // AA-
	static final int DEF_RATING_A_P = 4; // A+ Strong capacity to meet its financial commitments but is somewhat more susceptible to the adverse effects  of changes in circumstances and economic conditions than obligors in higher-rated categories.
	static final int DEF_RATING_A = 5; // A
	static final int DEF_RATING_BBB = 6; // BBB: Adequate capacity to meet its financial commitments. Adverse economic conditions can lead to a weakened capacity of the obligor to meet its financial commitments.
	// Non Investment grades
	static final int DEF_RATING_BB = 7; // BB: Less vulnerable in the near term than other lower-rated obligors. It faces major ongoing uncertainties and exposure to adverse business, financial, or economic conditions, which could lead to the obligor's inadequate capacity to meet its financial commitments.
	static final int DEF_RATING_B = 8; // B: More vulnerable than the obligors rated 'BB'. The obligor still has the capacity to meet its financial commitments.
	static final int DEF_RATING_CCC = 9; // CCC: Vulnerable, and dependent upon favorable business, financial, and economic conditions to meet its financial commitments.
	static final int DEF_RATING_CC = 10; // CC: Highly vulnerable.
	static final int DEF_RATING_C = 11; // C: highly vulnerable, perhaps in bankruptcy or in arrears but still continuing to pay out on obligations
	static final int DEF_RATING_D = 12; // D: has defaulted on obligations and S&P believes that it will generally default on most or all obligations

	double[] meanDefProb = {
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0
	};

	double[] varDefProb = {
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0,
			0
	};
	
	double getMeanDefProb(int i) throws CreditRiskOptimizerException
	{
		if ((i < 0) || (i > DEF_RATING_D))
		{
			throw new CreditRiskOptimizerException("Array out of bound", CreditRiskOptimizerException.ERR_ARRAY_OUT_OF_BOUND);
		}
		return meanDefProb[i];
	}
	
	double getVarDefProb(int i) throws CreditRiskOptimizerException
	{
		if ((i < 0) || (i > DEF_RATING_D))
		{
			throw new CreditRiskOptimizerException("Array out of bound", CreditRiskOptimizerException.ERR_ARRAY_OUT_OF_BOUND);
		}
		return varDefProb[i];
	}
}
