//Qs1

// int i, j, k = 0;
//     for(i = n/2; i<=n; i++){   //n-n/2 = n/2  //TC = O(n)
//         for(j = 2; j <=n; j*2){  //O(logn)
//             k = k + n/2;
//         }
//     }

//Ans - Total complexity = O(NlogN)

//Qs2

// for(int i=0; i<n; i++);
// i*=k;

//Ans- O(logkn)
//Because loops for the kn-1 times, so after taking log it becomes logkn.

//Qs3
//Ans - false
//The Big-O notation provides an asymptotic comparison in the running time of algorithms. For n<nO, algorithm A might runn faster than algorithm B, for instance..


//Qs4
//  class SqrtNum{
//     static int floorSqr(int x){
//         if (x == 0 || x == 1)
//             return x;

//         int i=1, result = 1;
//         while(result <= x){
//             i++;
//             result = i * i;
//         }
//         return i - 1;
//     }

//     public static void main(String[] args) {
//         int x = 11;
//         System.out.println(floorSqr(x));
//     }
// }

//Ans - Timme complexity - O(√n)
 //      Space complexity -O(1)


 //Qs5
//  int a = 0;
//  for(int i=0; i<n; ++i){
//     for(int j = n; j > i; --j){
//         a = a+i+j;
//     }
//  }

//Ans- Time complexity: O(n2)
 //    Space complxity: O(1)
    

