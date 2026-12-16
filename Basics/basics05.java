package Basics;

public class basics05 {
    
}
// Thread
// A thread is the smallest unit of execution 
// managed by the operating system's scheduler 
// (in the usual Java platform-thread model).

// Chrome Browser
// At the same time:
// - One activity handles user interactions.
// - Another performs network operations.
// - Another handles rendering.
// - Other activities perform background work.
// These activities can be handled by different threads.

// Important characteristics of threads
// Threads belonging to the same process generally share:
// - Heap memory.
// - Code section.
// - Global/static data.
// - Process resources.
// But each thread has its own:
// - Stack.
// - Program counter.
// - Thread execution state.