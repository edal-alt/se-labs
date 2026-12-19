# Lab 1 — Hybrid Vehicle Inheritance (Java)

CSE 2102 Software Engineering — Lab 1

Original Lab 1 source zip was corrupted and could not be extracted.
This README documents the lab from its specification.

## What it does

GasolineInterface and ElectricInterface implemented by HybridVehicle.
CarRunner computes MPG (gas mode), MPGe (electric mode - miles/kWh * 33.7),
and average MPG (MPG + MPGe) / 2.

## Build / run

    javac c/*.java
    java -cp . c.CarRunner

## Test (JUnit 4)

    javac -cp "junit-4.13.2.jar;hamcrest-core-1.3.jar" c/*.java u/*.java
    java -cp "junit-4.13.2.jar;hamcrest-core-1.3.jar;." org.junit.runner.JUnitCore u.TestMeTests

## Architecture

GasolineInterface and ElectricInterface are two interfaces; HybridVehicle
implements both. CarRunner instantiates HybridVehicle and calls the calc methods.

## Architecture Diagram

```
        +---------------------+          +---------------------+
        | GasolineInterface   |          |  ElectricInterface  |
        | +calcGasMPG()       |          | +calcMPGe()         |
        | +setMilesfromGas()  |          | +setElectricMiles() |
        | +setGallonsfromGas()|          | +setTotalkWh()      |
        +----------+----------+          +----------+----------+
                   ^                                ^
                   | implements                     | implements
                   +----------+          +----------+
                              |          |
                          +---v----------v---+
                          |  HybridVehicle   |
                          |  (both energy    |
                          |   modes)         |
                          +--------+---------+
                                   ^
                                   | creates
                          +--------+---------+
                          |    CarRunner     |
                          |  main() demo     |
                          +------------------+
```

## Pattern discussion

- Interface segregation / polymorphism: gas and electric are separate interfaces;
  HybridVehicle implements both, so callers depend on the interface, not the
  concrete class (Dependency Inversion).
- Liskov Substitution: a HybridVehicle is substitutable wherever a
  GasolineInterface or ElectricInterface is expected.
