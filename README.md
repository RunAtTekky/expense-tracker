# Expense Tracker
Idea by [roadmap.sh - Expense Tracker](https://roadmap.sh/projects/expense-tracker)

## Installation, compilation etc
```shell
# Clone the repo
git clone https://github.com/RunAtTekky/expense-tracker/
cd expense-tracker

# Create an executable
./gradlew installDist

# Run the executable
./build/install/expense-tracker/bin/expense-tracker <command> [options]

# Something like this
./build/install/expense-tracker/bin/expense-tracker list
```

## Usage
```shell
# List all the expenses
expense-tracker list

# Add expense using the full option name
expense-tracker add --description "lunch" --amount 10

# Add expense using the short option name
expense-tracker add -d "dinner" -a 20

# Update the expense
expense-tracker update --id 2 -d "dinner" -a 15 
expense-tracker update --id 2 -d "lunch"
expense-tracker update --id 2 -a 20

# Delete the expense
expense-tracker delete --id 1
```
