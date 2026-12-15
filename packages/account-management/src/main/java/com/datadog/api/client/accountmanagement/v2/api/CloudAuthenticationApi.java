package com.datadog.api.client.accountmanagement.v2.api;

import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthIntakeMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthIntakeMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthIntakeMappingUpdateRequest;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthIntakeMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthPersonaMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthPersonaMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.AWSCloudAuthPersonaMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthIntakeMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthIntakeMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthIntakeMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthPersonaMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthPersonaMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.GitHubCloudAuthPersonaMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthIntakeMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthIntakeMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthIntakeMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthPersonaMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthPersonaMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthPersonaMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthProviderCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthProviderResponse;
import com.datadog.api.client.accountmanagement.v2.model.OIDCCloudAuthProvidersResponse;
import com.datadog.api.client.accountmanagement.v2.model.TerraformCloudAuthPersonaMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.TerraformCloudAuthPersonaMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.TerraformCloudAuthPersonaMappingsResponse;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CloudAuthenticationApi {
  private ApiClient apiClient;

  public CloudAuthenticationApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CloudAuthenticationApi(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Get the API client.
   *
   * @return API client
   */
  public ApiClient getApiClient() {
    return apiClient;
  }

  /**
   * Set the API client.
   *
   * @param apiClient an instance of API client
   */
  public void setApiClient(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Create an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #createAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return AWSCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthIntakeMappingResponse createAWSCloudAuthIntakeMapping(
      AWSCloudAuthIntakeMappingCreateRequest body) throws ApiException {
    return createAWSCloudAuthIntakeMappingWithHttpInfo(body).getData();
  }

  /**
   * Create an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #createAWSCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;AWSCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthIntakeMappingResponse> createAWSCloudAuthIntakeMappingAsync(
      AWSCloudAuthIntakeMappingCreateRequest body) {
    return createAWSCloudAuthIntakeMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an AWS cloud authentication intake mapping to authorize an AWS ARN pattern for Agent
   * authentication. The AWS account must already be integrated with Datadog. Patterns that conflict
   * with existing intake or persona mappings are rejected.
   *
   * @param body (required)
   * @return ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthIntakeMappingResponse> createAWSCloudAuthIntakeMappingWithHttpInfo(
      AWSCloudAuthIntakeMappingCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createAWSCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createAWSCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #createAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>>
      createAWSCloudAuthIntakeMappingWithHttpInfoAsync(
          AWSCloudAuthIntakeMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createAWSCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createAWSCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #createAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return AWSCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthPersonaMappingResponse createAWSCloudAuthPersonaMapping(
      AWSCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    return createAWSCloudAuthPersonaMappingWithHttpInfo(body).getData();
  }

  /**
   * Create an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #createAWSCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;AWSCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthPersonaMappingResponse>
      createAWSCloudAuthPersonaMappingAsync(AWSCloudAuthPersonaMappingCreateRequest body) {
    return createAWSCloudAuthPersonaMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an AWS cloud authentication persona mapping. This endpoint associates an AWS IAM
   * principal with a Datadog user.
   *
   * @param body (required)
   * @return ApiResponse&lt;AWSCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthPersonaMappingResponse>
      createAWSCloudAuthPersonaMappingWithHttpInfo(AWSCloudAuthPersonaMappingCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createAWSCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createAWSCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #createAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>>
      createAWSCloudAuthPersonaMappingWithHttpInfoAsync(
          AWSCloudAuthPersonaMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createAWSCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createAWSCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #createGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return GitHubCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthIntakeMappingResponse createGitHubCloudAuthIntakeMapping(
      GitHubCloudAuthIntakeMappingCreateRequest body) throws ApiException {
    return createGitHubCloudAuthIntakeMappingWithHttpInfo(body).getData();
  }

  /**
   * Create a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #createGitHubCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;GitHubCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthIntakeMappingResponse>
      createGitHubCloudAuthIntakeMappingAsync(GitHubCloudAuthIntakeMappingCreateRequest body) {
    return createGitHubCloudAuthIntakeMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a GitHub cloud authentication intake mapping. This endpoint entitles a matching GitHub
   * Actions OIDC principal to request Datadog API keys.
   *
   * @param body (required)
   * @return ApiResponse&lt;GitHubCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthIntakeMappingResponse>
      createGitHubCloudAuthIntakeMappingWithHttpInfo(GitHubCloudAuthIntakeMappingCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createGitHubCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createGitHubCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #createGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>>
      createGitHubCloudAuthIntakeMappingWithHttpInfoAsync(
          GitHubCloudAuthIntakeMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createGitHubCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createGitHubCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #createGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return GitHubCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthPersonaMappingResponse createGitHubCloudAuthPersonaMapping(
      GitHubCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    return createGitHubCloudAuthPersonaMappingWithHttpInfo(body).getData();
  }

  /**
   * Create a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #createGitHubCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;GitHubCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthPersonaMappingResponse>
      createGitHubCloudAuthPersonaMappingAsync(GitHubCloudAuthPersonaMappingCreateRequest body) {
    return createGitHubCloudAuthPersonaMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a GitHub cloud authentication persona mapping. This endpoint associates a GitHub Actions
   * OIDC principal with a Datadog user. The mapped principal can request an impersonation token.
   *
   * @param body (required)
   * @return ApiResponse&lt;GitHubCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthPersonaMappingResponse>
      createGitHubCloudAuthPersonaMappingWithHttpInfo(
          GitHubCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createGitHubCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createGitHubCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #createGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>>
      createGitHubCloudAuthPersonaMappingWithHttpInfoAsync(
          GitHubCloudAuthPersonaMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createGitHubCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createGitHubCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create a Custom OIDC intake mapping.
   *
   * <p>See {@link #createOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return OIDCCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthIntakeMappingResponse createOIDCCloudAuthIntakeMapping(
      OIDCCloudAuthIntakeMappingCreateRequest body) throws ApiException {
    return createOIDCCloudAuthIntakeMappingWithHttpInfo(body).getData();
  }

  /**
   * Create a Custom OIDC intake mapping.
   *
   * <p>See {@link #createOIDCCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;OIDCCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthIntakeMappingResponse>
      createOIDCCloudAuthIntakeMappingAsync(OIDCCloudAuthIntakeMappingCreateRequest body) {
    return createOIDCCloudAuthIntakeMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a Custom OIDC intake mapping. An intake mapping lets tokens from a registered Custom
   * OIDC provider submit telemetry when their claims match the mapping. Custom OIDC authentication
   * must be enabled for the organization.
   *
   * @param body (required)
   * @return ApiResponse&lt;OIDCCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthIntakeMappingResponse>
      createOIDCCloudAuthIntakeMappingWithHttpInfo(OIDCCloudAuthIntakeMappingCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createOIDCCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createOIDCCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create a Custom OIDC intake mapping.
   *
   * <p>See {@link #createOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>>
      createOIDCCloudAuthIntakeMappingWithHttpInfoAsync(
          OIDCCloudAuthIntakeMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createOIDCCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createOIDCCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Create a Custom OIDC persona mapping.
   *
   * <p>See {@link #createOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return OIDCCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthPersonaMappingResponse createOIDCCloudAuthPersonaMapping(
      OIDCCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    return createOIDCCloudAuthPersonaMappingWithHttpInfo(body).getData();
  }

  /**
   * Create a Custom OIDC persona mapping.
   *
   * <p>See {@link #createOIDCCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;OIDCCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthPersonaMappingResponse>
      createOIDCCloudAuthPersonaMappingAsync(OIDCCloudAuthPersonaMappingCreateRequest body) {
    return createOIDCCloudAuthPersonaMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Map token claims from a registered Custom OIDC provider to a Datadog user or service account.
   * The caller must be authorized to map to the target account.
   *
   * @param body (required)
   * @return ApiResponse&lt;OIDCCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthPersonaMappingResponse>
      createOIDCCloudAuthPersonaMappingWithHttpInfo(OIDCCloudAuthPersonaMappingCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createOIDCCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createOIDCCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create a Custom OIDC persona mapping.
   *
   * <p>See {@link #createOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>>
      createOIDCCloudAuthPersonaMappingWithHttpInfoAsync(
          OIDCCloudAuthPersonaMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createOIDCCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createOIDCCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create a Custom OIDC provider.
   *
   * <p>See {@link #createOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param body (required)
   * @return OIDCCloudAuthProviderResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthProviderResponse createOIDCCloudAuthProvider(
      OIDCCloudAuthProviderCreateRequest body) throws ApiException {
    return createOIDCCloudAuthProviderWithHttpInfo(body).getData();
  }

  /**
   * Create a Custom OIDC provider.
   *
   * <p>See {@link #createOIDCCloudAuthProviderWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;OIDCCloudAuthProviderResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthProviderResponse> createOIDCCloudAuthProviderAsync(
      OIDCCloudAuthProviderCreateRequest body) {
    return createOIDCCloudAuthProviderWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Register an OIDC issuer, signing-key discovery configuration, and accepted audiences. Provider
   * names and issuer URLs must be unique within the organization.
   *
   * @param body (required)
   * @return ApiResponse&lt;OIDCCloudAuthProviderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthProviderResponse> createOIDCCloudAuthProviderWithHttpInfo(
      OIDCCloudAuthProviderCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createOIDCCloudAuthProvider");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/provider";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createOIDCCloudAuthProvider",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProviderResponse>() {});
  }

  /**
   * Create a Custom OIDC provider.
   *
   * <p>See {@link #createOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthProviderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>>
      createOIDCCloudAuthProviderWithHttpInfoAsync(OIDCCloudAuthProviderCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createOIDCCloudAuthProvider"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/provider";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createOIDCCloudAuthProvider",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProviderResponse>() {});
  }

  /**
   * Create an HCP Terraform persona mapping.
   *
   * <p>See {@link #createTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return TerraformCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public TerraformCloudAuthPersonaMappingResponse createTerraformCloudAuthPersonaMapping(
      TerraformCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    return createTerraformCloudAuthPersonaMappingWithHttpInfo(body).getData();
  }

  /**
   * Create an HCP Terraform persona mapping.
   *
   * <p>See {@link #createTerraformCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TerraformCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<TerraformCloudAuthPersonaMappingResponse>
      createTerraformCloudAuthPersonaMappingAsync(
          TerraformCloudAuthPersonaMappingCreateRequest body) {
    return createTerraformCloudAuthPersonaMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an HCP Terraform persona mapping. The mapping associates a Datadog user or service
   * account with workload identity tokens from an HCP Terraform issuer whose <code>sub</code> claim
   * matches <code>sub_pattern</code>.
   *
   * <p>The response includes the <code>audience</code> value to set as the <code>
   * TFC_WORKLOAD_IDENTITY_AUDIENCE_DATADOG</code> environment variable in HCP Terraform. The API
   * returns a 409 error if the pattern duplicates an existing mapping, or if it can match the same
   * token as an existing mapping for a different account.
   *
   * @param body (required)
   * @return ApiResponse&lt;TerraformCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TerraformCloudAuthPersonaMappingResponse>
      createTerraformCloudAuthPersonaMappingWithHttpInfo(
          TerraformCloudAuthPersonaMappingCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createTerraformCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/terraform/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.createTerraformCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Create an HCP Terraform persona mapping.
   *
   * <p>See {@link #createTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TerraformCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>>
      createTerraformCloudAuthPersonaMappingWithHttpInfoAsync(
          TerraformCloudAuthPersonaMappingCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createTerraformCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/wif/terraform/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.createTerraformCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Delete an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteAWSCloudAuthIntakeMapping(String intakeMappingId) throws ApiException {
    deleteAWSCloudAuthIntakeMappingWithHttpInfo(intakeMappingId);
  }

  /**
   * Delete an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteAWSCloudAuthIntakeMappingAsync(String intakeMappingId) {
    return deleteAWSCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an AWS cloud authentication intake mapping by ID.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteAWSCloudAuthIntakeMappingWithHttpInfo(String intakeMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " deleteAWSCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteAWSCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteAWSCloudAuthIntakeMappingWithHttpInfoAsync(
      String intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " deleteAWSCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteAWSCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteAWSCloudAuthPersonaMapping(String personaMappingId) throws ApiException {
    deleteAWSCloudAuthPersonaMappingWithHttpInfo(personaMappingId);
  }

  /**
   * Delete an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteAWSCloudAuthPersonaMappingAsync(String personaMappingId) {
    return deleteAWSCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an AWS cloud authentication persona mapping by ID. This removes the association between
   * an AWS IAM principal and a Datadog user.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteAWSCloudAuthPersonaMappingWithHttpInfo(String personaMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " deleteAWSCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteAWSCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #deleteAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteAWSCloudAuthPersonaMappingWithHttpInfoAsync(
      String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " deleteAWSCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteAWSCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGitHubCloudAuthIntakeMapping(String intakeMappingId) throws ApiException {
    deleteGitHubCloudAuthIntakeMappingWithHttpInfo(intakeMappingId);
  }

  /**
   * Delete a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGitHubCloudAuthIntakeMappingAsync(String intakeMappingId) {
    return deleteGitHubCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a GitHub cloud authentication intake mapping by ID. This removes a GitHub Actions OIDC
   * principal's entitlement to request Datadog API keys.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGitHubCloudAuthIntakeMappingWithHttpInfo(String intakeMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " deleteGitHubCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteGitHubCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a GitHub cloud auth intake mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGitHubCloudAuthIntakeMappingWithHttpInfoAsync(
      String intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " deleteGitHubCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteGitHubCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGitHubCloudAuthPersonaMapping(String personaMappingId) throws ApiException {
    deleteGitHubCloudAuthPersonaMappingWithHttpInfo(personaMappingId);
  }

  /**
   * Delete a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGitHubCloudAuthPersonaMappingAsync(String personaMappingId) {
    return deleteGitHubCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a GitHub cloud authentication persona mapping by ID. This removes the association
   * between a GitHub Actions OIDC principal and a Datadog user.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGitHubCloudAuthPersonaMappingWithHttpInfo(String personaMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " deleteGitHubCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteGitHubCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a GitHub cloud auth persona mapping.
   *
   * <p>See {@link #deleteGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGitHubCloudAuthPersonaMappingWithHttpInfoAsync(
      String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " deleteGitHubCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteGitHubCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC intake mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOIDCCloudAuthIntakeMapping(UUID intakeMappingId) throws ApiException {
    deleteOIDCCloudAuthIntakeMappingWithHttpInfo(intakeMappingId);
  }

  /**
   * Delete a Custom OIDC intake mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOIDCCloudAuthIntakeMappingAsync(UUID intakeMappingId) {
    return deleteOIDCCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Custom OIDC intake mapping.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOIDCCloudAuthIntakeMappingWithHttpInfo(UUID intakeMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " deleteOIDCCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteOIDCCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC intake mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOIDCCloudAuthIntakeMappingWithHttpInfoAsync(
      UUID intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " deleteOIDCCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteOIDCCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC persona mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOIDCCloudAuthPersonaMapping(UUID personaMappingId) throws ApiException {
    deleteOIDCCloudAuthPersonaMappingWithHttpInfo(personaMappingId);
  }

  /**
   * Delete a Custom OIDC persona mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOIDCCloudAuthPersonaMappingAsync(UUID personaMappingId) {
    return deleteOIDCCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Custom OIDC persona mapping.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOIDCCloudAuthPersonaMappingWithHttpInfo(UUID personaMappingId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " deleteOIDCCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteOIDCCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC persona mapping.
   *
   * <p>See {@link #deleteOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOIDCCloudAuthPersonaMappingWithHttpInfoAsync(
      UUID personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " deleteOIDCCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteOIDCCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC provider.
   *
   * <p>See {@link #deleteOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOIDCCloudAuthProvider(UUID providerId) throws ApiException {
    deleteOIDCCloudAuthProviderWithHttpInfo(providerId);
  }

  /**
   * Delete a Custom OIDC provider.
   *
   * <p>See {@link #deleteOIDCCloudAuthProviderWithHttpInfoAsync}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOIDCCloudAuthProviderAsync(UUID providerId) {
    return deleteOIDCCloudAuthProviderWithHttpInfoAsync(providerId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Custom OIDC provider. Delete all persona and intake mappings referencing it first;
   * otherwise the request returns a conflict.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOIDCCloudAuthProviderWithHttpInfo(UUID providerId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'providerId' is set
    if (providerId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'providerId' when calling deleteOIDCCloudAuthProvider");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/provider/{provider_id}"
            .replaceAll(
                "\\{" + "provider_id" + "\\}", apiClient.escapeString(providerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteOIDCCloudAuthProvider",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a Custom OIDC provider.
   *
   * <p>See {@link #deleteOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOIDCCloudAuthProviderWithHttpInfoAsync(
      UUID providerId) {
    // Check if unstable operation is enabled
    String operationId = "deleteOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'providerId' is set
    if (providerId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'providerId' when calling"
                  + " deleteOIDCCloudAuthProvider"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/provider/{provider_id}"
            .replaceAll(
                "\\{" + "provider_id" + "\\}", apiClient.escapeString(providerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteOIDCCloudAuthProvider",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete an HCP Terraform persona mapping.
   *
   * <p>See {@link #deleteTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTerraformCloudAuthPersonaMapping(String personaMappingId) throws ApiException {
    deleteTerraformCloudAuthPersonaMappingWithHttpInfo(personaMappingId);
  }

  /**
   * Delete an HCP Terraform persona mapping.
   *
   * <p>See {@link #deleteTerraformCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTerraformCloudAuthPersonaMappingAsync(
      String personaMappingId) {
    return deleteTerraformCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an HCP Terraform persona mapping by ID. Workload identity tokens that matched only this
   * mapping can no longer be exchanged.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTerraformCloudAuthPersonaMappingWithHttpInfo(
      String personaMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " deleteTerraformCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/terraform/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.deleteTerraformCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete an HCP Terraform persona mapping.
   *
   * <p>See {@link #deleteTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteTerraformCloudAuthPersonaMappingWithHttpInfoAsync(String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "deleteTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " deleteTerraformCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/terraform/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.deleteTerraformCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Get an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #getAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return AWSCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthIntakeMappingResponse getAWSCloudAuthIntakeMapping(String intakeMappingId)
      throws ApiException {
    return getAWSCloudAuthIntakeMappingWithHttpInfo(intakeMappingId).getData();
  }

  /**
   * Get an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #getAWSCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;AWSCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthIntakeMappingResponse> getAWSCloudAuthIntakeMappingAsync(
      String intakeMappingId) {
    return getAWSCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an AWS cloud authentication intake mapping by ID.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthIntakeMappingResponse> getAWSCloudAuthIntakeMappingWithHttpInfo(
      String intakeMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " getAWSCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getAWSCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #getAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>>
      getAWSCloudAuthIntakeMappingWithHttpInfoAsync(String intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " getAWSCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getAWSCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #getAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return AWSCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthPersonaMappingResponse getAWSCloudAuthPersonaMapping(String personaMappingId)
      throws ApiException {
    return getAWSCloudAuthPersonaMappingWithHttpInfo(personaMappingId).getData();
  }

  /**
   * Get an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #getAWSCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;AWSCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthPersonaMappingResponse> getAWSCloudAuthPersonaMappingAsync(
      String personaMappingId) {
    return getAWSCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a specific AWS cloud authentication persona mapping by ID. This endpoint retrieves a single
   * configured persona mapping that associates an AWS IAM principal with a Datadog user.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;AWSCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthPersonaMappingResponse> getAWSCloudAuthPersonaMappingWithHttpInfo(
      String personaMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " getAWSCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getAWSCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get an AWS cloud authentication persona mapping.
   *
   * <p>See {@link #getAWSCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>>
      getAWSCloudAuthPersonaMappingWithHttpInfoAsync(String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getAWSCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " getAWSCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getAWSCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get a GitHub cloud authentication intake mapping.
   *
   * <p>See {@link #getGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return GitHubCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthIntakeMappingResponse getGitHubCloudAuthIntakeMapping(
      String intakeMappingId) throws ApiException {
    return getGitHubCloudAuthIntakeMappingWithHttpInfo(intakeMappingId).getData();
  }

  /**
   * Get a GitHub cloud authentication intake mapping.
   *
   * <p>See {@link #getGitHubCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;GitHubCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthIntakeMappingResponse>
      getGitHubCloudAuthIntakeMappingAsync(String intakeMappingId) {
    return getGitHubCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a specific GitHub cloud authentication intake mapping by ID. This endpoint retrieves a
   * single configured intake mapping that entitles a matching GitHub Actions OIDC principal to
   * request Datadog API keys.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return ApiResponse&lt;GitHubCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthIntakeMappingResponse>
      getGitHubCloudAuthIntakeMappingWithHttpInfo(String intakeMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " getGitHubCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getGitHubCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get a GitHub cloud authentication intake mapping.
   *
   * <p>See {@link #getGitHubCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>>
      getGitHubCloudAuthIntakeMappingWithHttpInfoAsync(String intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getGitHubCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " getGitHubCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getGitHubCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get a GitHub cloud authentication persona mapping.
   *
   * <p>See {@link #getGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return GitHubCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthPersonaMappingResponse getGitHubCloudAuthPersonaMapping(
      String personaMappingId) throws ApiException {
    return getGitHubCloudAuthPersonaMappingWithHttpInfo(personaMappingId).getData();
  }

  /**
   * Get a GitHub cloud authentication persona mapping.
   *
   * <p>See {@link #getGitHubCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;GitHubCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthPersonaMappingResponse>
      getGitHubCloudAuthPersonaMappingAsync(String personaMappingId) {
    return getGitHubCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a specific GitHub cloud authentication persona mapping by ID. This endpoint retrieves a
   * single configured persona mapping that associates a GitHub Actions OIDC principal with a
   * Datadog user. The mapped principal can request an impersonation token.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;GitHubCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthPersonaMappingResponse>
      getGitHubCloudAuthPersonaMappingWithHttpInfo(String personaMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " getGitHubCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getGitHubCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get a GitHub cloud authentication persona mapping.
   *
   * <p>See {@link #getGitHubCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>>
      getGitHubCloudAuthPersonaMappingWithHttpInfoAsync(String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getGitHubCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " getGitHubCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/github/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getGitHubCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get a Custom OIDC intake mapping.
   *
   * <p>See {@link #getOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return OIDCCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthIntakeMappingResponse getOIDCCloudAuthIntakeMapping(UUID intakeMappingId)
      throws ApiException {
    return getOIDCCloudAuthIntakeMappingWithHttpInfo(intakeMappingId).getData();
  }

  /**
   * Get a Custom OIDC intake mapping.
   *
   * <p>See {@link #getOIDCCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return CompletableFuture&lt;OIDCCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthIntakeMappingResponse> getOIDCCloudAuthIntakeMappingAsync(
      UUID intakeMappingId) {
    return getOIDCCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Custom OIDC intake mapping by UUID.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return ApiResponse&lt;OIDCCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthIntakeMappingResponse> getOIDCCloudAuthIntakeMappingWithHttpInfo(
      UUID intakeMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " getOIDCCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getOIDCCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get a Custom OIDC intake mapping.
   *
   * <p>See {@link #getOIDCCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId UUID of the Custom OIDC intake mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>>
      getOIDCCloudAuthIntakeMappingWithHttpInfoAsync(UUID intakeMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " getOIDCCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getOIDCCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Get a Custom OIDC persona mapping.
   *
   * <p>See {@link #getOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return OIDCCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthPersonaMappingResponse getOIDCCloudAuthPersonaMapping(UUID personaMappingId)
      throws ApiException {
    return getOIDCCloudAuthPersonaMappingWithHttpInfo(personaMappingId).getData();
  }

  /**
   * Get a Custom OIDC persona mapping.
   *
   * <p>See {@link #getOIDCCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return CompletableFuture&lt;OIDCCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthPersonaMappingResponse> getOIDCCloudAuthPersonaMappingAsync(
      UUID personaMappingId) {
    return getOIDCCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Custom OIDC persona mapping by UUID.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return ApiResponse&lt;OIDCCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthPersonaMappingResponse>
      getOIDCCloudAuthPersonaMappingWithHttpInfo(UUID personaMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " getOIDCCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getOIDCCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get a Custom OIDC persona mapping.
   *
   * <p>See {@link #getOIDCCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId UUID of the Custom OIDC persona mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>>
      getOIDCCloudAuthPersonaMappingWithHttpInfoAsync(UUID personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " getOIDCCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getOIDCCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get a Custom OIDC provider.
   *
   * <p>See {@link #getOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return OIDCCloudAuthProviderResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthProviderResponse getOIDCCloudAuthProvider(UUID providerId)
      throws ApiException {
    return getOIDCCloudAuthProviderWithHttpInfo(providerId).getData();
  }

  /**
   * Get a Custom OIDC provider.
   *
   * <p>See {@link #getOIDCCloudAuthProviderWithHttpInfoAsync}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return CompletableFuture&lt;OIDCCloudAuthProviderResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthProviderResponse> getOIDCCloudAuthProviderAsync(
      UUID providerId) {
    return getOIDCCloudAuthProviderWithHttpInfoAsync(providerId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Custom OIDC provider by UUID.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return ApiResponse&lt;OIDCCloudAuthProviderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthProviderResponse> getOIDCCloudAuthProviderWithHttpInfo(
      UUID providerId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'providerId' is set
    if (providerId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'providerId' when calling getOIDCCloudAuthProvider");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/provider/{provider_id}"
            .replaceAll(
                "\\{" + "provider_id" + "\\}", apiClient.escapeString(providerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getOIDCCloudAuthProvider",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProviderResponse>() {});
  }

  /**
   * Get a Custom OIDC provider.
   *
   * <p>See {@link #getOIDCCloudAuthProviderWithHttpInfo}.
   *
   * @param providerId UUID of the Custom OIDC provider. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthProviderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>>
      getOIDCCloudAuthProviderWithHttpInfoAsync(UUID providerId) {
    // Check if unstable operation is enabled
    String operationId = "getOIDCCloudAuthProvider";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'providerId' is set
    if (providerId == null) {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'providerId' when calling getOIDCCloudAuthProvider"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/oidc/provider/{provider_id}"
            .replaceAll(
                "\\{" + "provider_id" + "\\}", apiClient.escapeString(providerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getOIDCCloudAuthProvider",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthProviderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProviderResponse>() {});
  }

  /**
   * Get an HCP Terraform persona mapping.
   *
   * <p>See {@link #getTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return TerraformCloudAuthPersonaMappingResponse
   * @throws ApiException if fails to make API call
   */
  public TerraformCloudAuthPersonaMappingResponse getTerraformCloudAuthPersonaMapping(
      String personaMappingId) throws ApiException {
    return getTerraformCloudAuthPersonaMappingWithHttpInfo(personaMappingId).getData();
  }

  /**
   * Get an HCP Terraform persona mapping.
   *
   * <p>See {@link #getTerraformCloudAuthPersonaMappingWithHttpInfoAsync}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;TerraformCloudAuthPersonaMappingResponse&gt;
   */
  public CompletableFuture<TerraformCloudAuthPersonaMappingResponse>
      getTerraformCloudAuthPersonaMappingAsync(String personaMappingId) {
    return getTerraformCloudAuthPersonaMappingWithHttpInfoAsync(personaMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an HCP Terraform persona mapping by ID.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return ApiResponse&lt;TerraformCloudAuthPersonaMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TerraformCloudAuthPersonaMappingResponse>
      getTerraformCloudAuthPersonaMappingWithHttpInfo(String personaMappingId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'personaMappingId' when calling"
              + " getTerraformCloudAuthPersonaMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/terraform/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.getTerraformCloudAuthPersonaMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * Get an HCP Terraform persona mapping.
   *
   * <p>See {@link #getTerraformCloudAuthPersonaMappingWithHttpInfo}.
   *
   * @param personaMappingId The ID of the persona mapping (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TerraformCloudAuthPersonaMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>>
      getTerraformCloudAuthPersonaMappingWithHttpInfoAsync(String personaMappingId) {
    // Check if unstable operation is enabled
    String operationId = "getTerraformCloudAuthPersonaMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'personaMappingId' is set
    if (personaMappingId == null) {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'personaMappingId' when calling"
                  + " getTerraformCloudAuthPersonaMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/terraform/persona_mapping/{persona_mapping_id}"
            .replaceAll(
                "\\{" + "persona_mapping_id" + "\\}",
                apiClient.escapeString(personaMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.getTerraformCloudAuthPersonaMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingResponse>() {});
  }

  /**
   * List AWS cloud authentication intake mappings.
   *
   * <p>See {@link #listAWSCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return AWSCloudAuthIntakeMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthIntakeMappingsResponse listAWSCloudAuthIntakeMappings() throws ApiException {
    return listAWSCloudAuthIntakeMappingsWithHttpInfo().getData();
  }

  /**
   * List AWS cloud authentication intake mappings.
   *
   * <p>See {@link #listAWSCloudAuthIntakeMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;AWSCloudAuthIntakeMappingsResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthIntakeMappingsResponse>
      listAWSCloudAuthIntakeMappingsAsync() {
    return listAWSCloudAuthIntakeMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List AWS cloud authentication intake mappings configured for the organization.
   *
   * @return ApiResponse&lt;AWSCloudAuthIntakeMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthIntakeMappingsResponse>
      listAWSCloudAuthIntakeMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listAWSCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listAWSCloudAuthIntakeMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List AWS cloud authentication intake mappings.
   *
   * <p>See {@link #listAWSCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthIntakeMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingsResponse>>
      listAWSCloudAuthIntakeMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listAWSCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listAWSCloudAuthIntakeMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List AWS cloud authentication persona mappings.
   *
   * <p>See {@link #listAWSCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return AWSCloudAuthPersonaMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthPersonaMappingsResponse listAWSCloudAuthPersonaMappings() throws ApiException {
    return listAWSCloudAuthPersonaMappingsWithHttpInfo().getData();
  }

  /**
   * List AWS cloud authentication persona mappings.
   *
   * <p>See {@link #listAWSCloudAuthPersonaMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;AWSCloudAuthPersonaMappingsResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthPersonaMappingsResponse>
      listAWSCloudAuthPersonaMappingsAsync() {
    return listAWSCloudAuthPersonaMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all AWS cloud authentication persona mappings. This endpoint retrieves all configured
   * persona mappings that associate AWS IAM principals with Datadog users.
   *
   * @return ApiResponse&lt;AWSCloudAuthPersonaMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthPersonaMappingsResponse>
      listAWSCloudAuthPersonaMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listAWSCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listAWSCloudAuthPersonaMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List AWS cloud authentication persona mappings.
   *
   * <p>See {@link #listAWSCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthPersonaMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingsResponse>>
      listAWSCloudAuthPersonaMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listAWSCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/aws/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listAWSCloudAuthPersonaMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List GitHub cloud authentication intake mappings.
   *
   * <p>See {@link #listGitHubCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return GitHubCloudAuthIntakeMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthIntakeMappingsResponse listGitHubCloudAuthIntakeMappings()
      throws ApiException {
    return listGitHubCloudAuthIntakeMappingsWithHttpInfo().getData();
  }

  /**
   * List GitHub cloud authentication intake mappings.
   *
   * <p>See {@link #listGitHubCloudAuthIntakeMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GitHubCloudAuthIntakeMappingsResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthIntakeMappingsResponse>
      listGitHubCloudAuthIntakeMappingsAsync() {
    return listGitHubCloudAuthIntakeMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all GitHub cloud authentication intake mappings. This endpoint retrieves all configured
   * intake mappings that entitle matching GitHub Actions OIDC principals to request Datadog API
   * keys.
   *
   * @return ApiResponse&lt;GitHubCloudAuthIntakeMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthIntakeMappingsResponse>
      listGitHubCloudAuthIntakeMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGitHubCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listGitHubCloudAuthIntakeMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List GitHub cloud authentication intake mappings.
   *
   * <p>See {@link #listGitHubCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthIntakeMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingsResponse>>
      listGitHubCloudAuthIntakeMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listGitHubCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listGitHubCloudAuthIntakeMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List GitHub cloud authentication persona mappings.
   *
   * <p>See {@link #listGitHubCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return GitHubCloudAuthPersonaMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public GitHubCloudAuthPersonaMappingsResponse listGitHubCloudAuthPersonaMappings()
      throws ApiException {
    return listGitHubCloudAuthPersonaMappingsWithHttpInfo().getData();
  }

  /**
   * List GitHub cloud authentication persona mappings.
   *
   * <p>See {@link #listGitHubCloudAuthPersonaMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GitHubCloudAuthPersonaMappingsResponse&gt;
   */
  public CompletableFuture<GitHubCloudAuthPersonaMappingsResponse>
      listGitHubCloudAuthPersonaMappingsAsync() {
    return listGitHubCloudAuthPersonaMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all GitHub cloud authentication persona mappings. This endpoint retrieves all configured
   * persona mappings that associate GitHub Actions OpenID Connect (OIDC) principals with Datadog
   * users. Mapped principals can request impersonation tokens.
   *
   * @return ApiResponse&lt;GitHubCloudAuthPersonaMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GitHubCloudAuthPersonaMappingsResponse>
      listGitHubCloudAuthPersonaMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGitHubCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listGitHubCloudAuthPersonaMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List GitHub cloud authentication persona mappings.
   *
   * <p>See {@link #listGitHubCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;GitHubCloudAuthPersonaMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingsResponse>>
      listGitHubCloudAuthPersonaMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listGitHubCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/github/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listGitHubCloudAuthPersonaMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GitHubCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GitHubCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List all Custom OIDC intake mappings.
   *
   * <p>See {@link #listOIDCCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return OIDCCloudAuthIntakeMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthIntakeMappingsResponse listOIDCCloudAuthIntakeMappings() throws ApiException {
    return listOIDCCloudAuthIntakeMappingsWithHttpInfo().getData();
  }

  /**
   * List all Custom OIDC intake mappings.
   *
   * <p>See {@link #listOIDCCloudAuthIntakeMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OIDCCloudAuthIntakeMappingsResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthIntakeMappingsResponse>
      listOIDCCloudAuthIntakeMappingsAsync() {
    return listOIDCCloudAuthIntakeMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all Custom OIDC intake mappings in the organization.
   *
   * @return ApiResponse&lt;OIDCCloudAuthIntakeMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthIntakeMappingsResponse>
      listOIDCCloudAuthIntakeMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listOIDCCloudAuthIntakeMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List all Custom OIDC intake mappings.
   *
   * <p>See {@link #listOIDCCloudAuthIntakeMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthIntakeMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingsResponse>>
      listOIDCCloudAuthIntakeMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthIntakeMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/intake_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listOIDCCloudAuthIntakeMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthIntakeMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthIntakeMappingsResponse>() {});
  }

  /**
   * List all Custom OIDC persona mappings.
   *
   * <p>See {@link #listOIDCCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return OIDCCloudAuthPersonaMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthPersonaMappingsResponse listOIDCCloudAuthPersonaMappings()
      throws ApiException {
    return listOIDCCloudAuthPersonaMappingsWithHttpInfo().getData();
  }

  /**
   * List all Custom OIDC persona mappings.
   *
   * <p>See {@link #listOIDCCloudAuthPersonaMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OIDCCloudAuthPersonaMappingsResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthPersonaMappingsResponse>
      listOIDCCloudAuthPersonaMappingsAsync() {
    return listOIDCCloudAuthPersonaMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all Custom OIDC persona mappings in the organization.
   *
   * @return ApiResponse&lt;OIDCCloudAuthPersonaMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthPersonaMappingsResponse>
      listOIDCCloudAuthPersonaMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listOIDCCloudAuthPersonaMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List all Custom OIDC persona mappings.
   *
   * <p>See {@link #listOIDCCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthPersonaMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingsResponse>>
      listOIDCCloudAuthPersonaMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listOIDCCloudAuthPersonaMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List all Custom OIDC providers.
   *
   * <p>See {@link #listOIDCCloudAuthProvidersWithHttpInfo}.
   *
   * @return OIDCCloudAuthProvidersResponse
   * @throws ApiException if fails to make API call
   */
  public OIDCCloudAuthProvidersResponse listOIDCCloudAuthProviders() throws ApiException {
    return listOIDCCloudAuthProvidersWithHttpInfo().getData();
  }

  /**
   * List all Custom OIDC providers.
   *
   * <p>See {@link #listOIDCCloudAuthProvidersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OIDCCloudAuthProvidersResponse&gt;
   */
  public CompletableFuture<OIDCCloudAuthProvidersResponse> listOIDCCloudAuthProvidersAsync() {
    return listOIDCCloudAuthProvidersWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all Custom OIDC providers in the organization.
   *
   * @return ApiResponse&lt;OIDCCloudAuthProvidersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OIDCCloudAuthProvidersResponse> listOIDCCloudAuthProvidersWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthProviders";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/provider";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listOIDCCloudAuthProviders",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProvidersResponse>() {});
  }

  /**
   * List all Custom OIDC providers.
   *
   * <p>See {@link #listOIDCCloudAuthProvidersWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;OIDCCloudAuthProvidersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OIDCCloudAuthProvidersResponse>>
      listOIDCCloudAuthProvidersWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listOIDCCloudAuthProviders";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OIDCCloudAuthProvidersResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/oidc/provider";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listOIDCCloudAuthProviders",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OIDCCloudAuthProvidersResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<OIDCCloudAuthProvidersResponse>() {});
  }

  /**
   * List HCP Terraform persona mappings.
   *
   * <p>See {@link #listTerraformCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return TerraformCloudAuthPersonaMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public TerraformCloudAuthPersonaMappingsResponse listTerraformCloudAuthPersonaMappings()
      throws ApiException {
    return listTerraformCloudAuthPersonaMappingsWithHttpInfo().getData();
  }

  /**
   * List HCP Terraform persona mappings.
   *
   * <p>See {@link #listTerraformCloudAuthPersonaMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TerraformCloudAuthPersonaMappingsResponse&gt;
   */
  public CompletableFuture<TerraformCloudAuthPersonaMappingsResponse>
      listTerraformCloudAuthPersonaMappingsAsync() {
    return listTerraformCloudAuthPersonaMappingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all HCP Terraform persona mappings in the organization. Each mapping associates an HCP
   * Terraform workload identity token issuer and <code>sub</code> claim pattern with a Datadog user
   * or service account.
   *
   * @return ApiResponse&lt;TerraformCloudAuthPersonaMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TerraformCloudAuthPersonaMappingsResponse>
      listTerraformCloudAuthPersonaMappingsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listTerraformCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/terraform/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.listTerraformCloudAuthPersonaMappings",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * List HCP Terraform persona mappings.
   *
   * <p>See {@link #listTerraformCloudAuthPersonaMappingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;TerraformCloudAuthPersonaMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingsResponse>>
      listTerraformCloudAuthPersonaMappingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listTerraformCloudAuthPersonaMappings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/wif/terraform/persona_mapping";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.listTerraformCloudAuthPersonaMappings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TerraformCloudAuthPersonaMappingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<TerraformCloudAuthPersonaMappingsResponse>() {});
  }

  /**
   * Update an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #updateAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @param body (required)
   * @return AWSCloudAuthIntakeMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AWSCloudAuthIntakeMappingResponse updateAWSCloudAuthIntakeMapping(
      String intakeMappingId, AWSCloudAuthIntakeMappingUpdateRequest body) throws ApiException {
    return updateAWSCloudAuthIntakeMappingWithHttpInfo(intakeMappingId, body).getData();
  }

  /**
   * Update an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #updateAWSCloudAuthIntakeMappingWithHttpInfoAsync}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @param body (required)
   * @return CompletableFuture&lt;AWSCloudAuthIntakeMappingResponse&gt;
   */
  public CompletableFuture<AWSCloudAuthIntakeMappingResponse> updateAWSCloudAuthIntakeMappingAsync(
      String intakeMappingId, AWSCloudAuthIntakeMappingUpdateRequest body) {
    return updateAWSCloudAuthIntakeMappingWithHttpInfoAsync(intakeMappingId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing AWS cloud authentication intake mapping. Supports updating <code>arn_pattern
   * </code> and replacing the <code>capabilities</code> array; an empty list disables all workload
   * capabilities. Supported capabilities are <code>par_enrollment</code> (Private Action Runner
   * enrollment; adding or removing it, or changing <code>arn_pattern</code> while <code>
   * par_enrollment</code> is enabled, additionally requires the <code>on_prem_runner_write</code>
   * permission) and <code>remote_config</code> (ordinary Agent Remote Configuration, distinct from
   * Remote Configuration Secrets; requires mapping write permission only). Private Action Runner
   * requires Remote Configuration, so include <code>remote_config</code> when enabling <code>
   * par_enrollment</code>. If <code>data.id</code> is provided, it must match the <code>
   * intake_mapping_id</code> path parameter (a mismatch returns <code>400 Bad Request</code>).
   * Removing a capability stops new workload token issuance for that capability once observed;
   * already-issued workload tokens for that capability remain valid until expiry (up to 5 minutes),
   * and this operation does not revoke previously enrolled runners.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @param body (required)
   * @return ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AWSCloudAuthIntakeMappingResponse> updateAWSCloudAuthIntakeMappingWithHttpInfo(
      String intakeMappingId, AWSCloudAuthIntakeMappingUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'intakeMappingId' when calling"
              + " updateAWSCloudAuthIntakeMapping");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateAWSCloudAuthIntakeMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.CloudAuthenticationApi.updateAWSCloudAuthIntakeMapping",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }

  /**
   * Update an AWS cloud authentication intake mapping.
   *
   * <p>See {@link #updateAWSCloudAuthIntakeMappingWithHttpInfo}.
   *
   * @param intakeMappingId The ID of the intake mapping (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AWSCloudAuthIntakeMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>>
      updateAWSCloudAuthIntakeMappingWithHttpInfoAsync(
          String intakeMappingId, AWSCloudAuthIntakeMappingUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateAWSCloudAuthIntakeMapping";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'intakeMappingId' is set
    if (intakeMappingId == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'intakeMappingId' when calling"
                  + " updateAWSCloudAuthIntakeMapping"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateAWSCloudAuthIntakeMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/wif/aws/intake_mapping/{intake_mapping_id}"
            .replaceAll(
                "\\{" + "intake_mapping_id" + "\\}",
                apiClient.escapeString(intakeMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.CloudAuthenticationApi.updateAWSCloudAuthIntakeMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AWSCloudAuthIntakeMappingResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<AWSCloudAuthIntakeMappingResponse>() {});
  }
}
