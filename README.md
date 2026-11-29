k
# Intrinsic

A Java-based company valuation and financial analysis application.

## The Problem

Comparing companies through financial metrics can be
time-consuming when calculations are performed manually.

Intrinsic simplifies basic financial analysis by allowing
users to enter company data, calculate common valuation
ratios, and compare companies within one application.

## Project Goal

Intrinsic is designed to make financial comparisons more
accessible through a simple command-line interface.

Users can enter company information, analyze financial
metrics, and save their work for future use.

## How It Works

Intrinsic uses separate Java classes to manage company
information, calculate valuation ratios, compare companies,
and store data.

Users enter financial information including stock price,
earnings per share, market capitalization, total debt,
cash, and EBITDA.

### Financial Calculations

P/E Ratio = Stock Price / Earnings Per Share

Enterprise Value = Market Capitalization + Debt - Cash

EV/EBITDA = Enterprise Value / EBITDA

These calculations are simplified valuation metrics.
A lower multiple does not automatically mean that a
company is undervalued.

### Company Comparisons

Users can select two companies and compare their P/E
and EV/EBITDA ratios side by side.

### CSV Storage

Company information is saved in data/companies.csv.

The application loads previously saved companies when
it starts and allows users to save additional data.

### Input Validation

Intrinsic handles nonnumeric inputs and rejects negative
stock prices, market capitalization, debt, and cash.

P/E and EV/EBITDA are displayed as N/A when their
respective denominators are zero or negative.

### Financial Visualization

Users can display a text-based EV/EBITDA chart to compare
valuation multiples across companies.

### System Diagram

![Intrinsic System Diagram](docs/system-diagram.png)

## Tech Stack

- Language: Java
- Libraries: Java Standard Library
- Interface: Command-line
- Data Storage: CSV
- Development: Terminal and Nano
- Version Control: Git and GitHub

No external APIs or third-party libraries are required.

## How to Run

### Requirements

- JDK 17 or later
- Terminal or command-line interface

### Setup

1. Clone the repository:

       git clone https://github.com/rohithbalijepalli4/intrinsic.git

2. Open the project directory:

       cd intrinsic

3. Compile the Java files:

       javac src/*.java

4. Run the application:

       java -cp src Main

### Menu Options

1. Add Company
2. View Valuations
3. Compare Companies
4. Save Companies
5. Save and Exit
6. View Valuation Chart

## Example Input

Company Name: Example Corp
Stock Price: 50
Earnings Per Share: 5
Market Capitalization: 500000000
Debt: 100000000
Cash: 50000000
EBITDA: 75000000

## Example Output

Company: Example Corp
Enterprise Value: $550,000,000.00
P/E Ratio: 10.00x
EV/EBITDA: 7.33x

## Development Roadmap

### MVP
- [x] Set up Java project and GitHub repository
- [x] Create Company class
- [x] Implement financial calculations
- [x] Build interactive menu
- [x] Add company comparisons
- [x] Implement CSV storage
- [x] Add input validation

### Schedule Features
- [x] Add EV/EBITDA visualization
- [ ] Implement discounted cash flow modeling
- [ ] Integrate external financial data APIs

### Documentation
- [x] Write README
- [x] Complete system diagram
- [ ] Record final video walkthrough

## Future Improvements

Future versions could include discounted cash flow
valuation, automatic retrieval of financial statements,
and interactive financial visualizations.

## Demo

[Watch the Intrinsic Video Walkthrough](https://youtu.be/vc6NTmUQs0k)
