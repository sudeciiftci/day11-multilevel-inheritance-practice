# Java Multilevel Inheritance Practice

This project demonstrates **multilevel inheritance** in Java, where a class extends another class that is already a child.

## Classes Included

### Employee → Developer → SeniorDeveloper
- Shows a **3-level inheritance chain**.
- `SeniorDeveloper` inherits from `Developer`, which inherits from `Employee`.
- Demonstrates:
  - Constructor chaining with `super`
  - Accessing methods from all levels
- Adds extra features like programming language and experience.

### EnergySource → RenewableEnergy → SolarPlant
- Real-world example of energy systems.
- Demonstrates:
  - Reuse of base methods
  - Extending functionality step by step
- Includes:
  - Base energy calculation
  - Efficiency-based energy
  - Solar energy production comparison

## Purpose
To understand:
- Multilevel inheritance
- Method reuse across multiple levels
- `super` keyword usage
- Extending functionality step by step
