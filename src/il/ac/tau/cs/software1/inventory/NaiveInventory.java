package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] object_collect = new Collectible[INITIAL_CAPACITY];
	private int count = 0;


	public NaiveInventory() {
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == object_collect.length) {
		Collectible[] new_object_collect = new Collectible[2*object_collect.length];
		for (int i=0; i<object_collect.length; i++) {
		new_object_collect[i] = object_collect[i];
		}
		object_collect = new_object_collect;
		}
		object_collect[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		if (count == 0) {
			return 0;
		}
		for (int i=0; i<count; i++) {
		total += object_collect[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return object_collect;
	}
}
