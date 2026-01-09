package JAVA8;

import java.util.Arrays;
import java.util.List;

public class StreamExample {
 public static void main(String[] args) {
	 
	 List<String>names=Arrays.asList("Rutik","sham","Ram","Rohit","Om","Raju","8Bunty","Raj","Hemraj");
	 
	 names.stream()    //create stream
	 .filter(name-> name.startsWith("R"))  
	 .forEach(System.out::println); //print each
	 
	

	}

}
