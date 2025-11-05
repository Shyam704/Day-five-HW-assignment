
    import java.util.*;

    class ContainsDuplicate {
        public boolean containsDuplicate(int[] nums) {
            HashSet<Integer> set = new HashSet<>();
            for(int n : nums){
                if(set.contains(n)) return true;
                set.add(n);
            }
            return false;
        }

        public static void main(String[] args) {
            ContainsDuplicate obj = new ContainsDuplicate();
            System.out.println(obj.containsDuplicate(new int[]{1,2,3,1}));
        }
    }

