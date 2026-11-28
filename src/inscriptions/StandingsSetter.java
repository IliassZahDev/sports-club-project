package inscriptions;

import java.util.Map.Entry;
import java.util.Comparator;

public class StandingsSetter implements Comparator{
	@Override
	public int compare(Object o1, Object o2) {
		Entry<Participant, Integer> p1 = (Entry<Participant, Integer>) o1;
		Entry<Participant, Integer> p2 = (Entry<Participant, Integer>) o2;
		if(p1.getValue()<p2.getValue()) return -1;
		if(p1.getValue()<p2.getValue()) return 1;
		return 0;
	}
}
