#include <stdio.h>
#include <stdlib.h>

// Structure for memory block
typedef struct Block {
    int start_address;
    int size;
    int is_free;
    struct Block* next;
} Block;

Block* head = NULL;

// Function to create initial memory
void create_memory(int total_size) {
    head = (Block*)malloc(sizeof(Block));
    head->start_address = 0;
    head->size = total_size;
    head->is_free = 1;
    head->next = NULL;
}

// Function to allocate memory
void allocate_memory(int size) {
    Block* current = head;
    while (current != NULL) {
        if (current->is_free && current->size >= size) {
            if (current->size > size) {
                // Split block
                Block* new_free_block = (Block*)malloc(sizeof(Block));
                new_free_block->start_address = current->start_address + size;
                new_free_block->size = current->size - size;
                new_free_block->is_free = 1;
                new_free_block->next = current->next;

                current->size = size;
                current->next = new_free_block;
            }
            current->is_free = 0;
            printf("Allocated %d units at address %d\n", size, current->start_address);
            return;
        }
        current = current->next;
    }
    printf("Not enough memory to allocate %d units!\n", size);
}

// Function to free memory
void free_memory(int start_address) {
    Block* current = head;
    while (current != NULL) {
        if (current->start_address == start_address && !current->is_free) {
            current->is_free = 1;
            printf("Freed block at address %d\n", start_address);

            // Merge with next block if free
            if (current->next && current->next->is_free) {
                current->size += current->next->size;
                Block* temp = current->next;
                current->next = current->next->next;
                free(temp);
            }
            return;
        }
        current = current->next;
    }
    printf("Block not found at address %d\n", start_address);
}

// Function to compact memory (remove external fragmentation)
void compact_memory() {
    Block* current = head;
    Block* prev_alloc = NULL;
    int free_space = 0;

    // Collect all free memory and remove free blocks
    while (current) {
        if (current->is_free) {
            free_space += current->size;
            if (prev_alloc) {
                prev_alloc->next = current->next;
            } else {
                head = current->next;
            }
            Block* temp = current;
            current = current->next;
            free(temp);
        } else {
            prev_alloc = current;
            current = current->next;
        }
    }

    // Add a single large free block at the end
    if (free_space > 0) {
        Block* new_free = (Block*)malloc(sizeof(Block));
        new_free->start_address = (prev_alloc) ? prev_alloc->start_address + prev_alloc->size : 0;
        new_free->size = free_space;
        new_free->is_free = 1;
        new_free->next = NULL;

        if (prev_alloc) {
            prev_alloc->next = new_free;
        } else {
            head = new_free; // if all blocks were free
        }
    }

    printf("Memory compacted. All free space combined.\n");
}

// Function to display memory blocks
void display_memory() {
    Block* current = head;
    printf("\nMemory Layout:\n");
    while (current != NULL) {
        printf("[Address: %d | Size: %d | %s] -> ",
               current->start_address,
               current->size,
               current->is_free ? "FREE" : "ALLOCATED");
        current = current->next;
    }
    printf("NULL\n");
}

// Main function
int main() {
    int total_size, choice, size, start_address;

    printf("Enter total memory size: ");
    scanf("%d", &total_size);
    create_memory(total_size);

    while (1) {
        printf("\n---- MENU ----\n");
        printf("1. Allocate Memory\n");
        printf("2. Free Memory\n");
        printf("3. Compact Memory\n");
        printf("4. Display Memory\n");
        printf("5. Exit\n");
        printf("Enter choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter size to allocate: ");
                scanf("%d", &size);
                allocate_memory(size);
                break;
            case 2:
                printf("Enter start address of block to free: ");
                scanf("%d", &start_address);
                free_memory(start_address);
                break;
            case 3:
                compact_memory();
                break;
            case 4:
                display_memory();
                break;
            case 5:
                exit(0);
            default:
                printf("Invalid choice!\n");
        }
    }
    return 0;
}
