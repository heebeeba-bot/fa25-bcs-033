public class Lab {

    private static int counter=0;
    private final static String ID_PREFIX="LAB-";

    private String id;
    private String uniName;
    private String depName;
    private String secName;
    private String labName;
    private int tComp;
    private int bComp;
    private Date labDate; 

	public Lab()
	{
		this("COMSATS");
	}

	public Lab(String uniName)
	{
		this(uniName,"CS");
	}

	public Lab(String uniName,String depName)
	{
		this(uniName,depName,"C");
	}

	public Lab(String uniName,String depName,String secName)
	{
		this(uniName,depName,secName,"C-0",0,0,new Date(1,1,1));

	}
	public Lab(Lab other)
	{
	this(other.uniName,other.depName,other.secName,other.labName,other.tComp,other.bComp,other.labDate);	
	}

	public Lab(String uniName,String depName,String secName,String labName,int tComp,int bComp,Date labDate)
	{
		this.id=generateId();
		setuniName(uniName);
		setdepName(depName);
		setsecName(secName);
		setlabName(labName);
		settComp(tComp);
		setbComp(bComp);
		this.labDate=new Date(labDate);
	}
	
	private static String generateId() {
        return ID_PREFIX + String.format("%03d", counter++);
    }
	public static int getlabcount()
	{
		return counter;
	}
	
// Booking computers
    public void bookComputers(int count){
        if(bComp + count <= tComp){
            bComp += count;
            System.out.println(count + " computers successfully BOOKED.");
        }
        else{
            System.out.println("Booking failed. Not enough computers available.");
        }
    }
// Cancel booking
    public void cancelBooking(int count){
        if(count <= bComp){
            bComp -= count;
            System.out.println(count + " computers booking CANCELLED.");
        }
        else{
            System.out.println("Cancellation failed.");
        }
    }
public int availableComp()
{
return tComp-bComp;
}
// equals
    public boolean equals(Lab other){
        return this.depName.equals(other.depName) &&
               this.secName.equals(other.secName) &&
               this.labName.equals(other.labName);
    }

//-----------Getters and setters---------------------
	public void setuniName(String uniName)
	{
		this.uniName=uniName;
	} 
	public String getuniName()
	{
		return uniName;
	}

	public void setdepName(String depName)
	{
		this.depName=depName;
	}
	public String getdepName()
	{
		return depName;
	}

	public void setsecName(String secName)
	{
		this.secName=secName;
	} 
	public String getsecName()
	{
		return secName;
	}

	public void setlabName(String labName)
	{
		this.labName=labName;
	} 
	public String getlabName()
	{
		return labName;
	}

	public void settComp(int tComp)
	{
		this.tComp=tComp;
	}
	public int gettComp()
	{
		return tComp;
	}
	
	public void setbComp(int bComp)
	{
		if(bComp<=tComp)
			this.bComp=bComp;
		else
		{	System.out.println("Booked computers can't be more than total computers.");
			this.bComp=0;
		}	

	}
	public int getbComp()
	{
		return bComp;
	}

	public void setlabDate(Date labDate)
	{
        	this.labDate=labDate;
	}
	public Date getlabDate()
	{
        	return labDate;
	}
  
   public String getId() {
        return id;
    }

 public String toString() {
        return "Lab ID: " + getId() + "\nUniversity: " + getuniName() + "\nDepartment: " + getdepName() +
               "\nSection: " + getsecName() + "\nLab Name: " + getlabName() + "\nTotal Computers: " + gettComp() +
               "\nBooked Computers: " + getbComp() + "\nAvailable Computers: " + availableComp() + "\nLab Date: " + labDate +"\n";

}


    }
