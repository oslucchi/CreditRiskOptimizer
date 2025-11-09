package sg.edu.nus.mfe.FE5110.creditriskplus;

public class Sector 
{
	private String name;
	private double mean;
	private double variance;
	private double limitMax;
	private double limitMin;
	private int limitMaxNorm;
	private int limitMinNorm;
	
	public Sector()
	{
		name = "";
		mean = 0;
		variance = 0;
		limitMax = 0;
		limitMin = 0;
		limitMaxNorm = 0;
		limitMinNorm = 0;
	}
	
	public Sector(String name, double mean, double variance, double limitMax, double limitMin)
	{
		this.name = name;
		this.mean = mean;
		this.variance = variance;
		this.limitMax = limitMax;
		this.limitMin = limitMin;
	}
	
	public void normalize(double normalizer)
	{
		limitMaxNorm = new Double(Math.ceil(limitMax / normalizer)).intValue();
		limitMinNorm = new Double(Math.ceil(limitMin / normalizer)).intValue();
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMean() {
		return mean;
	}
	public void setMean(double mean) {
		this.mean = mean;
	}
	public double getVariance() {
		return variance;
	}
	public void setVariance(double variance) {
		this.variance = variance;
	}
	public double getLimitMax() {
		return limitMax;
	}
	public void setLimitMax(double limitMax) {
		this.limitMax = limitMax;
	}
	public double getLimitMin() {
		return limitMin;
	}
	public void setLimitMin(double limitMin) {
		this.limitMin = limitMin;
	}
	public int getLimitMaxNorm() {
		return limitMaxNorm;
	}
	public void setLimitMaxNorm(int limitMaxNorm) {
		this.limitMaxNorm = limitMaxNorm;
	}
	public int getLimitMinNorm() {
		return limitMinNorm;
	}
	public void setLimitMinNorm(int limitMinNorm) {
		this.limitMinNorm = limitMinNorm;
	}
}
