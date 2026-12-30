Comparison of Inheritance, Composition, and Aggregation (Java - Lecture 3)

+----------------------+-----------------------------------+-------------------------------------+-------------------------------------+
| Feature              | Inheritance                       | Composition                         | Aggregation                         |
+----------------------+-----------------------------------+-------------------------------------+-------------------------------------+
| Relationship Type    | "is-a" (является)                 | "is-part-of" / "owns" (владеет)     | "has-a" / "uses" (имеет/использует) |
| Strength / Coupling  | Strong / Tight (сильная)          | Strong (сильная, часть не существует| Weak / Loose (слабая)               |
|                      |                                   | без целого)                         |                                     |
| Object Lifecycle     | Subclass inherits characteristics | Dependent: if whole is destroyed,   | Independent: both objects survive   |
|                      | of superclass                     | part cannot exist without it        | individually                        |
| Java Keyword/Syntax  | extends (and super for parent)    | private final Field (constant,      | private Field (can be changed via   |
|                      |                                   | initialized in constructor)         | setter)                             |
| Code Reuse           | Reuses superclass code & allows   | Good for strict ownership           | Better for code reuse               |
|                      | method overriding (@Override)     |                                     |                                     |
| Example in this repo | Animal -> Mammal -> Dog / Cat     | Car owns Engine                     | Car has Driver                      |
+----------------------+-----------------------------------+-------------------------------------+-------------------------------------+
