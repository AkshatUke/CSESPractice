#include <iostream>
using namespace std;

int main() {
    int n;
    cin >> n;

    if (n == 2 || n == 3) {
        cout << "NO SOLUTION" << endl;
    } else {
        // Print odd numbers first
        for (int i = (n % 2 != 0 ? n : n - 1); i >= 1; i -= 2) {
            cout << i << " ";
        }
        // Then print even numbers
        for (int i = (n % 2 == 0 ? n : n - 1); i >= 1; i -= 2) {
            cout << i << " ";
        }
        cout << endl;
    }

    return 0;
}
