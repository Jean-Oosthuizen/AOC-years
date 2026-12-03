// Jean Oosthuizen 56203500
#include <iostream>
#include <cmath>
#include <iomanip>

using namespace std;

int main(){
    bool option1_complete = false;
    int feature_selection {};
    do{
        /*
            These variables need to be in this outer scope
            so that they can persist between running option
            1 and option 3
        */
        double initial_investment {};
        int investment_years {};
        const double interest {0.05};

        // setting all reports to left aligned
        cout << left;

        // output menu of programs
        cout << "=== Welcome to BankNWU ===" << endl;
        cout << "1. View Investment Growth" << endl;
        cout << "2. Spending Behavior Evaluation" << endl;
        if (option1_complete){
            cout << "3. Inflation Impact Comparison" << endl;
        }
        cout << "4. Budget Health Checker" << endl;
        cout << "5. Exit" << endl;

        // collect user's selection
        cout << "Select an option: ";
        cin >> feature_selection;

        // run selected feature
        if(feature_selection == 1){ // 1: View Investment Growth
            cout << "\n=== Investment Growth Projection ===" << endl;
            // collect investment amount
            cout << "Enter the initial deposit amount (R): ";
            cin >> initial_investment;
            while (initial_investment <= 0){
                cout << "Invalid, input needs to be positive. Enter the initial deposit amount (R): ";
                cin >> initial_investment;
            }

            // collect year amount
            cout << "Enter the number of years to invest ";
            cin >> investment_years;
            while (investment_years <= 0){
                cout << "Invalid, input needs to be positive. Input the number of years to invest: ";
                cin >> investment_years;
            }

            // calculate the investment amounts at the end of each year
            double final_balance {initial_investment};
            cout << endl;
            cout << setw(6) << "Year" << setw(20) << "Amount on Deposit" << endl;
            for(int i = 1; i <= investment_years; i++){
                final_balance = final_balance * (1 + interest);
                // output table of results
                cout << setw(6) << i << "R" << setw(20) << fixed << setprecision(2) << final_balance << endl;
            }

            // unlock option 3
            option1_complete = true;
        } else if(feature_selection == 2){ // 2. Spending behaviour evaluation
            cout << "\n=== Spending behaviour evaluation ===" << endl;
            double budget_threshold {};

            // collect data from user
            cout << "Enter your monthly budget threshold (R): ";
            cin >> budget_threshold;
            while (budget_threshold <= 0){
                cout << "Invalid, input needs to be positive. Enter your monthly budget threshold (R): ";
                cin >> budget_threshold;
            }

            // collect monthly spending
            double month_spending {};
            double total_spending {};
            int total_month_count {};
            int good_month_count {};
            while(true){
                // input validation for spending
                cout << "Enter a month's spending (-1 to stop): ";
                cin >> month_spending;
                while (month_spending < 0 && month_spending != -1){
                    cout << "Invalid, input needs to be positive. Enter a month's spending (-1 to stop): ";
                    cin >> month_spending;
                }
                if(month_spending == -1){
                    // finish collecting data
                    break;
                } else {
                    // update counts
                    total_month_count++;
                    total_spending += month_spending;
                    if(month_spending < budget_threshold){
                        good_month_count++;
                    }
                }
            }

            // output risk report
            double risk {};
            risk = (good_month_count / static_cast<double>(total_month_count)) * 100;
            cout << endl;
            cout << "Monthly budget limit: R" << budget_threshold << endl;
            cout << "Months Reviewed: " << total_month_count << endl;
            cout << "Months Within Budget: " << good_month_count << endl;
            cout << "Spending Discipline Rate: " << fixed << setprecision(1) << risk << "%" << endl;
            cout << "Spending profile: ";
            if(risk < 30){
                cout << "High Risk: Below 30%" << endl;
            } else if(risk < 60){
                cout << "Medium Risk: 30%-60%" << endl;
            } else if(risk < 100){
                cout << "Low Risk: Over 60%" << endl;
            } else {
                cout << "There was an error in the risk calculation" << endl;
            }
        } else if(feature_selection == 3){ // 3. Inflation impact analysis on investments
            cout << "\n=== Inflation Impact on Your Investment ===" << endl;
            // collect annual inflation
            double annual_inflation {};
            cout << "Enter average annual inflation rate as a percentage: ";
            cin >> annual_inflation;
            while (annual_inflation < 0){
                cout << "Invalid, input needs to be positive. Input an annual inflation as a percentage: ";
                cin >> annual_inflation;
            }

            // calculate the investment amounts at the end of each year
            double final_balance {initial_investment};
            double real_value {};
            cout << endl;
            cout << setw(6) << "Year"
                << setw(20) << "Nominal Value"
                << setw(30) << "Real Value (Adjusted for Inflation)"
                << endl;
            cout << "Investment years: " << investment_years << endl;
            for(int i = 1; i <= investment_years; i++){
                final_balance = final_balance * (1 + interest);
                real_value = final_balance / pow(1 + annual_inflation, i);
                // output table of results
                cout << setw(6) << i
                    << "R" << setw(20) << fixed << setprecision(2) << final_balance
                    << "R" << setw(30) << fixed << setprecision(2) << real_value
                    << endl;
            }

            // evaluate if the investment has a high enough yield
            double yield {};
            yield = initial_investment - real_value;
            if(yield == 0){
                cout << "\nVerdict: Your investment matched value in real terms." << endl;
            } else if(yield < 0){
                cout << "\nVerdict: Your investment lost value in real terms. Consider higher-yield options." << endl;
            } else if(yield > 0){
                cout << "\nVerdict: Your investment gained value in real terms." << endl;
            }
        }
        cout << endl;
    } while (feature_selection != 5);
    return 0;
}
