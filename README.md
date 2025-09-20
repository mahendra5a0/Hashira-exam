# Polynomial Constant Finder

## Problem
Given JSON input containing polynomial roots in different bases, find the constant term `c` of the polynomial.

The constant is calculated as:

```
c = (-1)^(k-1) × (product of first k roots)
```

where `k` is given in the JSON.

## How to Compile & Run

1. Compile:
   ```bash
   javac -cp .:json.jar PolynomialConstantFinder.java
   ```

2. Run with input file:
   ```bash
   java -cp .:json.jar PolynomialConstantFinder < testcase1.json
   ```

## Example

**Input (`testcase1.json`):**
```json
{
    "keys": { "n": 4, "k": 3 },
    "1": { "base": "10", "value": "4" },
    "2": { "base": "2", "value": "111" },
    "3": { "base": "10", "value": "12" },
    "6": { "base": "4", "value": "213" }
}
```

**Output:**
```
-336
```
