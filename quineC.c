#include <stdio.h>
#include <stdlib.h>
#include <string.h>
int main(int argc, char *argv[]) {char s[170]="#include <stdio.h>%c#include <stdlib.h>%c#include <string.h>%cint main(int argc, char *argv[]) {char s[170]=%c%s%c;printf(s,10,10,10,34,s,34,10);}%c";printf(s,10,10,10,34,s,34,10);}
