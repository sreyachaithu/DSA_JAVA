import java.util.*;
class mutrix2d
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the row and col size:");
int r=sc.nextInt();
int c=sc.nextInt();
int a[][]=new int [r][c];
System.out.println("enter the elements of the matrix:");
for(int i=0;i<r;i++)
{
for(int j=0;j<c;j++)
{
a[i][j]=sc.nextInt();
}}
  System.out.println("enter the target:");
  int target=sc.nextInt();
 
  int result[]=search(a,target);
  System.out.println(Arrays.toString(result));
  

 }
  

static int[] search(int matrix[][],int target)
{
int row=0;
int col=matrix.length-1;
while(row<matrix.length&&col>=0)
{
if(matrix[row][col]==target)
{
return new int[]{row,col};
}
if(matrix[row][col]<target)
{
row++;
}
else
{
col--;
}}
return new int[]{-1,-1};
}}
/*
//matrix is sorted in the row and column wise
import java.util.Arrays;
import java.util.Scanner;

class mutrix2d{
    public static void main(String[] args) {
        int[][] a = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49},
            {33, 34, 38, 58}
        };

        // Define the target value
        int target = 37;

        // Call the search method with the target value
        int[] result = search(a, target);

        // Print the result
        System.out.println(Arrays.toString(result));
    }

    static int[] search(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1; // Correctly initialize the column index

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return new int[]{row, col};
            }
            if (matrix[row][col] < target) {
                row++;
            } else {
                col--;
            }
        }

        return new int[]{-1, -1}; // Target not found
    }
}
*/
