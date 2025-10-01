public class arrays {
    public static void main(String[] args) {
        //int nums[] = new int[5];  // i am creating one dynamic array with intial value of all field should be zero
        // int nums[] ={4,5,6,7,8}; //Traditional Approach
        // for (int i=0; i<nums.length;i++){
        //    nums[i]=i;
        // }
        // System.out.println(nums[4]);

        //Multi Dimensoional Array
         int nums[][] = new int[3][4];
        // for (int i=0;i<3;i++){
        //     for (int j=0;j<4;j++){
        //         nums[i][j] = (int)(Math.random()*10);
        //     }
        // }
        //  for (int i=0;i<3;i++){
        //     for (int j=0;j<4;j++){
        //         System.out.println(nums[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        //Enhanced For Loop
        for(int n[] :nums)
        {
            for(int m:n)
            {
                System.out.println(m + " ");
            }
            System.out.println();
        }
    
    }
}
