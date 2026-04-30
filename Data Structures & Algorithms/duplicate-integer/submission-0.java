class Solution {
    public boolean hasDuplicate(int[] nums) {
		
		List<Integer> Duplicates = new ArrayList<>();
		Set<Integer> set = new HashSet<>();
		
		// iterate through the array 
	    for(int i = 0; i<nums.length;i++) {
	    	 
	    	if( set.contains(nums[i])) return true;
	    	{
	    		set.add(nums[i]);
	    	}
	    	
	     
	    	 
	    	 
	     
		
		
		
		 
		 
		
		
		// return true if duplicates
		
		
		
		
		
		// false if no repeated numbers
		
		
		
		
		
		
		
	}
		return false;

	}
}