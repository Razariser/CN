#include <stdio.h>
#include <math.h>

int main() {
    int i, j, k, count, err_pos = 0, flag = 0;
    char dw[20], cw[20], data[20];
    printf("Enter data as binary bit stream (7 bits):\n");
    scanf("%s", data);
    for (i = 1, j = 0, k = 0; i < 12; i++) {
        if (i == (int)pow(2, j)) {
            dw[i] = '?';
            j++;
        } else {
            dw[i] = data[k];
            k++;
        }
    }
    for (i = 0; i < 4; i++) {
        count = 0;
        for (j = (int)pow(2, i); j < 12; j += (int)pow(2, i)) {
            for (k = 0; k < (int)pow(2, i); k++) {
                if (dw[j] == '1')
                    count++;
                j++;
            }
        }
        dw[(int)pow(2, i)] = (count % 2 == 0) ? '0' : '1';
    }
    printf("\nCode word is:\n");
    for (i = 1; i < 12; i++)
        printf("%c", dw[i]);
    printf("\n\nEnter the received hamming code:\n");
    scanf("%s", cw);
    for (i = 11; i > 0; i--)
        cw[i] = cw[i - 1];
    for (i = 0; i < 4; i++) {
        count = 0;
        for (j = (int)pow(2, i); j < 12; j += (int)pow(2, i)) {
            for (k = 0; k < (int)pow(2, i); k++) {
                if (cw[j] == '1')
                    count++;
                j++;
            }
        }
        if (count % 2 != 0)
            err_pos += (int)pow(2, i);
    }
    if (err_pos == 0) {
        printf("\nThere is no error in received code word\n");
    } else {
        printf("\nThere is an error in bit position %d\n", err_pos);
        cw[err_pos] = (cw[err_pos] == '1') ? '0' : '1';
        printf("\nCorrected code word is:\n");
        for (i = 1; i < 12; i++)
            printf("%c", cw[i]);
    }
    return 0;
}
