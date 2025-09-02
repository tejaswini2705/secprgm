package com.prgm;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class hello{
	
	@GetMapping(value="/hello")
	public String getHell()
	{
		return "hello";
	}
	@GetMapping(value="/fors")
	public String get()
		{   
			String a="h";
			return a;
		}
	
	@GetMapping(value="/getName/{a}")
	public String getThis(@PathVariable String a)
	{
		return "Hello"+a;
	}
	@GetMapping(value="/getMax/{a}/{b}")
	public int getMax(@PathVariable int a,@PathVariable int b)
	{
		if(a>b)
		{
			return a;
		}
		else
		{
			return b;
		}
		
	}
	@GetMapping(value="/getAccess")
	public String getAcc(@RequestParam String userName, @RequestParam String passWord)
	{
		if(userName.equals("Nisha")&&passWord.equals("Nisha123"))
		{
			return "AccessAllowed";
		}
		else
		{
			return "AccessDenied";
		}

	}
	@GetMapping(value="/getChar")
	public String getCh(@RequestParam String a,@RequestParam String b)
	{
		if(a.contains(b))
		{
			return "Contains";
		}
		else
		{
			return "NotContains";
		}
	}
	@GetMapping(value="/getStrings")
	public String getStr(@RequestParam String a,@RequestParam String b)
	{
		if(a.length()!=b.length())
		{
			return "Notequal";
		}
		else
		{
			for(int i=0;i<a.length();i++)
			{
				if(a.charAt(i)==b.charAt(i))
				{
					return "Equal";
				}
				else
				{
					return "notEqual";
				}
			}
			
		}
		return null;
	}
	@GetMapping(value="/getStringEven")
	public List<String> getStrEvn(@RequestParam String[] a)
	{
		ArrayList<String> l=new ArrayList<>();
		for(int i=0;i<a.length;i++)
		{
			if(a[i].length()%2==0)
				{
					l.add(a[i]);
				}	
			
		}
		return l;
		
	}
	
	
	
	}



