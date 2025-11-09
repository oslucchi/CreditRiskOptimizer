package sg.edu.nus.mfe.FE5110.universe;

import java.io.*; 
import java.net.*; 

import sg.edu.nus.mfe.FE5110.GA.Publisher;
import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.utils.Configuration;

public class UDPReceiver extends Thread { 
	private InetAddress ipAddress;
	private DatagramSocket clientSocket; 
	private int port;
	private boolean isSuperWorld;
	private boolean shutdownRequest = false;
	private int messageLen;
	private int numberOfMessagesPerWorld;
	private Configuration conf;
	private Publisher publisher;

	public UDPReceiver(int messageLen, Publisher publisher) throws CreditRiskOptimizerException 
	{ 
		conf = Configuration.getInstance();
		
		try 
		{
			clientSocket = new DatagramSocket();
		}
		catch (SocketException e1) 
		{
			// TODO Auto-generated catch block
		} 
		
		numberOfMessagesPerWorld = (int) (conf.getPopulationSize() * conf.getPercentageInject() / conf.getNumberOfWorlds());
		if (numberOfMessagesPerWorld == 0)
			numberOfMessagesPerWorld = 1;
		
		this.isSuperWorld = (conf.getWorldNumber() == 0);
		try
		{
			if (isSuperWorld)
			{
				ipAddress = InetAddress.getByName(conf.getSuperWorldGroupAddr());
				port = conf.getSuperWorldGroupPort();
			}
			else
			{
				ipAddress = InetAddress.getByName(conf.getWorldInterconGroupAddr());
				port = conf.getWorldInterconGroupPort();
			}
		}
		catch (UnknownHostException e) 
		{
			// TODO Auto-generated catch block
		}

		this.publisher = publisher;
		this.messageLen = messageLen;
		System.out.println ("Will to connect to " + ipAddress +" via UDP port " + port);
	}
	
	public byte[] receiveMessage()
	{
		byte[] receiveData = new byte[messageLen]; 
		receiveData[0] = (byte) 0xFF;
		DatagramPacket receivePacket = 
				new DatagramPacket(receiveData, receiveData.length); 
		try 
		{
			clientSocket.setSoTimeout(conf.getMsgWaitTime());
		}
		catch (SocketException e) 
		{
			// TODO log the exception, do not interrupt process
		}

		try 
		{
			clientSocket.receive(receivePacket); 
//			InetAddress returnIPAddress = receivePacket.getAddress();
//			int port = receivePacket.getPort();
//			System.out.println ("From server at: " + returnIPAddress + 
//					":" + port);
//			System.out.println("Message: " + modifiedSentence); 

		}
		catch (SocketTimeoutException ste)
		{
			System.out.println ("Timeout Occurred: Packet assumed lost");
			return(receiveData);
		} 
		catch (IOException e) 
		{
			// TODO log the exception, do not interrupt process
		}
		return(receivePacket.getData());
	}

	public void run()
	{
		byte[] migrantGene;
		int index = 0;
		while(!shutdownRequest)
		{
			migrantGene = receiveMessage();
			if (migrantGene[0] != 0xFF)
			{
				// we just welcomed a migrant gene from other worlds
				if (isSuperWorld)
				{
					index = numberOfMessagesPerWorld * (int) migrantGene[0];
					synchronized (publisher.individualsFromOtherWorlds) 
					{
						int writeAt = index;
						for(; (publisher.individualsFromOtherWorlds[writeAt][0]) != 0xFF && 
							  (writeAt - index < numberOfMessagesPerWorld); writeAt++)
							;
						if (writeAt - index < numberOfMessagesPerWorld)
						{
							for(int i = 0; i < messageLen; i++)
							{
								publisher.individualsFromOtherWorlds[writeAt][i] = migrantGene[i];
							}
						}
					}
				}
				else
				{
					if (index > publisher.individualsFromOtherWorlds.length)
					{
						index = 0;
					}
					synchronized (publisher.individualsFromOtherWorlds) 
					{
						for(int i = 0; i < messageLen; i++)
						{
							publisher.individualsFromOtherWorlds[index][i] = migrantGene[i];
						}
					}
				}
			}
		}
		clientSocket.close(); 
	}
	
	public void shutDown()
	{
		shutdownRequest = true;
	} 
} 

// join a Multicast group and send the group salutations
// ...
//String msg = "Hello";
//InetAddress group = InetAddress.getByName(groupAddress);
//MulticastSocket s = new MulticastSocket(port);
//s.joinGroup(group);
//DatagramPacket hi = new DatagramPacket(msg.getBytes(), msg.length(),
//                            group, port);
//s.send(hi);
//// get their responses!
//byte[] buf = new byte[1000];
//DatagramPacket recv = new DatagramPacket(buf, buf.length);
//s.receive(recv);
//// ...
//// OK, I'm done talking - leave the group...
//s.leaveGroup(group);
