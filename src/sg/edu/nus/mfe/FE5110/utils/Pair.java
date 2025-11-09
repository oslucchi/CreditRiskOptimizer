package sg.edu.nus.mfe.FE5110.utils;

public class Pair
{
	private Object key;
	private Object value;
	public Pair(Object key, Object value) 
	{ 
		this.key = key; 
		this.value = value; 
	}

	public static boolean same(Object key1, Object key2) 
	{
		return key1 == null ? key2 == null : key1.equals(key2);
	}

	public Object getKey() { 
		return key; 
	}
	
	public Object getValue() {
		return value; 
	}

	public void setKey(Object key) {
		this.key = key; 
	}
	
	public void setSecond(Object value) {
		this.value = value; 
	}
}