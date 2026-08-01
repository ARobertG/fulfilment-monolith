# Questions

Here we have 3 questions related to the code base for you to answer. It is not about right or wrong, but more about what's the reasoning behind your decisions.

1. In this code base, we have some different implementation strategies when it comes to database access layer and manipulation. If you would maintain this code base, would you refactor any of those? Why?

**Answer:**

Yes, I would consider refactoring the database access layer to make the implementation more consistent across the application.
Currently, there are different approaches being used. For example, some parts of the code use Panache repositories with a clear repository abstraction, while other parts directly interact with entities or contain persistence-related logic closer to the resource layer.
I would try to standardize the approach by keeping database operations isolated behind repository interfaces (ports), with implementations in the adapter layer. The domain and use cases should not need to know whether the data comes from a database, an external service, or another source.

The main benefits would be:
- Better separation of responsibilities.
- Easier unit testing because use cases can be tested using mocked repository interfaces.
- Easier future changes if the persistence technology changes.
- More consistent code organization, especially as the application grows. 
But, I would avoid doing a large rewrite immediately. I would gradually refactor the existing code when touching those areas, keeping the application working while improving consistency.

----

2. When it comes to API spec and endpoints handlers, we have an Open API yaml file for the `Warehouse` API from which we generate code, but for the other endpoints - `Product` and `Store` - we just coded directly everything. What would be your thoughts about what are the pros and cons of each approach and what would be your choice?

**Answer:**
Both approaches have advantages and disadvantages.
Using OpenAPI-first development has the advantage of having a clear API contract before implementation. It improves communication between teams, allows automatic generation of interfaces/models, reduces inconsistencies between documentation and implementation, and makes API changes easier to track.
The disadvantages are that it introduces an additional generation step and developers need to understand the specification format and tooling. Small API changes may require updating the specification and regenerating code.
Implementing endpoints directly in code is simpler initially and gives developers more flexibility. It can be faster for small projects or internal APIs. However, it can lead to documentation becoming outdated, inconsistent API responses, and more manual work to keep clients synchronized.

Hence, for a production system, I would prefer an API-first approach using OpenAPI because APIs are contracts between systems. It provides better collaboration and long-term maintainability. 

----


3. Given the need to balance thorough testing with time and resource constraints, how would you prioritize and implement tests for this project? Which types of tests would you focus on, and how would you ensure test coverage remains effective over time?

**Answer:**
3. Given the need to balance thorough testing with time and resource constraints, how would you prioritize and implement tests for this project? Which types of tests would you focus on, and how would you ensure test coverage remains effective over time?

Answer:

I would prioritize tests based on business impact and complexity rather than trying to achieve maximum coverage everywhere.

First, I would focus on unit tests for the domain use cases because they contain the main business rules. For example:
- Warehouse creation validations.
- Location capacity validation.
- Warehouse replacement rules.
- Store and warehouse fulfilment constraints (Based on the bonus task).

These tests would provide fast feedback and verify that the most important rules cannot be accidentally broken.

Second, I would add integration tests for the database repositories and REST endpoints. These tests would verify that persistence works correctly and that the API behaves correctly from the user's perspective.

I would also add tests for important failure scenarios, such as:
- Creating a warehouse with an invalid location.
- Exceeding warehouse capacity.