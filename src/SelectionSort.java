//不是稳定排序，是原地排序
//T(n)=n^2
//Q(n)=1
public class SelectionSort {
    int[] nums;
    int sortedIndex=0;  //sortedIndex为最后一个已经排好序的数字的索引
    //构造方法中，参数应该声明类型
    public SelectionSort(int[]nums, int sortedIndex) {
        for (int i = sortedIndex+1; i < nums.length; i++) {
            int minIndex=i;
            for (int j = i+1; j < nums.length; j++) {
                if (nums[j]<nums[minIndex]) {
                    minIndex=j;
                }
            }
            int temp=nums[minIndex];
            nums[minIndex]=nums[i];
            nums[i]=temp;
        }
    }
}
