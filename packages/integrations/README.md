# Integrations

`com.datadoghq:datadog-api-client-integrations`

## Description

Third-party SaaS, collaboration and notification integrations.

Manage your Datadog Anthropic Usage and Costs integration accounts and account resources
directly through the Datadog API. See the
[Anthropic Usage and Costs integration page](https://docs.datadoghq.com/integrations/anthropic-usage-and-costs/) for
more information.

Manage your Datadog ChatGPT Enterprise integration accounts and account resources
directly through the Datadog API. See the
[ChatGPT Enterprise integration page](https://docs.datadoghq.com/integrations/chatgpt-enterprise/) for
more information.

Manage your Datadog Claude Compliance integration accounts and account resources
directly through the Datadog API. See the
[Claude Compliance integration page](https://docs.datadoghq.com/integrations/anthropic-compliance-logs/) for
more information.

Manage your Datadog Cloudflare integration directly through the Datadog API. See the [Cloudflare integration page](https://docs.datadoghq.com/integrations/cloudflare/) for more information.

Manage your Datadog Confluent Cloud integration accounts and account resources directly through the Datadog API. See the [Confluent Cloud page](https://docs.datadoghq.com/integrations/confluent_cloud/) for more information.

Manage your Datadog CoreWeave integration accounts and account resources
directly through the Datadog API. See the
[CoreWeave integration page](https://docs.datadoghq.com/integrations/coreweave/) for
more information.

Manage your Datadog Databricks integration accounts and account resources directly
through the Datadog API. See the
[Databricks integration page](https://docs.datadoghq.com/integrations/databricks/) for
more information.

Manage your Datadog Elastic Cloud integration accounts and account resources
directly through the Datadog API. See the
[Elastic Cloud integration page](https://docs.datadoghq.com/integrations/elastic-cloud/) for
more information.

Manage your Datadog Fastly integration accounts and services directly through the Datadog API. See the [Fastly integration page](https://docs.datadoghq.com/integrations/fastly/) for more information.

Manage your Datadog GitHub Costs integration accounts and account resources
directly through the Datadog API. See the
[GitHub Costs integration page](https://docs.datadoghq.com/integrations/github-costs/) for
more information.

Configure your [Datadog Google Chat integration](https://docs.datadoghq.com/integrations/google-hangouts-chat/)
directly through the Datadog API.

The Integrations API is used to list available integrations
and retrieve information about their installation status.

Manage your Jira Integration. Atlassian Jira is a project management and issue tracking tool for teams to coordinate work and handle tasks efficiently.

Configure your [Datadog Microsoft Teams integration](https://docs.datadoghq.com/integrations/microsoft_teams/)
directly through the Datadog API. Note: These endpoints do not support legacy connector handles.

Manage your Datadog Nebius Cloud integration accounts and account resources
directly through the Datadog API. See the
[Nebius Cloud integration page](https://docs.datadoghq.com/integrations/nebius_cloud/) for
more information.

Configure your [Datadog Okta integration](https://docs.datadoghq.com/integrations/okta/) directly through the Datadog API.

Manage your Datadog OpenAI Audit Logs integration accounts and account resources
directly through the Datadog API. See the
[OpenAI Audit Logs integration page](https://docs.datadoghq.com/integrations/openai-audit-logs/) for
more information.

Manage your Datadog OpenAI Codex integration accounts and account resources
directly through the Datadog API. See the
[OpenAI Codex integration page](https://docs.datadoghq.com/integrations/openai-codex/) for
more information.

Configure your [Datadog Opsgenie integration](https://docs.datadoghq.com/integrations/opsgenie/)
directly through the Datadog API.

Manage your ServiceNow Integration. ServiceNow is a cloud-based platform that helps organizations manage digital workflows for enterprise operations.

Configure your [Datadog Slack integration](https://docs.datadoghq.com/integrations/slack/)
directly through the Datadog API.

Manage your Datadog Snowflake integration accounts
directly through the Datadog API. See the
[Snowflake integration page](https://docs.datadoghq.com/integrations/snowflake_web/) for
more information.

Configure your [Datadog Statuspage integration](https://docs.datadoghq.com/integrations/statuspage/)
directly through the Datadog API.

Manage your Datadog Temporal Cloud OpenMetrics integration accounts and account resources
directly through the Datadog API. See the
[Temporal Cloud OpenMetrics integration page](https://docs.datadoghq.com/integrations/temporal-cloud-openmetrics/) for
more information.

Manage your Datadog Twilio integration accounts and account resources directly
through the Datadog API. See the
[Twilio integration page](https://docs.datadoghq.com/integrations/twilio/) for
more information.

Manage web integration accounts programmatically through the Datadog API.
See the [Web Integrations page](https://app.datadoghq.com/integrations) for more information.

Configure your [Datadog Webhooks integration](https://docs.datadoghq.com/integrations/webhooks/)
directly through the Datadog API.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-integrations</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-integrations:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.integrations.v2.api.AnthropicUsageAndCostsIntegrationApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.listAnthropicUsageAndCostsIntegrationAccounts", true);
    AnthropicUsageAndCostsIntegrationApi apiInstance = new AnthropicUsageAndCostsIntegrationApi(defaultClient);
    System.out.println(apiInstance.listAnthropicUsageAndCostsIntegrationAccounts());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
