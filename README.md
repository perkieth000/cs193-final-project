# cs193-final-project

Calculates and displays statistics representing the inputted amount of music listened to.

## The Problem

I would like to manage the amount of time I spend listening to music, or visualize it in a way that creates an interesting perspective on how often I spend time listening to it using stats given to me by my Spotify listening history.

## How It Works

When the program is run it will display a menu to the user where they can choose to view the data inputted so far, the statistics calculated from the data, or add to the weekly music listening data. If adding, it will ask the user to input a date in m/d/y format and will only allow for the Monday of any given week to be allowed as a valid input. Then it will ask how many minutes the user listened to music that week, and then the data of that week will be stored in a String value kept in the weeks.txt file. The data is written and read from this text file.

![System diagram](flowchart.drawio.png)

## Tech Stack

- **Language:** Java.
- **Libraries:** time, BufferedReader, PrintWriter, FileReader, FileWriter, ArrayList.
- **External tools:** Spotify, VS Code.

## Roadmap

- [ ] Data sorted by week in chronological order.
- [ ] Time elapsed in current week listening is displayed and changes per run.
- [ ] Calculate the total time elapsed listening to music over all weeks in the data.

## Author

Ethan Perkins, [GitHub](https://github.com/perkieth000)