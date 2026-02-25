Assumption:
No device table exists in this environment.
Therefore, no foreign key constraint is created for device_id.


## DB Used
h2 database for lightweight and temporary connection

## Port : 8080

## Postman collection with testcases
[Postman collection] (./device-notes.postman_collection.json)

## Validation
Request validation added using @Valid with @RestControllerAdvice for error handeling

## Header security
Header security added based on the OncePerRequestFilter

## CORS, token Security, Swagger avoided for making lightweight and api based project