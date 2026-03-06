// Problem: Second Largest
// Platform: GeeksforGeeks
// Date: 06-03-2026

class Solution {
    int getSecondLargest(int[] arr) {

        int largest = -1;
        int secondLargest = -1;

        for(int num : arr)
        {
            if(num > largest)
            {
                secondLargest = largest;
                largest = num;
            }
            else if(num > secondLargest && num != largest)
            {
                secondLargest = num;
            }
        }

        return secondLargest;
    }
}