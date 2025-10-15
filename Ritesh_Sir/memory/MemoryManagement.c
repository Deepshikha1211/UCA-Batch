#include <stdio.h>
#include <stdlib.h>
#include <string.h>

//Max memory size (memory ka total space)
#define MAX_MEMORY_SIZE 1000

//Memory block structure
typedef struct Block {
  int start_address; //Start of block
  int size; //block size
  int is_free; //1 = Free, 0 = Allocated
  int process_id; //Allocated to which PID
  struct Block* next;
} Block;

//Global head of the linked list
Block* memory_head = NULL;
int allocated_memory = 0;

// ---UTILITY FUNCTIONS ---

//Initialize the memory
void init_memory() {
  if(memory_head != NULL) free(memory_head);

  //initialize memory as single free block
  memory_head = (Block*)malloc(sizeof(Block));
  if(memory_head == NULL) {
     perror("Initial memory allocation failed");
     exit(EXIT_FAILURE);
  }

  memory_head -> start_address = 0;
  memory_head -> size = MAX_MEMORY_SIZE;
  memory_head -> is_free = 1;
  memory_head -> process_id = 0;
  memory_head -> next = NULL;
  allocated_memory = 0;
  printf("Memory system initialized with %d units of FREE space.\n", MAX_MEMORY_SIZE);
}

void display_memory_map() {
   printf("\n--- Current Memory Map (OS View) ---\n");
   printf("Total Used Memory: %d / %d\n", allocated_memory, MAX_MEMORY_SIZE);

   Block* current = memory_head;
   int free_blocks_count = 0;
   int total_free_space = 0;

   while (current != NULL) {
     const char* status = current->is_free ? "FREE" : "ALLOCATED";
     printf("| Start: %4d | Size: %4d | Status: %10s | PID: %d |\n", current->start_address, current->size, status, current->process_id);
     if(current->is_free) {
        free_blocks_count++;
        total_free_space += current->size;
    }
    current = current->next;
   }

    printf("------------------------------------\n");
    printf("Total FREE Space: %d units in %d fragments.\n", total_free_space, free_blocks_count);
    if (free_blocks_count > 1 && total_free_space > 0) {
        printf("External Fragmentation is present (Space divided into smaller chunks).\n");
    }
}

//---CORE FUNCTION: FIRST-FIT ALLOCATION ---

void allocated(int process_id, int size) {
  if(size <= 0) {
     printf("Process %d allocation failed: Size must be positive.\n", process_id);
        return;
  }

  Block* current = memory_head;

  // First-Fit
  while (current != NULL) {
    if (current->is_free && current->size >= size) {
      // Check for splitting
      if(current->size > size) {
        //Make a new Free block with remaining empty space
        Block* new_free_block = (Block*)malloc(sizeof(Block));
        if(new_free_block == NULL) {
          perror("Memory allocation failed for new free block");
          return;
        }

     //Details of new free block
     new_free_block->start_address = current->start_address + size;
     new_free_block->size = current->size - size;
     new_free_block->is_free = 1;
     new_free_block->process_id = 0;
     new_free_block->next = current->next;

    current->size = size;
    current->next = new_free_block;

    printf("First-Fit: Allocated %d units to Process %d at address %d. Block split.\n", size, process_id, current->start_address);
            } else {
                //no split
                printf("First-Fit: Allocated %d units to Process %d at address %d. No split.\n", size, process_id, current->start_address);
            }
   //Final update for the allocated block
   current->is_free = 0;
   current->process_id = process_id;
   allocated_memory += size;
   return;
 }

 current = current->next;
}

//If suitable size block not found
 printf("First-Fit: Allocation failed for Process %d (Size %d). No suitable FREE block found.\n", process_id, size);
}

//---CORE FUNCTION: DEALLOCATION & MERGE---

void free_memory(int process_id) {
  Block* current = memory_head;
  int found = 0;

  //Find Process ID
  while(current!=NULL) {
    if(current->is_free == 0 && current->process_id == process_id) {
       printf("Deallocating %d units from Process %d at address %d.\n", current->size, process_id, current->start_address);


    allocated_memory -= current->size;
    current->is_free = 1;
    current->process_id = 0;
    found = 1;

    //Check and Merge with the NEXT block if it is FREE
    if(current->next != NULL && current->next->is_free == 1) {
      Block* next_block = current->next;
      current->size += next_block->size; //add the size
      current->next = next_block->next;
      free(next_block); //Free the memory
      printf("Merged with next FREE block.\n");
    }

  }
   current = current->next;
}

if(!found) {
   printf("Deallocation failed: Process %d not found or already free.\n", process_id);
    }
}

int main() {
  init_memory();
  display_memory_map();

 //Initial Allocation
 allocated(101, 250); //P1 (250)
 allocated(102, 100); //P2 (100)
 allocated(103, 350); //P3 (350)
 display_memory_map();

 //Deallocation
 free_memory(102);
 free_memory(101);
 display_memory_map();

 allocated(104, 150);
 display_memory_map();

 allocated(105, 450); 
 display_memory_map();

 free_memory(103); 
 free_memory(104);
 display_memory_map();

 Block* current_clean = memory_head;
    Block* next_block;
    while (current_clean != NULL) {
        next_block = current_clean->next;
        free(current_clean);
        current_clean = next_block;
    }
    
    return 0;
} 
