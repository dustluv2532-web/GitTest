//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
class Calculator
{
    // +, -, *, /
    public int Plus(int a, int b)
    {
        return a + b;
    }

    public int Minus(int a, int b)
    {
        return a - b;
    }

    public int Multiple(int a, int b)
    {
        return a*b;
    }

    public double Divide(int a, int b)
    {
        return (double)a /b;        //실수/정수 ---> 정수
    }

}

public class Main {

    public static void main(String[] args)
    {
        Calculator myCal = new Calculator();

        int a = 5, b = 7;

        System.out.println(myCal.Plus(a,b));
        System.out.println(myCal.Minus(a, b));
        System.out.println(myCal.Multiple(a, b));
        System.out.println(myCal.Divide(a, b));
    }
}
