package inscriptions;

import java.util.Comparator;
import java.util.Map.Entry;
import participants.Participant;

public class StandingsSetter implements Comparator<Entry<Participant, Integer>>{
	@Override
	public int compare(Entry<Participant, Integer> o1, Entry<Participant, Integer> o2) {
		if(o1.getValue()<o2.getValue()) return -1;
		if(o1.getValue()<o2.getValue()) return 1;
		return 0;
	}
}
