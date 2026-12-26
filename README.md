# Expense Tracker
Idea by [roadmap.sh - Expense Tracker](https://roadmap.sh/projects/expense-tracker)

## Installation, compilation etc
```shell
git clone https://github.com/RunAtTekky/expense-tracker/
cd expense-tracker

./gradlew installDist
./build/install/expense-tracker/bin/expense-tracker <command> [options]
```

## Usage
```shell
expense-tracker list
expense-tracker add --description "lunch" --amount 10
expense-tracker add -d "dinner" -a 20

expense-tracker update --id 2 -d "dinner" -a 15 

expense-tracker delete --id 1
```
