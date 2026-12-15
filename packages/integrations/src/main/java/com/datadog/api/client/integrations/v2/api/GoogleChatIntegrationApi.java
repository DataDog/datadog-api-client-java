package com.datadog.api.client.integrations.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.integrations.v2.model.GoogleChatAppNamedSpaceResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatCreateOrganizationHandleRequest;
import com.datadog.api.client.integrations.v2.model.GoogleChatDelegatedUserResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatOrganizationHandleResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatOrganizationHandlesResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatOrganizationResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatOrganizationsResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatTargetAudienceCreateRequest;
import com.datadog.api.client.integrations.v2.model.GoogleChatTargetAudienceResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatTargetAudienceUpdateRequest;
import com.datadog.api.client.integrations.v2.model.GoogleChatTargetAudiencesResponse;
import com.datadog.api.client.integrations.v2.model.GoogleChatUpdateOrganizationHandleRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GoogleChatIntegrationApi {
  private ApiClient apiClient;

  public GoogleChatIntegrationApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public GoogleChatIntegrationApi(ApiClient apiClient) {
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
   * Create a target audience.
   *
   * <p>See {@link #createGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Target audience payload. (required)
   * @return GoogleChatTargetAudienceResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatTargetAudienceResponse createGoogleChatTargetAudience(
      String organizationBindingId, GoogleChatTargetAudienceCreateRequest body)
      throws ApiException {
    return createGoogleChatTargetAudienceWithHttpInfo(organizationBindingId, body).getData();
  }

  /**
   * Create a target audience.
   *
   * <p>See {@link #createGoogleChatTargetAudienceWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Target audience payload. (required)
   * @return CompletableFuture&lt;GoogleChatTargetAudienceResponse&gt;
   */
  public CompletableFuture<GoogleChatTargetAudienceResponse> createGoogleChatTargetAudienceAsync(
      String organizationBindingId, GoogleChatTargetAudienceCreateRequest body) {
    return createGoogleChatTargetAudienceWithHttpInfoAsync(organizationBindingId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a target audience for a Google Chat organization binding in the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Target audience payload. (required)
   * @return ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> CREATED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GoogleChatTargetAudienceResponse> createGoogleChatTargetAudienceWithHttpInfo(
      String organizationBindingId, GoogleChatTargetAudienceCreateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " createGoogleChatTargetAudience");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createGoogleChatTargetAudience");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.createGoogleChatTargetAudience",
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Create a target audience.
   *
   * <p>See {@link #createGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Target audience payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>>
      createGoogleChatTargetAudienceWithHttpInfoAsync(
          String organizationBindingId, GoogleChatTargetAudienceCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " createGoogleChatTargetAudience"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createGoogleChatTargetAudience"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.createGoogleChatTargetAudience",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Create organization handle.
   *
   * <p>See {@link #createOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Organization handle payload. (required)
   * @return GoogleChatOrganizationHandleResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationHandleResponse createOrganizationHandle(
      String organizationBindingId, GoogleChatCreateOrganizationHandleRequest body)
      throws ApiException {
    return createOrganizationHandleWithHttpInfo(organizationBindingId, body).getData();
  }

  /**
   * Create organization handle.
   *
   * <p>See {@link #createOrganizationHandleWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Organization handle payload. (required)
   * @return CompletableFuture&lt;GoogleChatOrganizationHandleResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationHandleResponse> createOrganizationHandleAsync(
      String organizationBindingId, GoogleChatCreateOrganizationHandleRequest body) {
    return createOrganizationHandleWithHttpInfoAsync(organizationBindingId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an organization handle in the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Organization handle payload. (required)
   * @return ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> CREATED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GoogleChatOrganizationHandleResponse> createOrganizationHandleWithHttpInfo(
      String organizationBindingId, GoogleChatCreateOrganizationHandleRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " createOrganizationHandle");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createOrganizationHandle");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.createOrganizationHandle",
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }

  /**
   * Create organization handle.
   *
   * <p>See {@link #createOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param body Organization handle payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>>
      createOrganizationHandleWithHttpInfoAsync(
          String organizationBindingId, GoogleChatCreateOrganizationHandleRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " createOrganizationHandle"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createOrganizationHandle"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.createOrganizationHandle",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }

  /**
   * Delete the delegated user.
   *
   * <p>See {@link #deleteGoogleChatDelegatedUserWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGoogleChatDelegatedUser(String organizationBindingId) throws ApiException {
    deleteGoogleChatDelegatedUserWithHttpInfo(organizationBindingId);
  }

  /**
   * Delete the delegated user.
   *
   * <p>See {@link #deleteGoogleChatDelegatedUserWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGoogleChatDelegatedUserAsync(String organizationBindingId) {
    return deleteGoogleChatDelegatedUserWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete the delegated user for a Google Chat organization binding from the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGoogleChatDelegatedUserWithHttpInfo(String organizationBindingId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " deleteGoogleChatDelegatedUser");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/delegated-user"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.deleteGoogleChatDelegatedUser",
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
   * Delete the delegated user.
   *
   * <p>See {@link #deleteGoogleChatDelegatedUserWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGoogleChatDelegatedUserWithHttpInfoAsync(
      String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " deleteGoogleChatDelegatedUser"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/delegated-user"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.deleteGoogleChatDelegatedUser",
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
   * Delete a Google Chat organization binding.
   *
   * <p>See {@link #deleteGoogleChatOrganizationWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGoogleChatOrganization(String organizationBindingId) throws ApiException {
    deleteGoogleChatOrganizationWithHttpInfo(organizationBindingId);
  }

  /**
   * Delete a Google Chat organization binding.
   *
   * <p>See {@link #deleteGoogleChatOrganizationWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGoogleChatOrganizationAsync(String organizationBindingId) {
    return deleteGoogleChatOrganizationWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Google Chat organization binding from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGoogleChatOrganizationWithHttpInfo(String organizationBindingId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " deleteGoogleChatOrganization");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.deleteGoogleChatOrganization",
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
   * Delete a Google Chat organization binding.
   *
   * <p>See {@link #deleteGoogleChatOrganizationWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGoogleChatOrganizationWithHttpInfoAsync(
      String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " deleteGoogleChatOrganization"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.deleteGoogleChatOrganization",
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
   * Delete a target audience.
   *
   * <p>See {@link #deleteGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGoogleChatTargetAudience(String organizationBindingId, String targetAudienceId)
      throws ApiException {
    deleteGoogleChatTargetAudienceWithHttpInfo(organizationBindingId, targetAudienceId);
  }

  /**
   * Delete a target audience.
   *
   * <p>See {@link #deleteGoogleChatTargetAudienceWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGoogleChatTargetAudienceAsync(
      String organizationBindingId, String targetAudienceId) {
    return deleteGoogleChatTargetAudienceWithHttpInfoAsync(organizationBindingId, targetAudienceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a target audience from a Google Chat organization binding in the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGoogleChatTargetAudienceWithHttpInfo(
      String organizationBindingId, String targetAudienceId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " deleteGoogleChatTargetAudience");
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'targetAudienceId' when calling"
              + " deleteGoogleChatTargetAudience");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.deleteGoogleChatTargetAudience",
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
   * Delete a target audience.
   *
   * <p>See {@link #deleteGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGoogleChatTargetAudienceWithHttpInfoAsync(
      String organizationBindingId, String targetAudienceId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " deleteGoogleChatTargetAudience"));
      return result;
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'targetAudienceId' when calling"
                  + " deleteGoogleChatTargetAudience"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.deleteGoogleChatTargetAudience",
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
   * Delete organization handle.
   *
   * <p>See {@link #deleteOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOrganizationHandle(String organizationBindingId, String handleId)
      throws ApiException {
    deleteOrganizationHandleWithHttpInfo(organizationBindingId, handleId);
  }

  /**
   * Delete organization handle.
   *
   * <p>See {@link #deleteOrganizationHandleWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOrganizationHandleAsync(
      String organizationBindingId, String handleId) {
    return deleteOrganizationHandleWithHttpInfoAsync(organizationBindingId, handleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an organization handle from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOrganizationHandleWithHttpInfo(
      String organizationBindingId, String handleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " deleteOrganizationHandle");
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handleId' when calling deleteOrganizationHandle");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.deleteOrganizationHandle",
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
   * Delete organization handle.
   *
   * <p>See {@link #deleteOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOrganizationHandleWithHttpInfoAsync(
      String organizationBindingId, String handleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " deleteOrganizationHandle"));
      return result;
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'handleId' when calling deleteOrganizationHandle"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.deleteOrganizationHandle",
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
   * Get the delegated user.
   *
   * <p>See {@link #getGoogleChatDelegatedUserWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return GoogleChatDelegatedUserResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatDelegatedUserResponse getGoogleChatDelegatedUser(String organizationBindingId)
      throws ApiException {
    return getGoogleChatDelegatedUserWithHttpInfo(organizationBindingId).getData();
  }

  /**
   * Get the delegated user.
   *
   * <p>See {@link #getGoogleChatDelegatedUserWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;GoogleChatDelegatedUserResponse&gt;
   */
  public CompletableFuture<GoogleChatDelegatedUserResponse> getGoogleChatDelegatedUserAsync(
      String organizationBindingId) {
    return getGoogleChatDelegatedUserWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the delegated user for a Google Chat organization binding in the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;GoogleChatDelegatedUserResponse&gt;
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
  public ApiResponse<GoogleChatDelegatedUserResponse> getGoogleChatDelegatedUserWithHttpInfo(
      String organizationBindingId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " getGoogleChatDelegatedUser");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/delegated-user"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.getGoogleChatDelegatedUser",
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
        new GenericType<GoogleChatDelegatedUserResponse>() {});
  }

  /**
   * Get the delegated user.
   *
   * <p>See {@link #getGoogleChatDelegatedUserWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatDelegatedUserResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatDelegatedUserResponse>>
      getGoogleChatDelegatedUserWithHttpInfoAsync(String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatDelegatedUserResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " getGoogleChatDelegatedUser"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/delegated-user"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.getGoogleChatDelegatedUser",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatDelegatedUserResponse>> result =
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
        new GenericType<GoogleChatDelegatedUserResponse>() {});
  }

  /**
   * Get a Google Chat organization binding.
   *
   * <p>See {@link #getGoogleChatOrganizationWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return GoogleChatOrganizationResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationResponse getGoogleChatOrganization(String organizationBindingId)
      throws ApiException {
    return getGoogleChatOrganizationWithHttpInfo(organizationBindingId).getData();
  }

  /**
   * Get a Google Chat organization binding.
   *
   * <p>See {@link #getGoogleChatOrganizationWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;GoogleChatOrganizationResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationResponse> getGoogleChatOrganizationAsync(
      String organizationBindingId) {
    return getGoogleChatOrganizationWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Google Chat organization binding from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;GoogleChatOrganizationResponse&gt;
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
  public ApiResponse<GoogleChatOrganizationResponse> getGoogleChatOrganizationWithHttpInfo(
      String organizationBindingId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " getGoogleChatOrganization");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.getGoogleChatOrganization",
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
        new GenericType<GoogleChatOrganizationResponse>() {});
  }

  /**
   * Get a Google Chat organization binding.
   *
   * <p>See {@link #getGoogleChatOrganizationWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationResponse>>
      getGoogleChatOrganizationWithHttpInfoAsync(String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " getGoogleChatOrganization"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.getGoogleChatOrganization",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationResponse>> result =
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
        new GenericType<GoogleChatOrganizationResponse>() {});
  }

  /**
   * Get a target audience.
   *
   * <p>See {@link #getGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return GoogleChatTargetAudienceResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatTargetAudienceResponse getGoogleChatTargetAudience(
      String organizationBindingId, String targetAudienceId) throws ApiException {
    return getGoogleChatTargetAudienceWithHttpInfo(organizationBindingId, targetAudienceId)
        .getData();
  }

  /**
   * Get a target audience.
   *
   * <p>See {@link #getGoogleChatTargetAudienceWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return CompletableFuture&lt;GoogleChatTargetAudienceResponse&gt;
   */
  public CompletableFuture<GoogleChatTargetAudienceResponse> getGoogleChatTargetAudienceAsync(
      String organizationBindingId, String targetAudienceId) {
    return getGoogleChatTargetAudienceWithHttpInfoAsync(organizationBindingId, targetAudienceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a target audience for a Google Chat organization binding in the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;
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
  public ApiResponse<GoogleChatTargetAudienceResponse> getGoogleChatTargetAudienceWithHttpInfo(
      String organizationBindingId, String targetAudienceId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " getGoogleChatTargetAudience");
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'targetAudienceId' when calling"
              + " getGoogleChatTargetAudience");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.getGoogleChatTargetAudience",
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Get a target audience.
   *
   * <p>See {@link #getGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>>
      getGoogleChatTargetAudienceWithHttpInfoAsync(
          String organizationBindingId, String targetAudienceId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " getGoogleChatTargetAudience"));
      return result;
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'targetAudienceId' when calling"
                  + " getGoogleChatTargetAudience"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.getGoogleChatTargetAudience",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Get organization handle.
   *
   * <p>See {@link #getOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return GoogleChatOrganizationHandleResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationHandleResponse getOrganizationHandle(
      String organizationBindingId, String handleId) throws ApiException {
    return getOrganizationHandleWithHttpInfo(organizationBindingId, handleId).getData();
  }

  /**
   * Get organization handle.
   *
   * <p>See {@link #getOrganizationHandleWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return CompletableFuture&lt;GoogleChatOrganizationHandleResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationHandleResponse> getOrganizationHandleAsync(
      String organizationBindingId, String handleId) {
    return getOrganizationHandleWithHttpInfoAsync(organizationBindingId, handleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an organization handle from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;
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
  public ApiResponse<GoogleChatOrganizationHandleResponse> getOrganizationHandleWithHttpInfo(
      String organizationBindingId, String handleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " getOrganizationHandle");
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handleId' when calling getOrganizationHandle");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.getOrganizationHandle",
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }

  /**
   * Get organization handle.
   *
   * <p>See {@link #getOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>>
      getOrganizationHandleWithHttpInfoAsync(String organizationBindingId, String handleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " getOrganizationHandle"));
      return result;
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'handleId' when calling getOrganizationHandle"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.getOrganizationHandle",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }

  /**
   * Get space information by display name.
   *
   * <p>See {@link #getSpaceByDisplayNameWithHttpInfo}.
   *
   * @param domainName The Google Chat domain name. (required)
   * @param spaceDisplayName The Google Chat space display name. (required)
   * @return GoogleChatAppNamedSpaceResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatAppNamedSpaceResponse getSpaceByDisplayName(
      String domainName, String spaceDisplayName) throws ApiException {
    return getSpaceByDisplayNameWithHttpInfo(domainName, spaceDisplayName).getData();
  }

  /**
   * Get space information by display name.
   *
   * <p>See {@link #getSpaceByDisplayNameWithHttpInfoAsync}.
   *
   * @param domainName The Google Chat domain name. (required)
   * @param spaceDisplayName The Google Chat space display name. (required)
   * @return CompletableFuture&lt;GoogleChatAppNamedSpaceResponse&gt;
   */
  public CompletableFuture<GoogleChatAppNamedSpaceResponse> getSpaceByDisplayNameAsync(
      String domainName, String spaceDisplayName) {
    return getSpaceByDisplayNameWithHttpInfoAsync(domainName, spaceDisplayName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the resource name and organization binding ID of a space in the Datadog Google Chat
   * integration.
   *
   * @param domainName The Google Chat domain name. (required)
   * @param spaceDisplayName The Google Chat space display name. (required)
   * @return ApiResponse&lt;GoogleChatAppNamedSpaceResponse&gt;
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
  public ApiResponse<GoogleChatAppNamedSpaceResponse> getSpaceByDisplayNameWithHttpInfo(
      String domainName, String spaceDisplayName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'domainName' is set
    if (domainName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'domainName' when calling getSpaceByDisplayName");
    }

    // verify the required parameter 'spaceDisplayName' is set
    if (spaceDisplayName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'spaceDisplayName' when calling getSpaceByDisplayName");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/app/named-spaces/{domain_name}/{space_display_name}"
            .replaceAll(
                "\\{" + "domain_name" + "\\}", apiClient.escapeString(domainName.toString()))
            .replaceAll(
                "\\{" + "space_display_name" + "\\}",
                apiClient.escapeString(spaceDisplayName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.getSpaceByDisplayName",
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
        new GenericType<GoogleChatAppNamedSpaceResponse>() {});
  }

  /**
   * Get space information by display name.
   *
   * <p>See {@link #getSpaceByDisplayNameWithHttpInfo}.
   *
   * @param domainName The Google Chat domain name. (required)
   * @param spaceDisplayName The Google Chat space display name. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatAppNamedSpaceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatAppNamedSpaceResponse>>
      getSpaceByDisplayNameWithHttpInfoAsync(String domainName, String spaceDisplayName) {
    Object localVarPostBody = null;

    // verify the required parameter 'domainName' is set
    if (domainName == null) {
      CompletableFuture<ApiResponse<GoogleChatAppNamedSpaceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'domainName' when calling getSpaceByDisplayName"));
      return result;
    }

    // verify the required parameter 'spaceDisplayName' is set
    if (spaceDisplayName == null) {
      CompletableFuture<ApiResponse<GoogleChatAppNamedSpaceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'spaceDisplayName' when calling"
                  + " getSpaceByDisplayName"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/app/named-spaces/{domain_name}/{space_display_name}"
            .replaceAll(
                "\\{" + "domain_name" + "\\}", apiClient.escapeString(domainName.toString()))
            .replaceAll(
                "\\{" + "space_display_name" + "\\}",
                apiClient.escapeString(spaceDisplayName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.getSpaceByDisplayName",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatAppNamedSpaceResponse>> result =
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
        new GenericType<GoogleChatAppNamedSpaceResponse>() {});
  }

  /**
   * Get all Google Chat organization bindings.
   *
   * <p>See {@link #listGoogleChatOrganizationsWithHttpInfo}.
   *
   * @return GoogleChatOrganizationsResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationsResponse listGoogleChatOrganizations() throws ApiException {
    return listGoogleChatOrganizationsWithHttpInfo().getData();
  }

  /**
   * Get all Google Chat organization bindings.
   *
   * <p>See {@link #listGoogleChatOrganizationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GoogleChatOrganizationsResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationsResponse> listGoogleChatOrganizationsAsync() {
    return listGoogleChatOrganizationsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of all Google Chat organization bindings in the Datadog Google Chat integration.
   *
   * @return ApiResponse&lt;GoogleChatOrganizationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GoogleChatOrganizationsResponse> listGoogleChatOrganizationsWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integration/google-chat/organizations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.listGoogleChatOrganizations",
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
        new GenericType<GoogleChatOrganizationsResponse>() {});
  }

  /**
   * Get all Google Chat organization bindings.
   *
   * <p>See {@link #listGoogleChatOrganizationsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationsResponse>>
      listGoogleChatOrganizationsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integration/google-chat/organizations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.listGoogleChatOrganizations",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationsResponse>> result =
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
        new GenericType<GoogleChatOrganizationsResponse>() {});
  }

  /**
   * Get all target audiences.
   *
   * <p>See {@link #listGoogleChatTargetAudiencesWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return GoogleChatTargetAudiencesResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatTargetAudiencesResponse listGoogleChatTargetAudiences(
      String organizationBindingId) throws ApiException {
    return listGoogleChatTargetAudiencesWithHttpInfo(organizationBindingId).getData();
  }

  /**
   * Get all target audiences.
   *
   * <p>See {@link #listGoogleChatTargetAudiencesWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;GoogleChatTargetAudiencesResponse&gt;
   */
  public CompletableFuture<GoogleChatTargetAudiencesResponse> listGoogleChatTargetAudiencesAsync(
      String organizationBindingId) {
    return listGoogleChatTargetAudiencesWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of all target audiences for a Google Chat organization binding in the Datadog Google
   * Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;GoogleChatTargetAudiencesResponse&gt;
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
  public ApiResponse<GoogleChatTargetAudiencesResponse> listGoogleChatTargetAudiencesWithHttpInfo(
      String organizationBindingId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " listGoogleChatTargetAudiences");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.listGoogleChatTargetAudiences",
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
        new GenericType<GoogleChatTargetAudiencesResponse>() {});
  }

  /**
   * Get all target audiences.
   *
   * <p>See {@link #listGoogleChatTargetAudiencesWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatTargetAudiencesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatTargetAudiencesResponse>>
      listGoogleChatTargetAudiencesWithHttpInfoAsync(String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudiencesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " listGoogleChatTargetAudiences"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.listGoogleChatTargetAudiences",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudiencesResponse>> result =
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
        new GenericType<GoogleChatTargetAudiencesResponse>() {});
  }

  /**
   * Get all organization handles.
   *
   * <p>See {@link #listOrganizationHandlesWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return GoogleChatOrganizationHandlesResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationHandlesResponse listOrganizationHandles(String organizationBindingId)
      throws ApiException {
    return listOrganizationHandlesWithHttpInfo(organizationBindingId).getData();
  }

  /**
   * Get all organization handles.
   *
   * <p>See {@link #listOrganizationHandlesWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;GoogleChatOrganizationHandlesResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationHandlesResponse> listOrganizationHandlesAsync(
      String organizationBindingId) {
    return listOrganizationHandlesWithHttpInfoAsync(organizationBindingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of all organization handles from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return ApiResponse&lt;GoogleChatOrganizationHandlesResponse&gt;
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
  public ApiResponse<GoogleChatOrganizationHandlesResponse> listOrganizationHandlesWithHttpInfo(
      String organizationBindingId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " listOrganizationHandles");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.listOrganizationHandles",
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
        new GenericType<GoogleChatOrganizationHandlesResponse>() {});
  }

  /**
   * Get all organization handles.
   *
   * <p>See {@link #listOrganizationHandlesWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationHandlesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationHandlesResponse>>
      listOrganizationHandlesWithHttpInfoAsync(String organizationBindingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandlesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " listOrganizationHandles"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.listOrganizationHandles",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandlesResponse>> result =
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
        new GenericType<GoogleChatOrganizationHandlesResponse>() {});
  }

  /**
   * Update a target audience.
   *
   * <p>See {@link #updateGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @param body Target audience payload. (required)
   * @return GoogleChatTargetAudienceResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatTargetAudienceResponse updateGoogleChatTargetAudience(
      String organizationBindingId,
      String targetAudienceId,
      GoogleChatTargetAudienceUpdateRequest body)
      throws ApiException {
    return updateGoogleChatTargetAudienceWithHttpInfo(organizationBindingId, targetAudienceId, body)
        .getData();
  }

  /**
   * Update a target audience.
   *
   * <p>See {@link #updateGoogleChatTargetAudienceWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @param body Target audience payload. (required)
   * @return CompletableFuture&lt;GoogleChatTargetAudienceResponse&gt;
   */
  public CompletableFuture<GoogleChatTargetAudienceResponse> updateGoogleChatTargetAudienceAsync(
      String organizationBindingId,
      String targetAudienceId,
      GoogleChatTargetAudienceUpdateRequest body) {
    return updateGoogleChatTargetAudienceWithHttpInfoAsync(
            organizationBindingId, targetAudienceId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a target audience for a Google Chat organization binding in the Datadog Google Chat
   * integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @param body Target audience payload. (required)
   * @return ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;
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
  public ApiResponse<GoogleChatTargetAudienceResponse> updateGoogleChatTargetAudienceWithHttpInfo(
      String organizationBindingId,
      String targetAudienceId,
      GoogleChatTargetAudienceUpdateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " updateGoogleChatTargetAudience");
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'targetAudienceId' when calling"
              + " updateGoogleChatTargetAudience");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateGoogleChatTargetAudience");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.updateGoogleChatTargetAudience",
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Update a target audience.
   *
   * <p>See {@link #updateGoogleChatTargetAudienceWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param targetAudienceId Your target audience ID. (required)
   * @param body Target audience payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatTargetAudienceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>>
      updateGoogleChatTargetAudienceWithHttpInfoAsync(
          String organizationBindingId,
          String targetAudienceId,
          GoogleChatTargetAudienceUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " updateGoogleChatTargetAudience"));
      return result;
    }

    // verify the required parameter 'targetAudienceId' is set
    if (targetAudienceId == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'targetAudienceId' when calling"
                  + " updateGoogleChatTargetAudience"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateGoogleChatTargetAudience"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/target-audiences/{target_audience_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll(
                "\\{" + "target_audience_id" + "\\}",
                apiClient.escapeString(targetAudienceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.updateGoogleChatTargetAudience",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatTargetAudienceResponse>> result =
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
        new GenericType<GoogleChatTargetAudienceResponse>() {});
  }

  /**
   * Update organization handle.
   *
   * <p>See {@link #updateOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @param body Organization handle payload. (required)
   * @return GoogleChatOrganizationHandleResponse
   * @throws ApiException if fails to make API call
   */
  public GoogleChatOrganizationHandleResponse updateOrganizationHandle(
      String organizationBindingId, String handleId, GoogleChatUpdateOrganizationHandleRequest body)
      throws ApiException {
    return updateOrganizationHandleWithHttpInfo(organizationBindingId, handleId, body).getData();
  }

  /**
   * Update organization handle.
   *
   * <p>See {@link #updateOrganizationHandleWithHttpInfoAsync}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @param body Organization handle payload. (required)
   * @return CompletableFuture&lt;GoogleChatOrganizationHandleResponse&gt;
   */
  public CompletableFuture<GoogleChatOrganizationHandleResponse> updateOrganizationHandleAsync(
      String organizationBindingId,
      String handleId,
      GoogleChatUpdateOrganizationHandleRequest body) {
    return updateOrganizationHandleWithHttpInfoAsync(organizationBindingId, handleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an organization handle from the Datadog Google Chat integration.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @param body Organization handle payload. (required)
   * @return ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;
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
  public ApiResponse<GoogleChatOrganizationHandleResponse> updateOrganizationHandleWithHttpInfo(
      String organizationBindingId, String handleId, GoogleChatUpdateOrganizationHandleRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'organizationBindingId' when calling"
              + " updateOrganizationHandle");
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handleId' when calling updateOrganizationHandle");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateOrganizationHandle");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.GoogleChatIntegrationApi.updateOrganizationHandle",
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }

  /**
   * Update organization handle.
   *
   * <p>See {@link #updateOrganizationHandleWithHttpInfo}.
   *
   * @param organizationBindingId Your organization binding ID. (required)
   * @param handleId Your organization handle ID. (required)
   * @param body Organization handle payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GoogleChatOrganizationHandleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>>
      updateOrganizationHandleWithHttpInfoAsync(
          String organizationBindingId,
          String handleId,
          GoogleChatUpdateOrganizationHandleRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'organizationBindingId' is set
    if (organizationBindingId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'organizationBindingId' when calling"
                  + " updateOrganizationHandle"));
      return result;
    }

    // verify the required parameter 'handleId' is set
    if (handleId == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'handleId' when calling updateOrganizationHandle"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateOrganizationHandle"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration/google-chat/organizations/{organization_binding_id}/organization-handles/{handle_id}"
            .replaceAll(
                "\\{" + "organization_binding_id" + "\\}",
                apiClient.escapeString(organizationBindingId.toString()))
            .replaceAll("\\{" + "handle_id" + "\\}", apiClient.escapeString(handleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.GoogleChatIntegrationApi.updateOrganizationHandle",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GoogleChatOrganizationHandleResponse>> result =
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
        new GenericType<GoogleChatOrganizationHandleResponse>() {});
  }
}
