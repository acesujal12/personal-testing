#include <iostream>
using namespace std;

int main() {
    int m, r = 0;

    cout << "Enter number of data bits: ";
    cin >> m;

    int data[100], code[100] = {0};

    cout << "Enter data bits: ";
    for (int i = 0; i < m; i++)
        cin >> data[i];

    // Find parity bits
    while ((1 << r) < m + r + 1)
        r++;

    int n = m + r, j = 0;

    // Put data bits
    for (int i = 1; i <= n; i++)
        if ((i & (i - 1)) != 0)
            code[i] = data[j++];

    // Calculate parity bits
    for (int p = 0; p < r; p++) {
        int pos = 1 << p;

        for (int i = 1; i <= n; i++)
            if ((i & pos) && i != pos)
                code[pos] ^= code[i];
    }

    cout << "Hamming Code: ";
    for (int i = 1; i <= n; i++)
        cout << code[i] << " ";

    // Error
    int e;
    cout << "\nEnter error position (0 for none): ";
    cin >> e;

    if (e)
        code[e] ^= 1;

    // Detect error
    int error = 0;

    for (int p = 0; p < r; p++) {
        int pos = 1 << p, parity = 0;

        for (int i = 1; i <= n; i++)
            if (i & pos)
                parity ^= code[i];

        if (parity)
            error += pos;
    }

    if (error) {
        cout << "Error at position: " << error << endl;
        code[error] ^= 1;
        cout << "Error corrected!";
    }
    else
        cout << "No error!";

    return 0;
}