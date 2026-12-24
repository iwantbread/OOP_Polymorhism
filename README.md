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