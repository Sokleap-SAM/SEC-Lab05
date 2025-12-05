# Lab-05

## Task1

### Execution:

You have to run `Main.java`

### Comment:

- Implemented Thread extension and Runnable interface for each thread reads one file from `bunchOfFiles` folder to count words, lines, and characters, and measures its processing time.

### Output:

![task1 output](./assets/task1.png)

## Task2

### Execution:

You have to run `Main2.java`

### Comment:

- Implements the Producer-Consumer pattern using a shared Priority Queue to manage items based on priority.
- Shared Buffer: create Priority Queue as shared buffer to ensure consumers always retrieve the highest priority item first. It must be thread-safe to safely handle the maximum capacity of 10.
- Participants: two Producer threads generate random priority items, and three Consumer threads process them.
- Producers wait when the buffer is full.
- Consumers wait when the buffer is empty.
- Result: run threads for 30 seconds to see the buffer's changing state, and final result.

### Output:

![task2 output](./assets/task2.png)

## Task3

### Execution:

You have to run `Main3.java`

### Comment:

- Uses three different thread pool types to process 20 URL simulation tasks (which involve random delays up to 5 seconds).
- Worker Task: Each task simulates downloading a page using Thread.sleep(), logs the activity, and must handle a max 10-second timeout.
- Comparison: The FixedThreadPool, CachedThreadPool, and SingleThreadExecutor are run sequentially to compare their performance (total execution time).
- Result: The CachedThreadPool is expected to be the fastest because it dynamically creates enough threads to handle concurrent waiting/delay times.

### Output:

![task3 output](./assets/task3.png)

## Task4

### Execution:

You have to run `Main4.java`

### Comment: 

The difference between synchronized and non-synchronized:
- SYNCHRONIZED ($1000.00): This balance is accurate ($1000). Threads are requiring to finish operations in a sequential manner and providing a lock, the synchronized keyword ensures data integrity.
- NON-SYNCHRONIZED ($868.14): wrong amount (not $1000), due to concurrent access to the shared balance variable, the threads encountered a race condition, overwriting each other's modifications and corrupting the data.

### Output: 

![task4 output](./assets/task4.png)
