package string_practice;

public class  replaceall1
{
	public static void main(String[] args) 
	{
		String s="hello  hi   hi";
		System.out.println(s.replaceAll("  +"," "));
		String a="he234llo";
		System.out.println(a.replaceAll("[0-9]",""));
		String b="he1234llo";
		System.out.println(b.replaceAll("[a-z A-Z]",""));
		String c="hello234332";
		System.out.println(c.replaceAll("[^0-9]",""));
		String d="hjsskj5766";
		System.out.println(d.replaceAll("[^a-z]",""));
		String e="uhuhuh%$#";
		System.out.println(e.replaceAll("[^a-z 0-9]",""));
		String f="aediohukk";
		System.out.println(f.replaceAll("[aeiouAEIOU]","*"));
		String g="hudjeijd85539";
		System.out.println(g.replaceAll("[0-9]","#"));
		String h="hello    good   morning";
		System.out.println(h.replaceAll("  +"," "));
		String i="dkedoedeoADRDRR89898";
		System.out.println(i.replaceAll("[^a-z0-9]",""));
		String j="jijjddTDTTFFTT787";
		System.out.println(j.replaceAll("[^A-Z0-9]",""));
		String k="xussu7$%%^";
		System.out.println(k.replaceAll("[a-z0-9A-Z]",""));
		String l="djnde666#$@72#$$hh";
		System.out.println(l.replaceAll("[^a-z0-9]"," "));
		String m="ndsjdjdjjks";
		System.out.println(m.replaceAll("","").length());
		  // remove all vowels from string
        String n = "manoj h @1207#";
        System.out.println(n);
        System.out.println(n.replaceAll("[aeiouAEIOU]", ""));

        // remove all consonants
        System.out.println(n);
        System.out.println(n.replaceAll("[^aeiouAEIOU]", ""));

        // replace all white spaces with underscore
        System.out.println(n);
        System.out.println(n.replaceAll(" ", "_"));

        // extract only uppercase letters
        System.out.println(n);
        System.out.println(n.replaceAll("[^A-Z]", ""));

        // extract only lowercase letters
        System.out.println(n);
        System.out.println(n.replaceAll("[^a-z]", ""));

        // check whether string contains only digits
        String s1 = "1223445567890";

        if (s1.matches("[0-9]+"))
            System.out.println("String contains only digits");
        else
            System.out.println("String contains letters or special characters along with digits");

        // check whether string contains only alphabets
        String s2 = "JavaHtmlCSSJavascript";

        if (s2.matches("[A-Za-z]+"))
            System.out.println("String contains only alphabets");
        else
            System.out.println("String contains digits and special characters along with alphabets");

        // check whether string is alphanumeric
        String s3 = "manoj1207";

        if (s3.matches("[A-Za-z0-9]+"))
            System.out.println("String is alphanumeric");
        else
            System.out.println("String is not alphanumeric");

        // remove all characters except vowels
        String s4 = "hi hello How are you";
        System.out.println(s4);
        System.out.println(s4.replaceAll("[^aeiouAEIOU]", ""));

        // replace all characters except alphabets and digits with @
        String s5 = "manoj #$%1234";
        System.out.println(s5);
        System.out.println(s5.replaceAll("[^A-Za-z0-9]", "@"));

        // count the number of special characters
        String s6 = "manoj#$%1234";
        System.out.println(s6);
        System.out.println(s6.replaceAll("[A-Za-z0-9]", "").length());

        // count the number of alphabets
        String s7 = "manoj #$%1234";
        System.out.println(s7);
        System.out.println(s7.replaceAll("[^A-Za-z]", "").length());

        // count the number of uppercase letters
        String s8 = "JSpiders Rajajinagar";
        System.out.println(s8);
        System.out.println(s8.replaceAll("[^A-Z]", "").length());

        // count the number of lowercase letters
        String s9 = "JSpiders Rajajinagar";
        System.out.println(s9);
        System.out.println(s9.replaceAll("[^a-z]", "").length());

        // remove all occurrences of specific word
        String s10 = "hi helo hi how are you hi bye hello byee bye";
        System.out.println(s10);
        System.out.println(s10.replaceAll("hi", ""));
	}
}
