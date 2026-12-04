# Security Findings

`com.datadoghq:datadog-api-client-security-findings`

## Description

Findings, triage, findings automation rules, vulnerabilities and SBOMs.

Search and triage security findings, create cases and tickets for them, and manage automation rules.

List vulnerabilities and vulnerable assets, get SBOMs, and import vulnerabilities from third-party scanners.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-security-findings</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-security-findings:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.securityfindings.v2.api.SecurityFindingsApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.listFindings", true);
    SecurityFindingsApi apiInstance = new SecurityFindingsApi(defaultClient);
    System.out.println(apiInstance.listFindings());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
