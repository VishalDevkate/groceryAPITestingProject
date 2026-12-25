# Grocery & Google Maps API Testing Project

A Java and Maven project for learning and practicing REST API test automation with REST Assured and TestNG. It contains examples for the Simple Grocery Store API, the Rahul Shetty Academy Google Maps API, request and response specifications, POJO models, file operations, OAuth-style requests, TestNG concepts, and Allure reporting.

## Features

### Grocery Store API collection

The `groceryAPI` package exercises the Simple Grocery Store API end-to-end:

- Check API availability with `/status`
- Retrieve all products or one product
- Create a new cart
- Add an item to a cart
- Generate an access token
- Create an order
- Delete an item
- Share generated values such as cart IDs, tokens, product IDs, and order IDs through `Global.properties`

The main suite is [`testng.xml`](testng.xml). It runs the grocery tests in package order and intentionally leaves `DeleteAnItem` disabled in the suite.

### Google Maps API collections

The project includes two Google Maps testing styles:

- `googleMapsDummy` demonstrates straightforward REST Assured requests for add, get, update, and delete place operations. `gMaptestng.xml` uses the base examples, while `gMap2testng.xml` demonstrates payload variants and parameter-driven alternatives.
- `googleMapSpecBuilder` demonstrates reusable `RequestSpecification` and `ResponseSpecification` objects, POJO serialization/deserialization, JSON payload files, and Allure REST Assured filters.

[`testng_allure_forgoogleMapSpecBuilder.xml`](testng_allure_forgoogleMapSpecBuilder.xml) runs the SpecBuilder and POJO examples, and is the suite configured as Maven's default suite.

### Supporting examples

- `basicOperationsWithoutGlobalVariables` shows REST Assured calls with values kept in local examples.
- `payLoads` and `pojoClasses` contain JSON payload and Java model examples.
- `testngConcepts` covers assertions, priorities, dependencies, parameters, Excel data, and TestNG annotations.
- `javaConcepts` contains small Java classes and property-file examples.
- `someOtherAPIs` demonstrates file download, file upload, and OAuth request examples.

## Tech Stack

- Java 17
- Apache Maven
- REST Assured 7
- TestNG 7
- Hamcrest
- Jackson and Gson
- Apache POI
- Allure TestNG and Allure REST Assured

## Project Structure

```text
.
├── pom.xml
├── testng.xml
├── gMaptestng.xml
├── gMap2testng.xml
├── testng_allure_forgoogleMapSpecBuilder.xml
└── src
    └── test
        ├── java
        │   ├── basicOperationsWithoutGlobalVariables/
        │   ├── googleMapsDummy/
        │   ├── googleMapSpecBuilder/
        │   ├── groceryAPI/
        │   ├── javaConcepts/
        │   ├── payLoads/
        │   ├── pojoClasses/
        │   ├── someOtherAPIs/
        │   ├── testngConcepts/
        │   └── util/
        └── resources/
            └── allure.properties
```

## Prerequisites

- JDK 17 or later
- Maven 3.8 or later
- Internet access to the external demo APIs
- Allure Commandline for viewing reports in an HTML browser

Verify the installed tools:

```bash
java -version
mvn -version
allure --version
```

## Setup

Clone the repository and enter the project directory:

```bash
git clone https://github.com/VishalDevkate/groceryAPITestingProject.git
cd groceryAPITestingProject
```

Install dependencies and compile the project:

```bash
mvn clean test-compile
```

Run from the repository root because several examples load files with relative paths.

## Configuration

The grocery suite reads `src/test/java/util/Global.properties`, including:

- `base_url` - grocery API base URL
- `Token` - access token used to create orders
- `cartID` - cart ID created during the workflow
- `productID` - product/item ID
- `orderID` - order ID created during the workflow
- `place_id` - Google Maps place ID

The project writes generated IDs and tokens back to this properties file. Update the values only when an example requires a fresh cart, token, or place. Do not commit real credentials or secrets.

Google Maps examples use the public demo key and base URL configured in the source or `googleMap.properties`. Other external APIs may require the account-specific values used by the original example.

## Running Tests

The Maven build is configured to run `testng_allure_forgoogleMapSpecBuilder.xml` by default:

```bash
mvn clean test
```

Run the grocery store suite explicitly:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

Run a Google Maps suite explicitly:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=gMaptestng.xml
```

Run the second Google Maps suite:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=gMap2testng.xml
```

Run the SpecBuilder, POJO, and Allure suite explicitly:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng_allure_forgoogleMapSpecBuilder.xml
```

TestNG suite XML files can also be opened and run from IDEs such as IntelliJ IDEA or Eclipse after importing the project as a Maven project.

## Test Reports

Maven writes the standard TestNG output to `test-output/`. Allure results are generated in `target/allure-results/`.

Generate and open an Allure report:

```bash
mvn allure:report
allure serve target/allure-results
```

## Example Workflows

### Grocery Store API

1. Start with `GetStatus2` to verify that the API is available.
2. Run `GetAllProducts2` or `getAProductDetails2`.
3. Run `CreateNewCart`.
4. Run `AddItemToCart` using the generated `cartID`.
5. Run `CcreateAccessToken` if a valid token is required.
6. Run `CreateOrder` using the cart ID and token.

For a clean run, replace generated values in `Global.properties` with new, valid values where appropriate. Some workflow steps depend on state created by earlier calls.

### Google Maps API

1. Run `AddPlace1` or an add-place SpecBuilder example.
2. Save the returned `place_id`.
3. Get, update, and delete the place using that ID.

The place ID is not guaranteed to remain valid indefinitely because the demo API is external.

## TestNG Concepts Demonstrated

- `@Test` methods and priorities
- Hard and soft assertions
- Method and group dependencies
- Parameter and Excel-driven test data
- Static request/response specifications
- Properties files and generated runtime state

## Troubleshooting

- **Tests cannot find properties or payload files:** run Maven from the repository root.
- **Windows path separators do not work on Linux/macOS:** update the sample file paths to cross-platform paths such as `src/test/java/util/Global.properties` where applicable.
- **Google Maps or grocery API calls fail:** verify internet access and whether the public demo service is currently available.
- **A cart, token, place ID, or order ID is rejected:** generate a fresh value by running the corresponding creation test.
- **Allure command is unavailable:** install Allure Commandline, or inspect the raw Maven/TestNG and Allure result directories.

## Contributing

1. Fork the repository.
2. Create a feature branch:

   ```bash
   git checkout -b feature/my-api-example
   ```

3. Keep new tests independent where possible and place shared configuration in a properties file or specification class.
4. Run the relevant Maven/TestNG suite before opening a pull request.
5. Do not commit generated reports, live tokens, or personal credentials.

## License

No license file is currently included. All rights remain with the repository owner unless a license is added.
