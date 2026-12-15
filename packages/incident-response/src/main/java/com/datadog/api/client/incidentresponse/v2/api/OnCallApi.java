package com.datadog.api.client.incidentresponse.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.incidentresponse.v2.model.CreateOnCallNotificationRuleRequest;
import com.datadog.api.client.incidentresponse.v2.model.CreateOnCallPageCommentRequest;
import com.datadog.api.client.incidentresponse.v2.model.CreateOverridesRequest;
import com.datadog.api.client.incidentresponse.v2.model.CreateUserNotificationChannelRequest;
import com.datadog.api.client.incidentresponse.v2.model.EscalationPolicies;
import com.datadog.api.client.incidentresponse.v2.model.EscalationPolicy;
import com.datadog.api.client.incidentresponse.v2.model.EscalationPolicyCreateRequest;
import com.datadog.api.client.incidentresponse.v2.model.EscalationPolicyListItem;
import com.datadog.api.client.incidentresponse.v2.model.EscalationPolicyUpdateRequest;
import com.datadog.api.client.incidentresponse.v2.model.ListNotificationChannelsResponse;
import com.datadog.api.client.incidentresponse.v2.model.ListOnCallNotificationRulesResponse;
import com.datadog.api.client.incidentresponse.v2.model.NotificationChannel;
import com.datadog.api.client.incidentresponse.v2.model.OnCallNotificationRule;
import com.datadog.api.client.incidentresponse.v2.model.OnCallPageData;
import com.datadog.api.client.incidentresponse.v2.model.OnCallPageResponse;
import com.datadog.api.client.incidentresponse.v2.model.OnCallPagesResponse;
import com.datadog.api.client.incidentresponse.v2.model.OnCallPagesSort;
import com.datadog.api.client.incidentresponse.v2.model.OnCallTeamResponse;
import com.datadog.api.client.incidentresponse.v2.model.OnCallTeamsResponse;
import com.datadog.api.client.incidentresponse.v2.model.OverrideCreateResponse;
import com.datadog.api.client.incidentresponse.v2.model.OverrideData;
import com.datadog.api.client.incidentresponse.v2.model.Overrides;
import com.datadog.api.client.incidentresponse.v2.model.Schedule;
import com.datadog.api.client.incidentresponse.v2.model.ScheduleCreateRequest;
import com.datadog.api.client.incidentresponse.v2.model.ScheduleListItem;
import com.datadog.api.client.incidentresponse.v2.model.ScheduleOnCallResponders;
import com.datadog.api.client.incidentresponse.v2.model.ScheduleUpdateRequest;
import com.datadog.api.client.incidentresponse.v2.model.Schedules;
import com.datadog.api.client.incidentresponse.v2.model.Shift;
import com.datadog.api.client.incidentresponse.v2.model.TeamOnCallResponders;
import com.datadog.api.client.incidentresponse.v2.model.TeamRoutingRules;
import com.datadog.api.client.incidentresponse.v2.model.TeamRoutingRulesRequest;
import com.datadog.api.client.incidentresponse.v2.model.UpdateOnCallNotificationRuleRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OnCallApi {
  private ApiClient apiClient;

  public OnCallApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public OnCallApi(ApiClient apiClient) {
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

  /** Manage optional parameters to createOnCallEscalationPolicy. */
  public static class CreateOnCallEscalationPolicyOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>steps</code>, <code>steps.targets</code>. (optional)
     * @return CreateOnCallEscalationPolicyOptionalParameters
     */
    public CreateOnCallEscalationPolicyOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Create On-Call escalation policy.
   *
   * <p>See {@link #createOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param body (required)
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy createOnCallEscalationPolicy(EscalationPolicyCreateRequest body)
      throws ApiException {
    return createOnCallEscalationPolicyWithHttpInfo(
            body, new CreateOnCallEscalationPolicyOptionalParameters())
        .getData();
  }

  /**
   * Create On-Call escalation policy.
   *
   * <p>See {@link #createOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> createOnCallEscalationPolicyAsync(
      EscalationPolicyCreateRequest body) {
    return createOnCallEscalationPolicyWithHttpInfoAsync(
            body, new CreateOnCallEscalationPolicyOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create On-Call escalation policy.
   *
   * <p>See {@link #createOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy createOnCallEscalationPolicy(
      EscalationPolicyCreateRequest body, CreateOnCallEscalationPolicyOptionalParameters parameters)
      throws ApiException {
    return createOnCallEscalationPolicyWithHttpInfo(body, parameters).getData();
  }

  /**
   * Create On-Call escalation policy.
   *
   * <p>See {@link #createOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> createOnCallEscalationPolicyAsync(
      EscalationPolicyCreateRequest body,
      CreateOnCallEscalationPolicyOptionalParameters parameters) {
    return createOnCallEscalationPolicyWithHttpInfoAsync(body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new On-Call escalation policy
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EscalationPolicy&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EscalationPolicy> createOnCallEscalationPolicyWithHttpInfo(
      EscalationPolicyCreateRequest body, CreateOnCallEscalationPolicyOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createOnCallEscalationPolicy");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/escalation-policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createOnCallEscalationPolicy",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<EscalationPolicy>() {});
  }

  /**
   * Create On-Call escalation policy.
   *
   * <p>See {@link #createOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EscalationPolicy&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EscalationPolicy>>
      createOnCallEscalationPolicyWithHttpInfoAsync(
          EscalationPolicyCreateRequest body,
          CreateOnCallEscalationPolicyOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createOnCallEscalationPolicy"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/escalation-policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createOnCallEscalationPolicy",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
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
        new GenericType<EscalationPolicy>() {});
  }

  /**
   * Create On-Call Page comment.
   *
   * <p>See {@link #createOnCallPageCommentWithHttpInfo}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void createOnCallPageComment(String pageId, CreateOnCallPageCommentRequest body)
      throws ApiException {
    createOnCallPageCommentWithHttpInfo(pageId, body);
  }

  /**
   * Create On-Call Page comment.
   *
   * <p>See {@link #createOnCallPageCommentWithHttpInfoAsync}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> createOnCallPageCommentAsync(
      String pageId, CreateOnCallPageCommentRequest body) {
    return createOnCallPageCommentWithHttpInfoAsync(pageId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Add a comment to the timeline of an On-Call Page.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> createOnCallPageCommentWithHttpInfo(
      String pageId, CreateOnCallPageCommentRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'pageId' is set
    if (pageId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'pageId' when calling createOnCallPageComment");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createOnCallPageComment");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/pages/{page_id}/comments"
            .replaceAll("\\{" + "page_id" + "\\}", apiClient.escapeString(pageId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createOnCallPageComment",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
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
   * Create On-Call Page comment.
   *
   * <p>See {@link #createOnCallPageCommentWithHttpInfo}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> createOnCallPageCommentWithHttpInfoAsync(
      String pageId, CreateOnCallPageCommentRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'pageId' is set
    if (pageId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'pageId' when calling createOnCallPageComment"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createOnCallPageComment"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/pages/{page_id}/comments"
            .replaceAll("\\{" + "page_id" + "\\}", apiClient.escapeString(pageId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createOnCallPageComment",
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
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to createOnCallSchedule. */
  public static class CreateOnCallScheduleOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>layers</code>, <code>layers.members</code>, <code>
     *     layers.members.user</code>. (optional)
     * @return CreateOnCallScheduleOptionalParameters
     */
    public CreateOnCallScheduleOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Create On-Call schedule.
   *
   * <p>See {@link #createOnCallScheduleWithHttpInfo}.
   *
   * @param body (required)
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule createOnCallSchedule(ScheduleCreateRequest body) throws ApiException {
    return createOnCallScheduleWithHttpInfo(body, new CreateOnCallScheduleOptionalParameters())
        .getData();
  }

  /**
   * Create On-Call schedule.
   *
   * <p>See {@link #createOnCallScheduleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> createOnCallScheduleAsync(ScheduleCreateRequest body) {
    return createOnCallScheduleWithHttpInfoAsync(body, new CreateOnCallScheduleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create On-Call schedule.
   *
   * <p>See {@link #createOnCallScheduleWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule createOnCallSchedule(
      ScheduleCreateRequest body, CreateOnCallScheduleOptionalParameters parameters)
      throws ApiException {
    return createOnCallScheduleWithHttpInfo(body, parameters).getData();
  }

  /**
   * Create On-Call schedule.
   *
   * <p>See {@link #createOnCallScheduleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> createOnCallScheduleAsync(
      ScheduleCreateRequest body, CreateOnCallScheduleOptionalParameters parameters) {
    return createOnCallScheduleWithHttpInfoAsync(body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new On-Call schedule
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Schedule&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Schedule> createOnCallScheduleWithHttpInfo(
      ScheduleCreateRequest body, CreateOnCallScheduleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createOnCallSchedule");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/schedules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createOnCallSchedule",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<Schedule>() {});
  }

  /**
   * Create On-Call schedule.
   *
   * <p>See {@link #createOnCallScheduleWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Schedule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Schedule>> createOnCallScheduleWithHttpInfoAsync(
      ScheduleCreateRequest body, CreateOnCallScheduleOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createOnCallSchedule"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/schedules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createOnCallSchedule",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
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
        new GenericType<Schedule>() {});
  }

  /** Manage optional parameters to createScheduleOverrides. */
  public static class CreateScheduleOverridesOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>user</code>, <code>overridden_user</code>, <code>user.color</code>. (optional)
     * @return CreateScheduleOverridesOptionalParameters
     */
    public CreateScheduleOverridesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Create On-Call schedule overrides.
   *
   * <p>See {@link #createScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @return OverrideCreateResponse
   * @throws ApiException if fails to make API call
   */
  public OverrideCreateResponse createScheduleOverrides(
      String scheduleId, CreateOverridesRequest body) throws ApiException {
    return createScheduleOverridesWithHttpInfo(
            scheduleId, body, new CreateScheduleOverridesOptionalParameters())
        .getData();
  }

  /**
   * Create On-Call schedule overrides.
   *
   * <p>See {@link #createScheduleOverridesWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;OverrideCreateResponse&gt;
   */
  public CompletableFuture<OverrideCreateResponse> createScheduleOverridesAsync(
      String scheduleId, CreateOverridesRequest body) {
    return createScheduleOverridesWithHttpInfoAsync(
            scheduleId, body, new CreateScheduleOverridesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create On-Call schedule overrides.
   *
   * <p>See {@link #createScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return OverrideCreateResponse
   * @throws ApiException if fails to make API call
   */
  public OverrideCreateResponse createScheduleOverrides(
      String scheduleId,
      CreateOverridesRequest body,
      CreateScheduleOverridesOptionalParameters parameters)
      throws ApiException {
    return createScheduleOverridesWithHttpInfo(scheduleId, body, parameters).getData();
  }

  /**
   * Create On-Call schedule overrides.
   *
   * <p>See {@link #createScheduleOverridesWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;OverrideCreateResponse&gt;
   */
  public CompletableFuture<OverrideCreateResponse> createScheduleOverridesAsync(
      String scheduleId,
      CreateOverridesRequest body,
      CreateScheduleOverridesOptionalParameters parameters) {
    return createScheduleOverridesWithHttpInfoAsync(scheduleId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create one or more overrides for the specified On-Call schedule.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;OverrideCreateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OverrideCreateResponse> createScheduleOverridesWithHttpInfo(
      String scheduleId,
      CreateOverridesRequest body,
      CreateScheduleOverridesOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling createScheduleOverrides");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createScheduleOverrides");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createScheduleOverrides",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<OverrideCreateResponse>() {});
  }

  /**
   * Create On-Call schedule overrides.
   *
   * <p>See {@link #createScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;OverrideCreateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OverrideCreateResponse>>
      createScheduleOverridesWithHttpInfoAsync(
          String scheduleId,
          CreateOverridesRequest body,
          CreateScheduleOverridesOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<OverrideCreateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling createScheduleOverrides"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OverrideCreateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createScheduleOverrides"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createScheduleOverrides",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OverrideCreateResponse>> result = new CompletableFuture<>();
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
        new GenericType<OverrideCreateResponse>() {});
  }

  /**
   * Create an On-Call notification channel for a user.
   *
   * <p>See {@link #createUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return NotificationChannel
   * @throws ApiException if fails to make API call
   */
  public NotificationChannel createUserNotificationChannel(
      String userId, CreateUserNotificationChannelRequest body) throws ApiException {
    return createUserNotificationChannelWithHttpInfo(userId, body).getData();
  }

  /**
   * Create an On-Call notification channel for a user.
   *
   * <p>See {@link #createUserNotificationChannelWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;NotificationChannel&gt;
   */
  public CompletableFuture<NotificationChannel> createUserNotificationChannelAsync(
      String userId, CreateUserNotificationChannelRequest body) {
    return createUserNotificationChannelWithHttpInfoAsync(userId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new notification channel for a user. The authenticated user must be the target user or
   * have the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return ApiResponse&lt;NotificationChannel&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationChannel> createUserNotificationChannelWithHttpInfo(
      String userId, CreateUserNotificationChannelRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'userId' when calling createUserNotificationChannel");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createUserNotificationChannel");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createUserNotificationChannel",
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
        new GenericType<NotificationChannel>() {});
  }

  /**
   * Create an On-Call notification channel for a user.
   *
   * <p>See {@link #createUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationChannel&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationChannel>>
      createUserNotificationChannelWithHttpInfoAsync(
          String userId, CreateUserNotificationChannelRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling"
                  + " createUserNotificationChannel"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createUserNotificationChannel"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createUserNotificationChannel",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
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
        new GenericType<NotificationChannel>() {});
  }

  /**
   * Create an On-Call notification rule for a user.
   *
   * <p>See {@link #createUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return OnCallNotificationRule
   * @throws ApiException if fails to make API call
   */
  public OnCallNotificationRule createUserNotificationRule(
      String userId, CreateOnCallNotificationRuleRequest body) throws ApiException {
    return createUserNotificationRuleWithHttpInfo(userId, body).getData();
  }

  /**
   * Create an On-Call notification rule for a user.
   *
   * <p>See {@link #createUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;OnCallNotificationRule&gt;
   */
  public CompletableFuture<OnCallNotificationRule> createUserNotificationRuleAsync(
      String userId, CreateOnCallNotificationRuleRequest body) {
    return createUserNotificationRuleWithHttpInfoAsync(userId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new notification rule for a user. The authenticated user must be the target user or
   * have the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return ApiResponse&lt;OnCallNotificationRule&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OnCallNotificationRule> createUserNotificationRuleWithHttpInfo(
      String userId, CreateOnCallNotificationRuleRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling createUserNotificationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createUserNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.createUserNotificationRule",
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
        new GenericType<OnCallNotificationRule>() {});
  }

  /**
   * Create an On-Call notification rule for a user.
   *
   * <p>See {@link #createUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallNotificationRule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallNotificationRule>>
      createUserNotificationRuleWithHttpInfoAsync(
          String userId, CreateOnCallNotificationRuleRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling createUserNotificationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createUserNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.createUserNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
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
        new GenericType<OnCallNotificationRule>() {});
  }

  /**
   * Delete On-Call escalation policy.
   *
   * <p>See {@link #deleteOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOnCallEscalationPolicy(String policyId) throws ApiException {
    deleteOnCallEscalationPolicyWithHttpInfo(policyId);
  }

  /**
   * Delete On-Call escalation policy.
   *
   * <p>See {@link #deleteOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOnCallEscalationPolicyAsync(String policyId) {
    return deleteOnCallEscalationPolicyWithHttpInfoAsync(policyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an On-Call escalation policy
   *
   * @param policyId The ID of the escalation policy (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOnCallEscalationPolicyWithHttpInfo(String policyId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling deleteOnCallEscalationPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.deleteOnCallEscalationPolicy",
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
   * Delete On-Call escalation policy.
   *
   * <p>See {@link #deleteOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOnCallEscalationPolicyWithHttpInfoAsync(
      String policyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " deleteOnCallEscalationPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.deleteOnCallEscalationPolicy",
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
   * Delete On-Call schedule.
   *
   * <p>See {@link #deleteOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOnCallSchedule(String scheduleId) throws ApiException {
    deleteOnCallScheduleWithHttpInfo(scheduleId);
  }

  /**
   * Delete On-Call schedule.
   *
   * <p>See {@link #deleteOnCallScheduleWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOnCallScheduleAsync(String scheduleId) {
    return deleteOnCallScheduleWithHttpInfoAsync(scheduleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an On-Call schedule
   *
   * @param scheduleId The ID of the schedule (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteOnCallScheduleWithHttpInfo(String scheduleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling deleteOnCallSchedule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.deleteOnCallSchedule",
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
   * Delete On-Call schedule.
   *
   * <p>See {@link #deleteOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteOnCallScheduleWithHttpInfoAsync(
      String scheduleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling deleteOnCallSchedule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.deleteOnCallSchedule",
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
   * Delete On-Call schedule override.
   *
   * <p>See {@link #deleteScheduleOverrideWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param overrideId The ID of the override. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteScheduleOverride(String scheduleId, String overrideId) throws ApiException {
    deleteScheduleOverrideWithHttpInfo(scheduleId, overrideId);
  }

  /**
   * Delete On-Call schedule override.
   *
   * <p>See {@link #deleteScheduleOverrideWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param overrideId The ID of the override. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteScheduleOverrideAsync(String scheduleId, String overrideId) {
    return deleteScheduleOverrideWithHttpInfoAsync(scheduleId, overrideId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an override from the specified On-Call schedule.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param overrideId The ID of the override. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteScheduleOverrideWithHttpInfo(String scheduleId, String overrideId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling deleteScheduleOverride");
    }

    // verify the required parameter 'overrideId' is set
    if (overrideId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'overrideId' when calling deleteScheduleOverride");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides/{override_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()))
            .replaceAll(
                "\\{" + "override_id" + "\\}", apiClient.escapeString(overrideId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.deleteScheduleOverride",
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
   * Delete On-Call schedule override.
   *
   * <p>See {@link #deleteScheduleOverrideWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param overrideId The ID of the override. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteScheduleOverrideWithHttpInfoAsync(
      String scheduleId, String overrideId) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling deleteScheduleOverride"));
      return result;
    }

    // verify the required parameter 'overrideId' is set
    if (overrideId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'overrideId' when calling deleteScheduleOverride"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides/{override_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()))
            .replaceAll(
                "\\{" + "override_id" + "\\}", apiClient.escapeString(overrideId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.deleteScheduleOverride",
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
   * Delete an On-Call notification channel for a user.
   *
   * <p>See {@link #deleteUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteUserNotificationChannel(String userId, String channelId) throws ApiException {
    deleteUserNotificationChannelWithHttpInfo(userId, channelId);
  }

  /**
   * Delete an On-Call notification channel for a user.
   *
   * <p>See {@link #deleteUserNotificationChannelWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteUserNotificationChannelAsync(
      String userId, String channelId) {
    return deleteUserNotificationChannelWithHttpInfoAsync(userId, channelId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a notification channel for a user. The authenticated user must be the target user or
   * have the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteUserNotificationChannelWithHttpInfo(
      String userId, String channelId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'userId' when calling deleteUserNotificationChannel");
    }

    // verify the required parameter 'channelId' is set
    if (channelId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'channelId' when calling deleteUserNotificationChannel");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels/{channel_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "channel_id" + "\\}", apiClient.escapeString(channelId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.deleteUserNotificationChannel",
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
   * Delete an On-Call notification channel for a user.
   *
   * <p>See {@link #deleteUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteUserNotificationChannelWithHttpInfoAsync(
      String userId, String channelId) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling"
                  + " deleteUserNotificationChannel"));
      return result;
    }

    // verify the required parameter 'channelId' is set
    if (channelId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'channelId' when calling"
                  + " deleteUserNotificationChannel"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels/{channel_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "channel_id" + "\\}", apiClient.escapeString(channelId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.deleteUserNotificationChannel",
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
   * Delete an On-Call notification rule for a user.
   *
   * <p>See {@link #deleteUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteUserNotificationRule(String userId, String ruleId) throws ApiException {
    deleteUserNotificationRuleWithHttpInfo(userId, ruleId);
  }

  /**
   * Delete an On-Call notification rule for a user.
   *
   * <p>See {@link #deleteUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteUserNotificationRuleAsync(String userId, String ruleId) {
    return deleteUserNotificationRuleWithHttpInfoAsync(userId, ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a notification rule for a user. The authenticated user must be the target user or have
   * the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteUserNotificationRuleWithHttpInfo(String userId, String ruleId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling deleteUserNotificationRule");
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling deleteUserNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.deleteUserNotificationRule",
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
   * Delete an On-Call notification rule for a user.
   *
   * <p>See {@link #deleteUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteUserNotificationRuleWithHttpInfoAsync(
      String userId, String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling deleteUserNotificationRule"));
      return result;
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling deleteUserNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.deleteUserNotificationRule",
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

  /** Manage optional parameters to getOnCallEscalationPolicy. */
  public static class GetOnCallEscalationPolicyOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>steps</code>, <code>steps.targets</code>. (optional)
     * @return GetOnCallEscalationPolicyOptionalParameters
     */
    public GetOnCallEscalationPolicyOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get On-Call escalation policy.
   *
   * <p>See {@link #getOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy getOnCallEscalationPolicy(String policyId) throws ApiException {
    return getOnCallEscalationPolicyWithHttpInfo(
            policyId, new GetOnCallEscalationPolicyOptionalParameters())
        .getData();
  }

  /**
   * Get On-Call escalation policy.
   *
   * <p>See {@link #getOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> getOnCallEscalationPolicyAsync(String policyId) {
    return getOnCallEscalationPolicyWithHttpInfoAsync(
            policyId, new GetOnCallEscalationPolicyOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get On-Call escalation policy.
   *
   * <p>See {@link #getOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param parameters Optional parameters for the request.
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy getOnCallEscalationPolicy(
      String policyId, GetOnCallEscalationPolicyOptionalParameters parameters) throws ApiException {
    return getOnCallEscalationPolicyWithHttpInfo(policyId, parameters).getData();
  }

  /**
   * Get On-Call escalation policy.
   *
   * <p>See {@link #getOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> getOnCallEscalationPolicyAsync(
      String policyId, GetOnCallEscalationPolicyOptionalParameters parameters) {
    return getOnCallEscalationPolicyWithHttpInfoAsync(policyId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an On-Call escalation policy
   *
   * @param policyId The ID of the escalation policy (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EscalationPolicy&gt;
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
  public ApiResponse<EscalationPolicy> getOnCallEscalationPolicyWithHttpInfo(
      String policyId, GetOnCallEscalationPolicyOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'policyId' when calling getOnCallEscalationPolicy");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getOnCallEscalationPolicy",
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
        new GenericType<EscalationPolicy>() {});
  }

  /**
   * Get On-Call escalation policy.
   *
   * <p>See {@link #getOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EscalationPolicy&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EscalationPolicy>>
      getOnCallEscalationPolicyWithHttpInfoAsync(
          String policyId, GetOnCallEscalationPolicyOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling getOnCallEscalationPolicy"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getOnCallEscalationPolicy",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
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
        new GenericType<EscalationPolicy>() {});
  }

  /**
   * Get On-Call Page.
   *
   * <p>See {@link #getOnCallPageWithHttpInfo}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @return OnCallPageResponse
   * @throws ApiException if fails to make API call
   */
  public OnCallPageResponse getOnCallPage(String pageId) throws ApiException {
    return getOnCallPageWithHttpInfo(pageId).getData();
  }

  /**
   * Get On-Call Page.
   *
   * <p>See {@link #getOnCallPageWithHttpInfoAsync}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @return CompletableFuture&lt;OnCallPageResponse&gt;
   */
  public CompletableFuture<OnCallPageResponse> getOnCallPageAsync(String pageId) {
    return getOnCallPageWithHttpInfoAsync(pageId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of an On-Call Page.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @return ApiResponse&lt;OnCallPageResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OnCallPageResponse> getOnCallPageWithHttpInfo(String pageId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'pageId' is set
    if (pageId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'pageId' when calling getOnCallPage");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/pages/{page_id}"
            .replaceAll("\\{" + "page_id" + "\\}", apiClient.escapeString(pageId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getOnCallPage",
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
        new GenericType<OnCallPageResponse>() {});
  }

  /**
   * Get On-Call Page.
   *
   * <p>See {@link #getOnCallPageWithHttpInfo}.
   *
   * @param pageId The ID of the Page, or its key. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallPageResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallPageResponse>> getOnCallPageWithHttpInfoAsync(
      String pageId) {
    Object localVarPostBody = null;

    // verify the required parameter 'pageId' is set
    if (pageId == null) {
      CompletableFuture<ApiResponse<OnCallPageResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'pageId' when calling getOnCallPage"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/pages/{page_id}"
            .replaceAll("\\{" + "page_id" + "\\}", apiClient.escapeString(pageId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getOnCallPage",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallPageResponse>> result = new CompletableFuture<>();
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
        new GenericType<OnCallPageResponse>() {});
  }

  /** Manage optional parameters to getOnCallSchedule. */
  public static class GetOnCallScheduleOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>layers</code>, <code>layers.members</code>, <code>
     *     layers.members.user</code>. (optional)
     * @return GetOnCallScheduleOptionalParameters
     */
    public GetOnCallScheduleOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get On-Call schedule.
   *
   * <p>See {@link #getOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule getOnCallSchedule(String scheduleId) throws ApiException {
    return getOnCallScheduleWithHttpInfo(scheduleId, new GetOnCallScheduleOptionalParameters())
        .getData();
  }

  /**
   * Get On-Call schedule.
   *
   * <p>See {@link #getOnCallScheduleWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> getOnCallScheduleAsync(String scheduleId) {
    return getOnCallScheduleWithHttpInfoAsync(scheduleId, new GetOnCallScheduleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get On-Call schedule.
   *
   * <p>See {@link #getOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param parameters Optional parameters for the request.
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule getOnCallSchedule(
      String scheduleId, GetOnCallScheduleOptionalParameters parameters) throws ApiException {
    return getOnCallScheduleWithHttpInfo(scheduleId, parameters).getData();
  }

  /**
   * Get On-Call schedule.
   *
   * <p>See {@link #getOnCallScheduleWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> getOnCallScheduleAsync(
      String scheduleId, GetOnCallScheduleOptionalParameters parameters) {
    return getOnCallScheduleWithHttpInfoAsync(scheduleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an On-Call schedule
   *
   * @param scheduleId The ID of the schedule (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Schedule&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Schedule> getOnCallScheduleWithHttpInfo(
      String scheduleId, GetOnCallScheduleOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling getOnCallSchedule");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getOnCallSchedule",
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
        new GenericType<Schedule>() {});
  }

  /**
   * Get On-Call schedule.
   *
   * <p>See {@link #getOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Schedule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Schedule>> getOnCallScheduleWithHttpInfoAsync(
      String scheduleId, GetOnCallScheduleOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'scheduleId' when calling getOnCallSchedule"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getOnCallSchedule",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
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
        new GenericType<Schedule>() {});
  }

  /**
   * Get On-Call team.
   *
   * <p>See {@link #getOnCallTeamWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @return OnCallTeamResponse
   * @throws ApiException if fails to make API call
   */
  public OnCallTeamResponse getOnCallTeam(String teamId) throws ApiException {
    return getOnCallTeamWithHttpInfo(teamId).getData();
  }

  /**
   * Get On-Call team.
   *
   * <p>See {@link #getOnCallTeamWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @return CompletableFuture&lt;OnCallTeamResponse&gt;
   */
  public CompletableFuture<OnCallTeamResponse> getOnCallTeamAsync(String teamId) {
    return getOnCallTeamWithHttpInfoAsync(teamId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a team that has On-Call configured. Returns <code>404</code> if the team doesn't exist or
   * doesn't have On-Call configured.
   *
   * @param teamId The team ID (required)
   * @return ApiResponse&lt;OnCallTeamResponse&gt;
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
  public ApiResponse<OnCallTeamResponse> getOnCallTeamWithHttpInfo(String teamId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'teamId' when calling getOnCallTeam");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getOnCallTeam",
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
        new GenericType<OnCallTeamResponse>() {});
  }

  /**
   * Get On-Call team.
   *
   * <p>See {@link #getOnCallTeamWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallTeamResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallTeamResponse>> getOnCallTeamWithHttpInfoAsync(
      String teamId) {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      CompletableFuture<ApiResponse<OnCallTeamResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'teamId' when calling getOnCallTeam"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getOnCallTeam",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallTeamResponse>> result = new CompletableFuture<>();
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
        new GenericType<OnCallTeamResponse>() {});
  }

  /** Manage optional parameters to getOnCallTeamRoutingRules. */
  public static class GetOnCallTeamRoutingRulesOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>rules</code>, <code>rules.policy</code>. (optional)
     * @return GetOnCallTeamRoutingRulesOptionalParameters
     */
    public GetOnCallTeamRoutingRulesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get On-Call team routing rules.
   *
   * <p>See {@link #getOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @return TeamRoutingRules
   * @throws ApiException if fails to make API call
   */
  public TeamRoutingRules getOnCallTeamRoutingRules(String teamId) throws ApiException {
    return getOnCallTeamRoutingRulesWithHttpInfo(
            teamId, new GetOnCallTeamRoutingRulesOptionalParameters())
        .getData();
  }

  /**
   * Get On-Call team routing rules.
   *
   * <p>See {@link #getOnCallTeamRoutingRulesWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @return CompletableFuture&lt;TeamRoutingRules&gt;
   */
  public CompletableFuture<TeamRoutingRules> getOnCallTeamRoutingRulesAsync(String teamId) {
    return getOnCallTeamRoutingRulesWithHttpInfoAsync(
            teamId, new GetOnCallTeamRoutingRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get On-Call team routing rules.
   *
   * <p>See {@link #getOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return TeamRoutingRules
   * @throws ApiException if fails to make API call
   */
  public TeamRoutingRules getOnCallTeamRoutingRules(
      String teamId, GetOnCallTeamRoutingRulesOptionalParameters parameters) throws ApiException {
    return getOnCallTeamRoutingRulesWithHttpInfo(teamId, parameters).getData();
  }

  /**
   * Get On-Call team routing rules.
   *
   * <p>See {@link #getOnCallTeamRoutingRulesWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TeamRoutingRules&gt;
   */
  public CompletableFuture<TeamRoutingRules> getOnCallTeamRoutingRulesAsync(
      String teamId, GetOnCallTeamRoutingRulesOptionalParameters parameters) {
    return getOnCallTeamRoutingRulesWithHttpInfoAsync(teamId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a team's On-Call routing rules
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TeamRoutingRules&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TeamRoutingRules> getOnCallTeamRoutingRulesWithHttpInfo(
      String teamId, GetOnCallTeamRoutingRulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'teamId' when calling getOnCallTeamRoutingRules");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/routing-rules"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getOnCallTeamRoutingRules",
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
        new GenericType<TeamRoutingRules>() {});
  }

  /**
   * Get On-Call team routing rules.
   *
   * <p>See {@link #getOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TeamRoutingRules&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TeamRoutingRules>>
      getOnCallTeamRoutingRulesWithHttpInfoAsync(
          String teamId, GetOnCallTeamRoutingRulesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      CompletableFuture<ApiResponse<TeamRoutingRules>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'teamId' when calling getOnCallTeamRoutingRules"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/routing-rules"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getOnCallTeamRoutingRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TeamRoutingRules>> result = new CompletableFuture<>();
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
        new GenericType<TeamRoutingRules>() {});
  }

  /** Manage optional parameters to getScheduleOnCallResponders. */
  public static class GetScheduleOnCallRespondersOptionalParameters {
    private String include;
    private String filterPosition;
    private String filterAtTs;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>schedule</code>, <code>responders</code>, <code>responders.shifts</code>, <code>
     *     responders.shifts.user</code>. (optional)
     * @return GetScheduleOnCallRespondersOptionalParameters
     */
    public GetScheduleOnCallRespondersOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set filterPosition.
     *
     * @param filterPosition Comma-separated list of positions to retrieve. Allowed values: <code>
     *     previous</code>, <code>current</code>, <code>next</code>. Defaults to <code>current
     *     </code> if omitted. (optional)
     * @return GetScheduleOnCallRespondersOptionalParameters
     */
    public GetScheduleOnCallRespondersOptionalParameters filterPosition(String filterPosition) {
      this.filterPosition = filterPosition;
      return this;
    }

    /**
     * Set filterAtTs.
     *
     * @param filterAtTs Retrieves the on-call responders at the given timestamp in RFC3339 format
     *     (for example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>
     *     ). If you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as
     *     <code>%2B</code>. Defaults to the current time if omitted. (optional)
     * @return GetScheduleOnCallRespondersOptionalParameters
     */
    public GetScheduleOnCallRespondersOptionalParameters filterAtTs(String filterAtTs) {
      this.filterAtTs = filterAtTs;
      return this;
    }
  }

  /**
   * Get on-call responders for a schedule.
   *
   * <p>See {@link #getScheduleOnCallRespondersWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @return ScheduleOnCallResponders
   * @throws ApiException if fails to make API call
   */
  public ScheduleOnCallResponders getScheduleOnCallResponders(String scheduleId)
      throws ApiException {
    return getScheduleOnCallRespondersWithHttpInfo(
            scheduleId, new GetScheduleOnCallRespondersOptionalParameters())
        .getData();
  }

  /**
   * Get on-call responders for a schedule.
   *
   * <p>See {@link #getScheduleOnCallRespondersWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @return CompletableFuture&lt;ScheduleOnCallResponders&gt;
   */
  public CompletableFuture<ScheduleOnCallResponders> getScheduleOnCallRespondersAsync(
      String scheduleId) {
    return getScheduleOnCallRespondersWithHttpInfoAsync(
            scheduleId, new GetScheduleOnCallRespondersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get on-call responders for a schedule.
   *
   * <p>See {@link #getScheduleOnCallRespondersWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return ScheduleOnCallResponders
   * @throws ApiException if fails to make API call
   */
  public ScheduleOnCallResponders getScheduleOnCallResponders(
      String scheduleId, GetScheduleOnCallRespondersOptionalParameters parameters)
      throws ApiException {
    return getScheduleOnCallRespondersWithHttpInfo(scheduleId, parameters).getData();
  }

  /**
   * Get on-call responders for a schedule.
   *
   * <p>See {@link #getScheduleOnCallRespondersWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ScheduleOnCallResponders&gt;
   */
  public CompletableFuture<ScheduleOnCallResponders> getScheduleOnCallRespondersAsync(
      String scheduleId, GetScheduleOnCallRespondersOptionalParameters parameters) {
    return getScheduleOnCallRespondersWithHttpInfoAsync(scheduleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieves the on-call responders for the specified schedule, grouped by position (previous,
   * current, next), at a given time. Supports schedules with multiple concurrent on-call responders
   * at a position, by returning a list of shifts per position.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ScheduleOnCallResponders&gt;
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
  public ApiResponse<ScheduleOnCallResponders> getScheduleOnCallRespondersWithHttpInfo(
      String scheduleId, GetScheduleOnCallRespondersOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'scheduleId' when calling getScheduleOnCallResponders");
    }
    String include = parameters.include;
    String filterPosition = parameters.filterPosition;
    String filterAtTs = parameters.filterAtTs;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/responders"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[position]", filterPosition));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[at_ts]", filterAtTs));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getScheduleOnCallResponders",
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
        new GenericType<ScheduleOnCallResponders>() {});
  }

  /**
   * Get on-call responders for a schedule.
   *
   * <p>See {@link #getScheduleOnCallRespondersWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ScheduleOnCallResponders&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ScheduleOnCallResponders>>
      getScheduleOnCallRespondersWithHttpInfoAsync(
          String scheduleId, GetScheduleOnCallRespondersOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<ScheduleOnCallResponders>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling"
                  + " getScheduleOnCallResponders"));
      return result;
    }
    String include = parameters.include;
    String filterPosition = parameters.filterPosition;
    String filterAtTs = parameters.filterAtTs;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/responders"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[position]", filterPosition));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[at_ts]", filterAtTs));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getScheduleOnCallResponders",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ScheduleOnCallResponders>> result = new CompletableFuture<>();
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
        new GenericType<ScheduleOnCallResponders>() {});
  }

  /** Manage optional parameters to getScheduleOnCallUser. */
  public static class GetScheduleOnCallUserOptionalParameters {
    private String include;
    private String filterAtTs;

    /**
     * Set include.
     *
     * @param include Specifies related resources to include in the response as a comma-separated
     *     list. Allowed value: <code>user</code>. (optional)
     * @return GetScheduleOnCallUserOptionalParameters
     */
    public GetScheduleOnCallUserOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set filterAtTs.
     *
     * @param filterAtTs Retrieves the on-call user at the given timestamp in RFC3339 format (for
     *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
     *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>
     *     %2B</code>. Defaults to the current time if omitted. (optional)
     * @return GetScheduleOnCallUserOptionalParameters
     */
    public GetScheduleOnCallUserOptionalParameters filterAtTs(String filterAtTs) {
      this.filterAtTs = filterAtTs;
      return this;
    }
  }

  /**
   * Get scheduled on-call user.
   *
   * <p>See {@link #getScheduleOnCallUserWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @return Shift
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public Shift getScheduleOnCallUser(String scheduleId) throws ApiException {
    return getScheduleOnCallUserWithHttpInfo(
            scheduleId, new GetScheduleOnCallUserOptionalParameters())
        .getData();
  }

  /**
   * Get scheduled on-call user.
   *
   * <p>See {@link #getScheduleOnCallUserWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @return CompletableFuture&lt;Shift&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<Shift> getScheduleOnCallUserAsync(String scheduleId) {
    return getScheduleOnCallUserWithHttpInfoAsync(
            scheduleId, new GetScheduleOnCallUserOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get scheduled on-call user.
   *
   * <p>See {@link #getScheduleOnCallUserWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return Shift
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public Shift getScheduleOnCallUser(
      String scheduleId, GetScheduleOnCallUserOptionalParameters parameters) throws ApiException {
    return getScheduleOnCallUserWithHttpInfo(scheduleId, parameters).getData();
  }

  /**
   * Get scheduled on-call user.
   *
   * <p>See {@link #getScheduleOnCallUserWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Shift&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<Shift> getScheduleOnCallUserAsync(
      String scheduleId, GetScheduleOnCallUserOptionalParameters parameters) {
    return getScheduleOnCallUserWithHttpInfoAsync(scheduleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieves the user who is on-call for the specified schedule at a given time. This endpoint
   * does not support schedules with multiple concurrent on-call responders at a position.
   * Deprecated. Use <code>Get on-call responders for a schedule</code> instead.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Shift&gt;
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
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<Shift> getScheduleOnCallUserWithHttpInfo(
      String scheduleId, GetScheduleOnCallUserOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling getScheduleOnCallUser");
    }
    String include = parameters.include;
    String filterAtTs = parameters.filterAtTs;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/on-call"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[at_ts]", filterAtTs));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getScheduleOnCallUser",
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
        new GenericType<Shift>() {});
  }

  /**
   * Get scheduled on-call user.
   *
   * <p>See {@link #getScheduleOnCallUserWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Shift&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<Shift>> getScheduleOnCallUserWithHttpInfoAsync(
      String scheduleId, GetScheduleOnCallUserOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Shift>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling getScheduleOnCallUser"));
      return result;
    }
    String include = parameters.include;
    String filterAtTs = parameters.filterAtTs;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/on-call"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[at_ts]", filterAtTs));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getScheduleOnCallUser",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Shift>> result = new CompletableFuture<>();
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
        new GenericType<Shift>() {});
  }

  /** Manage optional parameters to getTeamOnCallUsers. */
  public static class GetTeamOnCallUsersOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>responders</code>, <code>escalations</code>, <code>escalations.responders</code>.
     *     (optional)
     * @return GetTeamOnCallUsersOptionalParameters
     */
    public GetTeamOnCallUsersOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get team on-call users.
   *
   * <p>See {@link #getTeamOnCallUsersWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @return TeamOnCallResponders
   * @throws ApiException if fails to make API call
   */
  public TeamOnCallResponders getTeamOnCallUsers(String teamId) throws ApiException {
    return getTeamOnCallUsersWithHttpInfo(teamId, new GetTeamOnCallUsersOptionalParameters())
        .getData();
  }

  /**
   * Get team on-call users.
   *
   * <p>See {@link #getTeamOnCallUsersWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @return CompletableFuture&lt;TeamOnCallResponders&gt;
   */
  public CompletableFuture<TeamOnCallResponders> getTeamOnCallUsersAsync(String teamId) {
    return getTeamOnCallUsersWithHttpInfoAsync(teamId, new GetTeamOnCallUsersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get team on-call users.
   *
   * <p>See {@link #getTeamOnCallUsersWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return TeamOnCallResponders
   * @throws ApiException if fails to make API call
   */
  public TeamOnCallResponders getTeamOnCallUsers(
      String teamId, GetTeamOnCallUsersOptionalParameters parameters) throws ApiException {
    return getTeamOnCallUsersWithHttpInfo(teamId, parameters).getData();
  }

  /**
   * Get team on-call users.
   *
   * <p>See {@link #getTeamOnCallUsersWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TeamOnCallResponders&gt;
   */
  public CompletableFuture<TeamOnCallResponders> getTeamOnCallUsersAsync(
      String teamId, GetTeamOnCallUsersOptionalParameters parameters) {
    return getTeamOnCallUsersWithHttpInfoAsync(teamId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a team's on-call users at a given time
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TeamOnCallResponders&gt;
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
  public ApiResponse<TeamOnCallResponders> getTeamOnCallUsersWithHttpInfo(
      String teamId, GetTeamOnCallUsersOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'teamId' when calling getTeamOnCallUsers");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/on-call"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getTeamOnCallUsers",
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
        new GenericType<TeamOnCallResponders>() {});
  }

  /**
   * Get team on-call users.
   *
   * <p>See {@link #getTeamOnCallUsersWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TeamOnCallResponders&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TeamOnCallResponders>> getTeamOnCallUsersWithHttpInfoAsync(
      String teamId, GetTeamOnCallUsersOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      CompletableFuture<ApiResponse<TeamOnCallResponders>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'teamId' when calling getTeamOnCallUsers"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/on-call"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getTeamOnCallUsers",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TeamOnCallResponders>> result = new CompletableFuture<>();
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
        new GenericType<TeamOnCallResponders>() {});
  }

  /**
   * Get an On-Call notification channel for a user.
   *
   * <p>See {@link #getUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return NotificationChannel
   * @throws ApiException if fails to make API call
   */
  public NotificationChannel getUserNotificationChannel(String userId, String channelId)
      throws ApiException {
    return getUserNotificationChannelWithHttpInfo(userId, channelId).getData();
  }

  /**
   * Get an On-Call notification channel for a user.
   *
   * <p>See {@link #getUserNotificationChannelWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return CompletableFuture&lt;NotificationChannel&gt;
   */
  public CompletableFuture<NotificationChannel> getUserNotificationChannelAsync(
      String userId, String channelId) {
    return getUserNotificationChannelWithHttpInfoAsync(userId, channelId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a notification channel for a user. The authenticated user must be the target user or have
   * the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return ApiResponse&lt;NotificationChannel&gt;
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
  public ApiResponse<NotificationChannel> getUserNotificationChannelWithHttpInfo(
      String userId, String channelId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling getUserNotificationChannel");
    }

    // verify the required parameter 'channelId' is set
    if (channelId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'channelId' when calling getUserNotificationChannel");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels/{channel_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "channel_id" + "\\}", apiClient.escapeString(channelId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getUserNotificationChannel",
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
        new GenericType<NotificationChannel>() {});
  }

  /**
   * Get an On-Call notification channel for a user.
   *
   * <p>See {@link #getUserNotificationChannelWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param channelId The channel ID (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationChannel&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationChannel>>
      getUserNotificationChannelWithHttpInfoAsync(String userId, String channelId) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling getUserNotificationChannel"));
      return result;
    }

    // verify the required parameter 'channelId' is set
    if (channelId == null) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'channelId' when calling"
                  + " getUserNotificationChannel"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels/{channel_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "channel_id" + "\\}", apiClient.escapeString(channelId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getUserNotificationChannel",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationChannel>> result = new CompletableFuture<>();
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
        new GenericType<NotificationChannel>() {});
  }

  /** Manage optional parameters to getUserNotificationRule. */
  public static class GetUserNotificationRuleOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>channel</code>. (optional)
     * @return GetUserNotificationRuleOptionalParameters
     */
    public GetUserNotificationRuleOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get an On-Call notification rule for a user.
   *
   * <p>See {@link #getUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @return OnCallNotificationRule
   * @throws ApiException if fails to make API call
   */
  public OnCallNotificationRule getUserNotificationRule(String userId, String ruleId)
      throws ApiException {
    return getUserNotificationRuleWithHttpInfo(
            userId, ruleId, new GetUserNotificationRuleOptionalParameters())
        .getData();
  }

  /**
   * Get an On-Call notification rule for a user.
   *
   * <p>See {@link #getUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @return CompletableFuture&lt;OnCallNotificationRule&gt;
   */
  public CompletableFuture<OnCallNotificationRule> getUserNotificationRuleAsync(
      String userId, String ruleId) {
    return getUserNotificationRuleWithHttpInfoAsync(
            userId, ruleId, new GetUserNotificationRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an On-Call notification rule for a user.
   *
   * <p>See {@link #getUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param parameters Optional parameters for the request.
   * @return OnCallNotificationRule
   * @throws ApiException if fails to make API call
   */
  public OnCallNotificationRule getUserNotificationRule(
      String userId, String ruleId, GetUserNotificationRuleOptionalParameters parameters)
      throws ApiException {
    return getUserNotificationRuleWithHttpInfo(userId, ruleId, parameters).getData();
  }

  /**
   * Get an On-Call notification rule for a user.
   *
   * <p>See {@link #getUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;OnCallNotificationRule&gt;
   */
  public CompletableFuture<OnCallNotificationRule> getUserNotificationRuleAsync(
      String userId, String ruleId, GetUserNotificationRuleOptionalParameters parameters) {
    return getUserNotificationRuleWithHttpInfoAsync(userId, ruleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a notification rule for a user. The authenticated user must be the target user or have the
   * <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;OnCallNotificationRule&gt;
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
  public ApiResponse<OnCallNotificationRule> getUserNotificationRuleWithHttpInfo(
      String userId, String ruleId, GetUserNotificationRuleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling getUserNotificationRule");
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling getUserNotificationRule");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.getUserNotificationRule",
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
        new GenericType<OnCallNotificationRule>() {});
  }

  /**
   * Get an On-Call notification rule for a user.
   *
   * <p>See {@link #getUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallNotificationRule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallNotificationRule>>
      getUserNotificationRuleWithHttpInfoAsync(
          String userId, String ruleId, GetUserNotificationRuleOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'userId' when calling getUserNotificationRule"));
      return result;
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'ruleId' when calling getUserNotificationRule"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.getUserNotificationRule",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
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
        new GenericType<OnCallNotificationRule>() {});
  }

  /** Manage optional parameters to listOnCallEscalationPolicies. */
  public static class ListOnCallEscalationPoliciesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterQuery;
    private String filterTeamId;
    private String filterUserId;
    private String filterScheduleId;
    private String filterTags;
    private String filterTagsAny;
    private String include;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of escalation policies to return per page. The maximum allowed value
     *     is 50. (optional, default to 20)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Search query to filter escalation policies. Supports free-text search on
     *     the policy name (case-insensitive) and structured filters on <code>team.id</code> and
     *     <code>tags</code>. When set, <code>filter[team_id]</code>, <code>filter[user_id]</code>,
     *     and <code>filter[schedule_id]</code> are ignored. Can't be combined with <code>
     *     filter[tags]</code> or <code>filter[tags_any]</code>. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterTeamId.
     *
     * @param filterTeamId Comma-separated list of team IDs. Returns escalation policies that belong
     *     to any of these teams or have a step targeting any of them. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterTeamId(String filterTeamId) {
      this.filterTeamId = filterTeamId;
      return this;
    }

    /**
     * Set filterUserId.
     *
     * @param filterUserId Comma-separated list of user IDs. Returns escalation policies with a step
     *     targeting any of these users. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterUserId(String filterUserId) {
      this.filterUserId = filterUserId;
      return this;
    }

    /**
     * Set filterScheduleId.
     *
     * @param filterScheduleId Comma-separated list of schedule IDs. Returns escalation policies
     *     with a step targeting any of these schedules. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterScheduleId(
        String filterScheduleId) {
      this.filterScheduleId = filterScheduleId;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Comma-separated list of <code>key:value</code> tags. Returns escalation
     *     policies that have all of these tags. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterTagsAny.
     *
     * @param filterTagsAny Comma-separated list of <code>key:value</code> tags. Returns escalation
     *     policies that have at least one of these tags. (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters filterTagsAny(String filterTagsAny) {
      this.filterTagsAny = filterTagsAny;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>steps</code>, <code>steps.targets</code>, <code>
     *     steps.targets.schedule</code>, <code>user.color</code>. <code>user.color</code> populates
     *     the <code>color</code> attribute of users included through <code>steps.targets</code>.
     *     (optional)
     * @return ListOnCallEscalationPoliciesOptionalParameters
     */
    public ListOnCallEscalationPoliciesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfo}.
   *
   * @return EscalationPolicies
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicies listOnCallEscalationPolicies() throws ApiException {
    return listOnCallEscalationPoliciesWithHttpInfo(
            new ListOnCallEscalationPoliciesOptionalParameters())
        .getData();
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;EscalationPolicies&gt;
   */
  public CompletableFuture<EscalationPolicies> listOnCallEscalationPoliciesAsync() {
    return listOnCallEscalationPoliciesWithHttpInfoAsync(
            new ListOnCallEscalationPoliciesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return EscalationPolicies
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicies listOnCallEscalationPolicies(
      ListOnCallEscalationPoliciesOptionalParameters parameters) throws ApiException {
    return listOnCallEscalationPoliciesWithHttpInfo(parameters).getData();
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EscalationPolicies&gt;
   */
  public CompletableFuture<EscalationPolicies> listOnCallEscalationPoliciesAsync(
      ListOnCallEscalationPoliciesOptionalParameters parameters) {
    return listOnCallEscalationPoliciesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;EscalationPolicyListItem&gt;
   */
  public PaginationIterable<EscalationPolicyListItem> listOnCallEscalationPoliciesWithPagination() {
    ListOnCallEscalationPoliciesOptionalParameters parameters =
        new ListOnCallEscalationPoliciesOptionalParameters();
    return listOnCallEscalationPoliciesWithPagination(parameters);
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfo}.
   *
   * @return EscalationPolicies
   */
  public PaginationIterable<EscalationPolicyListItem> listOnCallEscalationPoliciesWithPagination(
      ListOnCallEscalationPoliciesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = 20l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listOnCallEscalationPolicies",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Retrieve a paginated list of On-Call escalation policies, sorted by name.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EscalationPolicies&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EscalationPolicies> listOnCallEscalationPoliciesWithHttpInfo(
      ListOnCallEscalationPoliciesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    String filterTeamId = parameters.filterTeamId;
    String filterUserId = parameters.filterUserId;
    String filterScheduleId = parameters.filterScheduleId;
    String filterTags = parameters.filterTags;
    String filterTagsAny = parameters.filterTagsAny;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/escalation-policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[team_id]", filterTeamId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[user_id]", filterUserId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[schedule_id]", filterScheduleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags_any]", filterTagsAny));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listOnCallEscalationPolicies",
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
        new GenericType<EscalationPolicies>() {});
  }

  /**
   * List On-Call escalation policies.
   *
   * <p>See {@link #listOnCallEscalationPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EscalationPolicies&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EscalationPolicies>>
      listOnCallEscalationPoliciesWithHttpInfoAsync(
          ListOnCallEscalationPoliciesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    String filterTeamId = parameters.filterTeamId;
    String filterUserId = parameters.filterUserId;
    String filterScheduleId = parameters.filterScheduleId;
    String filterTags = parameters.filterTags;
    String filterTagsAny = parameters.filterTagsAny;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/escalation-policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[team_id]", filterTeamId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[user_id]", filterUserId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[schedule_id]", filterScheduleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags_any]", filterTagsAny));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listOnCallEscalationPolicies",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EscalationPolicies>> result = new CompletableFuture<>();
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
        new GenericType<EscalationPolicies>() {});
  }

  /** Manage optional parameters to listOnCallPages. */
  public static class ListOnCallPagesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterQuery;
    private OnCallPagesSort sort;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of On-Call Pages to return per page of results. The maximum allowed
     *     value is 1000. (optional, default to 100)
     * @return ListOnCallPagesOptionalParameters
     */
    public ListOnCallPagesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page of results to return, starting at 0. <code>page[number]</code>
     *     multiplied by <code>page[size]</code> must be less than 50000. (optional, default to 0)
     * @return ListOnCallPagesOptionalParameters
     */
    public ListOnCallPagesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Search query to filter Pages. Supports filters such as <code>status</code>
     *     , <code>urgency</code>, <code>team</code>, <code>service</code>, and <code>tags</code>,
     *     for example <code>status:triggered</code>. (optional)
     * @return ListOnCallPagesOptionalParameters
     */
    public ListOnCallPagesOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort Pages by the given field. Only one field is allowed. (optional, default to
     *     "created_at")
     * @return ListOnCallPagesOptionalParameters
     */
    public ListOnCallPagesOptionalParameters sort(OnCallPagesSort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfo}.
   *
   * @return OnCallPagesResponse
   * @throws ApiException if fails to make API call
   */
  public OnCallPagesResponse listOnCallPages() throws ApiException {
    return listOnCallPagesWithHttpInfo(new ListOnCallPagesOptionalParameters()).getData();
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OnCallPagesResponse&gt;
   */
  public CompletableFuture<OnCallPagesResponse> listOnCallPagesAsync() {
    return listOnCallPagesWithHttpInfoAsync(new ListOnCallPagesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return OnCallPagesResponse
   * @throws ApiException if fails to make API call
   */
  public OnCallPagesResponse listOnCallPages(ListOnCallPagesOptionalParameters parameters)
      throws ApiException {
    return listOnCallPagesWithHttpInfo(parameters).getData();
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;OnCallPagesResponse&gt;
   */
  public CompletableFuture<OnCallPagesResponse> listOnCallPagesAsync(
      ListOnCallPagesOptionalParameters parameters) {
    return listOnCallPagesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;OnCallPageData&gt;
   */
  public PaginationIterable<OnCallPageData> listOnCallPagesWithPagination() {
    ListOnCallPagesOptionalParameters parameters = new ListOnCallPagesOptionalParameters();
    return listOnCallPagesWithPagination(parameters);
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfo}.
   *
   * @return OnCallPagesResponse
   */
  public PaginationIterable<OnCallPageData> listOnCallPagesWithPagination(
      ListOnCallPagesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = 100l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listOnCallPages",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Retrieve a paginated list of On-Call Pages, optionally filtered by a search query and sorted by
   * a field.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;OnCallPagesResponse&gt;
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
  public ApiResponse<OnCallPagesResponse> listOnCallPagesWithHttpInfo(
      ListOnCallPagesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    OnCallPagesSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/pages";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listOnCallPages",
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
        new GenericType<OnCallPagesResponse>() {});
  }

  /**
   * List On-Call Pages.
   *
   * <p>See {@link #listOnCallPagesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallPagesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallPagesResponse>> listOnCallPagesWithHttpInfoAsync(
      ListOnCallPagesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    OnCallPagesSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/pages";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listOnCallPages",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallPagesResponse>> result = new CompletableFuture<>();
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
        new GenericType<OnCallPagesResponse>() {});
  }

  /** Manage optional parameters to listOnCallSchedules. */
  public static class ListOnCallSchedulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterQuery;
    private String include;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListOnCallSchedulesOptionalParameters
     */
    public ListOnCallSchedulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListOnCallSchedulesOptionalParameters
     */
    public ListOnCallSchedulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Search query to filter schedules. Supports free-text search on schedule
     *     name (case-insensitive, <code>*</code> wildcards), and structured filters such as <code>
     *     team.id:&lt;uuid&gt;</code> and <code>user.id:&lt;uuid&gt;</code> (multiple values can be
     *     combined with <code>OR</code>, e.g. <code>user.id:(&lt;uuid&gt; OR &lt;uuid&gt;)</code>).
     *     (optional)
     * @return ListOnCallSchedulesOptionalParameters
     */
    public ListOnCallSchedulesOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed value:
     *     <code>teams</code>. (optional)
     * @return ListOnCallSchedulesOptionalParameters
     */
    public ListOnCallSchedulesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfo}.
   *
   * @return Schedules
   * @throws ApiException if fails to make API call
   */
  public Schedules listOnCallSchedules() throws ApiException {
    return listOnCallSchedulesWithHttpInfo(new ListOnCallSchedulesOptionalParameters()).getData();
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;Schedules&gt;
   */
  public CompletableFuture<Schedules> listOnCallSchedulesAsync() {
    return listOnCallSchedulesWithHttpInfoAsync(new ListOnCallSchedulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return Schedules
   * @throws ApiException if fails to make API call
   */
  public Schedules listOnCallSchedules(ListOnCallSchedulesOptionalParameters parameters)
      throws ApiException {
    return listOnCallSchedulesWithHttpInfo(parameters).getData();
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Schedules&gt;
   */
  public CompletableFuture<Schedules> listOnCallSchedulesAsync(
      ListOnCallSchedulesOptionalParameters parameters) {
    return listOnCallSchedulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;ScheduleListItem&gt;
   */
  public PaginationIterable<ScheduleListItem> listOnCallSchedulesWithPagination() {
    ListOnCallSchedulesOptionalParameters parameters = new ListOnCallSchedulesOptionalParameters();
    return listOnCallSchedulesWithPagination(parameters);
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfo}.
   *
   * @return Schedules
   */
  public PaginationIterable<ScheduleListItem> listOnCallSchedulesWithPagination(
      ListOnCallSchedulesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = 10l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listOnCallSchedules",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Retrieve a list of On-Call schedules.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Schedules&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Schedules> listOnCallSchedulesWithHttpInfo(
      ListOnCallSchedulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/schedules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listOnCallSchedules",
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
        new GenericType<Schedules>() {});
  }

  /**
   * List On-Call schedules.
   *
   * <p>See {@link #listOnCallSchedulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Schedules&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Schedules>> listOnCallSchedulesWithHttpInfoAsync(
      ListOnCallSchedulesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/schedules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listOnCallSchedules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Schedules>> result = new CompletableFuture<>();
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
        new GenericType<Schedules>() {});
  }

  /**
   * List On-Call teams.
   *
   * <p>See {@link #listOnCallTeamsWithHttpInfo}.
   *
   * @return OnCallTeamsResponse
   * @throws ApiException if fails to make API call
   */
  public OnCallTeamsResponse listOnCallTeams() throws ApiException {
    return listOnCallTeamsWithHttpInfo().getData();
  }

  /**
   * List On-Call teams.
   *
   * <p>See {@link #listOnCallTeamsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OnCallTeamsResponse&gt;
   */
  public CompletableFuture<OnCallTeamsResponse> listOnCallTeamsAsync() {
    return listOnCallTeamsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all teams in the organization that have On-Call configured.
   *
   * @return ApiResponse&lt;OnCallTeamsResponse&gt;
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
  public ApiResponse<OnCallTeamsResponse> listOnCallTeamsWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/teams";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listOnCallTeams",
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
        new GenericType<OnCallTeamsResponse>() {});
  }

  /**
   * List On-Call teams.
   *
   * <p>See {@link #listOnCallTeamsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallTeamsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallTeamsResponse>> listOnCallTeamsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/on-call/teams";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listOnCallTeams",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallTeamsResponse>> result = new CompletableFuture<>();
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
        new GenericType<OnCallTeamsResponse>() {});
  }

  /** Manage optional parameters to listScheduleOverrides. */
  public static class ListScheduleOverridesOptionalParameters {
    private String include;
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set include.
     *
     * @param include Comma-separated list of related resources to include in the response. Allowed
     *     values: <code>user</code>, <code>overridden_user</code>, <code>user.color</code>.
     *     (optional)
     * @return ListScheduleOverridesOptionalParameters
     */
    public ListScheduleOverridesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of overrides to return per page. The maximum allowed value is 50.
     *     (optional, default to 10)
     * @return ListScheduleOverridesOptionalParameters
     */
    public ListScheduleOverridesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListScheduleOverridesOptionalParameters
     */
    public ListScheduleOverridesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @return Overrides
   * @throws ApiException if fails to make API call
   */
  public Overrides listScheduleOverrides(
      String scheduleId, OffsetDateTime filterStart, OffsetDateTime filterEnd) throws ApiException {
    return listScheduleOverridesWithHttpInfo(
            scheduleId, filterStart, filterEnd, new ListScheduleOverridesOptionalParameters())
        .getData();
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @return CompletableFuture&lt;Overrides&gt;
   */
  public CompletableFuture<Overrides> listScheduleOverridesAsync(
      String scheduleId, OffsetDateTime filterStart, OffsetDateTime filterEnd) {
    return listScheduleOverridesWithHttpInfoAsync(
            scheduleId, filterStart, filterEnd, new ListScheduleOverridesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @param parameters Optional parameters for the request.
   * @return Overrides
   * @throws ApiException if fails to make API call
   */
  public Overrides listScheduleOverrides(
      String scheduleId,
      OffsetDateTime filterStart,
      OffsetDateTime filterEnd,
      ListScheduleOverridesOptionalParameters parameters)
      throws ApiException {
    return listScheduleOverridesWithHttpInfo(scheduleId, filterStart, filterEnd, parameters)
        .getData();
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Overrides&gt;
   */
  public CompletableFuture<Overrides> listScheduleOverridesAsync(
      String scheduleId,
      OffsetDateTime filterStart,
      OffsetDateTime filterEnd,
      ListScheduleOverridesOptionalParameters parameters) {
    return listScheduleOverridesWithHttpInfoAsync(scheduleId, filterStart, filterEnd, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @return PaginationIterable&lt;OverrideData&gt;
   */
  public PaginationIterable<OverrideData> listScheduleOverridesWithPagination(
      String scheduleId, OffsetDateTime filterStart, OffsetDateTime filterEnd) {
    ListScheduleOverridesOptionalParameters parameters =
        new ListScheduleOverridesOptionalParameters();
    return listScheduleOverridesWithPagination(scheduleId, filterStart, filterEnd, parameters);
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @return Overrides
   */
  public PaginationIterable<OverrideData> listScheduleOverridesWithPagination(
      String scheduleId,
      OffsetDateTime filterStart,
      OffsetDateTime filterEnd,
      ListScheduleOverridesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = 10l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("scheduleId", scheduleId);
    args.put("filterStart", filterStart);
    args.put("filterEnd", filterEnd);
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listScheduleOverrides",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Retrieve a list of overrides for the specified On-Call schedule within a given time range.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Overrides&gt;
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
  public ApiResponse<Overrides> listScheduleOverridesWithHttpInfo(
      String scheduleId,
      OffsetDateTime filterStart,
      OffsetDateTime filterEnd,
      ListScheduleOverridesOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling listScheduleOverrides");
    }

    // verify the required parameter 'filterStart' is set
    if (filterStart == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterStart' when calling listScheduleOverrides");
    }

    // verify the required parameter 'filterEnd' is set
    if (filterEnd == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterEnd' when calling listScheduleOverrides");
    }
    String include = parameters.include;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[start]", filterStart));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[end]", filterEnd));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listScheduleOverrides",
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
        new GenericType<Overrides>() {});
  }

  /**
   * List On-Call schedule overrides.
   *
   * <p>See {@link #listScheduleOverridesWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule. (required)
   * @param filterStart Start of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. (required)
   * @param filterEnd End of the time range to retrieve overrides for, in RFC3339 format (for
   *     example, <code>2025-05-07T02:53:01Z</code> or <code>2025-05-07T02:53:01+00:00</code>). If
   *     you use a time zone offset with <code>+</code>, URL-encode the <code>+</code> as <code>%2B
   *     </code>. The time range cannot exceed 45 days. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Overrides&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Overrides>> listScheduleOverridesWithHttpInfoAsync(
      String scheduleId,
      OffsetDateTime filterStart,
      OffsetDateTime filterEnd,
      ListScheduleOverridesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Overrides>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling listScheduleOverrides"));
      return result;
    }

    // verify the required parameter 'filterStart' is set
    if (filterStart == null) {
      CompletableFuture<ApiResponse<Overrides>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterStart' when calling listScheduleOverrides"));
      return result;
    }

    // verify the required parameter 'filterEnd' is set
    if (filterEnd == null) {
      CompletableFuture<ApiResponse<Overrides>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterEnd' when calling listScheduleOverrides"));
      return result;
    }
    String include = parameters.include;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}/overrides"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[start]", filterStart));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[end]", filterEnd));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listScheduleOverrides",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Overrides>> result = new CompletableFuture<>();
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
        new GenericType<Overrides>() {});
  }

  /**
   * List On-Call notification channels for a user.
   *
   * <p>See {@link #listUserNotificationChannelsWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @return ListNotificationChannelsResponse
   * @throws ApiException if fails to make API call
   */
  public ListNotificationChannelsResponse listUserNotificationChannels(String userId)
      throws ApiException {
    return listUserNotificationChannelsWithHttpInfo(userId).getData();
  }

  /**
   * List On-Call notification channels for a user.
   *
   * <p>See {@link #listUserNotificationChannelsWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @return CompletableFuture&lt;ListNotificationChannelsResponse&gt;
   */
  public CompletableFuture<ListNotificationChannelsResponse> listUserNotificationChannelsAsync(
      String userId) {
    return listUserNotificationChannelsWithHttpInfoAsync(userId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the notification channels for a user. The authenticated user must be the target user or
   * have the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @return ApiResponse&lt;ListNotificationChannelsResponse&gt;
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
  public ApiResponse<ListNotificationChannelsResponse> listUserNotificationChannelsWithHttpInfo(
      String userId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling listUserNotificationChannels");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listUserNotificationChannels",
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
        new GenericType<ListNotificationChannelsResponse>() {});
  }

  /**
   * List On-Call notification channels for a user.
   *
   * <p>See {@link #listUserNotificationChannelsWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ListNotificationChannelsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListNotificationChannelsResponse>>
      listUserNotificationChannelsWithHttpInfoAsync(String userId) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<ListNotificationChannelsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling listUserNotificationChannels"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-channels"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listUserNotificationChannels",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListNotificationChannelsResponse>> result =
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
        new GenericType<ListNotificationChannelsResponse>() {});
  }

  /** Manage optional parameters to listUserNotificationRules. */
  public static class ListUserNotificationRulesOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>channel</code>. (optional)
     * @return ListUserNotificationRulesOptionalParameters
     */
    public ListUserNotificationRulesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * List On-Call notification rules for a user.
   *
   * <p>See {@link #listUserNotificationRulesWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @return ListOnCallNotificationRulesResponse
   * @throws ApiException if fails to make API call
   */
  public ListOnCallNotificationRulesResponse listUserNotificationRules(String userId)
      throws ApiException {
    return listUserNotificationRulesWithHttpInfo(
            userId, new ListUserNotificationRulesOptionalParameters())
        .getData();
  }

  /**
   * List On-Call notification rules for a user.
   *
   * <p>See {@link #listUserNotificationRulesWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @return CompletableFuture&lt;ListOnCallNotificationRulesResponse&gt;
   */
  public CompletableFuture<ListOnCallNotificationRulesResponse> listUserNotificationRulesAsync(
      String userId) {
    return listUserNotificationRulesWithHttpInfoAsync(
            userId, new ListUserNotificationRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List On-Call notification rules for a user.
   *
   * <p>See {@link #listUserNotificationRulesWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param parameters Optional parameters for the request.
   * @return ListOnCallNotificationRulesResponse
   * @throws ApiException if fails to make API call
   */
  public ListOnCallNotificationRulesResponse listUserNotificationRules(
      String userId, ListUserNotificationRulesOptionalParameters parameters) throws ApiException {
    return listUserNotificationRulesWithHttpInfo(userId, parameters).getData();
  }

  /**
   * List On-Call notification rules for a user.
   *
   * <p>See {@link #listUserNotificationRulesWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListOnCallNotificationRulesResponse&gt;
   */
  public CompletableFuture<ListOnCallNotificationRulesResponse> listUserNotificationRulesAsync(
      String userId, ListUserNotificationRulesOptionalParameters parameters) {
    return listUserNotificationRulesWithHttpInfoAsync(userId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the notification rules for a user. The authenticated user must be the target user or have
   * the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListOnCallNotificationRulesResponse&gt;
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
  public ApiResponse<ListOnCallNotificationRulesResponse> listUserNotificationRulesWithHttpInfo(
      String userId, ListUserNotificationRulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling listUserNotificationRules");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.listUserNotificationRules",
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
        new GenericType<ListOnCallNotificationRulesResponse>() {});
  }

  /**
   * List On-Call notification rules for a user.
   *
   * <p>See {@link #listUserNotificationRulesWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListOnCallNotificationRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListOnCallNotificationRulesResponse>>
      listUserNotificationRulesWithHttpInfoAsync(
          String userId, ListUserNotificationRulesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<ListOnCallNotificationRulesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling listUserNotificationRules"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.listUserNotificationRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListOnCallNotificationRulesResponse>> result =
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
        new GenericType<ListOnCallNotificationRulesResponse>() {});
  }

  /** Manage optional parameters to setOnCallTeamRoutingRules. */
  public static class SetOnCallTeamRoutingRulesOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>rules</code>, <code>rules.policy</code>. (optional)
     * @return SetOnCallTeamRoutingRulesOptionalParameters
     */
    public SetOnCallTeamRoutingRulesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Set On-Call team routing rules.
   *
   * <p>See {@link #setOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @return TeamRoutingRules
   * @throws ApiException if fails to make API call
   */
  public TeamRoutingRules setOnCallTeamRoutingRules(String teamId, TeamRoutingRulesRequest body)
      throws ApiException {
    return setOnCallTeamRoutingRulesWithHttpInfo(
            teamId, body, new SetOnCallTeamRoutingRulesOptionalParameters())
        .getData();
  }

  /**
   * Set On-Call team routing rules.
   *
   * <p>See {@link #setOnCallTeamRoutingRulesWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;TeamRoutingRules&gt;
   */
  public CompletableFuture<TeamRoutingRules> setOnCallTeamRoutingRulesAsync(
      String teamId, TeamRoutingRulesRequest body) {
    return setOnCallTeamRoutingRulesWithHttpInfoAsync(
            teamId, body, new SetOnCallTeamRoutingRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set On-Call team routing rules.
   *
   * <p>See {@link #setOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return TeamRoutingRules
   * @throws ApiException if fails to make API call
   */
  public TeamRoutingRules setOnCallTeamRoutingRules(
      String teamId,
      TeamRoutingRulesRequest body,
      SetOnCallTeamRoutingRulesOptionalParameters parameters)
      throws ApiException {
    return setOnCallTeamRoutingRulesWithHttpInfo(teamId, body, parameters).getData();
  }

  /**
   * Set On-Call team routing rules.
   *
   * <p>See {@link #setOnCallTeamRoutingRulesWithHttpInfoAsync}.
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TeamRoutingRules&gt;
   */
  public CompletableFuture<TeamRoutingRules> setOnCallTeamRoutingRulesAsync(
      String teamId,
      TeamRoutingRulesRequest body,
      SetOnCallTeamRoutingRulesOptionalParameters parameters) {
    return setOnCallTeamRoutingRulesWithHttpInfoAsync(teamId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set a team's On-Call routing rules
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TeamRoutingRules&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TeamRoutingRules> setOnCallTeamRoutingRulesWithHttpInfo(
      String teamId,
      TeamRoutingRulesRequest body,
      SetOnCallTeamRoutingRulesOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'teamId' when calling setOnCallTeamRoutingRules");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling setOnCallTeamRoutingRules");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/routing-rules"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.setOnCallTeamRoutingRules",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<TeamRoutingRules>() {});
  }

  /**
   * Set On-Call team routing rules.
   *
   * <p>See {@link #setOnCallTeamRoutingRulesWithHttpInfo}.
   *
   * @param teamId The team ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TeamRoutingRules&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TeamRoutingRules>>
      setOnCallTeamRoutingRulesWithHttpInfoAsync(
          String teamId,
          TeamRoutingRulesRequest body,
          SetOnCallTeamRoutingRulesOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      CompletableFuture<ApiResponse<TeamRoutingRules>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'teamId' when calling setOnCallTeamRoutingRules"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TeamRoutingRules>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling setOnCallTeamRoutingRules"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/teams/{team_id}/routing-rules"
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.setOnCallTeamRoutingRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TeamRoutingRules>> result = new CompletableFuture<>();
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
        new GenericType<TeamRoutingRules>() {});
  }

  /** Manage optional parameters to updateOnCallEscalationPolicy. */
  public static class UpdateOnCallEscalationPolicyOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>steps</code>, <code>steps.targets</code>. (optional)
     * @return UpdateOnCallEscalationPolicyOptionalParameters
     */
    public UpdateOnCallEscalationPolicyOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Update On-Call escalation policy.
   *
   * <p>See {@link #updateOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy updateOnCallEscalationPolicy(
      String policyId, EscalationPolicyUpdateRequest body) throws ApiException {
    return updateOnCallEscalationPolicyWithHttpInfo(
            policyId, body, new UpdateOnCallEscalationPolicyOptionalParameters())
        .getData();
  }

  /**
   * Update On-Call escalation policy.
   *
   * <p>See {@link #updateOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> updateOnCallEscalationPolicyAsync(
      String policyId, EscalationPolicyUpdateRequest body) {
    return updateOnCallEscalationPolicyWithHttpInfoAsync(
            policyId, body, new UpdateOnCallEscalationPolicyOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update On-Call escalation policy.
   *
   * <p>See {@link #updateOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return EscalationPolicy
   * @throws ApiException if fails to make API call
   */
  public EscalationPolicy updateOnCallEscalationPolicy(
      String policyId,
      EscalationPolicyUpdateRequest body,
      UpdateOnCallEscalationPolicyOptionalParameters parameters)
      throws ApiException {
    return updateOnCallEscalationPolicyWithHttpInfo(policyId, body, parameters).getData();
  }

  /**
   * Update On-Call escalation policy.
   *
   * <p>See {@link #updateOnCallEscalationPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EscalationPolicy&gt;
   */
  public CompletableFuture<EscalationPolicy> updateOnCallEscalationPolicyAsync(
      String policyId,
      EscalationPolicyUpdateRequest body,
      UpdateOnCallEscalationPolicyOptionalParameters parameters) {
    return updateOnCallEscalationPolicyWithHttpInfoAsync(policyId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an On-Call escalation policy
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EscalationPolicy&gt;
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
  public ApiResponse<EscalationPolicy> updateOnCallEscalationPolicyWithHttpInfo(
      String policyId,
      EscalationPolicyUpdateRequest body,
      UpdateOnCallEscalationPolicyOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling updateOnCallEscalationPolicy");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateOnCallEscalationPolicy");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.updateOnCallEscalationPolicy",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<EscalationPolicy>() {});
  }

  /**
   * Update On-Call escalation policy.
   *
   * <p>See {@link #updateOnCallEscalationPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the escalation policy (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EscalationPolicy&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EscalationPolicy>>
      updateOnCallEscalationPolicyWithHttpInfoAsync(
          String policyId,
          EscalationPolicyUpdateRequest body,
          UpdateOnCallEscalationPolicyOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " updateOnCallEscalationPolicy"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateOnCallEscalationPolicy"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/escalation-policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.updateOnCallEscalationPolicy",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EscalationPolicy>> result = new CompletableFuture<>();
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
        new GenericType<EscalationPolicy>() {});
  }

  /** Manage optional parameters to updateOnCallSchedule. */
  public static class UpdateOnCallScheduleOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>teams</code>, <code>layers</code>, <code>layers.members</code>, <code>
     *     layers.members.user</code>. (optional)
     * @return UpdateOnCallScheduleOptionalParameters
     */
    public UpdateOnCallScheduleOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Update On-Call schedule.
   *
   * <p>See {@link #updateOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule updateOnCallSchedule(String scheduleId, ScheduleUpdateRequest body)
      throws ApiException {
    return updateOnCallScheduleWithHttpInfo(
            scheduleId, body, new UpdateOnCallScheduleOptionalParameters())
        .getData();
  }

  /**
   * Update On-Call schedule.
   *
   * <p>See {@link #updateOnCallScheduleWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> updateOnCallScheduleAsync(
      String scheduleId, ScheduleUpdateRequest body) {
    return updateOnCallScheduleWithHttpInfoAsync(
            scheduleId, body, new UpdateOnCallScheduleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update On-Call schedule.
   *
   * <p>See {@link #updateOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return Schedule
   * @throws ApiException if fails to make API call
   */
  public Schedule updateOnCallSchedule(
      String scheduleId,
      ScheduleUpdateRequest body,
      UpdateOnCallScheduleOptionalParameters parameters)
      throws ApiException {
    return updateOnCallScheduleWithHttpInfo(scheduleId, body, parameters).getData();
  }

  /**
   * Update On-Call schedule.
   *
   * <p>See {@link #updateOnCallScheduleWithHttpInfoAsync}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;Schedule&gt;
   */
  public CompletableFuture<Schedule> updateOnCallScheduleAsync(
      String scheduleId,
      ScheduleUpdateRequest body,
      UpdateOnCallScheduleOptionalParameters parameters) {
    return updateOnCallScheduleWithHttpInfoAsync(scheduleId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a new On-Call schedule
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Schedule&gt;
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
  public ApiResponse<Schedule> updateOnCallScheduleWithHttpInfo(
      String scheduleId,
      ScheduleUpdateRequest body,
      UpdateOnCallScheduleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'scheduleId' when calling updateOnCallSchedule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateOnCallSchedule");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.updateOnCallSchedule",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<Schedule>() {});
  }

  /**
   * Update On-Call schedule.
   *
   * <p>See {@link #updateOnCallScheduleWithHttpInfo}.
   *
   * @param scheduleId The ID of the schedule (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Schedule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Schedule>> updateOnCallScheduleWithHttpInfoAsync(
      String scheduleId,
      ScheduleUpdateRequest body,
      UpdateOnCallScheduleOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'scheduleId' is set
    if (scheduleId == null) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scheduleId' when calling updateOnCallSchedule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateOnCallSchedule"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/schedules/{schedule_id}"
            .replaceAll(
                "\\{" + "schedule_id" + "\\}", apiClient.escapeString(scheduleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.updateOnCallSchedule",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Schedule>> result = new CompletableFuture<>();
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
        new GenericType<Schedule>() {});
  }

  /** Manage optional parameters to updateUserNotificationRule. */
  public static class UpdateUserNotificationRuleOptionalParameters {
    private String include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of included relationships to be returned. Allowed values:
     *     <code>channel</code>. (optional)
     * @return UpdateUserNotificationRuleOptionalParameters
     */
    public UpdateUserNotificationRuleOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Update an On-Call notification rule for a user.
   *
   * <p>See {@link #updateUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @return OnCallNotificationRule
   * @throws ApiException if fails to make API call
   */
  public OnCallNotificationRule updateUserNotificationRule(
      String userId, String ruleId, UpdateOnCallNotificationRuleRequest body) throws ApiException {
    return updateUserNotificationRuleWithHttpInfo(
            userId, ruleId, body, new UpdateUserNotificationRuleOptionalParameters())
        .getData();
  }

  /**
   * Update an On-Call notification rule for a user.
   *
   * <p>See {@link #updateUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @return CompletableFuture&lt;OnCallNotificationRule&gt;
   */
  public CompletableFuture<OnCallNotificationRule> updateUserNotificationRuleAsync(
      String userId, String ruleId, UpdateOnCallNotificationRuleRequest body) {
    return updateUserNotificationRuleWithHttpInfoAsync(
            userId, ruleId, body, new UpdateUserNotificationRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an On-Call notification rule for a user.
   *
   * <p>See {@link #updateUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return OnCallNotificationRule
   * @throws ApiException if fails to make API call
   */
  public OnCallNotificationRule updateUserNotificationRule(
      String userId,
      String ruleId,
      UpdateOnCallNotificationRuleRequest body,
      UpdateUserNotificationRuleOptionalParameters parameters)
      throws ApiException {
    return updateUserNotificationRuleWithHttpInfo(userId, ruleId, body, parameters).getData();
  }

  /**
   * Update an On-Call notification rule for a user.
   *
   * <p>See {@link #updateUserNotificationRuleWithHttpInfoAsync}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;OnCallNotificationRule&gt;
   */
  public CompletableFuture<OnCallNotificationRule> updateUserNotificationRuleAsync(
      String userId,
      String ruleId,
      UpdateOnCallNotificationRuleRequest body,
      UpdateUserNotificationRuleOptionalParameters parameters) {
    return updateUserNotificationRuleWithHttpInfoAsync(userId, ruleId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a notification rule for a user. The authenticated user must be the target user or have
   * the <code>on_call_admin</code> permission
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;OnCallNotificationRule&gt;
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
  public ApiResponse<OnCallNotificationRule> updateUserNotificationRuleWithHttpInfo(
      String userId,
      String ruleId,
      UpdateOnCallNotificationRuleRequest body,
      UpdateUserNotificationRuleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'userId' when calling updateUserNotificationRule");
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling updateUserNotificationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateUserNotificationRule");
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "incident-response",
            com.datadog.api.client.incidentresponse.Version.VERSION,
            "v2.OnCallApi.updateUserNotificationRule",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<OnCallNotificationRule>() {});
  }

  /**
   * Update an On-Call notification rule for a user.
   *
   * <p>See {@link #updateUserNotificationRuleWithHttpInfo}.
   *
   * @param userId The user ID (required)
   * @param ruleId The rule ID (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;OnCallNotificationRule&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OnCallNotificationRule>>
      updateUserNotificationRuleWithHttpInfoAsync(
          String userId,
          String ruleId,
          UpdateOnCallNotificationRuleRequest body,
          UpdateUserNotificationRuleOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'userId' is set
    if (userId == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'userId' when calling updateUserNotificationRule"));
      return result;
    }

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling updateUserNotificationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateUserNotificationRule"));
      return result;
    }
    String include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/on-call/users/{user_id}/notification-rules/{rule_id}"
            .replaceAll("\\{" + "user_id" + "\\}", apiClient.escapeString(userId.toString()))
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "incident-response",
              com.datadog.api.client.incidentresponse.Version.VERSION,
              "v2.OnCallApi.updateUserNotificationRule",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OnCallNotificationRule>> result = new CompletableFuture<>();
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
        new GenericType<OnCallNotificationRule>() {});
  }
}
