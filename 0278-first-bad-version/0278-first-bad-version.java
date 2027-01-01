/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int search(int start,int end)
    {
       
        if(end-start==1)
        {
            if(isBadVersion(start))
            {
                return start;
            }
            else
            {
                return end;
            }
        }
        
        int mid=start+(end-start)/2;

        // mid=start+mid;

        if(isBadVersion(mid))
        {
            end=mid;
        }
        else
        {
            start=mid;
        }
        return search(start,end);
    }
    public int firstBadVersion(int n) {
        if(n==1)
        {
            return 1;
        }
        return search(1,n);
    }
}