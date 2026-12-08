class Solution {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m+n-1;
        int p2 = m-1;
        int p3 = n-1;
        while(p2 >= 0 && p3 >= 0){
            if(nums1[p2] < nums2[p3]){
                nums1[p1--]=nums2[p3--];
            }
            else
            {
                nums1[p1--]=nums1[p2--];
            }
        }
        while(p3 >= 0){
            nums1[p1--]=nums2[p3--];
        }
        for(int i=0;i<m+n;i++){
            System.out.print(nums1+" ");
        }
        
    }
    public static void main(String[] args){
        Scanner s = new Scanner (System.in);
        int m = s.nextInt();
        int n = s.nextInt();
        int nums1[] = new int[m+n];
        int nums2[] = new int[n];
        for(int i=0;i<m+n;i++){
            nums1[i]=s.nextInt();
        }
        for(int i=0;i<n;i++){
            nums2[i]=s.nextInt();
        }
        merge(nums1,m,nums2,n);
    }
}