package MYOWN;
public class CEO extends Stakeholder{

    public CEO (String name)
    {
        super(name,"CEO");
    }

    public void monitorActivity () 
    {
        System.out.println("CEO "+name+ " is monitoring the Employees and System Admins");
    }

}
