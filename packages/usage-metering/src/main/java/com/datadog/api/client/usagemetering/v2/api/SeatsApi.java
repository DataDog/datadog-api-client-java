package com.datadog.api.client.usagemetering.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.usagemetering.v2.model.AssignSeatsUserRequest;
import com.datadog.api.client.usagemetering.v2.model.AssignSeatsUserResponse;
import com.datadog.api.client.usagemetering.v2.model.SeatUserDataArray;
import com.datadog.api.client.usagemetering.v2.model.UnassignSeatsUserRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SeatsApi {
  private ApiClient apiClient;

  public SeatsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public SeatsApi(ApiClient apiClient) {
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
   * Assign seats to users.
   *
   * <p>See {@link #assignSeatsUserWithHttpInfo}.
   *
   * @param body (required)
   * @return AssignSeatsUserResponse
   * @throws ApiException if fails to make API call
   */
  public AssignSeatsUserResponse assignSeatsUser(AssignSeatsUserRequest body) throws ApiException {
    return assignSeatsUserWithHttpInfo(body).getData();
  }

  /**
   * Assign seats to users.
   *
   * <p>See {@link #assignSeatsUserWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;AssignSeatsUserResponse&gt;
   */
  public CompletableFuture<AssignSeatsUserResponse> assignSeatsUserAsync(
      AssignSeatsUserRequest body) {
    return assignSeatsUserWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Assign seats to users for a product code.
   *
   * @param body (required)
   * @return ApiResponse&lt;AssignSeatsUserResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AssignSeatsUserResponse> assignSeatsUserWithHttpInfo(
      AssignSeatsUserRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling assignSeatsUser");
    }
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.SeatsApi.assignSeatsUser",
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
        new GenericType<AssignSeatsUserResponse>() {});
  }

  /**
   * Assign seats to users.
   *
   * <p>See {@link #assignSeatsUserWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AssignSeatsUserResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AssignSeatsUserResponse>> assignSeatsUserWithHttpInfoAsync(
      AssignSeatsUserRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AssignSeatsUserResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling assignSeatsUser"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.SeatsApi.assignSeatsUser",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AssignSeatsUserResponse>> result = new CompletableFuture<>();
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
        new GenericType<AssignSeatsUserResponse>() {});
  }

  /** Manage optional parameters to getSeatsUsers. */
  public static class GetSeatsUsersOptionalParameters {
    private Long pageLimit;
    private String pageCursor;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of results to return. (optional)
     * @return GetSeatsUsersOptionalParameters
     */
    public GetSeatsUsersOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Cursor for pagination. (optional)
     * @return GetSeatsUsersOptionalParameters
     */
    public GetSeatsUsersOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }
  }

  /**
   * Get users with seats.
   *
   * <p>See {@link #getSeatsUsersWithHttpInfo}.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @return SeatUserDataArray
   * @throws ApiException if fails to make API call
   */
  public SeatUserDataArray getSeatsUsers(String productCode) throws ApiException {
    return getSeatsUsersWithHttpInfo(productCode, new GetSeatsUsersOptionalParameters()).getData();
  }

  /**
   * Get users with seats.
   *
   * <p>See {@link #getSeatsUsersWithHttpInfoAsync}.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @return CompletableFuture&lt;SeatUserDataArray&gt;
   */
  public CompletableFuture<SeatUserDataArray> getSeatsUsersAsync(String productCode) {
    return getSeatsUsersWithHttpInfoAsync(productCode, new GetSeatsUsersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get users with seats.
   *
   * <p>See {@link #getSeatsUsersWithHttpInfo}.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @param parameters Optional parameters for the request.
   * @return SeatUserDataArray
   * @throws ApiException if fails to make API call
   */
  public SeatUserDataArray getSeatsUsers(
      String productCode, GetSeatsUsersOptionalParameters parameters) throws ApiException {
    return getSeatsUsersWithHttpInfo(productCode, parameters).getData();
  }

  /**
   * Get users with seats.
   *
   * <p>See {@link #getSeatsUsersWithHttpInfoAsync}.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SeatUserDataArray&gt;
   */
  public CompletableFuture<SeatUserDataArray> getSeatsUsersAsync(
      String productCode, GetSeatsUsersOptionalParameters parameters) {
    return getSeatsUsersWithHttpInfoAsync(productCode, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of users assigned seats for a product code.
   *
   * <p>This endpoint requires the <code>user_access_read</code> (User Access Read) permission in
   * addition to at least one of <code>billing_read</code>, <code>incident_read</code>, or <code>
   * on_call_read</code>. Scoped application keys, personal access tokens, and service access tokens
   * must include the <code>user_access_read</code> scope. Credentials without this scope receive a
   * <code>403 Forbidden</code> response.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SeatUserDataArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeatUserDataArray> getSeatsUsersWithHttpInfo(
      String productCode, GetSeatsUsersOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'productCode' is set
    if (productCode == null) {
      throw new ApiException(
          400, "Missing the required parameter 'productCode' when calling getSeatsUsers");
    }
    Long pageLimit = parameters.pageLimit;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "product_code", productCode));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.SeatsApi.getSeatsUsers",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<SeatUserDataArray>() {});
  }

  /**
   * Get users with seats.
   *
   * <p>See {@link #getSeatsUsersWithHttpInfo}.
   *
   * @param productCode The product code for which to retrieve seat users. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SeatUserDataArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeatUserDataArray>> getSeatsUsersWithHttpInfoAsync(
      String productCode, GetSeatsUsersOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'productCode' is set
    if (productCode == null) {
      CompletableFuture<ApiResponse<SeatUserDataArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'productCode' when calling getSeatsUsers"));
      return result;
    }
    Long pageLimit = parameters.pageLimit;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "product_code", productCode));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.SeatsApi.getSeatsUsers",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeatUserDataArray>> result = new CompletableFuture<>();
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
        new GenericType<SeatUserDataArray>() {});
  }

  /**
   * Unassign seats from users.
   *
   * <p>See {@link #unassignSeatsUserWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void unassignSeatsUser(UnassignSeatsUserRequest body) throws ApiException {
    unassignSeatsUserWithHttpInfo(body);
  }

  /**
   * Unassign seats from users.
   *
   * <p>See {@link #unassignSeatsUserWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> unassignSeatsUserAsync(UnassignSeatsUserRequest body) {
    return unassignSeatsUserWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Unassign seats from users for a product code.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> unassignSeatsUserWithHttpInfo(UnassignSeatsUserRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling unassignSeatsUser");
    }
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.SeatsApi.unassignSeatsUser",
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
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Unassign seats from users.
   *
   * <p>See {@link #unassignSeatsUserWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> unassignSeatsUserWithHttpInfoAsync(
      UnassignSeatsUserRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling unassignSeatsUser"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/seats/users";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.SeatsApi.unassignSeatsUser",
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
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }
}
