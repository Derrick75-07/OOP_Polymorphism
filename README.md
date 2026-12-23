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

## Lab 9 - Java Interfaces

The Lab 9 code is in the package `ie.atu.lab9`. Run `ie.atu.lab9.Main`.

| Type             | Kind      | Purpose                                          |
|------------------|-----------|--------------------------------------------------|
| `Printable`      | Interface | Requires `getDisplayText()`                      |
| `Identifiable`   | Interface | Requires `getId()` (optional extension)          |
| `Product`        | Class     | Copied from Lab 8                                |
| `Book`           | Class     | Extends `Product` and implements `Printable`     |
| `Invoice`        | Class     | Implements `Printable` and `Identifiable`        |
| `Customer`       | Class     | Implements `Printable`                           |
| `DisplayService` | Class     | Displays every item in an `ArrayList<Printable>` |
| `Main`           | Class     | Creates the objects and runs the service         |

### Lab 9 output

```text
Java Programming | Base price: 45.0 | Author: John Smith | Final price: 40.5
Invoice: INV-1001 | Total: 75.0
OOP Explained | Base price: 30.0 | Author: Jane Murphy | Final price: 27.0
Customer: Alex Murphy | Email: alex@example.com
Invoice ID: INV-1002
```

### Lab 9 reflection

**1. What is the difference between `extends` and `implements`?**
`extends` inherits fields and methods from a parent class, and a class can extend only one class. `implements` means the class agrees to provide the methods an interface requires, and a class can implement several interfaces. `Book` does both: it extends `Product` and implements `Printable`.

**2. Why is `Invoice` not a subclass of `Product`? Why can both `Book` and `Invoice` implement `Printable`?**
An invoice is not a product. It is a record with an invoice number and a total, so making it extend `Product` would model it wrongly. `Printable` only says that an object can produce display text. Both classes can do that, so both can implement it even though they are not related.

**3. Why does Java reject `first.calculatePrice()` when `first` is declared as `Printable`?**
The compiler checks the declared type, not the real object. `Printable` only declares `getDisplayText()`, so `calculatePrice()` cannot be found, even though the object is a `Book`.

**4. How does the loop in `DisplayService` select the correct method for each object?**
The loop makes the same call, `item.getDisplayText()`, every time. At runtime Java looks at the real object and runs that class's version, so no `if` statement or cast is needed.

**5. What error did you observe when you removed the interface method from `Invoice`, and why?**
The compiler reported: `Invoice is not abstract and does not override abstract method getDisplayText() in Printable`. `Invoice` had promised to implement `Printable` but no longer provided the required method. Removing only `public` gave a different error about weaker access privileges, because interface methods are public.

**6. Why could you add `Customer` without modifying `DisplayService`?**
`DisplayService` depends only on `Printable`. `Customer` implements `Printable`, so it can go in the same list and be displayed without any change to the service.

### Lab 9 debugger observations

The breakpoint was on the line inside the loop in `DisplayService`.

| Iteration | Declared type | Object type |
|-----------|---------------|-------------|
| 1         | `Printable`   | `Book`      |
| 2         | `Printable`   | `Invoice`   |
| 3         | `Printable`   | `Book`      |
| 4         | `Printable`   | `Customer`  |

The loop contains one method call, but the method that runs changes with the object.
