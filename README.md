# OOP_Polymorphism

Polymorphism lab: an online product catalogue in Java.

## Running the project

The project uses Java 21 and Maven. Open it in IntelliJ IDEA and run `ie.atu.lab8.Main`.

## Classes

| Class            | Purpose                                   | Discount |
|------------------|-------------------------------------------|----------|
| `Product`        | Superclass with the shared name and price | None     |
| `Book`           | Adds `author`                             | 10%      |
| `Software`       | Adds `licenceType`                        | 20%      |
| `Electronics`    | Adds `warrantyMonths`                     | 5%       |
| `ProductService` | Stores, displays and totals the products  | -        |
| `Main`           | Creates the products and runs the service | -        |

## Console output

```text
Java Programming | Base price: 45.0 | Author: John Smith
Final price: 40.50
Video Editor | Base price: 80.0 | Licence: Annual
Final price: 64.00
Notebook | Base price: 10.0
Final price: 10.00
Headphones | Base price: 100.0 | Warranty: 24 months
Final price: 95.00
Keyboard | Base price: 60.0 | Warranty: 12 months
Final price: 57.00
Total: 266.50
```

## Total check

| Products in the catalogue               | Total  |
|-----------------------------------------|--------|
| Original three products                 | 114.50 |
| After adding the headphones             | 209.50 |
| After adding the keyboard (second item) | 266.50 |

Prediction for the keyboard: 60.00 less 5% is 57.00, and 209.50 + 57.00 = 266.50. The program gave the same result.

## Reflection

**1. What is the difference between the reference type and the object type in `Product p = new Book(...)`?**
The reference type is `Product`. It is fixed at compile time and controls which methods can be called through `p`. The object type is `Book`. It is the real object at runtime and controls which overridden method runs.

**2. Why does `p.getAuthor()` fail to compile when `p` refers to a `Book`?**
The compiler only looks at the reference type. `Product` does not declare `getAuthor()`, so the call is rejected even though the object is really a `Book`.

**3. Why does `product.calculatePrice()` return different results for different products in the same loop?**
Java chooses the method from the object's type at runtime. A `Book` runs the version with 10% off, `Software` runs the version with 20% off, and a plain `Product` returns the base price. This is dynamic method dispatch.

**4. What is the purpose of `@Override` and how does it help detect mistakes?**
`@Override` tells the compiler that a method is meant to replace one from the superclass. If the name or parameters are wrong, such as `calculateprice()`, the code does not compile. Without it, Java would treat the misspelled method as a new one and the discount would never be applied.

**5. Why did `ProductService` not need to change when `Electronics` was introduced?**
`ProductService` only uses `Product` references. `Electronics` is a `Product`, so it can go in the same list, and its own `toString()` and `calculatePrice()` run automatically.

## Debugger observations

The breakpoint was on the first `System.out.println(item)` from step 4.

| Point in the program             | Declared type | Object type |
|----------------------------------|---------------|-------------|
| At the breakpoint                | `Product`     | `Book`      |
| After `item = new Software(...)` | `Product`     | `Software`  |

The variable stayed a `Product` reference, but the object it referred to changed from a `Book` to a `Software`.
