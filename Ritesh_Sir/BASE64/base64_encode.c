#include <stdio.h>
#include <string.h>

// Base64 index table (64 characters)
static const char BASE64[] =
    "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

/*
 * Function: base64_encode
 * -----------------------
 * Encodes raw input into Base64 format using bit manipulation.
 *
 * input        : pointer to raw input data
 * input_length : number of bytes in input
 * output       : pointer to buffer where encoded string will be stored
 */
void base64_encode(const char *input, const unsigned long input_length, char *output) {
    int input_index = 0, output_index = 0;

    while (input_index < input_length) {
        // First 6 bits: take bits 7..2 of the current byte
        output[output_index++] = BASE64[(input[input_index] & 0b11111100) >> 2];

        // --- Case 1: Only 1 byte left ---
        if ((input_index + 1) == input_length) {
            // Take remaining 2 bits (shifted left 4 to form a 6-bit value)
            output[output_index++] = BASE64[(input[input_index] & 0b00000011) << 4];
            output[output_index++] = '=';
            output[output_index++] = '=';
            break;
        }

        // Second 6 bits: take last 2 bits of current byte + first 4 bits of next byte
        output[output_index++] = BASE64[((input[input_index] & 0b00000011) << 4) |
                                        ((input[input_index + 1] & 0b11110000) >> 4)];

        // --- Case 2: Only 2 bytes left ---
        if ((input_index + 2) == input_length) {
            // Take last 4 bits of next byte, shifted left 2
            output[output_index++] = BASE64[(input[input_index + 1] & 0b00001111) << 2];
            output[output_index++] = '=';
            break;
        }

        // Third 6 bits: take last 4 bits of next byte + top 2 bits of the following byte
        output[output_index++] = BASE64[((input[input_index + 1] & 0b00001111) << 2) |
                                        ((input[input_index + 2] & 0b11000000) >> 6)];

        // Fourth 6 bits: take bottom 6 bits of the third byte
        output[output_index++] = BASE64[input[input_index + 2] & 0b00111111];

        // Move to next 3-byte block
        input_index += 3;
    }

    // Null terminate
    output[output_index] = '\0';
    return;
}

int main() {
    const char *text = "Man";  // Example input
    char encoded[100];         // Output buffer

    base64_encode(text, strlen(text), encoded);

    printf("Input  : %s\n", text);
    printf("Output : %s\n", encoded);  // Should print "TWFu"

    return 0;
}
