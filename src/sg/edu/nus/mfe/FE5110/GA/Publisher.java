package sg.edu.nus.mfe.FE5110.GA;

import java.util.ArrayList;

import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.universe.UDPReceiver;
import sg.edu.nus.mfe.FE5110.universe.UDPPublisher;
import sg.edu.nus.mfe.FE5110.utils.Configuration;

public class Publisher {

	private int injectPopulationSize = 0;
	public byte[][] individualsFromOtherWorlds = null;
	private boolean isSuperWorld = false;
	private int messageLen;
	
	private Configuration conf;
	private UDPReceiver receiver;
	private UDPPublisher publisher;
	
	public Publisher(int numOfObligors) throws CreditRiskOptimizerException
	{
		this.conf = Configuration.getInstance();
		this.injectPopulationSize = (int)(conf.getPopulationSize() * conf.getPercentageInject());
		if (this.injectPopulationSize < conf.getNumberOfWorlds())
			this.injectPopulationSize = conf.getNumberOfWorlds();
		this.isSuperWorld = (conf.getWorldNumber() == 0);
		// numOfObligors will be used as length for the message from other worlds.
		// the first byte will be set to the world sending, so the length is extended by one byte
		// a value of 255 means the entry has been read already
		this.messageLen = numOfObligors + 1;

		individualsFromOtherWorlds = new byte[this.injectPopulationSize][messageLen];
		for(int i = 0; i < this.injectPopulationSize; i++)
		{
			individualsFromOtherWorlds[i][0] = (byte) 0xFF;
		}
		
		receiver = new UDPReceiver(messageLen, this);
		receiver.run();
		publisher = new UDPPublisher(messageLen);
	}
	
	public ArrayList<byte[]> getIndividualsFromOtherWorlds()
	{
		ArrayList<byte[]> retVal = new ArrayList<byte[]>();
		synchronized (individualsFromOtherWorlds) {
			for(int i = 0; i < injectPopulationSize; i++)
			{
				if (individualsFromOtherWorlds[i][0] != (byte) 0xFF)
				{
					byte[] message = new byte[messageLen - 1];
					for(int y = 0; y < messageLen - 1; y++)
						message[y] = individualsFromOtherWorlds[i][y + 1]; 
					retVal.add(message);
				}
				individualsFromOtherWorlds[i][0] = (byte) 0xFF;
			}
		}
		return(retVal);
	}
	
	public void publish(byte[][] problemSpace)
	{
		int howMany = injectPopulationSize;
		if (!isSuperWorld)
		{
			howMany = injectPopulationSize / conf.getNumberOfWorlds();
		}
		for(int i = conf.getPopulationSize() - 1; i > conf.getPopulationSize() - howMany; i--)
		{
			publisher.sendMessage(problemSpace[i]);
		}
	}
	
	public void shutdown()
	{
		receiver.shutDown();
		publisher.shutDown();
	}
}
