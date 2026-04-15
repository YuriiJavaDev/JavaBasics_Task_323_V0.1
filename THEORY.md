## The relationship between polymorphism and abstract classes.

### 1. Abstract Classes and Methods

Sometimes in life (and in programming) you want to say, "Well, I don't know how exactly this is done, but I know exactly what it should be!" For example, all animals should be able to make a sound, but exactly what that sound is depends on the individual animal. For cases like these, Java invented abstract classes and abstract methods.

An abstract class is a class that cannot be instantiated directly (you can't write new Animal() if Animal is abstract), but can be inherited from. Such a class can contain both regular (implemented) methods and abstract methods—that is, methods declared but not implemented.

An abstract method is a method without a body. It is declared using the abstract keyword and must be implemented in subclasses (unless the subclass itself is abstract).

#### Real-World Example

Let's say we have a zoo app. We want all animals to have a **makeSound()** method, but we don't know what sound they make. So we create an abstract class:

```java
public abstract class Animal {
    public abstract void makeSound(); // Abstract method
}
```

And individual animals implement this method in their own way:

```java
public class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof-woof!");
    }
}

public class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}
```

Now, if someone tries to create **new Animal()**, the compiler will immediately say, "Sorry, but abstract animals don't exist in nature!" This is useful: you guarantee that only concrete animals with specific behavior will exist in the program.

### 2. Polymorphism through Abstraction

**Abstraction** is the definition of a common interface for a group of objects. An abstract class defines this common interface: it specifies which methods must be implemented by all descendants.

Polymorphism and abstraction work together: an abstract class ensures that all descendants have the required methods, and polymorphism allows these methods to be called through a reference to the base type.

#### Example: Creating a Zoo

Let's create a small zoo. We have an abstract class **Animal** and several of its descendants:

```java
public abstract class Animal {
    public abstract void makeSound();
}
```

```java
public class Cow extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Moo!");
    }
}
```

```java
public class Duck extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Quack quack!");
    }
}
```

Now we can create an array of animals:

```java
    Animal[] zoo = {
        new Dog(),
        new Cat(),
        new Cow(),
        new Duck()
    };
    
    for (Animal animal : zoo) {
        animal.makeSound(); // The "correct" method will be called for each animal
    }
```

Each object in the array is a specific animal, but for the code, it's simply **Animal**. Thanks to polymorphism and abstraction, we can be sure that every object has a **makeSound()** method, and it will work correctly.

### 3. Using Abstract Classes for Polymorphism

Let's look at a more practical example. Imagine we're developing an application for managing employees. We have different types of employees: managers, developers, testers. They all share a common **work()** method, but they implement it differently.

#### Abstract Class Employee

```java
public abstract class Employee {
    protected String name;
    
    public Employee(String name) {
        this.name = name;
    }
    
    public abstract void work();
}
```

#### Concrete Subclasses

```java
public class Manager extends Employee {
    public Manager(String name) {
        super(name);
    }
    
    @Override
    public void work() {
        System.out.println(name + "manages the team.");
    }
}
    
public class Developer extends Employee {
    public Developer(String name) {
        super(name);
    }
    
    @Override
    public void work() {
        System.out.println(name + "writes code.");
    }
}

public class Tester extends Employee {
    public Tester(String name) {
        super(name);
    }
    
    @Override
    public void work() {
        System.out.println(name + "tests the application.");
    }
}
```

#### Using Polymorphism

Now we can create an array of employees and call the **work()** method on each one:

```java
    Employee[] employees = {
        new Manager("Anna"),
        new Developer("Ivan"),
        new Tester("Maria")
    };
    
    for (Employee e : employees) {
        e.work();
    }
```

**Result:**

```java
Anna manages the team.
Ivan writes the code.
Maria tests the application.
```

Note: we don't know (and don't want to know!) in the loop what type of employee we have. We simply call **work()**, and each object does its own thing.

### 4. Useful nuances

**Method Implementation Guarantee**

An abstract class forces all descendants to implement the required methods. If you forget to implement an abstract method in a subclass, the compiler will immediately shame you: "You must do this!"

**Generic Interface**

Code that works with an array or list of an abstract type (**Employee[], List<Animal>**) can be completely generic. You can add new subclasses without changing the main code.

**Protection against rogue objects**

Since an abstract class cannot be created directly, no one can accidentally create an object of an "unclear" type that does not implement the required methods.

#### Theory and Syntax: How to Declare an Abstract Class and Method

