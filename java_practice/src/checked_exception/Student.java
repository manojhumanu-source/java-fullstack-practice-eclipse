package checked_exception;



class MarksException extends Exception
{
    String marks;

    MarksException(String marks)
    {
        this.marks = marks;
    }

    public String getMessage()
    {
        return marks;
    }
}

public class Student
{
    static void checkMarks() throws MarksException
    {
        int marks = 25;

        if(marks >= 35)
        {
            System.out.println("Student is passed");
        }
        else
        {
            throw new MarksException("Student is failed");
        }
    }

    public static void main(String[] args)
    {
        try
        {
            checkMarks();
        }
        catch(MarksException e)
        {
            System.out.println(e.getMessage());
        }
    }
}


