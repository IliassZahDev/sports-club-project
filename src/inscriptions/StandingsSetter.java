package inscriptions;

import java.util.Map.Entry;

import participants.Participant;

import java.util.Comparator;

public class StandingsSetter implements Comparator<Entry<Participant, Integer>>{
	@Override
	public int compare(Entry<Participant, Integer> o1, Entry<Participant, Integer> o2) {
		if(o1.getValue()<o2.getValue()) return -1;
		if(o1.getValue()<o2.getValue()) return 1;
		return 0;
	}
}
