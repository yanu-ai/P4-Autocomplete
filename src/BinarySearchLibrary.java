import java.util.*;

/**
 * Facilitates using fast binary search with
 * a Comparator. The methods firstIndex and lastIndex
 * run in time ceiling(1 + log(n)) where n is size of list.
 * 
 * @author ola for framework
 * @author 201 student implementing firstIndex and lastIndex
 *
 */
public class BinarySearchLibrary {

	/**
	 * Return the index of the first object (smallest index)
	 * o in parameter "equal" to target, that is
	 * the first object o such that comp.compare(o,target) == 0
	 *
	 * @param list   is list of Items being searched
	 * @param target is Item searched for
	 * @param comp   how Items are compared for binary search
	 * @return smallest index k such that comp.compare(list.get(k),target) == 0
	 */
	public static <T> int firstIndexSlow(List<T> list,
			T target, Comparator<T> comp) {
		int index = Collections.binarySearch(list, target, comp);

		if (index < 0)
			return index;

		while (0 <= index && comp.compare(list.get(index), target) == 0) {
			index -= 1;
		}
		return index + 1;
	}

	/**
	 * Return smallest index of target in list using comp
	 * Guaranteed to make ceiling(1 + log(list.size())) comparisons
	 * 
	 * @param list   is list of Items being searched
	 * @param target is Item searched for
	 * @param comp   how Items are compared for binary search
	 * @return smallest index k such that comp.compare(list.get(k),target) == 0
	 *         Return -1 if there is no such object in list.
	 */
	public static <T> int firstIndex(List<T> list,
			T target, Comparator<T> comp) {
				int low = -1;
				int high = list.size()-1;
				if(list.size()<= 0){
					return -1;
				}
				while (low+1 != high) {
					int mid = (high-low)/2 + low;
					int value = comp.compare(target,list.get(mid));
					if (value <= 0) {
						high = mid;
					}
					else {
						low = mid;
					}
				}
				



				if (high < 0 || high >= list.size()){
					return -1;
				}
				if (comp.compare(target, list.get(high)) == 0){
					return high;
				}
				return -1;
		
	}

	/**
	 * Return the index of the last object (largest index)
	 * o in parameter "equal" to target, that is
	 * the last object o such that comp.compare(o,target) == 0.
	 * Guaranteed to make ceiling(1 + log(list.size())) comparisons
	 *
	 * @param list   is the list of objects being searched
	 * @param target is the object being searched for
	 * @param comp   is how comparisons are made
	 * @return index i such that comp.compare(list.get(i),target) == 0
	 *         and there is no index > i such that this is true. Return -1
	 *         if there is no such object in list.
	 */
	public static <T> int lastIndex(List<T> list,
			T target, Comparator<T> comp) {

		int low = 0;
		int high = list.size();
		if(list.size()<= 0){
			return -1;
		}
		while(low+1 != high){ 
			int mid = (high - low)/2 + low;
			int value = comp.compare(target,list.get(mid));
			if(value < 0){
				high = mid;
			}
			else{
				low = mid;
			}
		}
		if(low < 0 || low >= list.size()){
			return -1;
		}
		if(comp.compare(target, list.get(low)) == 0){
			return low;
		}
		return -1;
		
		
		
	}

}
