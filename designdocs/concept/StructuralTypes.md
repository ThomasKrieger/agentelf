Nominal typing emphasizes semantic identity and explicitly declared relationships. Structural typing emphasizes capabilities and substitutability.

we transform types asnd there by explicit say this we use this type
we might have classes which work with everything whitch is srutural compatibible?


Explicit semantic identity

Two types can have identical structures but represent different concepts.
record CustomerId(String value) {}
record OrderId(String value) {}


Both contain a String, but they represent different concepts. A nominal type system distinguishes them.



Prevention of accidental type compatibility

Structural typing accepts types when their structures match. Nominal typing requires an explicit declared relationship.

This prevents accidentally passing an OrderId where a CustomerId is expected.



Domain modeling

Nominal types allow developers to express domain concepts independently of their implementation.

For example:
interface Money { }
interface Distance { }


Even if both are internally represented by a double, they have different meanings and operations.



Encapsulation of implementation details

The public identity of a type does not depend on its internal structure.

You can change the implementation without necessarily changing the type's identity or its relationships with other types.



Controlled compatibility

Compatibility is explicitly defined through declarations such as implements, extends, or type aliases (depending on the language).

Structural typing can create unintended compatibility simply because two types happen to have the same members.



Better API design

APIs can communicate intended abstractions rather than implementation requirements.

For example, an API can require a CustomerRepository instead of accepting any object that happens to have a findCustomer() method.



Explicit abstraction boundaries

Nominal types make architectural boundaries visible.

For example, PaymentService, InventoryService, and ShippingService remain distinct abstractions even if they expose identical method signatures.



Safer refactoring

Changing the structure of a type does not automatically change its identity.

Adding or removing methods does not necessarily affect which other types are compatible with it.



More meaningful compiler errors

The compiler can report semantic mismatches rather than merely structural mismatches.

For example, passing a UserId instead of a ProductId produces a meaningful type error even if both wrap integers.



Explicit modeling of relationships

Developers can deliberately define subtype relationships instead of having them emerge implicitly from structural compatibility.


Structural typing also has advantages:
- Ad-hoc polymorphism: Types can be compatible without modifying their original declarations.
- Decoupling: Consumers depend on capabilities rather than declared inheritance relationships.
- Composability: Small interfaces and records can be combined without introducing explicit nominal hierarchies.
- Extensibility: Third-party types can satisfy an interface without implementing it explicitly.
- Reduced boilerplate: No need to declare relationships solely to establish compatibility.
  A deeper theoretical distinction
  One particularly interesting distinction is between identity and substitutability.

Nominal typing answers:
Which types have explicitly declared that they belong to the same type hierarchy?

Structural typing answers:
Which types provide the structure required by this abstraction?

These are different questions.