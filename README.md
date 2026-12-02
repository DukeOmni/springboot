# Welcome to Learning Area for Springboot-JPA

## JPA and Hibernate basics
 JPA is the specification compared with Hibernate which is the implementation.
### Pagination and Sort
Methods such findAll() or derived findAllBy() risks loading every entity on memory causing
OutOfMemoryError, also hibernate has to manage every fetched object and in case of lazy relations
can trigger n+1 problem, tying DB connection and request thread for a long time. Pagination
solves that, also prevent DOS attacks.

Sorting makes viewing data easy, spring inserts inside pageable object.

### Slice
Slice solves the problem of count() query, which pagination may cause. Slice don't worry about
all the rows, so it fits infinite scrolling or a show more, button.

