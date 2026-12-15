package checked_exception;


	class AgeException extends Exception
	{
	    String age;

	    AgeException(String age)
	    {
	        this.age = age;
	    }

	    public String getMessage()
	    {
	        return age;
	    }
	}

	public class Age
	{
	    static void checkAge() throws AgeException
	    {
	        int age = 16;

	        if(age >= 18)
	        {
	            System.out.println("Eligible to vote");
	        }
	        else
	        {
	            throw new AgeException("Not eligible to vote");
	        }
	    }

	    public static void main(String[] args)
	    {
	        try
	        {
	            checkAge();
	        }
	        catch(AgeException e)
	        {
	            System.out.println(e.getMessage());
	        }
	    }
	}

