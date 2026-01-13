package org.example;

class Counter1 {
      static int totalCreated = 1;   // class-level (shared by all objects)
     int count = 0;                 // object-level (each object has its own copy)

    Counter1() {                    // constructor (runs on every new object)
        totalCreated++;            // increment shared counter
        count++;                   // increment this object's counter
    }
}

