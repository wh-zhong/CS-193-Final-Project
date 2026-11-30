# CS 193 Final Project: Study Scheduler

A command line tool that can take in when the user is busy (i.e. when they have events), take in their tasks such as homework or studying, then use that information to generate a study scheduler built around where the student has space.

## The Problem

I often have trouble managing my time effectively. I spend too long on some assignments that shouldn't take that much effort while not giving myself enough time for more important/harder ones, especially with studying for exams. I made this project to try to remedy that problem and to help other students who also face it.

## How It Works

 - Input schedule (or load it if you have one saved)
 - Input events
 - Save schedule
 - Input tasks
 - Generate study schedule

![System diagram](docs/diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Libraries: Default Java libraries (.io, .util, etc...)

## Setup

1. Clone the repo
2. Navigate into the src folder

```bash
git clone https://github.com/wh-zhong/CS-193-Final-Project
cd CS-193-Final-Project/src
```

## Usage

```bash
java Main
```

Example Usage
```
>>java Main
Wecome to your Scheduling Assistant!
Enter the start of your day (format: HH:mm) in military time: 
>>08:30
Enter the end of your day (format: HH:mm) in military time: 
>>23:00
Enter the minimum time between tasks in minutes (default is 15): 
>>30
Please enter the number of events you would like to add: 
>>15
Enter an integer representing the day of the week for event 1 (0 = Monday, 6 = Sunday): 
>>0
Enter the start time for event 1 (format: HH:mm) in military time: 
>>08:30
Enter the end time for event 1 (format: HH:mm) in military time: 
>>09:20
Enter an integer representing the day of the week for event 2 (0 = Monday, 6 = Sunday): 
>>0
Enter the start time for event 2 (format: HH:mm) in military time: 
>>10:30
Enter the end time for event 2 (format: HH:mm) in military time: 
>>11:20
Enter an integer representing the day of the week for event 3 (0 = Monday, 6 = Sunday): 
>>0
Enter the start time for event 3 (format: HH:mm) in military time: 
>>15:30 
Enter the end time for event 3 (format: HH:mm) in military time: 
>>16:20
Enter an integer representing the day of the week for event 4 (0 = Monday, 6 = Sunday): 
>>1
Enter the start time for event 4 (format: HH:mm) in military time: 
>>09:00
Enter the end time for event 4 (format: HH:mm) in military time: 
>>10:15
Enter an integer representing the day of the week for event 5 (0 = Monday, 6 = Sunday): 
>>1
Enter the start time for event 5 (format: HH:mm) in military time: 
>>10:30
Enter the end time for event 5 (format: HH:mm) in military time:
>>11:20
Enter an integer representing the day of the week for event 6 (0 = Monday, 6 = Sunday): 
>>1
Enter the start time for event 6 (format: HH:mm) in military time: 
>>11:30
Enter the end time for event 6 (format: HH:mm) in military time: 
>>13:30
Enter an integer representing the day of the week for event 7 (0 = Monday, 6 = Sunday): 
>>1
Enter the start time for event 7 (format: HH:mm) in military time: 
>>13:30
Enter the end time for event 7 (format: HH:mm) in military time: 
>>14:45
Enter an integer representing the day of the week for event 8 (0 = Monday, 6 = Sunday): 
>>1
Enter the start time for event 8 (format: HH:mm) in military time: 
>>18:00
Enter the end time for event 8 (format: HH:mm) in military time: 
>>18:50
Enter an integer representing the day of the week for event 9 (0 = Monday, 6 = Sunday): 
>>2
Enter the start time for event 9 (format: HH:mm) in military time:
>>08:30
Enter the end time for event 9 (format: HH:mm) in military time: 
>>09:20
Enter an integer representing the day of the week for event 10 (0 = Monday, 6 = Sunday): 
>>2
Enter the start time for event 10 (format: HH:mm) in military time: 
>>10:30
Enter the end time for event 10 (format: HH:mm) in military time: 
>>11:20
Enter an integer representing the day of the week for event 11 (0 = Monday, 6 = Sunday): 
>>3
Enter the start time for event 11 (format: HH:mm) in military time: 
>>09:00
Enter the end time for event 11 (format: HH:mm) in military time: 
>>10:15
Enter an integer representing the day of the week for event 12 (0 = Monday, 6 = Sunday): 
>>3
Enter the start time for event 12 (format: HH:mm) in military time: 
>>13:30
Enter the end time for event 12 (format: HH:mm) in military time: 
>>14:45
Enter an integer representing the day of the week for event 13 (0 = Monday, 6 = Sunday): 
>>3
Enter the start time for event 13 (format: HH:mm) in military time: 
>>16:30
Enter the end time for event 13 (format: HH:mm) in military time: 
>>18:20
Enter an integer representing the day of the week for event 14 (0 = Monday, 6 = Sunday): 
>>4
Enter the start time for event 14 (format: HH:mm) in military time: 
>>08:30
Enter the end time for event 14 (format: HH:mm) in military time: 
>>09:20
Enter an integer representing the day of the week for event 15 (0 = Monday, 6 = Sunday): 
>>4
Enter the start time for event 15 (format: HH:mm) in military time: 
>>10:15
Enter the end time for event 15 (format: HH:mm) in military time: 
>>11:20 
Would you like to save this schedule for future use? (Y/N): 
>>Y
Schedule saved successfully.
Please enter the number of tasks you would like to add: 
>>5
Enter the duration in minutes for task 1: 
>>50
Enter an integer representing the day of the week when task 1 is due (0 = Monday, 6 = Sunday): 
>>0
Enter the name for task 1 (Leave this blank for no description): 
>>
Enter the duration in minutes for task 2: 
>>120
Enter an integer representing the day of the week when task 2 is due (0 = Monday, 6 = Sunday): 
>>5
Enter the name for task 2 (Leave this blank for no description): 
>>
Enter the duration in minutes for task 3: 
>>180
Enter an integer representing the day of the week when task 3 is due (0 = Monday, 6 = Sunday): 
>>6
Enter the name for task 3 (Leave this blank for no description): 
>>
Enter the duration in minutes for task 4: 
>>240
Enter an integer representing the day of the week when task 4 is due (0 = Monday, 6 = Sunday): 
>>4
Enter the name for task 4 (Leave this blank for no description): 
>>
Enter the duration in minutes for task 5: 
>>30
Enter an integer representing the day of the week when task 5 is due (0 = Monday, 6 = Sunday): 
>>5
Enter the name for task 5 (Leave this blank for no description): 
>>
Task '1' with duration 50 minutes cannot be scheduled on MONDAY as its due date is before.
Scheduling task '5' from 09:35 to 09:50 on 2026-11-30
Scheduling task '3' from 11:35 to 14:20 on 2026-11-30
Scheduling task '4' from 16:35 to 20:20 on 2026-11-30
Scheduling task '2' from 20:50 to 22:35 on 2026-11-30
```

## Roadmap

- [X] Remember a weekly recurring schedule
- [X] Have a minimum amount of time between tasks/events
- [ ] Mark certain days as unavailable
- [ ] If a task can't be completed display how much more time is needed

## Author

William Zhong, https://github.com/wh-zhong
