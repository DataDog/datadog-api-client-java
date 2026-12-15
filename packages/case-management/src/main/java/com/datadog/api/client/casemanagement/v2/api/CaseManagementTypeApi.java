package com.datadog.api.client.casemanagement.v2.api;

import com.datadog.api.client.casemanagement.v2.model.CaseTypeCreateRequest;
import com.datadog.api.client.casemanagement.v2.model.CaseTypeResponse;
import com.datadog.api.client.casemanagement.v2.model.CaseTypeUpdateRequest;
import com.datadog.api.client.casemanagement.v2.model.CaseTypesResponse;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CaseManagementTypeApi {
  private ApiClient apiClient;

  public CaseManagementTypeApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CaseManagementTypeApi(ApiClient apiClient) {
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
   * Create a case type.
   *
   * <p>See {@link #createCaseTypeWithHttpInfo}.
   *
   * @param body Work item type payload (required)
   * @return CaseTypeResponse
   * @throws ApiException if fails to make API call
   */
  public CaseTypeResponse createCaseType(CaseTypeCreateRequest body) throws ApiException {
    return createCaseTypeWithHttpInfo(body).getData();
  }

  /**
   * Create a case type.
   *
   * <p>See {@link #createCaseTypeWithHttpInfoAsync}.
   *
   * @param body Work item type payload (required)
   * @return CompletableFuture&lt;CaseTypeResponse&gt;
   */
  public CompletableFuture<CaseTypeResponse> createCaseTypeAsync(CaseTypeCreateRequest body) {
    return createCaseTypeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a work item type.
   *
   * @param body Work item type payload (required)
   * @return ApiResponse&lt;CaseTypeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> CREATED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CaseTypeResponse> createCaseTypeWithHttpInfo(CaseTypeCreateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCaseType");
    }
    // create path and map variables
    String localVarPath = "/api/v2/cases/types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "case-management",
            com.datadog.api.client.casemanagement.Version.VERSION,
            "v2.CaseManagementTypeApi.createCaseType",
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
        new GenericType<CaseTypeResponse>() {});
  }

  /**
   * Create a case type.
   *
   * <p>See {@link #createCaseTypeWithHttpInfo}.
   *
   * @param body Work item type payload (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CaseTypeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CaseTypeResponse>> createCaseTypeWithHttpInfoAsync(
      CaseTypeCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CaseTypeResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createCaseType"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/cases/types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "case-management",
              com.datadog.api.client.casemanagement.Version.VERSION,
              "v2.CaseManagementTypeApi.createCaseType",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CaseTypeResponse>> result = new CompletableFuture<>();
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
        new GenericType<CaseTypeResponse>() {});
  }

  /**
   * Delete a case type.
   *
   * <p>See {@link #deleteCaseTypeWithHttpInfo}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCaseType(String caseTypeId) throws ApiException {
    deleteCaseTypeWithHttpInfo(caseTypeId);
  }

  /**
   * Delete a case type.
   *
   * <p>See {@link #deleteCaseTypeWithHttpInfoAsync}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCaseTypeAsync(String caseTypeId) {
    return deleteCaseTypeWithHttpInfoAsync(caseTypeId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a work item type
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCaseTypeWithHttpInfo(String caseTypeId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'caseTypeId' is set
    if (caseTypeId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'caseTypeId' when calling deleteCaseType");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cases/types/{case_type_id}"
            .replaceAll(
                "\\{" + "case_type_id" + "\\}", apiClient.escapeString(caseTypeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "case-management",
            com.datadog.api.client.casemanagement.Version.VERSION,
            "v2.CaseManagementTypeApi.deleteCaseType",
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
   * Delete a case type.
   *
   * <p>See {@link #deleteCaseTypeWithHttpInfo}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCaseTypeWithHttpInfoAsync(String caseTypeId) {
    Object localVarPostBody = null;

    // verify the required parameter 'caseTypeId' is set
    if (caseTypeId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'caseTypeId' when calling deleteCaseType"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cases/types/{case_type_id}"
            .replaceAll(
                "\\{" + "case_type_id" + "\\}", apiClient.escapeString(caseTypeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "case-management",
              com.datadog.api.client.casemanagement.Version.VERSION,
              "v2.CaseManagementTypeApi.deleteCaseType",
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
   * Get all case types.
   *
   * <p>See {@link #getAllCaseTypesWithHttpInfo}.
   *
   * @return CaseTypesResponse
   * @throws ApiException if fails to make API call
   */
  public CaseTypesResponse getAllCaseTypes() throws ApiException {
    return getAllCaseTypesWithHttpInfo().getData();
  }

  /**
   * Get all case types.
   *
   * <p>See {@link #getAllCaseTypesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CaseTypesResponse&gt;
   */
  public CompletableFuture<CaseTypesResponse> getAllCaseTypesAsync() {
    return getAllCaseTypesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all work item types
   *
   * @return ApiResponse&lt;CaseTypesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CaseTypesResponse> getAllCaseTypesWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/cases/types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "case-management",
            com.datadog.api.client.casemanagement.Version.VERSION,
            "v2.CaseManagementTypeApi.getAllCaseTypes",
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
        new GenericType<CaseTypesResponse>() {});
  }

  /**
   * Get all case types.
   *
   * <p>See {@link #getAllCaseTypesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;CaseTypesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CaseTypesResponse>> getAllCaseTypesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/cases/types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "case-management",
              com.datadog.api.client.casemanagement.Version.VERSION,
              "v2.CaseManagementTypeApi.getAllCaseTypes",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CaseTypesResponse>> result = new CompletableFuture<>();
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
        new GenericType<CaseTypesResponse>() {});
  }

  /**
   * Update a case type.
   *
   * <p>See {@link #updateCaseTypeWithHttpInfo}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @param body Work item type payload. (required)
   * @return CaseTypeResponse
   * @throws ApiException if fails to make API call
   */
  public CaseTypeResponse updateCaseType(String caseTypeId, CaseTypeUpdateRequest body)
      throws ApiException {
    return updateCaseTypeWithHttpInfo(caseTypeId, body).getData();
  }

  /**
   * Update a case type.
   *
   * <p>See {@link #updateCaseTypeWithHttpInfoAsync}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @param body Work item type payload. (required)
   * @return CompletableFuture&lt;CaseTypeResponse&gt;
   */
  public CompletableFuture<CaseTypeResponse> updateCaseTypeAsync(
      String caseTypeId, CaseTypeUpdateRequest body) {
    return updateCaseTypeWithHttpInfoAsync(caseTypeId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates the name, emoji, or description of an existing work item type.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @param body Work item type payload. (required)
   * @return ApiResponse&lt;CaseTypeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CaseTypeResponse> updateCaseTypeWithHttpInfo(
      String caseTypeId, CaseTypeUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'caseTypeId' is set
    if (caseTypeId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'caseTypeId' when calling updateCaseType");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCaseType");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cases/types/{case_type_id}"
            .replaceAll(
                "\\{" + "case_type_id" + "\\}", apiClient.escapeString(caseTypeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "case-management",
            com.datadog.api.client.casemanagement.Version.VERSION,
            "v2.CaseManagementTypeApi.updateCaseType",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CaseTypeResponse>() {});
  }

  /**
   * Update a case type.
   *
   * <p>See {@link #updateCaseTypeWithHttpInfo}.
   *
   * @param caseTypeId The UUID of the work item type. (required)
   * @param body Work item type payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CaseTypeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CaseTypeResponse>> updateCaseTypeWithHttpInfoAsync(
      String caseTypeId, CaseTypeUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'caseTypeId' is set
    if (caseTypeId == null) {
      CompletableFuture<ApiResponse<CaseTypeResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'caseTypeId' when calling updateCaseType"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CaseTypeResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateCaseType"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cases/types/{case_type_id}"
            .replaceAll(
                "\\{" + "case_type_id" + "\\}", apiClient.escapeString(caseTypeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "case-management",
              com.datadog.api.client.casemanagement.Version.VERSION,
              "v2.CaseManagementTypeApi.updateCaseType",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CaseTypeResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CaseTypeResponse>() {});
  }
}
