package MYOWN;
public class SystemAdmin extends Stakeholder{

    public SystemAdmin(String name)
    {
        super(name,"System Administrator");

    }

    public void monitorActivity()
    {
        System.out.println("System Administrator "+name+" is monitoring employee activity.");
    }


}