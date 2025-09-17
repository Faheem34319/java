class bankaccount
{
    static double interestrate=10;
    long accno;
    double bal;
    bankaccount(long accno,double bal)
    {
        this.accno=accno;
        this.bal=bal;

    }
    static void changeinterest(double newint)
    {
        interestrate=newint;

    }
    void calculate()
    {
       double interest=bal/100+interestrate;
    }
    void display()
    {
        System.out.println("account number  is :"+accno+" \n interest is: "+(bal/100+interestrate));
    }
}
public class study
{
    public static void main(String[]args)
    {
        bankaccount b1=new bankaccount(1000,1000);
        b1.changeinterest(12);
        b1.calculate();
        b1.display();
        bankaccount b2=new bankaccount(2000,100);
        b2.changeinterest(12);
        b2.calculate();
        b2.display();
        bankaccount b3=new bankaccount(3000,100220);
        b3.changeinterest(12);
        b3.calculate();
        b3.display();
    }
}