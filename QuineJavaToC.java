public class Quine{
        public static void main(String[] args) {
                String java ="public class Quine{%c%cpublic static void main(String[] args) {%c%c%cString java =%c%s%c; %c%c%cString c =%c%s%c;%c%c%cSystem.out.printf(c,10,10,9,34,java,34,10,9,34,c,34,10,9,10);%c%c}%c}";
                String c ="#include <stdio.h>%cint main() { %c%cchar java[]=%c%s%c; %c%cchar c[]=%c%s%c;%c%cprintf(java,10,9,10,9,9,34,java,34,10,9,9,34,c,34,10,9,9,10,9,10);%c}";
                System.out.printf(c,10,10,9,34,java,34,10,9,34,c,34,10,9,10);
        }
}