import java.util.HashSet;
import java.util.Set;

class Main {
  private static boolean hasDuplicate(int[] nums) {
    Set<Integer> hashSet = new HashSet<>();

    for (int num : nums) {
      if (!hashSet.add(num))
        return true;
    }

    return false;
  }

  void main() {
    int[] nums = { 1, 2, 3, 4 };

    System.out.println(hasDuplicate(nums));
  }
}
