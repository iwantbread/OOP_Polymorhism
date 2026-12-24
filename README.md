# OOP – Polymorphism

This lab demonstrates inheritance, polymorphism and dynamic method dispatch through an online product catalogue.

## Reflection

1. **Reference type vs object type:** The reference type determines which methods can be called at compile time. The object type determines which overridden method runs at runtime.

2. **Why does p.getAuthor() fail?** The Product class does not contain a getAuthor() method, even when the object being referenced is a Book.

3. **Why does calculatePrice() return different results?** Each subclass overrides the method with its own pricing rules. Java selects the correct implementation at runtime.

4. **What is the purpose of @Override?** It allows the compiler to check that a method correctly overrides an existing superclass method.

5. **Why did ProductService not need to change?** ProductService works with Product references, allowing new subclasses to be introduced without changing the service.

## Debugger observation

The declared reference type remained Product while the runtime object type changed from Book to Software.

## Expected final results

| Product | Final price |
|---|---:|
| Java Programming | €40.50 |
| Video Editor | €64.00 |
| Notebook | €10.00 |
| Headphones | €95.00 |
| Keyboard | €47.50 |
| Total | €257.00 |

## AI assistance

ChatGPT assisted with lab guidance.

## Lab 9 – Interfaces in Java

### Reflection

1. **What is the difference between extends and implements?**  
   Extends allows a class to inherit fields and methods from a parent class. Implements allows a class to follow the contract defined by an interface.

2. **Why is Invoice not a subclass of Product?**  
   An invoice is not a product. However, both Book and Invoice can implement Printable because both can provide display text.

3. **Why does first.calculatePrice() fail?**  
   The reference type is Printable, which does not declare a calculatePrice() method.

4. **How does DisplayService select the correct method?**  
   Java uses dynamic method dispatch to execute the getDisplayText() implementation belonging to the actual object.

5. **What happens when the interface method is removed from Invoice?**  
   The compiler reports that Invoice does not implement the required getDisplayText() method. This demonstrates that interfaces enforce a contract.

6. **Why could Customer be added without modifying DisplayService?**  
   DisplayService depends on the Printable interface rather than individual classes. Any class implementing Printable can be added to the collection.

### Console output

```text
Java Programming | Base price: 45.0 | Author: John Smith | Final price: 40.5
Invoice: INV-1001 | Total: 75.0
OOP Explained | Base price: 30.0 | Author: Jane Murphy | Final price: 27.0
Customer: Alex Murphy | Email: alex@example.com
```

### AI assistance

ChatGPT assisted with lab guidance.