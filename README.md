# UC3-OOPS

This project demonstrates the technical transition from basic string concatenation to more sophisticated memory management in Java.

## Overview

By replacing the traditional plus operator (`+`) with the `String.join()` method, the application optimizes how the "OOPS" visual pattern is constructed in the console. The code refactoring specifically addresses the performance issues caused by string immutability, which otherwise generates excessive temporary objects during the rendering process.

## Key Improvements

- **Memory Efficiency**: Reduces the creation of intermediate string objects.
- **Performance**: Improves execution speed by minimizing string concatenations.
- **Readability**: Enhances code structure and maintainability.
- **User Experience**: Maintains the original banner layout without changes to the output.

## Running the Code

Compile and run the Java program:

```bash
javac OOPS.java
java OOPS
```

This will display the "OOPS" banner using the optimized `String.join()` method.

## Comparison

The project includes both the original concatenation-based approach and the refactored `String.join()` version for comparison. The refactored code utilizes static methods to reduce the software's memory footprint without altering the external user experience.