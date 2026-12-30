# Match Tracker

A Java console program that records game matches and shows your match history and stats, such as win rate, average KDA and best match.

## Features
- Add normal and ranked games.
- Display history of matches
- Display stats of user based on matches from history
- Handles invalid input and asks again until it's valid
  
## How to run
```bash
javac MatchTracker/*.java
java MatchTracker.MatchTracker
```

## Example
```
1. Add match
2. Show history
3. Show stats
4. Quit
Choice: 1
Character: Knight
Kills: 8
Deaths: 4
Assists: 6
Win or Lost(w/l): w
Ranked? y/n: y
Points: 20
... (two more matches added)
1. Add match
2. Show history
3. Show stats
4. Quit
Choice: 2
Match history for Eduardo
[Ranked] Win - Knight 8/4/6 (KDA 3.50) +20 points
[Ranked] Lost - Archer 2/7/5 (KDA 1.00) -15 points
[Ranked] Win - Mage 5/0/3 (KDA 8.00) +20 points
1. Add match
2. Show history
3. Show stats
4. Quit
Choice: 3
Wins: 2
Win rate: 66.67%
Average KDA: 4.17
Best KDA: 8.00
Best match: [Ranked] Win - Mage 5/0/3 (KDA 8.00) +20 points
1. Add match
2. Show history
3. Show stats
4. Quit
Choice: 4
Goodbye!
```

## What I learned
- I wrote `readNumber` and `readYesNo` because I noticed I was repeating code, so I moved it into methods that handle user input.
- A bug I fixed was an `if` that was always false. I was comparing text with `==`, which checks whether two objects are the same one, instead of `equalsIgnoreCase`, which compares the text.
- I used inheritance for `RankedMatch` so `addMatch` in `Player` works with both normal and ranked matches.