// imagin and write code where we want to return a String;
import java.util.*;
class Demo{
	public static void main(String[]args){
		String       str = "Siddhart is boy and gay";
		StringBuffer ret  =  new StringBuffer();
		int i=0;
		ArrayList<StringBuffer> al = new ArrayList<>();
		while(i<str.length()){
		StringBuffer ns  =  new StringBuffer();
			while(i<str.length()&&str.charAt(i)!=' '){
				ns.append(str.charAt(i));
				i++;
			}
		al.add(ns);
		i++;
		}
		for(int p=al.size()-1;p>=0;p--){
			ret.append(al.get(p));
			ret.append(" ");
		}
		for(int s=0;s<ret.length();s++){
			System.out.print(ret.charAt(s));
		}
	
		
		
	
	}
}