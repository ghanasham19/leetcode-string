class Demo{
	public static void main(String[]args){
		String s="a_bc_def_ghij";
//bro string is immutable bro, you cannot directly change any charector in string what the fuck bro what the fuck iam thinking i dont even know this shit bro
		int i=0;
		int j=s.length()-1;
		while(i<j){
			if(s.charAt(i)=='_'){
				i++;
				continue;	
			}	
			if(s.charAt(j)=='_'){
				j--;
				continue;
			}
			char temp=s.charAt(i);
			s.charAt(i)=s.charAt(j);
			s.charAt(j)=temp;
			
		}
	}
}