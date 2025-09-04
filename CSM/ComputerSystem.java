package MYOWN;
public class ComputerSystem
{
    private String systemName;
    private String ipAddress;
    protected String systemType;

    public ComputerSystem()
    {
        this.systemName = "Not known";
        this.ipAddress = "0.0.0.0";
        this.systemType = "Regular";

    }

    public ComputerSystem(String systemName, String ipAddress,String systemType)
    {
        this.systemName = systemName;
        this.ipAddress = ipAddress;
        this.systemType = systemType;
    }

    public String getSystemName()
    {
        return systemName;
    }

    public void setSystemNAme(String systemName)
    {
        this.systemName = systemName;
    }

    public String getIpAddress()
    {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }
    
    public void registerIp(String ipAddress)
    {
    	this.ipAddress = ipAddress;
    	System.out.println("IP Registered: "+ipAddress);
    }
    
    
    
    public void registerIp(String ipAddress, String systemName )
    {
        this.ipAddress = ipAddress;
        this.systemName = systemName;
        System.out.println("New IP Address has been registered for "+systemName+" with the address being "+ipAddress);

    }

    public void displaySystem()
    {
        System.out.println("System Name is: "+systemName+", IP Address is: "+ipAddress+", System Type is: "+systemType);
    }


}