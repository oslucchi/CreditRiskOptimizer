package sg.edu.nus.mfe.FE5110.exception;

public class CreditRiskOptimizerException extends Exception 
{
	private static final long serialVersionUID = 1L;
	
	public static final int ERR_ARRAY_OUT_OF_BOUND = 1;
	public static final int ERR_VALUE_OUT_OF_RANGE = 2;
	public static final int ERR_WRONG_INITIAL_DATASET = 3;
	public static final int ERR_CONF_FILE_OPEN = 3;
	
	private int errorCode = 0;

	public CreditRiskOptimizerException(String errorMsg, int errorCode)
	{
		super(errorMsg);
		this.errorCode = errorCode;
	}
	
	public int getErrorCode()
	{
		return(errorCode);
	}
}
