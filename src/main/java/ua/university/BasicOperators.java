package ua.university;

public class BasicOperators {
    public static double[] sumAndAverage(int a,int b,int c) {
        double sum=(double)a+b+c;
        return new double[]{sum,sum/3};
    }

    public static int maxOfThree(int a,int b,int c) {
        return Math.max(a,Math.max(b,c));
    }

    public static char gradeFromScore(int score) {
        if(score<0 || score>100)
            throw new IllegalArgumentException();
        if(score>=90) return 'A';
        if(score>=80) return 'B';
        if(score>=70) return 'C';
        if(score>=60) return 'D';
        if(score>=50) return 'E';
        return 'F';
    }

    public static String dayOfWeek(int day) {
        switch(day) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: throw new IllegalArgumentException();
        }
    }

    public static int[] countdown(int n) {
        if(n<0) throw new IllegalArgumentException();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
            arr[i]=n-i;
        return arr;
    }

    public static long factorial(int n) {
        if(n<0) throw new IllegalArgumentException();
        long result=1;
        for(int i=2;i<=n;i++)
            result*=i;
        return result;
    }

    public static int[] reverseArray(int[] arr) {
        if(arr==null) throw new IllegalArgumentException();
        int[] result=new int[arr.length];
        for(int i=0;i<arr.length;i++)
            result[i]=arr[arr.length-1-i];
        return result;
    }

    public static int sumMatrix(int[][] matrix) {
        if(matrix==null) throw new IllegalArgumentException();
        int sum=0;
        for(int[] row:matrix) {
            if(row==null) throw new IllegalArgumentException();
            for(int value:row)
                sum+=value;
        }
        return sum;
    }

    public static boolean isPalindrome(String s) {
        if(s==null) throw new IllegalArgumentException();
        for(int i=0;i<s.length()/2;i++)
            if(s.charAt(i)!=s.charAt(s.length()-1-i))
                return false;
        return true;
    }

    public static int[] findMinMax(int[] arr) {
        if(arr==null || arr.length==0)
            throw new IllegalArgumentException();
        int min=arr[0],max=arr[0];
        for(int value:arr) {
            if(value<min) min=value;
            if(value>max) max=value;
        }
        return new int[]{min,max};
    }

    public static int[][] multiplicationTable(int n) {
        if(n<1) throw new IllegalArgumentException();
        int[][] table=new int[n][n];
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                table[i][j]=(i+1)*(j+1);
        return table;
    }

    public static int[] evenNumbersUpToN(int n) {
        if(n<2) return new int[0];
        int[] arr=new int[n/2];
        for(int i=0;i<arr.length;i++)
            arr[i]=(i+1)*2;
        return arr;
    }

    public static boolean isPrime(int n) {
        if(n<2) return false;
        for(int i=2;i<=n/i;i++)
            if(n%i==0) return false;
        return true;
    }

    public static int countVowels(String s) {
        if(s==null) throw new IllegalArgumentException();
        int count=0;
        for(int i=0;i<s.length();i++)
            if("aeiouAEIOU".indexOf(s.charAt(i))!=-1)
                count++;
        return count;
    }

    public static int[] fibonacci(int n) {
        if(n<0) throw new IllegalArgumentException();
        int[] arr=new int[n];
        if(n>1) arr[1]=1;
        for(int i=2;i<n;i++)
            arr[i]=arr[i-1]+arr[i-2];
        return arr;
    }

    public static int[][] transpose(int[][] matrix) {
        if(matrix==null) throw new IllegalArgumentException();
        if(matrix.length==0) return new int[0][0];
        if(matrix[0]==null) throw new IllegalArgumentException();
        int rows=matrix.length;
        int cols=matrix[0].length;
        int[][] result=new int[cols][rows];
        for(int i=0;i<rows;i++) {
            if(matrix[i]==null || matrix[i].length!=cols)
                throw new IllegalArgumentException();
            for(int j=0;j<cols;j++)
                result[j][i]=matrix[i][j];
        }
        return result;
    }

    public static int[] sortArray(int[] arr) {
        if(arr==null) throw new IllegalArgumentException();
        int[] result=arr.clone();
        for(int i=0;i<result.length-1;i++)
            for(int j=0;j<result.length-i-1;j++)
                if(result[j]>result[j+1]) {
                    int temp=result[j];
                    result[j]=result[j+1];
                    result[j+1]=temp;
                }
        return result;
    }
}