package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.EventPipelineCreateRequest;
import com.datadog.api.client.v2.model.EventPipelineOrderResponse;
import com.datadog.api.client.v2.model.EventPipelineOrderUpdateRequest;
import com.datadog.api.client.v2.model.EventPipelineResponse;
import com.datadog.api.client.v2.model.EventPipelineUpdateRequest;
import com.datadog.api.client.v2.model.EventPipelinesListResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EventPipelinesApi {
  private ApiClient apiClient;

  public EventPipelinesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public EventPipelinesApi(ApiClient apiClient) {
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
   * Create an event pipeline.
   *
   * <p>See {@link #createEventPipelineWithHttpInfo}.
   *
   * @param body The definition of the new event pipeline. (required)
   * @return EventPipelineResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelineResponse createEventPipeline(EventPipelineCreateRequest body)
      throws ApiException {
    return createEventPipelineWithHttpInfo(body).getData();
  }

  /**
   * Create an event pipeline.
   *
   * <p>See {@link #createEventPipelineWithHttpInfoAsync}.
   *
   * @param body The definition of the new event pipeline. (required)
   * @return CompletableFuture&lt;EventPipelineResponse&gt;
   */
  public CompletableFuture<EventPipelineResponse> createEventPipelineAsync(
      EventPipelineCreateRequest body) {
    return createEventPipelineWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an event pipeline, with its processors, at the end of the pipeline order. The <code>
   * events_write_pipelines</code> permission also grants writing the pipeline's processors.
   *
   * @param body The definition of the new event pipeline. (required)
   * @return ApiResponse&lt;EventPipelineResponse&gt;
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
  public ApiResponse<EventPipelineResponse> createEventPipelineWithHttpInfo(
      EventPipelineCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createEventPipeline");
    }
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipelines";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.createEventPipeline",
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Create an event pipeline.
   *
   * <p>See {@link #createEventPipelineWithHttpInfo}.
   *
   * @param body The definition of the new event pipeline. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelineResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelineResponse>> createEventPipelineWithHttpInfoAsync(
      EventPipelineCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createEventPipeline"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipelines";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.createEventPipeline",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Delete an event pipeline.
   *
   * <p>See {@link #deleteEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteEventPipeline(String pipelineId) throws ApiException {
    deleteEventPipelineWithHttpInfo(pipelineId);
  }

  /**
   * Delete an event pipeline.
   *
   * <p>See {@link #deleteEventPipelineWithHttpInfoAsync}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteEventPipelineAsync(String pipelineId) {
    return deleteEventPipelineWithHttpInfoAsync(pipelineId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an event pipeline and its processors. Deleting a read-only integration pipeline returns
   * 403.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteEventPipelineWithHttpInfo(String pipelineId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'pipelineId' when calling deleteEventPipeline");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.deleteEventPipeline",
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
   * Delete an event pipeline.
   *
   * <p>See {@link #deleteEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteEventPipelineWithHttpInfoAsync(
      String pipelineId) {
    // Check if unstable operation is enabled
    String operationId = "deleteEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'pipelineId' when calling deleteEventPipeline"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.deleteEventPipeline",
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
   * Get an event pipeline.
   *
   * <p>See {@link #getEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return EventPipelineResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelineResponse getEventPipeline(String pipelineId) throws ApiException {
    return getEventPipelineWithHttpInfo(pipelineId).getData();
  }

  /**
   * Get an event pipeline.
   *
   * <p>See {@link #getEventPipelineWithHttpInfoAsync}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return CompletableFuture&lt;EventPipelineResponse&gt;
   */
  public CompletableFuture<EventPipelineResponse> getEventPipelineAsync(String pipelineId) {
    return getEventPipelineWithHttpInfoAsync(pipelineId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an event pipeline of your organization, with its processors.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return ApiResponse&lt;EventPipelineResponse&gt;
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
  public ApiResponse<EventPipelineResponse> getEventPipelineWithHttpInfo(String pipelineId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'pipelineId' when calling getEventPipeline");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.getEventPipeline",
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Get an event pipeline.
   *
   * <p>See {@link #getEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelineResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelineResponse>> getEventPipelineWithHttpInfoAsync(
      String pipelineId) {
    // Check if unstable operation is enabled
    String operationId = "getEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'pipelineId' when calling getEventPipeline"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.getEventPipeline",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Get the event pipeline order.
   *
   * <p>See {@link #getEventPipelineOrderWithHttpInfo}.
   *
   * @return EventPipelineOrderResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelineOrderResponse getEventPipelineOrder() throws ApiException {
    return getEventPipelineOrderWithHttpInfo().getData();
  }

  /**
   * Get the event pipeline order.
   *
   * <p>See {@link #getEventPipelineOrderWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;EventPipelineOrderResponse&gt;
   */
  public CompletableFuture<EventPipelineOrderResponse> getEventPipelineOrderAsync() {
    return getEventPipelineOrderWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the order in which event pipelines run, including read-only integration pipelines.
   *
   * @return ApiResponse&lt;EventPipelineOrderResponse&gt;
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
  public ApiResponse<EventPipelineOrderResponse> getEventPipelineOrderWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEventPipelineOrder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipeline_order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.getEventPipelineOrder",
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
        new GenericType<EventPipelineOrderResponse>() {});
  }

  /**
   * Get the event pipeline order.
   *
   * <p>See {@link #getEventPipelineOrderWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelineOrderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelineOrderResponse>>
      getEventPipelineOrderWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getEventPipelineOrder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelineOrderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipeline_order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.getEventPipelineOrder",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelineOrderResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelineOrderResponse>() {});
  }

  /**
   * List event pipelines.
   *
   * <p>See {@link #listEventPipelinesWithHttpInfo}.
   *
   * @return EventPipelinesListResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelinesListResponse listEventPipelines() throws ApiException {
    return listEventPipelinesWithHttpInfo().getData();
  }

  /**
   * List event pipelines.
   *
   * <p>See {@link #listEventPipelinesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;EventPipelinesListResponse&gt;
   */
  public CompletableFuture<EventPipelinesListResponse> listEventPipelinesAsync() {
    return listEventPipelinesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get every event pipeline of your organization, in processing order. The list includes read-only
   * integration pipelines.
   *
   * @return ApiResponse&lt;EventPipelinesListResponse&gt;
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
  public ApiResponse<EventPipelinesListResponse> listEventPipelinesWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listEventPipelines";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipelines";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.listEventPipelines",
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
        new GenericType<EventPipelinesListResponse>() {});
  }

  /**
   * List event pipelines.
   *
   * <p>See {@link #listEventPipelinesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelinesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelinesListResponse>>
      listEventPipelinesWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listEventPipelines";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelinesListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipelines";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.listEventPipelines",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelinesListResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelinesListResponse>() {});
  }

  /**
   * Update an event pipeline.
   *
   * <p>See {@link #updateEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @param body The new definition of the event pipeline. (required)
   * @return EventPipelineResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelineResponse updateEventPipeline(
      String pipelineId, EventPipelineUpdateRequest body) throws ApiException {
    return updateEventPipelineWithHttpInfo(pipelineId, body).getData();
  }

  /**
   * Update an event pipeline.
   *
   * <p>See {@link #updateEventPipelineWithHttpInfoAsync}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @param body The new definition of the event pipeline. (required)
   * @return CompletableFuture&lt;EventPipelineResponse&gt;
   */
  public CompletableFuture<EventPipelineResponse> updateEventPipelineAsync(
      String pipelineId, EventPipelineUpdateRequest body) {
    return updateEventPipelineWithHttpInfoAsync(pipelineId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace an event pipeline, including its full ordered list of processors. Any omitted optional
   * attribute is reset, and omitting <code>processors</code> removes every processor. The <code>
   * events_write_pipelines</code> permission also grants writing the pipeline's processors.
   * Updating a read-only integration pipeline returns 403.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @param body The new definition of the event pipeline. (required)
   * @return ApiResponse&lt;EventPipelineResponse&gt;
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
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EventPipelineResponse> updateEventPipelineWithHttpInfo(
      String pipelineId, EventPipelineUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'pipelineId' when calling updateEventPipeline");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateEventPipeline");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.updateEventPipeline",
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Update an event pipeline.
   *
   * <p>See {@link #updateEventPipelineWithHttpInfo}.
   *
   * @param pipelineId The ID of the event pipeline. (required)
   * @param body The new definition of the event pipeline. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelineResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelineResponse>> updateEventPipelineWithHttpInfoAsync(
      String pipelineId, EventPipelineUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateEventPipeline";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'pipelineId' is set
    if (pipelineId == null) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'pipelineId' when calling updateEventPipeline"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateEventPipeline"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/events/config/pipelines/{pipeline_id}"
            .replaceAll(
                "\\{" + "pipeline_id" + "\\}", apiClient.escapeString(pipelineId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.updateEventPipeline",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelineResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelineResponse>() {});
  }

  /**
   * Update the event pipeline order.
   *
   * <p>See {@link #updateEventPipelineOrderWithHttpInfo}.
   *
   * @param body The new event pipeline order. (required)
   * @return EventPipelineOrderResponse
   * @throws ApiException if fails to make API call
   */
  public EventPipelineOrderResponse updateEventPipelineOrder(EventPipelineOrderUpdateRequest body)
      throws ApiException {
    return updateEventPipelineOrderWithHttpInfo(body).getData();
  }

  /**
   * Update the event pipeline order.
   *
   * <p>See {@link #updateEventPipelineOrderWithHttpInfoAsync}.
   *
   * @param body The new event pipeline order. (required)
   * @return CompletableFuture&lt;EventPipelineOrderResponse&gt;
   */
  public CompletableFuture<EventPipelineOrderResponse> updateEventPipelineOrderAsync(
      EventPipelineOrderUpdateRequest body) {
    return updateEventPipelineOrderWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which event pipelines run. The request must list the ID of every event
   * pipeline in the organization, including read-only integration pipelines, each exactly once.
   *
   * @param body The new event pipeline order. (required)
   * @return ApiResponse&lt;EventPipelineOrderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EventPipelineOrderResponse> updateEventPipelineOrderWithHttpInfo(
      EventPipelineOrderUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateEventPipelineOrder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateEventPipelineOrder");
    }
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipeline_order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.EventPipelinesApi.updateEventPipelineOrder",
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
        new GenericType<EventPipelineOrderResponse>() {});
  }

  /**
   * Update the event pipeline order.
   *
   * <p>See {@link #updateEventPipelineOrderWithHttpInfo}.
   *
   * @param body The new event pipeline order. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;EventPipelineOrderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EventPipelineOrderResponse>>
      updateEventPipelineOrderWithHttpInfoAsync(EventPipelineOrderUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateEventPipelineOrder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EventPipelineOrderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<EventPipelineOrderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateEventPipelineOrder"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/events/config/pipeline_order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.EventPipelinesApi.updateEventPipelineOrder",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EventPipelineOrderResponse>> result = new CompletableFuture<>();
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
        new GenericType<EventPipelineOrderResponse>() {});
  }
}
