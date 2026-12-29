class Addition
{
    int sum=0;
    public int Add(int... i)
    {
        for(int val:i)
        {
            sum+=val;
        }
        return sum;
    }

}

public class VarArgsDemo
{
    public static void main(String[] args)
    {
        Addition add =new Addition();
       int res= add.Add(3,4,5,6,7,8,9);
        System.out.println(res);
    }
}
