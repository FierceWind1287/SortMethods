public class QuickSort {
    public int partition(int[] nums, int left, int right) {
        int pivot = nums[left];
        int i = left-1;
        int j = right+1;
        while (i < j) {
            do i++;while (nums[i] < pivot);
            do j--;while (nums[j] > pivot);
            if (i < j) {//加个if判断是为了防止j<i，即最后一步时候不需要交换
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        return j;
    }
    public void quickSort(int[] nums, int left, int right) {
        if (left == right) {return;}
        int mid=partition(nums, left, right);
        quickSort(nums, left, mid);
        quickSort(nums, mid + 1, right);
    }
}
