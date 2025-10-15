#include <stdio.h>

/* 1) sign: return 1 if x>0, 0 if x==0, -1 if x<0 */
int sign(int x) {
    return (!!x) | (x >> 31);
}

/* 2) conditional: behave like x ? y : z */
int conditional(int x, int y, int z) {
    int cond = !!x;           /* 1 if x != 0, else 0 */
    int mask = ~cond + 1;     /* -cond: 0xFFFFFFFF if cond==1, else 0 */
    return (mask & y) | (~mask & z);
}

/* 3) bang: compute !x (logical not) without using ! */
int bang(int x) {
    int neg = ~x + 1;         /* -x */
    int combined = x | neg;   /* if x != 0, MSB of combined will be 1 */
    int sign = combined >> 31;/* sign is -1 for nonzero, 0 for zero */
    return sign + 1;          /* -1 + 1 = 0 for nonzero; 0 + 1 = 1 for zero */
}

/* 4) invert: flip n bits of x starting at position p (LSB position 0) */
int invert(int x, int p, int n) {
    int mask = ((1 << n) + ~0) << p; /* (1<<n)-1 then shifted to start at p */
    return x ^ mask;                 /* XOR flips the bits under the mask */
}

/* small test harness (optional) */
int main() {
    printf("sign(130) = %d\n", sign(130));   /* 1 */
    printf("sign(-23) = %d\n", sign(-23));   /* -1 */
    printf("sign(0) = %d\n\n", sign(0));     /* 0 */

    printf("conditional(2,4,5) = %d\n", conditional(2,4,5)); /* 4 */
    printf("conditional(0,4,5) = %d\n\n", conditional(0,4,5)); /* 5 */

    printf("bang(3) = %d\n", bang(3)); /* 0 */
    printf("bang(0) = %d\n\n", bang(0)); /* 1 */

    /* invert example:
       x = 0b01011100 (0x5C = 92)
       invert x, p=2, n=3 => flip bits 2,3,4:
       0b01011100 -> flip bits -> 0b01100100 (0x64 = 100)
    */
    int x = 0x5C;
    printf("invert(0x5C, p=2, n=3) = 0x%X\n", invert(x,2,3)); /* 0x64 */
    return 0;
}
