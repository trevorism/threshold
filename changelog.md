## 0.14.0

Use micronaut-utility-beans 3.0.3 (micronaut-security-utils 4.1.0): a request whose token arrives while a cold instance
is still loading the published key set waits for it instead of being rejected with 401. Start from a JDK AOT cache
trained at deploy time and compile with C1 only, so a cold instance is ready in about half the time without a burst of
compilation memory.

## 0.13.1

An invalid threshold is refused with 400 and the validation message, and fetching a threshold that does not exist
returns 404; both used to return 500.

## 0.13.0

Use micronaut-utility-beans 3.0.2 and secure-http-utils 3.4.0: an app token is fetched once per process, shared by
concurrent callers, and refreshed a minute before it expires, so the acceptance suite mints one token per run instead of
one per scenario.

## 0.12.0

Upgrade to Micronaut platform 5.2.11 and Gradle 9.9.4, and run controllers on virtual threads
(`thread-selection: AUTO`), so a slow downstream call no longer holds up other requests on the instance. Libraries
aligned with the platform: micronaut-utility-beans 3.0.1. Upgraded gson 2.15.0.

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
