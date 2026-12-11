# Multi-Organization

`com.datadoghq:datadog-api-client-multi-org`

## Description

Organization groups, memberships, policies, and connections between organizations.

Manage connections between organizations. Org connections allow for controlled sharing of data between different Datadog organizations. See the [Cross-Organization Visibiltiy](https://docs.datadoghq.com/account_management/org_settings/cross_org_visibility/) page for more information.

Manage organization groups, memberships, policies, policy overrides, and policy configurations.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-multi-org</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-multi-org:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.multiorg.v2.api.OrgConnectionsApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    OrgConnectionsApi apiInstance = new OrgConnectionsApi(defaultClient);
    System.out.println(apiInstance.listOrgConnections());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
