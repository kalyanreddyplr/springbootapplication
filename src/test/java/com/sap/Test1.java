package com.sap;

import java.util.HashMap;
import java.util.Map;

public class Test1 {
	
	
	public static void main(String[] args) {
		String sentence="apple banana apple mango mango mango banana apple";
		
		Map<String , Integer> wordCount=new HashMap<>();
		
		
		
		for(String word:sentence.split(" "))
			
		{
			wordCount.put(word,wordCount.getOrDefault(word, 0)+1 );
			
		}
		
		wordCount.forEach((word, count ) ->System.out.println(word +": "+count));
	}

}
