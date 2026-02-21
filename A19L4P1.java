import java.util.Scanner;
class matrix
{
    int index(int i,int j,int k,int Y,int Z)
    {
        return i*(Y*Z)+j*Z+k;
    }
    void get(int i,int j,int k,int Y,int Z,int[] arr)
    {
        System.out.print(arr[index(i,j,k,Y,Z)]+"\t");
    }
    System.out.print();
    void set(int value,int i,int j,int k,int Y,int Z,int[] arr)
    {
        arr[index(i,j,k,Y,Z)]=value;
    }
}
class A19L4P1
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the x,y,z order :");
        int X=sc.nextInt();
        int Y=sc.nextInt();
        int Z=sc.nextInt();
        int[] arr=new int[X*Y*Z];
        System.out.println("enter the elements :");

        matrix mat=new matrix();
        for(int i=0;i<X;i++)
        {
            for(int j=0;j<Y;j++)
            {
                for(int k=0;k<Z;k++)
                {
                    int a=sc.nextInt();
                    mat.set(a,i,j,k,Y,Z,arr);

                }
            }
        }
        for(int i=0;i<X;i++)
        {
            System.out.println("X ="+i+" :");
            for(int j=0;j<Y;j++)
            {
                for(int k=0;k<Z;k++)
                {
                    //int a=sc.nextInt();
                    mat.get(i,j,k,Y,Z,arr);
                    //System.out.print("\t");
                }
                //System.out.println("");
            }
        }
        sc.close();


    }
}