# Lab 3 — Pizza Factory (Maven)

CSE 2102 Software Engineering — Lab 3

## What this system does

The Pizza Factory from Lab 2, rebuilt as a Maven project. A PizzaStore
delegates creation to a PizzaFactory, which produces one of four pizza types
(Cheese, Greek, Pepperoni, GlutenFree). Each pizza implements prepare(),
bake(), cut(), and box().

## Build

    mvn clean compile

## Run

    mvn exec:java -Dexec.mainClass=Main

or, after compile:

    java -cp target/classes Main

## Test

    mvn test

Tests (JUnit 4):
- CheesePizzaTest - verifies CheesePizza implements the Pizza contract
- PizzaFactoryTest - verifies the factory returns the right concrete type and rejects unknown names
- PizzaStoreTest - verifies the store orders, prepares, and returns a pizza via the factory
- PizzaTest - verifies shared Pizza behavior

Expected: OK, 16 tests.

## Architecture

Pizza is the base with prepare/bake/cut/box. Four concrete pizzas
(CheesePizza, GreekPizza, PepperoniPizza, GlutenFreePizza) extend it.
PizzaFactory creates pizzas by type. PizzaStore holds a PizzaFactory and
orderPizza() calls factory.createPizza then runs the four steps. Main
instantiates PizzaStore and orders each pizza type.

```
                  +-------------------+
                  |       Pizza       |  <<abstract>>
                  | prepare()         |
                  | bake()            |
                  | cut()             |
                  | box()             |
                  +---------^---------+
                            | extends
        +-----------+-------+-------+-----------+
        |           |               |           |
  CheesePizza   GreekPizza   PepperoniPizza  GlutenFreePizza

  +-------------------+  creates   +-------------------+
  |   PizzaFactory    | ---------> |       Pizza       |
  +-------------------+            +-------------------+
            ^
            | holds
  +-------------------+
  |    PizzaStore     | <--------- Main
  | orderPizza(type)  |
  +-------------------+
```

### Pattern discussion

- Factory pattern: PizzaFactory.createPizza(String type) centralizes object
  creation. PizzaStore asks the facotry to new CheesePizza(). Adding a new
  pizza type means adding a subclass and one branch in the factory.
- Liskov Substitution Principle: every concrete pizza is a valid substitute
  for Pizza. PizzaStore.orderPizza() depends only on Pizza, so any new pizza
  type works without touching the store.
- Template method (informal): Pizza defines the ordered steps
  (prepare, bake, cut, box); subclasses supply the specifics.
