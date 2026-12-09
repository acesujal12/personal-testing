#include <iostream>
#include <vector>

using namespace std;

void unipolar(vector<int> data) {
    for (int i = 0; i < data.size(); i++) {
        if (data[i] == 1) {
            cout << "----|";
        } else {
            cout << "____|";
        }
    }
}

void polarNRZ_L(vector<int> data) {
    for (int i = 0; i < data.size(); i++) {
        if (data[i] == 1) {
            cout << "____|";
        } else {
            cout << "----|";
        }
    }
}

void polarNRZ_I(vector<int> data) {
    vector<int> signal(data.size());
    for (int i = 0; i < data.size(); ++i) {
        if (i == 0) {
            signal[i] = (data[i] == 1) ? 1 : 0;
        } else if (data[i] == 1) {
            signal[i] = (signal[i - 1] == 1) ? 0 : 1;
        } else {
            signal[i] = signal[i - 1];
        }
    }
    unipolar(signal);
}

void manchester(vector<int> data) {
    for (int i = 0; i < data.size(); i++) {
        if (data[i] == 1) {
            cout << "--__|";
        } else {
            cout << "__--|";
        }
    }
}

void diffManchester(vector<int> data) {
    int current_level = 1;

    for (int i = 0; i < data.size(); i++) {
        if (data[i] == 0) {
            current_level = 1 - current_level;
        }
        cout << (current_level == 1 ? "--" : "__");

        current_level = 1 - current_level;
        cout << (current_level == 1 ? "--|" : "__|");
    }
}

int main() {
    vector<int> data = {0, 1, 0, 1, 0, 1, 1, 0, 0};

    cout << "Data:            |";
    for (auto &bit : data) {
        cout << " " << bit << "  |";
    }

    cout << "\n\nUnipolar:        |";
    unipolar(data);

    cout << "\n\nPolar NRZ-L:     |";
    polarNRZ_L(data);

    cout << "\n\nPolar NRZ-I:     |";
    polarNRZ_I(data);

    cout << "\n\nManchester:      |";
    manchester(data);

    cout << "\n\nDiff Manchester: |";
    diffManchester(data);

    cout << "\n";
    return 0;
}