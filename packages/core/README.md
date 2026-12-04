# com.datadoghq:datadog-api-client-core

This artifact is the runtime core of the Datadog Java client packages: configuration, authentication, HTTP, retries,
compression, servers, errors, pagination and serialization. Each client package depends on it; add the packages of the
APIs you use, and they bring this artifact with them.

## Usage

The client packages build on the `ApiClient` of this artifact:

```java
import com.datadog.api.client.core.ApiClient;

ApiClient defaultClient = ApiClient.getDefaultApiClient();
```

Pass `defaultClient` to the API constructors of a client package's `v1` or `v2` namespace.

`com.datadog.api.client.core.ApiClient` is a different class from `com.datadog.api.client.ApiClient` of the
`com.datadoghq:datadog-api-client` artifact, and each has its own `getDefaultApiClient()`. Settings made on one don't
reach calls through the other. A file that uses both names one of them fully qualified.

`ApiClient.getDefaultApiClient()` reads the API keys from `DD_API_KEY` and `DD_APP_KEY`, and the site from `DD_SITE`.
It's recommended to create an instance of `ApiClient` per thread in a multithreaded environment.

### Authentication

To set the keys in code, call `configureApiKeys` with a map of the secrets the operations need:

```java
HashMap<String, String> secrets = new HashMap<>();
secrets.put("apiKeyAuth", "<YOUR API KEY>");
secrets.put("appKeyAuth", "<YOUR APPLICATION KEY>");
defaultClient.configureApiKeys(secrets);
```

### Unstable Endpoints

The client packages include access to Datadog API endpoints while they are in an unstable state and may undergo
breaking changes. An extra configuration step is required to enable these endpoints:

```java
defaultClient.setUnstableOperationEnabled("<Version>.<OperationName>", true);
```

where `<Version>` is `v1` or `v2` and `<OperationName>` is the name of the method used to interact with that endpoint.
The client starts with no switches and records any key, so `isUnstableOperation` is `false` until a key is set, and a
mistyped key isn't reported until the call fails with `Unstable operation '<OperationName>' is disabled`.

### Changing Server

When talking to a different server, like the `eu` instance, change the `serverVariables` on your client:

```java
HashMap<String, String> serverVariables = new HashMap<String, String>();
serverVariables.put("site", "datadoghq.eu");
defaultClient.setServerVariables(serverVariables);
```

### Disable compressed payloads

If you want to disable GZIP compressed responses, set the `compress` flag on your client:

```java
defaultClient.setCompress(false);
```

### Enable requests logging

If you want to enable requests logging, set the `debugging` flag on your client:

```java
defaultClient.setDebugging(true);
```

### Enable Retry

To enable the client to retry when rate limited (status 429) or status 500 and above:

```java
defaultClient.enableRetry(true);
```

The interval between two attempts is the `x-ratelimit-reset` response header when available, and otherwise
`Math.pow(backOffMultiplier, retryCount) * backOffBase`, with the fields of `RetryConfig`.

### Timeouts

Set the connect and read timeouts in milliseconds; 0, the default, means no timeout:

```java
defaultClient.setConnectTimeout(5000);
defaultClient.setReadTimeout(30000);
```

### Configure proxy

Provide a custom `connectorProvider` to the client's `ClientConfig`, such as Jersey's `ApacheConnectorProvider`:

```java
ClientConfig clientConfig = defaultClient.getClientConfig().connectorProvider(new ApacheConnectorProvider());
clientConfig.property(ClientProperties.PROXY_URI, "http://127.0.0.1:80");
defaultClient.setClientConfig(clientConfig);
```

## Generated-code surface

Members marked `@SdkProtectedApi` are called by the generated client packages. They keep backward compatibility within
a core major and are not meant for direct use. The generated packages also use these members, which you may call:

- `ApiClient`: `getDefaultApiClient`, `parameterToPairs`, `parameterToString`, `escapeString`,
  `isUnstableOperationEnabled` and `getLogger`;
- the classes `Pair`, `ApiResponse`, `ApiException`, `PaginationIterable`, `AbstractOpenApiSchema`, `UnparsedObject`,
  `ModelEnum` and `JsonTimeSerializer`.
