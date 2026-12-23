## 0.11.0

Trust only auth's published key set for access tokens (micronaut-utility-beans 3.0.0): tokens signed with the former
shared HS512 key are refused, and the key set loads at startup and refreshes in the background, so requests never fetch
keys themselves.

## 0.10.0

Verify access tokens with the shared `TokenVerifier` (micronaut-utility-beans 2.3.0): RS256 tokens signed by a key in
auth's published key set are accepted alongside legacy HS512 tokens, which still need `signingKey`.

Upgrade datastore-client to 4.2.1, secure-http-utils to 3.3.0 and gradle-acceptance-plugin to 3.0.2.

## 0.9.1

Update dependencies and move to versioning plugin.

## 0.9.0

Upgrade to Micronaut 5.0.0, Java 25, Gradle latest. Update dependencies.

## 0.8.0

Update dependencies and send test and deploy events

## 0.7.0

Improve bean wiring and upgrade dependencies

## 0.6.0

Add security to unsecured endpoints and improve docs.

## 0.5.0

Move to Java 17, Micronaut from Java 8 Jackson/Jersey
