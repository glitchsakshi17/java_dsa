#include<iostream>
#include<string>

using namespace std;

class teacher{

    //properties/attributes
    string name;
    string dept;
    string subject;
    double salary;



    //methods/memeber functions
     void changeDept (string newDept){
        dept = newDept;
     }

};

//object
int main(){

    teacher t1;
    teacher t2; 
    teacher t3;
    teacher t4;
    teacher t5;


    return 0;
}
