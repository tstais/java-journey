<h1 align="center">My Java Journey</h1>

<p align="center"><b>100+ projects in 9 days</b></p>

---

Hi, I'm Tais. I'm a first-year IT student. This repository is the start of my portfolio and a record of how I learn.

On **1 December 2026** I was lost in Java and had a practical exam coming. By **9 December** I had created **102 NetBeans projects** and was reading activity diagrams and turning them into code. I started coding to study, discovered that I really like it, and by the end I was enjoying it.

---

## In numbers

| | |
|---|---|
| NetBeans projects created (1–9 Dec) | **102** |
| Days with new projects | **8** |
| Longest sessions | 12+ hours |
| Timed mock exams | **3** |

```
Projects created per day
01 Dec  ███████                       7
02 Dec  ████████████████████         20
03 Dec  ██████                        6
05 Dec  ████████████                 12
06 Dec  █                             1
07 Dec  █████████                     9
08 Dec  ████████████████████████████ 28
09 Dec  ███████████████████          19
```

---

## Explore the code

The projects are grouped by topic, in the order I learned them. Each folder has its own README with a one-line summary of every exercise.

| Folder | Topic | Projects |
|---|---|---|
| [01-basics](./01-basics/) | Output, input, variables, maths | 10 |
| [02-decisions](./02-decisions/) | `if / else if / else`, `&&`, `\|\|`, text checks | 21 |
| [03-loops](./03-loops/) | `for`, `while`, counters, sums, largest and smallest | 32 |
| [04-switch](./04-switch/) | `switch` with numbers and text | 11 |
| [05-files](./05-files/) | Reading `.txt` files, `try / catch` | 11 |
| [06-mock-exams](./06-mock-exams/) | Questions from my timed mock exams | 9 |
| [07-challenges](./07-challenges/) | Extra challenges, including the **F1 Lap Analyser** | 3 |

**How to run a project:** every folder is a NetBeans project. Clone this repository, open NetBeans, choose `File > Open Project`, pick a project folder and press Run. Projects that read a file keep their `.txt` next to the code.

---

## How I evolved

| Date | What I worked on | Milestone |
|---|---|---|
| 01 Dec | Output, input, variables, maths | First programs running; one written in under 10 minutes |
| 02 Dec | `if / else`, `for` loops, loops with decisions | Solved an exercise without looking at any previous code |
| 03 Dec | Harder loop problems, first contact with files | Wrote a program from the diagram alone |
| 05 Dec | Review from basics to hard, reading a `.txt` file | An `else if` problem solved alone, running on the first try |
| 07 Dec | File reading and `switch` | A `switch` exercise written completely on my own |
| 08 Dec | Blocks of decisions, loops, `switch` and file reading | A "largest and smallest from a file" problem in 11 minutes |
| 09 Dec | Mock exams, class exercises, F1 challenge | Built a lap analyser for fun |

---

## What I can do now

- Turn an **activity diagram** into Java code
- Decisions: `if`, `else if`, `else`, nested conditions, `&&` and `||`
- Loops: `for`, `while`, counters, sums, largest and smallest
- `switch` with numbers and text, grouped cases, `default`
- Text: `equals`, `startsWith`, `matches`
- Files: read with `Scanner` + `FileReader`, write with `BufferedWriter`, handle errors with `try / catch`

---

## Projects I'm proud of

### [F1 Lap Analyser](./07-challenges/F1%20Challenge_Laps/)

My favourite. It reads race laps from a file, counts laps per team, rejects invalid team codes, counts slow laps and finds the fastest lap.

```java
switch (code) {
    case 1:
        ferrari++;
        teamName = "Ferrari";
        break;
    // ... other teams
    default:
        invalid++;
        break;
}

if (code >= 1 && code <= 4 && time < fastest) {
    fastest = time;
    fastestTeam = teamName;
}
```

What it taught me: a `case` without `break` falls into the next one, and a `switch` does not stop the code below it from running.

### [Largest and smallest from a file](./05-files/FileReader6/)

Reads every number in a file and shows the largest, the smallest and the difference. It took several errors and fixes before it worked.

### Mock exams

Three timed practice exams (practice scores, not official grades):

| Mock | Score | Time |
|---|---|---|
| 1 | 90 / 100 | 50 of 105 min |
| 2 | 88 / 100 | about 65 of 105 min, harder questions |
| 3 | 75 / 100 | included a pattern I had never practised |

---

## What was hard

| Difficulty | What I learned |
|---|---|
| Braces `{ }`: where they open and close | Format the code and the structure shows itself |
| The outer `else` in nested decisions | Follow every path of the diagram to the end |
| Text that didn't match exactly (`: `, `!`, spelling) | Copy output text character by character |
| Lines inside the loop that belonged after it | The "NO" arrow of a loop is the code after `}` |
| A file that would not load | The name in the code must match the file on disk, including `.txt` |
| "The output is right, so the code is right" | Not always. Test with a second input |
| NetBeans on a Mac (shortcuts, missing output panel) | `Window > Reset Windows` saved me |

---

## Next steps

- [ ] Methods: parameters and return values
- [ ] Arrays and lists
- [ ] Object-oriented programming
- [ ] A bigger F1 project: driver standings from a file

---

<p align="center"><i>I started this week saying I was lost. I ended it asking for one more challenge, just for fun.</i></p>
