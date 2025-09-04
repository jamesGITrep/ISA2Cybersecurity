package MYOWN;

public class Stakeholder{

    protected String name;
    protected String role;

    public Stakeholder(String name, String role)
    {
        this.name = name;
        this.role = role;
    }

    public void monitorActivity()
    {
        System.out.println(role+" "+name+" is currently monitoring System activity");
    }

    public void registerSystemIp(ComputerSystem cs, String ip)
    {
        cs.registerIp(ip);
        System.out.println(role + " "+name+" registered an IP.");
    }







}