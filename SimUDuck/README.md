# `SimUDuck`
## The Challenge
We are working on the **SimUDuck** application, a simulation game that displays different types of duck species swimming and making sounds.

Currently, `Duck` is an abstract class where each subclass implements its own `display()` method. However, as new behaviors (such as flying or different quacking styles) are introduced, relying purely on inheritance makes the design rigid.

Our mission is to refactor and design the duck behaviors using the **`Strategy Pattern`**. Along the way, we will apply core **Design Principles** and provide a clear explanation for each one we use.

This is how our app looks like right now:

![first_uml_design.png](src/img/first_uml_design.png)

## What We Will Cover
- Identifying what varies and needs to be encapsulated
- Decoupling behaviors from the `Duck` class hierarchy using the **`Strategy Pattern`**
- Explaining the **Design Principles** behind each architectural decision

