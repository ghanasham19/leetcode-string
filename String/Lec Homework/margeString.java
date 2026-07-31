class Demo{
	public static void main(String[]args){
		String s1="ABC";
		String s2="XYZ";
		StringBuffer ns=new StringBuffer();
		for(int i=0;i<s1.length();i++){
			ns.append(s1.charAt(i));
			ns.append(s2.charAt(i));
		}
		System.out.println(ns);
	}
}