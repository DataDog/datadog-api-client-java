package com.datadog.api.client.deliveryperformance.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.deliveryperformance.v2.model.AIImpactUserActivityRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentFetchResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentPatchByVersionRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentPatchRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORADeploymentsListResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORAFailureFetchResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORAFailureRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORAFailureResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORAFailuresListResponse;
import com.datadog.api.client.deliveryperformance.v2.model.DORAListDeploymentsRequest;
import com.datadog.api.client.deliveryperformance.v2.model.DORAListFailuresRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DeliveryPerformanceApi {
  private ApiClient apiClient;

  public DeliveryPerformanceApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public DeliveryPerformanceApi(ApiClient apiClient) {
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
   * Send AI tool user activity.
   *
   * <p>See {@link #createAIImpactUserActivityWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void createAIImpactUserActivity(AIImpactUserActivityRequest body) throws ApiException {
    createAIImpactUserActivityWithHttpInfo(body);
  }

  /**
   * Send AI tool user activity.
   *
   * <p>See {@link #createAIImpactUserActivityWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> createAIImpactUserActivityAsync(AIImpactUserActivityRequest body) {
    return createAIImpactUserActivityWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Send daily AI coding tool activity for one or more users. Each entry records whether a user was
   * active on a given day, along with the AI tools and models they used. An entry is stored once
   * per tool, and sending the same user, day, and tool again overwrites the previous value.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: the batch is empty, has more than 1,000 entries, or contains an invalid entry. An entry is invalid when &#x60;user_email&#x60;, &#x60;is_active&#x60;, or &#x60;day&#x60; is missing, &#x60;tools&#x60; is missing or an empty array, &#x60;user_email&#x60; is not a valid email address, &#x60;day&#x60; is not in &#x60;YYYY-MM-DD&#x60; format, or a tool name is empty. The error message identifies the index of the first invalid entry. Fix the payload and send the request again. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> createAIImpactUserActivityWithHttpInfo(AIImpactUserActivityRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createAIImpactUserActivity");
    }
    // create path and map variables
    String localVarPath = "/api/v2/ai_impact/user_activity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.createAIImpactUserActivity",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Send AI tool user activity.
   *
   * <p>See {@link #createAIImpactUserActivityWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> createAIImpactUserActivityWithHttpInfoAsync(
      AIImpactUserActivityRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createAIImpactUserActivity"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/ai_impact/user_activity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.createAIImpactUserActivity",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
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
        null);
  }

  /**
   * Send a deployment event.
   *
   * <p>See {@link #createDORADeploymentWithHttpInfo}.
   *
   * @param body (required)
   * @return DORADeploymentResponse
   * @throws ApiException if fails to make API call
   */
  public DORADeploymentResponse createDORADeployment(DORADeploymentRequest body)
      throws ApiException {
    return createDORADeploymentWithHttpInfo(body).getData();
  }

  /**
   * Send a deployment event.
   *
   * <p>See {@link #createDORADeploymentWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DORADeploymentResponse&gt;
   */
  public CompletableFuture<DORADeploymentResponse> createDORADeploymentAsync(
      DORADeploymentRequest body) {
    return createDORADeploymentWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to provide deployment data.
   *
   * <p>This is necessary for: - Deployment Frequency - Change Lead Time - Change Failure Rate -
   * Failed Deployment Recovery Time
   *
   * @param body (required)
   * @return ApiResponse&lt;DORADeploymentResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 202 </td><td> OK - but delayed due to incident </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORADeploymentResponse> createDORADeploymentWithHttpInfo(
      DORADeploymentRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createDORADeployment");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployment";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.createDORADeployment",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<DORADeploymentResponse>() {});
  }

  /**
   * Send a deployment event.
   *
   * <p>See {@link #createDORADeploymentWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORADeploymentResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORADeploymentResponse>>
      createDORADeploymentWithHttpInfoAsync(DORADeploymentRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DORADeploymentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createDORADeployment"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployment";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.createDORADeployment",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORADeploymentResponse>> result = new CompletableFuture<>();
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
        new GenericType<DORADeploymentResponse>() {});
  }

  /**
   * Send an incident event.
   *
   * <p>See {@link #createDORAFailureWithHttpInfo}.
   *
   * @param body (required)
   * @return DORAFailureResponse
   * @throws ApiException if fails to make API call
   */
  public DORAFailureResponse createDORAFailure(DORAFailureRequest body) throws ApiException {
    return createDORAFailureWithHttpInfo(body).getData();
  }

  /**
   * Send an incident event.
   *
   * <p>See {@link #createDORAFailureWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DORAFailureResponse&gt;
   */
  public CompletableFuture<DORAFailureResponse> createDORAFailureAsync(DORAFailureRequest body) {
    return createDORAFailureWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to provide incident data for DORA Metrics. Note that change failure rate
   * and failed deployment recovery time are computed from change failures detected on deployments,
   * not from incident events sent through this endpoint. Tracking incidents gives a side-by-side
   * view of how failed deployments translate into real-world incidents, including their severity
   * and frequency.
   *
   * @param body (required)
   * @return ApiResponse&lt;DORAFailureResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 202 </td><td> OK - but delayed due to incident </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORAFailureResponse> createDORAFailureWithHttpInfo(DORAFailureRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createDORAFailure");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/failure";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.createDORAFailure",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<DORAFailureResponse>() {});
  }

  /**
   * Send an incident event.
   *
   * <p>See {@link #createDORAFailureWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORAFailureResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORAFailureResponse>> createDORAFailureWithHttpInfoAsync(
      DORAFailureRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DORAFailureResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createDORAFailure"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/failure";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.createDORAFailure",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORAFailureResponse>> result = new CompletableFuture<>();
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
        new GenericType<DORAFailureResponse>() {});
  }

  /**
   * Send an incident event (legacy).
   *
   * <p>See {@link #createDORAIncidentWithHttpInfo}.
   *
   * @param body (required)
   * @return DORAFailureResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public DORAFailureResponse createDORAIncident(DORAFailureRequest body) throws ApiException {
    return createDORAIncidentWithHttpInfo(body).getData();
  }

  /**
   * Send an incident event (legacy).
   *
   * <p>See {@link #createDORAIncidentWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DORAFailureResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<DORAFailureResponse> createDORAIncidentAsync(DORAFailureRequest body) {
    return createDORAIncidentWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * <strong>Note</strong>: This endpoint is deprecated. Please use <code>/api/v2/dora/failure
   * </code> instead.
   *
   * <p>Use this API endpoint to provide incident data. Tracking incidents gives a side-by-side view
   * of how failed deployments translate into real-world incidents.
   *
   * @param body (required)
   * @return ApiResponse&lt;DORAFailureResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 202 </td><td> OK - but delayed due to incident </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<DORAFailureResponse> createDORAIncidentWithHttpInfo(DORAFailureRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createDORAIncident");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/incident";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.createDORAIncident",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<DORAFailureResponse>() {});
  }

  /**
   * Send an incident event (legacy).
   *
   * <p>See {@link #createDORAIncidentWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORAFailureResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<DORAFailureResponse>> createDORAIncidentWithHttpInfoAsync(
      DORAFailureRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DORAFailureResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createDORAIncident"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/incident";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.createDORAIncident",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORAFailureResponse>> result = new CompletableFuture<>();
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
        new GenericType<DORAFailureResponse>() {});
  }

  /**
   * Delete a deployment event.
   *
   * <p>See {@link #deleteDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event to delete. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteDORADeployment(String deploymentId) throws ApiException {
    deleteDORADeploymentWithHttpInfo(deploymentId);
  }

  /**
   * Delete a deployment event.
   *
   * <p>See {@link #deleteDORADeploymentWithHttpInfoAsync}.
   *
   * @param deploymentId The ID of the deployment event to delete. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteDORADeploymentAsync(String deploymentId) {
    return deleteDORADeploymentWithHttpInfoAsync(deploymentId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to delete a deployment event.
   *
   * @param deploymentId The ID of the deployment event to delete. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteDORADeploymentWithHttpInfo(String deploymentId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'deploymentId' when calling deleteDORADeployment");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployment/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.deleteDORADeployment",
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
   * Delete a deployment event.
   *
   * <p>See {@link #deleteDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event to delete. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteDORADeploymentWithHttpInfoAsync(
      String deploymentId) {
    Object localVarPostBody = null;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'deploymentId' when calling deleteDORADeployment"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployment/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.deleteDORADeployment",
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
   * Delete an incident event.
   *
   * <p>See {@link #deleteDORAFailureWithHttpInfo}.
   *
   * @param failureId The ID of the incident event to delete. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteDORAFailure(String failureId) throws ApiException {
    deleteDORAFailureWithHttpInfo(failureId);
  }

  /**
   * Delete an incident event.
   *
   * <p>See {@link #deleteDORAFailureWithHttpInfoAsync}.
   *
   * @param failureId The ID of the incident event to delete. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteDORAFailureAsync(String failureId) {
    return deleteDORAFailureWithHttpInfoAsync(failureId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to delete an incident event.
   *
   * @param failureId The ID of the incident event to delete. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteDORAFailureWithHttpInfo(String failureId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'failureId' is set
    if (failureId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'failureId' when calling deleteDORAFailure");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/failure/{failure_id}"
            .replaceAll("\\{" + "failure_id" + "\\}", apiClient.escapeString(failureId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.deleteDORAFailure",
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
   * Delete an incident event.
   *
   * <p>See {@link #deleteDORAFailureWithHttpInfo}.
   *
   * @param failureId The ID of the incident event to delete. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteDORAFailureWithHttpInfoAsync(String failureId) {
    Object localVarPostBody = null;

    // verify the required parameter 'failureId' is set
    if (failureId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'failureId' when calling deleteDORAFailure"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/failure/{failure_id}"
            .replaceAll("\\{" + "failure_id" + "\\}", apiClient.escapeString(failureId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.deleteDORAFailure",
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
   * Get a deployment event.
   *
   * <p>See {@link #getDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @return DORADeploymentFetchResponse
   * @throws ApiException if fails to make API call
   */
  public DORADeploymentFetchResponse getDORADeployment(String deploymentId) throws ApiException {
    return getDORADeploymentWithHttpInfo(deploymentId).getData();
  }

  /**
   * Get a deployment event.
   *
   * <p>See {@link #getDORADeploymentWithHttpInfoAsync}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @return CompletableFuture&lt;DORADeploymentFetchResponse&gt;
   */
  public CompletableFuture<DORADeploymentFetchResponse> getDORADeploymentAsync(
      String deploymentId) {
    return getDORADeploymentWithHttpInfoAsync(deploymentId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to get a deployment event.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @return ApiResponse&lt;DORADeploymentFetchResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORADeploymentFetchResponse> getDORADeploymentWithHttpInfo(String deploymentId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'deploymentId' when calling getDORADeployment");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployments/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.getDORADeployment",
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
        new GenericType<DORADeploymentFetchResponse>() {});
  }

  /**
   * Get a deployment event.
   *
   * <p>See {@link #getDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORADeploymentFetchResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORADeploymentFetchResponse>>
      getDORADeploymentWithHttpInfoAsync(String deploymentId) {
    Object localVarPostBody = null;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      CompletableFuture<ApiResponse<DORADeploymentFetchResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'deploymentId' when calling getDORADeployment"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployments/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.getDORADeployment",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORADeploymentFetchResponse>> result =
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
        new GenericType<DORADeploymentFetchResponse>() {});
  }

  /**
   * Get an incident event.
   *
   * <p>See {@link #getDORAFailureWithHttpInfo}.
   *
   * @param failureId The ID of the incident event. (required)
   * @return DORAFailureFetchResponse
   * @throws ApiException if fails to make API call
   */
  public DORAFailureFetchResponse getDORAFailure(String failureId) throws ApiException {
    return getDORAFailureWithHttpInfo(failureId).getData();
  }

  /**
   * Get an incident event.
   *
   * <p>See {@link #getDORAFailureWithHttpInfoAsync}.
   *
   * @param failureId The ID of the incident event. (required)
   * @return CompletableFuture&lt;DORAFailureFetchResponse&gt;
   */
  public CompletableFuture<DORAFailureFetchResponse> getDORAFailureAsync(String failureId) {
    return getDORAFailureWithHttpInfoAsync(failureId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to get an incident event.
   *
   * @param failureId The ID of the incident event. (required)
   * @return ApiResponse&lt;DORAFailureFetchResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORAFailureFetchResponse> getDORAFailureWithHttpInfo(String failureId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'failureId' is set
    if (failureId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'failureId' when calling getDORAFailure");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/failures/{failure_id}"
            .replaceAll("\\{" + "failure_id" + "\\}", apiClient.escapeString(failureId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.getDORAFailure",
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
        new GenericType<DORAFailureFetchResponse>() {});
  }

  /**
   * Get an incident event.
   *
   * <p>See {@link #getDORAFailureWithHttpInfo}.
   *
   * @param failureId The ID of the incident event. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORAFailureFetchResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORAFailureFetchResponse>> getDORAFailureWithHttpInfoAsync(
      String failureId) {
    Object localVarPostBody = null;

    // verify the required parameter 'failureId' is set
    if (failureId == null) {
      CompletableFuture<ApiResponse<DORAFailureFetchResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'failureId' when calling getDORAFailure"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/failures/{failure_id}"
            .replaceAll("\\{" + "failure_id" + "\\}", apiClient.escapeString(failureId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.getDORAFailure",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORAFailureFetchResponse>> result = new CompletableFuture<>();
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
        new GenericType<DORAFailureFetchResponse>() {});
  }

  /**
   * Get a list of deployment events.
   *
   * <p>See {@link #listDORADeploymentsWithHttpInfo}.
   *
   * @param body (required)
   * @return DORADeploymentsListResponse
   * @throws ApiException if fails to make API call
   */
  public DORADeploymentsListResponse listDORADeployments(DORAListDeploymentsRequest body)
      throws ApiException {
    return listDORADeploymentsWithHttpInfo(body).getData();
  }

  /**
   * Get a list of deployment events.
   *
   * <p>See {@link #listDORADeploymentsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DORADeploymentsListResponse&gt;
   */
  public CompletableFuture<DORADeploymentsListResponse> listDORADeploymentsAsync(
      DORAListDeploymentsRequest body) {
    return listDORADeploymentsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to get a list of deployment events.
   *
   * @param body (required)
   * @return ApiResponse&lt;DORADeploymentsListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORADeploymentsListResponse> listDORADeploymentsWithHttpInfo(
      DORAListDeploymentsRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling listDORADeployments");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployments";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.listDORADeployments",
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
        new GenericType<DORADeploymentsListResponse>() {});
  }

  /**
   * Get a list of deployment events.
   *
   * <p>See {@link #listDORADeploymentsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORADeploymentsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORADeploymentsListResponse>>
      listDORADeploymentsWithHttpInfoAsync(DORAListDeploymentsRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DORADeploymentsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling listDORADeployments"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployments";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.listDORADeployments",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORADeploymentsListResponse>> result =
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
        new GenericType<DORADeploymentsListResponse>() {});
  }

  /**
   * Get a list of incident events.
   *
   * <p>See {@link #listDORAFailuresWithHttpInfo}.
   *
   * @param body (required)
   * @return DORAFailuresListResponse
   * @throws ApiException if fails to make API call
   */
  public DORAFailuresListResponse listDORAFailures(DORAListFailuresRequest body)
      throws ApiException {
    return listDORAFailuresWithHttpInfo(body).getData();
  }

  /**
   * Get a list of incident events.
   *
   * <p>See {@link #listDORAFailuresWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DORAFailuresListResponse&gt;
   */
  public CompletableFuture<DORAFailuresListResponse> listDORAFailuresAsync(
      DORAListFailuresRequest body) {
    return listDORAFailuresWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Use this API endpoint to get a list of incident events.
   *
   * @param body (required)
   * @return ApiResponse&lt;DORAFailuresListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DORAFailuresListResponse> listDORAFailuresWithHttpInfo(
      DORAListFailuresRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling listDORAFailures");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/failures";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.listDORAFailures",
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
        new GenericType<DORAFailuresListResponse>() {});
  }

  /**
   * Get a list of incident events.
   *
   * <p>See {@link #listDORAFailuresWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DORAFailuresListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DORAFailuresListResponse>> listDORAFailuresWithHttpInfoAsync(
      DORAListFailuresRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DORAFailuresListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling listDORAFailures"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/failures";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.listDORAFailures",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DORAFailuresListResponse>> result = new CompletableFuture<>();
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
        new GenericType<DORAFailuresListResponse>() {});
  }

  /**
   * Mark a deployment as failed by ID.
   *
   * <p>See {@link #patchDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void patchDORADeployment(String deploymentId, DORADeploymentPatchRequest body)
      throws ApiException {
    patchDORADeploymentWithHttpInfo(deploymentId, body);
  }

  /**
   * Mark a deployment as failed by ID.
   *
   * <p>See {@link #patchDORADeploymentWithHttpInfoAsync}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> patchDORADeploymentAsync(
      String deploymentId, DORADeploymentPatchRequest body) {
    return patchDORADeploymentWithHttpInfoAsync(deploymentId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a deployment's change failure status. Use this to mark a deployment as a change failure
   * or back to stable. You can optionally include remediation details to enable failed deployment
   * recovery time calculation.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> patchDORADeploymentWithHttpInfo(
      String deploymentId, DORADeploymentPatchRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'deploymentId' when calling patchDORADeployment");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling patchDORADeployment");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployments/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.patchDORADeployment",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Mark a deployment as failed by ID.
   *
   * <p>See {@link #patchDORADeploymentWithHttpInfo}.
   *
   * @param deploymentId The ID of the deployment event. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> patchDORADeploymentWithHttpInfoAsync(
      String deploymentId, DORADeploymentPatchRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'deploymentId' is set
    if (deploymentId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'deploymentId' when calling patchDORADeployment"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling patchDORADeployment"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/dora/deployments/{deployment_id}"
            .replaceAll(
                "\\{" + "deployment_id" + "\\}", apiClient.escapeString(deploymentId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.patchDORADeployment",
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
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Mark a deployment as failed by version.
   *
   * <p>See {@link #patchDORADeploymentByVersionWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void patchDORADeploymentByVersion(DORADeploymentPatchByVersionRequest body)
      throws ApiException {
    patchDORADeploymentByVersionWithHttpInfo(body);
  }

  /**
   * Mark a deployment as failed by version.
   *
   * <p>See {@link #patchDORADeploymentByVersionWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> patchDORADeploymentByVersionAsync(
      DORADeploymentPatchByVersionRequest body) {
    return patchDORADeploymentByVersionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a deployment's change failure status, identifying the deployment by its service,
   * environment, and version instead of its ID. Use this to mark a deployment as a change failure
   * or back to stable. You can optionally include remediation details to enable failed deployment
   * recovery time calculation. If multiple deployments match the given service, environment, and
   * version, the most recently finished one is updated.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> patchDORADeploymentByVersionWithHttpInfo(
      DORADeploymentPatchByVersionRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling patchDORADeploymentByVersion");
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployments";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "delivery-performance",
            com.datadog.api.client.deliveryperformance.Version.VERSION,
            "v2.DeliveryPerformanceApi.patchDORADeploymentByVersion",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Mark a deployment as failed by version.
   *
   * <p>See {@link #patchDORADeploymentByVersionWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> patchDORADeploymentByVersionWithHttpInfoAsync(
      DORADeploymentPatchByVersionRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling patchDORADeploymentByVersion"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/dora/deployments";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "delivery-performance",
              com.datadog.api.client.deliveryperformance.Version.VERSION,
              "v2.DeliveryPerformanceApi.patchDORADeploymentByVersion",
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
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }
}
