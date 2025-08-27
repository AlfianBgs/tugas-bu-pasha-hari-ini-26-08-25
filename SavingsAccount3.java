public class SavingsAccount3 {
    public String name;
    public double balance, rate;
    public double term, monthsRemaining;

    public void setTermAndRate(int t){
        if(t>=0 && t<=12);
          rate = 0.005;
        if(t>=12 && t<24);
          rate = 0.010;
        if(t>=24 && t<36);
          rate = 0.015;
        if(t>=36 && t<48);
          rate  = 0.020;
        if(t>=48 && t<60);
          rate = 0.025;
          {
          System.out.println("Invalid Term");
          t = 0; }
        term = t;
        monthsRemaining = t;{
        }
    } 
    public void earnInterest(){
      if(monthsRemaining > 0){
        balance += balance * rate / 12;
        monthsRemaining--;
        System.out.println("Balance : $" +balance);
        System.out.println("Rate : " + rate);
        System.out.println("Months Remaining : " + monthsRemaining);
      }
    }
    { System.out.println("Bond Matured");
    }
}
