package sg.edu.nus.mfe.FE5110.creditriskplus;

import org.apache.commons.math3.complex.Complex;
import org.apache.commons.math3.transform.DftNormalization;
import org.apache.commons.math3.transform.FastFourierTransformer;
import org.apache.commons.math3.transform.TransformType;

public class Obligor 
{
	private String name;
	private double exposure;
	private int exposureNorm;
	private double probOfDefault;
	private double[] defProbVec;
	private double[] sectorWeigths;
	private Complex[] defProbVecFFT;
	
	public Obligor()
	{
		return;
	}
	
	public Obligor(String name, double exposure, double probOfDefault, double[] sectorWeigths)
	{
		this.name = name;
		this.exposure = exposure;
		this.probOfDefault = probOfDefault;
		this.sectorWeigths = sectorWeigths.clone();
	}

	public void applyFFT()
	{
		FastFourierTransformer fft = new FastFourierTransformer(DftNormalization.STANDARD);
		defProbVecFFT = fft.transform(defProbVec, TransformType.FORWARD);
	}
	
//	public void sortSectors()
//	{
//		if (sectors != null)
//		{
//			for(int i = 0; i < sectors.length - 1; i++)
//			{
//				for(int y = 0; y < sectors.length; y++)
//				{
//					if (sectors[i].getWeigth() < sectors[y].getWeigth())
//					{
//						Sector dummy = sectors[y];
//						sectors[y] = sectors[i];
//						sectors[i] = dummy;
//					}
//				}
//			}
//		}
//	}
	
	public double getExposure() {
		return exposure;
	}

	public void setExposure(double exposure) {
		this.exposure = exposure;
	}

	public int getExposureNorm() {
		return exposureNorm;
	}

	public void setExposureNorm(int exposureNorm) {
		this.exposureNorm = exposureNorm;
	}

	public double getProbOfDefault() {
		return probOfDefault;
	}

	public void setProbOfDefault(double probOfDefault) {
		this.probOfDefault = probOfDefault;
	}

	public double[] getDefProbVec() {
		return defProbVec;
	}

	public void setDefProbVec(double[] defProbArray) {
		this.defProbVec = defProbArray;
	}

	public Complex[] getDefProbVecFFT() 
	{
		return defProbVecFFT;
	}

//	public Sector[] getSectors() {
//		return sectors;
//	}
//
//	public void setSectors(Sector[] sectors) {
//		this.sectors = sectors;
//	}
//

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}

	public double[] getSectorWeigths() {
		return sectorWeigths;
	}

	public void setSectorWeigths(double[] sectorWeigths) {
		this.sectorWeigths = sectorWeigths;
	}
}
