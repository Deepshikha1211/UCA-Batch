#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Base64 Alphabet
static const char ALPHABET[] =
    "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

// Reverse lookup table for decoding
static int INV_ALPHABET[128];

// Initialize inverse lookup table (like static block in Java)
void init_inverse_alphabet() {
    for (int i = 0; i < 128; i++) {
        INV_ALPHABET[i] = -1; // mark invalid initially
    }
    for (int i = 0; i < 64; i++) {
        INV_ALPHABET[(int)ALPHABET[i]] = i;
    }
}

// Function to encode byte array to Base64 string
char* base64_encode(const unsigned char* data, int length) {
    // Each 3 bytes of input = 4 Base64 chars
    int encodedLen = ((length + 2) / 3) * 4;
    char* encoded = (char*)malloc(encodedLen + 1);
    if (!encoded) return NULL;

    int i = 0, j = 0;
    while (i < length) {
        // Get up to 3 bytes from input
        int b0 = data[i++] & 0xFF;
        int b1 = (i < length) ? data[i++] & 0xFF : 0;
        int b2 = (i < length) ? data[i++] & 0xFF : 0;

        // Combine into 24-bit block
        int block = (b0 << 16) | (b1 << 8) | b2;

        // Extract 6-bit chunks and map to Base64 characters
        encoded[j++] = ALPHABET[(block >> 18) & 0x3F];
        encoded[j++] = ALPHABET[(block >> 12) & 0x3F];
        encoded[j++] = (i - 1 < length) ? ALPHABET[(block >> 6) & 0x3F] : '=';
        encoded[j++] = (i < length) ? ALPHABET[block & 0x3F] : '=';
    }

    // Null terminate
    encoded[encodedLen] = '\0';
    return encoded;
}

// Function to decode Base64 string 
unsigned char* base64_decode(const char* base64, int* outLen) {
    int len = strlen(base64);
    int padding = 0;

    if (len >= 2 && base64[len - 1] == '=' && base64[len - 2] == '=') padding = 2;
    else if (len >= 1 && base64[len - 1] == '=') padding = 1;

    *outLen = (len * 6) / 8 - padding;
    unsigned char* decoded = (unsigned char*)malloc(*outLen);
    if (!decoded) return NULL;

    int i = 0, byteIndex = 0;
    while (i < len) {
        int c0 = (base64[i] == '=') ? 0 : INV_ALPHABET[(int)base64[i]];
        int c1 = (base64[i + 1] == '=') ? 0 : INV_ALPHABET[(int)base64[i + 1]];
        int c2 = (base64[i + 2] == '=') ? 0 : INV_ALPHABET[(int)base64[i + 2]];
        int c3 = (base64[i + 3] == '=') ? 0 : INV_ALPHABET[(int)base64[i + 3]];

        int block = (c0 << 18) | (c1 << 12) | (c2 << 6) | c3;

        if (byteIndex < *outLen) decoded[byteIndex++] = (block >> 16) & 0xFF;
        if (byteIndex < *outLen) decoded[byteIndex++] = (block >> 8) & 0xFF;
        if (byteIndex < *outLen) decoded[byteIndex++] = block & 0xFF;

        i += 4;
    }
    return decoded;
}

int main() {
    init_inverse_alphabet();
    const char* text = "Hello";
    char* encoded = base64_encode((const unsigned char*)text, strlen(text));
    printf("Encoded: %s\n", encoded);
    int decodedLen = 0;
    unsigned char* decoded = base64_decode(encoded, &decodedLen);
    printf("Decoded: %s\n", decoded);
    free(encoded);
    free(decoded);
    return 0;
}

