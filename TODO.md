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

# Use of genericity

We will make tournaments generic by adding the type of participants as a type parametre 
```
<? extends Participant>
```

# "Print" instructions

In our app we will need sometimes to print data as a table in the console (terminal).
Example:
```
  id | firstName | lastName
  1  | iliass    | zaher
  2  | adam      | zhar
```
If the table is complicated we can print standered tables like the following:
```
  id | firstName | lastName
  1 | iliass | zaher
  2 | adam | zhar
```

# Core app logic

## Club class

We will create a class called Club, its the class that holds all the **data** and **functionnalities** of our app.

* Static Attributes and Methods :
  - <mark>Iliass</mark> <mark>sports</mark> set : here we add all sports that we can use after in tournaments, formations, etc. Along with it we need those functions :
    - [ ] ***printSports()*** that prints all sports in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addSport(Sport)*** it adds a sport to the set and return true if it was allready existing and false if not.
    - [ ] ***getSportByName(name)*** it searches in the set by the name and returns the corespondant sport.
  
  - <mark>Adam</mark> <mark>adherents</mark> set : here we add all our adherents. Along with it we need those functions :
    - [ ] ***printAdherents()*** that prints all adherents in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addAdherent(Adherent)*** it adds an adherent to the set.
    - [ ] ***getAdherentById(id)*** it searches in the set by the id and returns the corespondant adherent.
    - [ ] ***addToFormation(Adherent, Formation)*** it adds the adherent to set of beneficiaries of the formation.
  
  - <mark>Adam</mark> <mark>externals</mark> set : here we add all our external participants. Along with it we need those functions :
    - [ ] ***printExternals()*** that prints all externals in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addExternal(ExternalParticipant)*** it adds an external to the set.
  
  - <mark>Adam</mark> <mark>trainers</mark> set : here we add all our trainers. Along with it we need those functions :
    - [ ] ***printTrainers()*** that prints all externals in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addTrainer(Trainer)*** it adds a trainer to the set.
    - [ ] ***getTrainerById(id)*** it searches in the set by the id and returns the corespondant trainer.

  - <mark>Iliass</mark> <mark>teams</mark> set : here we add all our teams. Along with it we need those functions :
    - [ ] ***printTeams()*** that prints all teams in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addTeam(Team)*** it adds a team to the set.
    - [ ] ***getTeamById(name)*** it searches in the set by the name and returns the corespondant team.
  
  - <mark>Iliass</mark> <mark>formations</mark> set : here we add all our formations. Along with it we need those functions :
    - [ ] ***printFormations()*** that prints all formations in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addFormation(Formation)*** it adds a formation to the set.
    - [ ] ***getFormationByName(name)*** it searches in the set by the name and returns the corespondant formation.
  
  - <mark>Adam</mark> <mark>subscriptions</mark> set : here we add all our subscriptions. Along with it we need those functions :
    - [ ] ***printSubscriptions()*** that prints all subscriptions in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addSubscription(Subscription)*** it adds a subscription to the set.
    - [ ] ***getSubscriptionByName(name)*** it searches in the set by the name and returns the corespondant subscription.

  - <mark>Iliass</mark> <mark>tournaments</mark> set : here we add all our tournaments. Along with it we need those functions :
    - [ ] ***printTournaments()*** that prints all tournaments in the set in the console in cool formated way [see how](#print-instructions).
    - [ ] ***addTournament(Tournament)*** it adds a tournament to the set.
    - [ ] ***getTournamentByName(name)*** it searches in the set by the name and returns the corespondant tournaments.
  
  - General functions:
    - [ ] ***clubIncome()*** it return the whole income of the club.
    - [ ] ***printSortedParticipantsByParticipationCount()*** that prints all individualParticipants sorted by the number of tournament did they participate on in the console in cool formated way [see how](#print-instructions).

## Use of files and javafx

We will use a file in a folder called data beside the src folder to store adherents data, we will fill the adherent set from the file when the app lunches and when an adherent id added to the set we should add it as well in the file, the process of adding an adherent will execute from a javafx interface.
  - [ ] Implement file flow : ***readAdherentsFromFile()***, the ***addAdherent(Adherent)*** function should append the adherent in the file

  - [ ] Create a simple interface that takes info of the new adherent then calles ***addAdherent(Adherent)*** whan a button is clicked.

## Console flow

Our app will execute in the terminal (except the part where the user wants to add an adherent, here we use the javafx interface). The flow is easy, a menu of options is displayed in the terminaln then the user chooses an option by its name, and then we execute the correspondant logic.

Example:
```
---- Section des entraineurs ----
Choisissez le numero de l'option voulu
1 - Visualiser les entraineurs
2 - Ajouter un entraineur
3 - Selectioner un entraineur
```

The Console class has all methods that handles the flow of options

## Exceptions
  * NotFoundException <mark>Iliass</mark>
  * SubscriptionExceededException <mark>Adam</mark>