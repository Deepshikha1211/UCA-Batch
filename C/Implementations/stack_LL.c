#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <assert.h>
#include <limits.h>

/**
 * struct Node that represents each element of the stack
 */
struct Node {
    int item;
    struct Node* next;
};

/**
 * Global Variables
 */
struct Node* top = NULL;
int N = 0;

/**
 * isEmpty function - checks if the stack is empty
 * returns true if the stack is empty
 */
bool isEmpty() {
    return top == NULL;
}

/**
 * Returns the number of elements in the stack
 * return the number of items in the stack
 */
int size() {
    return N;
}

/**
 * Push Operation
 * Adds a new element on the top of the stack
 */
void push(int item) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->item = item;
    newNode->next = top;
    top = newNode;
    N++;
}

/**
 * Pop Operation
 * Removes and returns the top element of the stack
 * returns top element
 */
int pop() {
    if (isEmpty()) {
        return INT_MIN;
    }
    struct Node* temp = top;
    int item = temp->item;
    top = top->next;
    free(temp);
    N--;
    return item;
}

/**
 * Peek Operation
 * returns the top element without removing it
 */
int peek() {
    if (isEmpty()) {
        return INT_MIN;
    }
    return top->item;
}

/**
 * Test function to verify correctness
 */
void testStack() {
    push(100);
    push(200);
    push(300);

    assert(size() == 3);
    assert(isEmpty() == false);

    assert(peek() == 300);
    assert(pop() == 300);
    assert(peek() == 200);
    assert(pop() == 200);
    assert(pop() == 100);

    assert(isEmpty() == true);
    assert(size() == 0);
}

/**
 * Main function
 */
int main() {
    testStack();
    printf("All stack operations are done successfully!\n");
    return 0;
}
