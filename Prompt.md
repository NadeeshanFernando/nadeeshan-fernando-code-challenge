# AI Collaboration Challenge - Bulk Operations Feature

## Feature Request
Add a product update feature that allows users to perform basic update actions (price updates, category changes, deletion) with appropriate confirmation responses and error handling.

## 1. AI Tool Selection

**Which AI tool would you choose and why?**

I would choose ChatGPT (with Claude 3.5 Sonnet as an alternative) because it is effective at understanding existing Java 21 and Spring Boot codebases, especially service and repository layer patterns. It helps produce clean, maintainable implementations, suggests edge cases, and assists with writing meaningful unit tests. The tool also supports iterative development, allowing design discussion first, followed by implementation, refinement, and test hardening.

## 2. Comprehensive Prompt

**Write your complete prompt including context about the codebase architecture and any constraints:**

You are assisting with implementing a bulk product update feature in a Java 21 + Spring Boot application called Product Inventory Tracker.

The existing codebase follows a layered architecture where Product is the domain model persisted via a ProductRepository (Spring Data repository). ProductService contains business logic and maps Product objects to ProductDTO objects, which are used for outbound responses. Existing APIs and DTOs should remain stable. Unit tests already exist and use Mockito for repository stubbing.

The feature to implement should allow bulk operations on products, including price updates, category changes, and deletion. The bulk operation should accept a list of product IDs and an operation definition, such as setting a new price, changing a category, or deleting products.

The operation should return a clear response indicating the number of requested updates, the number of successful updates, and a list of failed product IDs with reasons such as product not found or invalid input.

Validation rules should be applied, including ensuring prices are valid (greater than zero or per existing domain rules), categories are non-blank, and the list of product IDs is not empty. If some product IDs do not exist, the operation should not fail entirely unless explicitly required; instead, it should return partial success with detailed failure information.

Constraints include not breaking existing APIs or service methods, following clean code principles with clear naming and small focused methods, using Java 21 features where appropriate (such as Stream.toList), using Optional for potentially missing repository results, and avoiding inefficient O(n²) patterns when more direct approaches are available. Changes should remain focused on the bulk operations feature without unrelated refactoring.

The implementation should propose a clean design for representing bulk operations, execute them efficiently at the service layer (preferably fetching products in a single call such as findAllById when available), persist updates using saveAll, and handle deletions using deleteAllById or deleteAll where appropriate. Unit tests should be provided to cover happy paths, partial success scenarios, validation failures, and correctness of the response summary.

## 3. Collaboration Approach

**How would you iterate and collaborate with the AI tool to implement this feature?**

I would collaborate with the AI in iterative steps. First, I would ask it to analyze and summarize the existing codebase flow, including repository, service, and DTO mapping. Next, I would request a small design proposal for the bulk operations feature, including request and response structures and service entry points, and review it for clarity and testability.

Then, I would implement one bulk operation at a time (such as bulk price updates), including unit tests, and repeat the process for category updates and deletion using the same structure. Afterward, I would refine the implementation by adding edge case handling, partial success behavior, and detailed error reporting. Finally, I would ask the AI to review the solution as if it were a pull request, focusing on readability, naming, test quality, and unnecessary complexity, and ensure all tests pass successfully.
