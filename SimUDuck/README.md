# SimUDuck
## `The Challenge`
We are working on the **SimUDuck** application, a simulation game that displays different types of duck species swimming and making sounds.

Currently, `Duck` is an abstract class where each subclass implements its own `display()` method. However, as new behaviors (such as flying or different quacking styles) are introduced, relying purely on inheritance makes the design rigid.

Our mission is to refactor and design the duck behaviors using the **`Strategy Pattern`**. Along the way, we will apply core **Design Principles** and provide a clear explanation for each one we use.

This is how our app looks like right now:

![first_uml_design.png](src/img/first_uml_design.png)

## What We Will Cover
- Identifying what varies and needs to be encapsulated
- Decoupling behaviors from the `Duck` class hierarchy using the **`Strategy Pattern`**
- Explaining the **Design Principles** behind each architectural decision

## Design Principles Covered
- <i>Identify the aspects of your application that vary and separate them from what stays the same:
  In other words, if you’ve got some aspect of your code that is
  changing, say with every new requirement, then you know you’ve
  got a behavior that needs to be pulled out and separated from all
  the stuff that doesn’t change<i />. <br /> Briefly `Take what varies and “encapsulate” it so it won’t affect the rest of your code.`
- <i>Programm to an interface not an implemenentation.<i />
- <i>Don't Repeat yourself `DRY`. <i/>
- <i>Favor Composition over inheritance :<i/> Each duck has a FlyBehavior and a QuackBehavior to which it
  delegates flying and quacking. When you put two classes together like this you’re using
  composition. And we talk about the `HAS-A relationship`.

When it comes to the Stratedy Pattern think about a `family of algorithm`. 
Here in the SimUDuck design,the algorithms represents things a Duck would do (different way of quacking of flying).
<br/>

<i>The Big picture on encapsulated behaviours<i/>

![encapsulated_behaviours.png](src/img/encapsulated_behaviours.png)

`The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable.
Strategy lets  the algorithm vary independently from
clients that use it`.