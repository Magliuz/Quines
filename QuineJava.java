public class Quine{
	public static void main(String[] args){
		String s = "public class Quine{%3$c%4$cpublic static void main(String[] args){%3$c%4$c%4$cString s = %c%s%1$c;%3$c%4$c%4$cSystem.out.printf(s,34,s,10,9);%3$c%4$c}%3$c}";
		System.out.printf(s,34,s,10,9);
	}
}