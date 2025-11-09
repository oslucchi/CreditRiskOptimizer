package sg.edu.nus.mfe.FE5110.universe;

import java.io.*; 
import java.net.*; 

import sg.edu.nus.mfe.FE5110.exception.CreditRiskOptimizerException;
import sg.edu.nus.mfe.FE5110.utils.Configuration;

public class UDPPublisher extends Thread { 
	private InetAddress ipAddress;
	private DatagramSocket clientSocket; 
	private int port;
	private boolean isSuperWorld;
	private int messageLen;
	private Configuration conf;

	public UDPPublisher(int messageLen) throws CreditRiskOptimizerException 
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
		
		
		this.isSuperWorld = (conf.getWorldNumber() == 0);
		try
		{
			if (isSuperWorld)
			{
				ipAddress = InetAddress.getByName(conf.getWorldInterconGroupAddr());
				port = conf.getWorldInterconGroupPort();
			}
			else
			{
				ipAddress = InetAddress.getByName(conf.getSuperWorldGroupAddr());
				port = conf.getSuperWorldGroupPort();
			}
		}
		catch (UnknownHostException e) 
		{
			// TODO Auto-generated catch block
		}
		
		this.messageLen = messageLen;
		System.out.println ("Will to connect to " + ipAddress +" via UDP port " + port);
	}
	
	public void sendMessage(byte[] message)
	{
		byte[] sendData = new byte[messageLen]; 
		sendData[0] = (byte) conf.getWorldNumber();
		for(int i = 0; i < messageLen - 1; i++)
		{
			sendData[i + 1] = message[i];
		}
		DatagramPacket sendPacket = 
				new DatagramPacket(sendData, sendData.length, ipAddress, port); 
		try 
		{
			clientSocket.send(sendPacket);
		}
		catch (IOException e)
		{
			// TODO log the exception, do not interrupt process
		} 
	}
	
	public void shutDown()
	{
		clientSocket.close(); 
	} 
}