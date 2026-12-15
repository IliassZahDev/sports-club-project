# Generale bug fixing and fondamental methods definitions/overridings

## Bug fixing
  - Clean the comments in Tournament class OK
  - In getStandings() you should use sort instead of max, and a list of entries instead of the hashMap itself as the firt argument of sort. OK
  - In Tournament class fix toString() methode OK

## Methods definitions
  - Tournament class:
    * getParticipants() should return a set of all participant of the tournament OK
    * Create functions that add (with score set to 0) and delete participants, they work only if the tournament is open for registration OK
    * In getTopStandings() use the same logic in getStandings() but use max instead of sort, than we no longer need LinckedHashMap (To clarify the LinckedHashMap are better because it sorts our standdings based on our comparator each time we modify the standdings, but we wont use because pr.Laghoaouta didn't include it in the cours) ok
    * The tournament income should be only gettable not settable, it should be updated each time we add or remove a participant (use getDiscount() when dealing with individualParticipant, if its a team calculate the of the bill of evry member) ok

  - Subscription class:
    * subscriptionsIncome shouldn't be static, each subscription has its own subscriptionsIncome that get updated eatch time an adherabt is created, so 2 things todo: 1 - add a fonction that increments the subscriptionsIncome by its subscriptionFee. 2 - Call this function in the constructor of Adherent class ok
    * All attributs of Subscription class are only gettable
  
  - Billable interface
    * Leave only getTotalIncome() and remove the other methodes and their implementations in classes that implements Billable
  
  - Participant interface
    * Implement addToTournament() and RemoveFromTournament() in classes that implements Participant (use tournament methodes to do this)
