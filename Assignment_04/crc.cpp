#include <iostream>
using namespace std;

bool checkZero(string remainder) {
    for (char bit : remainder) {
        if (bit == '1') {
            return false;
        }
    }
    return true;
}

string modulo2_division(string dividend, string generator) {
    int gen_length = generator.length();
    string remainder = dividend;
    
    for (int i = 0; i <= dividend.length() - gen_length; i++) {
        if (remainder[i] == '1') {
            for (int j = 0; j < gen_length; j++) {
                if (remainder[i + j] == generator[j]) {
                    remainder[i + j] = '0';
                } else {
                    remainder[i + j] = '1';
                }
            }
        }
    }
    
    return remainder.substr(remainder.length() - gen_length + 1);
}

string calculateCRC(string generator, string data) {
    int m = generator.length();
    int n = data.length();
    string appended_data = data + string(m - 1, '0');
    string remainder = modulo2_division(appended_data, generator);
    return remainder;
}

int main() {

    string data = "1001001";
    string generator = "1101";

    cout << "Data: " << data << endl;
    cout << "Generator: " << generator << endl;

    string crc = calculateCRC(generator, data);
    cout << "CRC: " << crc << endl;

    cout << "Do you want to introduce an error in the data? (y/n): ";
    char choice;
    cin >> choice;
    if(choice == 'y' || choice == 'Y'){
        cout << "Enter Bit to change in data (0 to " << data.length() - 1 << "): ";
        int bit;
        cin >> bit;
        if(bit >= 0 && bit < data.length()){
            data[bit] = (data[bit] == '0') ? '1' : '0';
        } else {
            cout << "Invalid bit position. No change made." << endl;
        }
        string remainder = modulo2_division(data + crc, generator);
        cout << "Remainder after checking: " << remainder << endl;

        bool ans = checkZero(remainder);
        if(ans == true){
            cout << "No error" << endl;
        } else {
            cout << "Error detected" << endl;
        }
    } else {
        string remainder = modulo2_division(data + crc, generator);
        cout << "Remainder after checking: " << remainder << endl;

        bool ans = checkZero(remainder);
        if(ans == true){
            cout << "No error" << endl;
        } else {
            cout << "Error detected" << endl;
        }
    }
    return 0;
}