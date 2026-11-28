
# Intrinsic

A Java-based company valuation and financial analysis tool.

## The Problem

Comparing companies using financial metrics can be
time-consuming when calculations must be performed manually.

Intrinsic simplifies this process by allowing users to enter
company information, calculate valuation ratios, and compare
different companies.

## Project Goal

Build a Java command-line application that calculates financial
valuation metrics and stores company financial information.

## Planned Features

- Enter company financial information
- Calculate P/E ratios
- Calculate enterprise value
- Calculate EV/EBITDA ratios
- Compare companies
- Save and load information using CSV files

## Tech Stack

- Java
- Java Standard Library
- Command-line interface
- CSV files for data storage
- Git and GitHub

## Roadmap

- [x] Set up project structure
- [x] Create Company class
- [x] Implement financial calculations
- [x] Build interactive menu
- [x] Add company comparison
- [ ] Implement CSV storage
- [ ] Add input validation
- [ ] Add financial visualization
- [ ] Complete system diagram
- [ ] Record final video walkthrough

## How to Run


## How to Run

### Requirements

- Java Development Kit (JDK) 17 or later.
- Terminal

### Instructions

1. Clone the GitHub repository.
2. Navigate to the project directory.
3. Compile the Java files:

       javac src/*.java

4. Run the application:

       java -cp src Main

### Current Features

The program currently supports adding companies and viewing
financial valuation metrics.

Users can select options through the interactive menu.


## How It Works

Intrinsic will store company information and calculate financial
ratios using a separate valuation calculator class.


### Company Comparison

Users can enter financial information for multiple companies
and select two companies to compare.

Intrinsic calculates P/E and EV/EBITDA ratios for both
companies and displays the results side by side.

This allows users to evaluate differences in company
valuations using consistent financial metrics.



### Valuation Calculations

Intrinsic calculates three financial metrics:

- P/E Ratio = Stock Price / Earnings Per Share
- Enterprise Value = Market Capitalization + Total Debt - Cash
- EV/EBITDA = Enterprise Value / EBITDA

If earnings per share or EBITDA are zero or negative, the
corresponding ratio is displayed as N/A.

These calculations allow users to compare basic company
valuations using consistent financial metrics.


## Demo
