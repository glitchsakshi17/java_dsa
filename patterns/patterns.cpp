/*draw a patter like this

where n=4

****
****
****
****
*/

#include<iostream>
using namespace std;

int main(){
    int n=4;
    int i,j;

    for ( i = 1; i <= n; i++)
    { char ch='A';
        for ( j = 1; j <= n; j++)
        {
           cout<< ch ;
           ch++;
        }
       cout<< endl;
    }
    
}