- An abstract class is declared using the **abstract** keyword before **class**. - An abstract method is declared using the **abstract** keyword and has no body (only a semicolon).
- A class with at least one abstract method must be abstract.
- A class that inherits an abstract class must implement all of its abstract methods or be abstract itself.

**Diagram**

```java
public abstract class Animal {
    public abstract void makeSound();
    }
    
    public class Cat extends Animal {
        @Override
        public void makeSound() {
            System.out.println("Meow!");
        }
}
```

### 5. Common Errors When Working with Abstract Classes

**Error №1: Attempting to create an object of an abstract class.**

Code like **new Animal()** won't compile. Abstract classes are like assembly instructions for furniture without the actual pieces: you can't assemble the object until a concrete subclass exists.

**Error №2: Forgetting to implement an abstract method in a subclass.**

If you declare an abstract method but don't implement it in the derived class (and don't make the class abstract either), the compiler will be upset and display an error.

**Error №3: Forgetting about access modifiers.**

An overridden method cannot have a stricter access modifier than the base class. For example, if the abstract method was **public**, then the implementation must also be **public** (not **protected** or **private**).

**Error №4: Attempting to use an abstract method with a body.**

An **abstract** method cannot have a body, otherwise the compiler will roll its eyes and say, "Make up your mind—either abstract or implementation!"

**Error №5: Polymorphism doesn't work for static methods.**

Polymorphism only works for non-static methods. Static methods aren't overridden—they're hidden, so the behavior when called depends on the variable type, not the actual object.

<aside>
💡

**Task 0_1**

Create:
- abstract class `Animal`
- abstract method `makeSound()`
- classes:
- `Dog`
- `Cat`
---

#### 🔹 Additional:

Create a `ZooWorker` class with the method:

```java
void makeAnimalSound(Animal animal)
```

---

#### 🔹 Task:

1. Call `makeSound()` inside the method
2. In `main`:
- create `ZooWorker`
- pass `Dog` and `Cat` to the method
3. Explain:
- why the same method works differently?
</aside>

<aside>
💡

**Task 0_2**

Create:

```java
abstract class Employee
```

#### 🔹 Inside:

- field `name`
- method:

```java
void startWork() {
System.out.println(name + "starts work");
}
```

- abstract method:

```java
abstract void doWork();
```

---

#### 🔹 Subclasses:

- `Developer`
- `Manager`

---

#### 🔹 Task:

1. Implement `doWork()` in each class
2. Create a method:

```java
void process(Employeee)
```

which:

- calls `startWork()`
- then `doWork()`

---

#### 🔹 Question:

Why shouldn't `startWork()` be overridden, but `doWork()` is?

</aside>

<aside>
💡

**Task 0_3**

Given code:

```java
abstract class Animal {
    abstract void makeSound();
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Bark");
    }
    
    void fetch() {
        System.out.println("Fetch!");
    }
}

class Trainer {
    void train(Animal animal) {
        animal.makeSound();
        animal.fetch();
    }
}
```

---

#### 🔹 Task:

1. Find the error
2. Why doesn't the code compile?
3. Suggest **2 different ways to fix it**
4. Which one is better from an OOP perspective? Why? </aside>

<aside>
💡

**Task 0_4**

Create:

```java
abstract class Vehicle
```

#### 🔹 Inside:

```java
void move() {
    System.out.println("Vehicle starts moving");
}
```

```java
abstract void moveSpecific();
```

---

#### 🔹 Subclass:

`Car`

---

#### 🔹 Task:

Override the behavior so that when called:

```java
    Vehicle v = new Car();
    v.move();
```

output:

```
Vehicle starts moving
Car is moving
```

---

#### 🔹 Limitation:

❗ You can't change the `main` code

❗ You must use `super`

</aside>

<aside>
💡

**Task 0_5**

What will the program output?

```java
abstract class Animal { 
    void makeSound() { 
        System.out.println("Animal"); 
    }
}

class Dog extends Animal { 
    @Override 
    void makeSound() { 
        System.out.println("Dog"); 
    }
}

class Cat extends Animal { 
    void makeSound(String s) { 
        System.out.println("Cat " + s); 
    }
}

public class Main { 
    public static void main(String[] args) { 
        Animal a1 = new Dog(); 
        Animal a2 = new Cat(); 
    
        a1.makeSound(); 
        a2.makeSound(); 
    }
}
```
---

#### 🔹 Questions:

1. What's the output?
2. Why doesn't `Cat` behave like `Dog`?
3. Is this overriding or overloading?
4. Where's the catch?
