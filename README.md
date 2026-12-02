# Welcome to Learning Area for Springboot-JPA

## JPA and Hibernate basics
 JPA is the specification compared with Hibernate which is the implementation.
### Need for annotations
@Entity and @Table are not the same. Entity is required, without it hibernate ignores the class, and override default naming using property "name".
Table is used for naming, schema, catalog, uniqueConstraints, indexes, and overrides entity and default spring naming strategy.
@Id is required in every entity class. Speaking of identities, always use wrapper classes, because the default on those is null which is not ambiguous so save() updates without any extra code.
@GeneratedValue is optional, use only if the JPA should create the ID. The strategies are: IDENTITY, slow(doesnt support batch insert) because it makes a insert immediately to get the id back. SEQUENCE best performance, preallocate ids (which you can specify the size with allocationSize), UUID needs his on branch.

@Column options: nullable, length and unique
Basic types, @Enumerated (use STRING, not ORDINAL) and @Lob 