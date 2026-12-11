package com.datadog.api.client.usagemetering.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.usagemetering.v2.model.ActiveBillingDimensionsResponse;
import com.datadog.api.client.usagemetering.v2.model.BillingDimensionsMappingResponse;
import com.datadog.api.client.usagemetering.v2.model.CostAggregationType;
import com.datadog.api.client.usagemetering.v2.model.CostByOrgResponse;
import com.datadog.api.client.usagemetering.v2.model.HourlyUsageResponse;
import com.datadog.api.client.usagemetering.v2.model.MonthlyCostAttributionResponse;
import com.datadog.api.client.usagemetering.v2.model.MonthlyResourcesResponse;
import com.datadog.api.client.usagemetering.v2.model.MonthlyResourcesView;
import com.datadog.api.client.usagemetering.v2.model.ProjectedCostResponse;
import com.datadog.api.client.usagemetering.v2.model.SortDirection;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestCreateRequest;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestData;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestDecisionRequest;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestListResponse;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestResponse;
import com.datadog.api.client.usagemetering.v2.model.TemporaryGrantRequestStatus;
import com.datadog.api.client.usagemetering.v2.model.UsageApplicationSecurityMonitoringResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageAttributionTypesResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageLambdaTracedInvocationsResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageObservabilityPipelinesResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotaResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotaResponseData;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotaUpdateRequest;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotasBulkResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotasCreateRequest;
import com.datadog.api.client.usagemetering.v2.model.UsageQuotasListResponse;
import com.datadog.api.client.usagemetering.v2.model.UsageSummaryAvailableFieldsResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UsageMeteringApi {
  private ApiClient apiClient;

  public UsageMeteringApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public UsageMeteringApi(ApiClient apiClient) {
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

  /** Manage optional parameters to createQuotas. */
  public static class CreateQuotasOptionalParameters {
    private Boolean includeDescendants;
    private Boolean createOnly;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Whether to write every item in the request to the caller's
     *     organization and all of its descendant organizations, instead of only the caller's
     *     organization. Only descendants in the same data center are supported. For a user-handle
     *     scope, the quota is applied only to the caller's organization and to descendant
     *     organizations where that user handle exists; the item fails only if the handle exists in
     *     none of them. (optional, default to false)
     * @return CreateQuotasOptionalParameters
     */
    public CreateQuotasOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }

    /**
     * Set createOnly.
     *
     * @param createOnly Create one quota without updating an existing quota. Requires exactly one
     *     item that specifies <code>usage_limit</code> and <code>enforced</code>, omits <code>
     *     pending_usage_limit</code>, and sets <code>include_descendants=false</code>. The quota
     *     belongs to the caller's organization. An existing quota returns <code>409</code> without
     *     being modified. (optional, default to false)
     * @return CreateQuotasOptionalParameters
     */
    public CreateQuotasOptionalParameters createOnly(Boolean createOnly) {
      this.createOnly = createOnly;
      return this;
    }
  }

  /**
   * Create or update usage quotas.
   *
   * <p>See {@link #createQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @return UsageQuotasBulkResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotasBulkResponse createQuotas(String quotaNamespace, UsageQuotasCreateRequest body)
      throws ApiException {
    return createQuotasWithHttpInfo(quotaNamespace, body, new CreateQuotasOptionalParameters())
        .getData();
  }

  /**
   * Create or update usage quotas.
   *
   * <p>See {@link #createQuotasWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @return CompletableFuture&lt;UsageQuotasBulkResponse&gt;
   */
  public CompletableFuture<UsageQuotasBulkResponse> createQuotasAsync(
      String quotaNamespace, UsageQuotasCreateRequest body) {
    return createQuotasWithHttpInfoAsync(quotaNamespace, body, new CreateQuotasOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create or update usage quotas.
   *
   * <p>See {@link #createQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageQuotasBulkResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotasBulkResponse createQuotas(
      String quotaNamespace,
      UsageQuotasCreateRequest body,
      CreateQuotasOptionalParameters parameters)
      throws ApiException {
    return createQuotasWithHttpInfo(quotaNamespace, body, parameters).getData();
  }

  /**
   * Create or update usage quotas.
   *
   * <p>See {@link #createQuotasWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageQuotasBulkResponse&gt;
   */
  public CompletableFuture<UsageQuotasBulkResponse> createQuotasAsync(
      String quotaNamespace,
      UsageQuotasCreateRequest body,
      CreateQuotasOptionalParameters parameters) {
    return createQuotasWithHttpInfoAsync(quotaNamespace, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Creates or updates one or more usage quotas by scope. If a quota already exists for a supplied
   * scope, it is updated. Otherwise, a quota is created only when <code>usage_limit</code> and
   * <code>enforced</code> are provided. Set <code>create_only=true</code> to atomically create
   * exactly one quota in the caller's organization and reject an existing quota with <code>409
   * </code> instead of updating it. This mode does not support pending limits or descendant writes.
   * Repeated create-only requests do not replay the original response. If a response is lost, a
   * retry can return <code>409</code> even if the first request succeeded; reconcile the outcome
   * before retrying or importing the quota. For the organization-wide quota, <code>
   * pending_usage_limit</code> schedules a limit for the next usage period and can accompany an
   * immediate limit or update an existing quota by itself. Scheduled changes follow <code>
   * include_descendants</code> like the other fields. Requires the <code>billing_edit</code>
   * permission.
   *
   * <h3>Quota namespaces and scope keys</h3>
   *
   * <p>The <code>quota_namespace</code> path parameter selects the product whose usage quotas are
   * managed. Each namespace supports its own scope keys, described below. Omit <code>scope</code>
   * for the organization-wide quota.
   *
   * <h3><code>ai_credits</code> scope keys</h3>
   *
   * <p>Each item's <code>scope</code> contains exactly one of the following keys.
   *
   * <p><strong><code>user_handle</code></strong>
   *
   * <ul>
   *   <li><strong>Value:</strong> One of the following:
   *   <li>A user's handle, such as <code>jane@example.com</code>. User handles are returned in the
   *       <code>data[].attributes.handle</code> field by the <a
   *       href="https://docs.datadoghq.com/api/latest/users/#list-all-users">Users API</a>.
   *   <li><code>"*"</code>, the default quota applied to users without a specific quota.
   *   <li><code>"*agents*"</code>, the quota shared by all autonomous agents.
   *   <li><strong>Validation:</strong> A specific handle must identify an existing user in the
   *       caller's organization when <code>include_descendants</code> is false. When <code>
   *       include_descendants</code> is true, the handle must exist in the caller's organization or
   *       in at least one targeted descendant organization. The quota is then applied only to the
   *       organizations where the handle exists, and the item fails only if the handle exists in
   *       none of them.
   * </ul>
   *
   * <p><strong><code>role_uuid</code></strong>
   *
   * <ul>
   *   <li><strong>Value:</strong> The UUID of a role, for example <code>
   *       12345678-1234-1234-1234-123456789012</code>. <code>"*"</code> is not accepted because
   *       there is no default role quota. Role UUIDs are returned in the <code>data[].id</code>
   *       field by the <a href="https://docs.datadoghq.com/api/latest/roles/#list-roles">Roles
   *       API</a>.
   *   <li><strong>Validation:</strong> The role must exist in the caller's organization. Role UUIDs
   *       are unique, so <code>include_descendants</code> has no effect on a <code>role_uuid</code>
   *       scope: the role is validated against the caller's organization only.
   * </ul>
   *
   * <p><strong><code>team_id</code></strong> (private preview)
   *
   * <ul>
   *   <li><strong>Value:</strong> The ID of a team. Team IDs are returned in the <code>data[].id
   *       </code> field by the <a
   *       href="https://docs.datadoghq.com/api/latest/teams/get-all-teams/">Teams API</a>.
   *   <li><strong>Availability:</strong> Quotas on <code>team_id</code> are in private preview.
   *       Contact your Datadog account team to request access.
   * </ul>
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageQuotasBulkResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK. The response includes each item&#39;s result; see each item&#39;s &#x60;error&#x60; attribute for any that failed to write. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request. Returned when &#x60;create_only&#x3D;true&#x60; is combined with multiple items, &#x60;pending_usage_limit&#x60;, or &#x60;include_descendants&#x3D;true&#x60;, or when an item sets &#x60;pending_usage_limit&#x60; on a scoped quota, provides &#x60;enforced&#x60; without &#x60;usage_limit&#x60;, or provides neither limit. A pending-only item for a nonexistent quota reports an error in the item&#39;s &#x60;error&#x60; field. If only the caller&#39;s organization is targeted, this failure returns &#x60;400&#x60;. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict. With &#x60;create_only&#x3D;true&#x60;, a quota already exists for this namespace and scope in the caller&#39;s organization. The existing quota is unchanged. The error&#39;s &#x60;meta&#x60; contains &#x60;error_code&#x60; set to &#x60;already_exists&#x60; and &#x60;quota_id&#x60; set to the existing quota&#39;s opaque ID. Import the existing quota before managing it with Terraform. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error. Every item in the batch failed to write. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UsageQuotasBulkResponse> createQuotasWithHttpInfo(
      String quotaNamespace,
      UsageQuotasCreateRequest body,
      CreateQuotasOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createQuotas";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling createQuotas");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createQuotas");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    Boolean createOnly = parameters.createOnly;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "create_only", createOnly));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.createQuotas",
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
        new GenericType<UsageQuotasBulkResponse>() {});
  }

  /**
   * Create or update usage quotas.
   *
   * <p>See {@link #createQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param body The usage quotas to create or update. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageQuotasBulkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageQuotasBulkResponse>> createQuotasWithHttpInfoAsync(
      String quotaNamespace,
      UsageQuotasCreateRequest body,
      CreateQuotasOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "createQuotas";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<UsageQuotasBulkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<UsageQuotasBulkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'quotaNamespace' when calling createQuotas"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UsageQuotasBulkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling createQuotas"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    Boolean createOnly = parameters.createOnly;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "create_only", createOnly));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.createQuotas",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageQuotasBulkResponse>> result = new CompletableFuture<>();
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
        new GenericType<UsageQuotasBulkResponse>() {});
  }

  /**
   * Create a temporary grant request.
   *
   * <p>See {@link #createTemporaryGrantRequestWithHttpInfo}.
   *
   * @param body (required)
   * @return TemporaryGrantRequestResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestResponse createTemporaryGrantRequest(
      TemporaryGrantRequestCreateRequest body) throws ApiException {
    return createTemporaryGrantRequestWithHttpInfo(body).getData();
  }

  /**
   * Create a temporary grant request.
   *
   * <p>See {@link #createTemporaryGrantRequestWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TemporaryGrantRequestResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestResponse> createTemporaryGrantRequestAsync(
      TemporaryGrantRequestCreateRequest body) {
    return createTemporaryGrantRequestWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Request a temporary increase to your monthly AI credit limit. Set <code>total</code> to the new
   * monthly limit you need, in whole credits, not the number of credits to add. Include a
   * justification and, optionally, an expiry. If you omit the expiry, the grant ends at the next
   * UTC month boundary. A user with the Billing Edit permission approves or denies the request.
   * Requires an authenticated human user. Service-account credentials are unsupported.
   *
   * @param body (required)
   * @return ApiResponse&lt;TemporaryGrantRequestResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestResponse> createTemporaryGrantRequestWithHttpInfo(
      TemporaryGrantRequestCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createTemporaryGrantRequest");
    }
    // create path and map variables
    String localVarPath = "/api/v2/usage/temporary-grant-requests";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.createTemporaryGrantRequest",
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /**
   * Create a temporary grant request.
   *
   * <p>See {@link #createTemporaryGrantRequestWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>>
      createTemporaryGrantRequestWithHttpInfoAsync(TemporaryGrantRequestCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createTemporaryGrantRequest"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/usage/temporary-grant-requests";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.createTemporaryGrantRequest",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /** Manage optional parameters to deletePendingQuota. */
  public static class DeletePendingQuotaOptionalParameters {
    private Boolean includeDescendants;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Allow access to authorized descendant organizations in the same
     *     data center. When false, an identifier belonging to any other organization returns 403.
     *     Defaults to true for ID-based operations to preserve existing descendant access.
     *     (optional, default to true)
     * @return DeletePendingQuotaOptionalParameters
     */
    public DeletePendingQuotaOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }
  }

  /**
   * Cancel a scheduled usage quota limit.
   *
   * <p>See {@link #deletePendingQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @throws ApiException if fails to make API call
   */
  public void deletePendingQuota(String quotaNamespace, String id) throws ApiException {
    deletePendingQuotaWithHttpInfo(quotaNamespace, id, new DeletePendingQuotaOptionalParameters());
  }

  /**
   * Cancel a scheduled usage quota limit.
   *
   * <p>See {@link #deletePendingQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deletePendingQuotaAsync(String quotaNamespace, String id) {
    return deletePendingQuotaWithHttpInfoAsync(
            quotaNamespace, id, new DeletePendingQuotaOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel a scheduled usage quota limit.
   *
   * <p>See {@link #deletePendingQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @throws ApiException if fails to make API call
   */
  public void deletePendingQuota(
      String quotaNamespace, String id, DeletePendingQuotaOptionalParameters parameters)
      throws ApiException {
    deletePendingQuotaWithHttpInfo(quotaNamespace, id, parameters);
  }

  /**
   * Cancel a scheduled usage quota limit.
   *
   * <p>See {@link #deletePendingQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deletePendingQuotaAsync(
      String quotaNamespace, String id, DeletePendingQuotaOptionalParameters parameters) {
    return deletePendingQuotaWithHttpInfoAsync(quotaNamespace, id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancels the limit change scheduled to take effect at the start of the next usage period,
   * leaving the usage quota and its current limit unchanged. Returns <code>404</code> when the
   * quota does not exist, has no scheduled change, or its scheduled change has already taken
   * effect; in every case the quota is left unchanged. The quota must belong to the caller's
   * organization or one of its descendants, and its opaque identifier must belong to the requested
   * quota namespace. Requires the <code>billing_edit</code> permission.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request. Returned if the &#x60;id&#x60; is malformed or does not belong to the requested quota namespace. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deletePendingQuotaWithHttpInfo(
      String quotaNamespace, String id, DeletePendingQuotaOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deletePendingQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling deletePendingQuota");
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deletePendingQuota");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}/pending"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.deletePendingQuota",
            null,
            localVarPath,
            localVarQueryParams,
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
   * Cancel a scheduled usage quota limit.
   *
   * <p>See {@link #deletePendingQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deletePendingQuotaWithHttpInfoAsync(
      String quotaNamespace, String id, DeletePendingQuotaOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "deletePendingQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'quotaNamespace' when calling deletePendingQuota"));
      return result;
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling deletePendingQuota"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}/pending"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.deletePendingQuota",
              null,
              localVarPath,
              localVarQueryParams,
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

  /** Manage optional parameters to deleteQuota. */
  public static class DeleteQuotaOptionalParameters {
    private Boolean includeDescendants;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Allow access to authorized descendant organizations in the same
     *     data center. When false, an identifier belonging to any other organization returns 403.
     *     Defaults to true for ID-based operations to preserve existing descendant access.
     *     (optional, default to true)
     * @return DeleteQuotaOptionalParameters
     */
    public DeleteQuotaOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }
  }

  /**
   * Delete a usage quota.
   *
   * <p>See {@link #deleteQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteQuota(String quotaNamespace, String id) throws ApiException {
    deleteQuotaWithHttpInfo(quotaNamespace, id, new DeleteQuotaOptionalParameters());
  }

  /**
   * Delete a usage quota.
   *
   * <p>See {@link #deleteQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteQuotaAsync(String quotaNamespace, String id) {
    return deleteQuotaWithHttpInfoAsync(quotaNamespace, id, new DeleteQuotaOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a usage quota.
   *
   * <p>See {@link #deleteQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @throws ApiException if fails to make API call
   */
  public void deleteQuota(
      String quotaNamespace, String id, DeleteQuotaOptionalParameters parameters)
      throws ApiException {
    deleteQuotaWithHttpInfo(quotaNamespace, id, parameters);
  }

  /**
   * Delete a usage quota.
   *
   * <p>See {@link #deleteQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteQuotaAsync(
      String quotaNamespace, String id, DeleteQuotaOptionalParameters parameters) {
    return deleteQuotaWithHttpInfoAsync(quotaNamespace, id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes a usage quota by its opaque identifier. The quota must belong to the caller's
   * organization or one of its descendants, and its opaque identifier must belong to the requested
   * quota namespace. Requires the <code>billing_edit</code> permission.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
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
  public ApiResponse<Void> deleteQuotaWithHttpInfo(
      String quotaNamespace, String id, DeleteQuotaOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling deleteQuota");
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteQuota");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.deleteQuota",
            null,
            localVarPath,
            localVarQueryParams,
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
   * Delete a usage quota.
   *
   * <p>See {@link #deleteQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteQuotaWithHttpInfoAsync(
      String quotaNamespace, String id, DeleteQuotaOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "deleteQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'quotaNamespace' when calling deleteQuota"));
      return result;
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling deleteQuota"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.deleteQuota",
              null,
              localVarPath,
              localVarQueryParams,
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
   * Revoke a requested temporary grant.
   *
   * <p>See {@link #deleteRequestedTemporaryGrantWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteRequestedTemporaryGrant(UUID requestId) throws ApiException {
    deleteRequestedTemporaryGrantWithHttpInfo(requestId);
  }

  /**
   * Revoke a requested temporary grant.
   *
   * <p>See {@link #deleteRequestedTemporaryGrantWithHttpInfoAsync}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteRequestedTemporaryGrantAsync(UUID requestId) {
    return deleteRequestedTemporaryGrantWithHttpInfoAsync(requestId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Revoke only the grant that's still associated with this approved request. The request and audit
   * history remain. A stale request can't revoke a replacement grant. Requires the Billing Edit
   * permission. Requires an authenticated human user. Service-account credentials aren't supported.
   * Request status remains approved after the grant's expiry, revocation, or replacement.
   *
   * @param requestId The temporary grant request UUID. (required)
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteRequestedTemporaryGrantWithHttpInfo(UUID requestId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteRequestedTemporaryGrant";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'requestId' when calling deleteRequestedTemporaryGrant");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}/grant"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.deleteRequestedTemporaryGrant",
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
   * Revoke a requested temporary grant.
   *
   * <p>See {@link #deleteRequestedTemporaryGrantWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteRequestedTemporaryGrantWithHttpInfoAsync(
      UUID requestId) {
    // Check if unstable operation is enabled
    String operationId = "deleteRequestedTemporaryGrant";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'requestId' when calling"
                  + " deleteRequestedTemporaryGrant"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}/grant"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.deleteRequestedTemporaryGrant",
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
   * Cancel your temporary grant request.
   *
   * <p>See {@link #deleteTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTemporaryGrantRequest(UUID requestId) throws ApiException {
    deleteTemporaryGrantRequestWithHttpInfo(requestId);
  }

  /**
   * Cancel your temporary grant request.
   *
   * <p>See {@link #deleteTemporaryGrantRequestWithHttpInfoAsync}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTemporaryGrantRequestAsync(UUID requestId) {
    return deleteTemporaryGrantRequestWithHttpInfoAsync(requestId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel a pending request that you own. The request history is kept, and no grant is created or
   * revoked. Requires an authenticated human user. Service-account credentials are unsupported.
   *
   * @param requestId The temporary grant request UUID. (required)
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTemporaryGrantRequestWithHttpInfo(UUID requestId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'requestId' when calling deleteTemporaryGrantRequest");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.deleteTemporaryGrantRequest",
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
   * Cancel your temporary grant request.
   *
   * <p>See {@link #deleteTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTemporaryGrantRequestWithHttpInfoAsync(
      UUID requestId) {
    // Check if unstable operation is enabled
    String operationId = "deleteTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'requestId' when calling"
                  + " deleteTemporaryGrantRequest"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.deleteTemporaryGrantRequest",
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
   * Get active billing dimensions for cost attribution.
   *
   * <p>See {@link #getActiveBillingDimensionsWithHttpInfo}.
   *
   * @return ActiveBillingDimensionsResponse
   * @throws ApiException if fails to make API call
   */
  public ActiveBillingDimensionsResponse getActiveBillingDimensions() throws ApiException {
    return getActiveBillingDimensionsWithHttpInfo().getData();
  }

  /**
   * Get active billing dimensions for cost attribution.
   *
   * <p>See {@link #getActiveBillingDimensionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ActiveBillingDimensionsResponse&gt;
   */
  public CompletableFuture<ActiveBillingDimensionsResponse> getActiveBillingDimensionsAsync() {
    return getActiveBillingDimensionsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get active billing dimensions for cost attribution. Cost data for a given month becomes
   * available no later than the 19th of the following month.
   *
   * @return ApiResponse&lt;ActiveBillingDimensionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ActiveBillingDimensionsResponse> getActiveBillingDimensionsWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/cost_by_tag/active_billing_dimensions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getActiveBillingDimensions",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<ActiveBillingDimensionsResponse>() {});
  }

  /**
   * Get active billing dimensions for cost attribution.
   *
   * <p>See {@link #getActiveBillingDimensionsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;ActiveBillingDimensionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActiveBillingDimensionsResponse>>
      getActiveBillingDimensionsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/cost_by_tag/active_billing_dimensions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getActiveBillingDimensions",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActiveBillingDimensionsResponse>> result =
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
        new GenericType<ActiveBillingDimensionsResponse>() {});
  }

  /** Manage optional parameters to getBillingDimensionMapping. */
  public static class GetBillingDimensionMappingOptionalParameters {
    private OffsetDateTime filterMonth;
    private String filterView;

    /**
     * Set filterMonth.
     *
     * @param filterMonth Datetime in ISO-8601 format, UTC, and for mappings beginning this month.
     *     Defaults to the current month. (optional)
     * @return GetBillingDimensionMappingOptionalParameters
     */
    public GetBillingDimensionMappingOptionalParameters filterMonth(OffsetDateTime filterMonth) {
      this.filterMonth = filterMonth;
      return this;
    }

    /**
     * Set filterView.
     *
     * @param filterView String to specify whether to retrieve active billing dimension mappings for
     *     the contract or for all available mappings. Allowed views have the string <code>active
     *     </code> or <code>all</code>. Defaults to <code>active</code>. (optional, default to
     *     "active")
     * @return GetBillingDimensionMappingOptionalParameters
     */
    public GetBillingDimensionMappingOptionalParameters filterView(String filterView) {
      this.filterView = filterView;
      return this;
    }
  }

  /**
   * Get billing dimension mapping for usage endpoints.
   *
   * <p>See {@link #getBillingDimensionMappingWithHttpInfo}.
   *
   * @return BillingDimensionsMappingResponse
   * @throws ApiException if fails to make API call
   */
  public BillingDimensionsMappingResponse getBillingDimensionMapping() throws ApiException {
    return getBillingDimensionMappingWithHttpInfo(
            new GetBillingDimensionMappingOptionalParameters())
        .getData();
  }

  /**
   * Get billing dimension mapping for usage endpoints.
   *
   * <p>See {@link #getBillingDimensionMappingWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;BillingDimensionsMappingResponse&gt;
   */
  public CompletableFuture<BillingDimensionsMappingResponse> getBillingDimensionMappingAsync() {
    return getBillingDimensionMappingWithHttpInfoAsync(
            new GetBillingDimensionMappingOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get billing dimension mapping for usage endpoints.
   *
   * <p>See {@link #getBillingDimensionMappingWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return BillingDimensionsMappingResponse
   * @throws ApiException if fails to make API call
   */
  public BillingDimensionsMappingResponse getBillingDimensionMapping(
      GetBillingDimensionMappingOptionalParameters parameters) throws ApiException {
    return getBillingDimensionMappingWithHttpInfo(parameters).getData();
  }

  /**
   * Get billing dimension mapping for usage endpoints.
   *
   * <p>See {@link #getBillingDimensionMappingWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;BillingDimensionsMappingResponse&gt;
   */
  public CompletableFuture<BillingDimensionsMappingResponse> getBillingDimensionMappingAsync(
      GetBillingDimensionMappingOptionalParameters parameters) {
    return getBillingDimensionMappingWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a mapping of billing dimensions to the corresponding keys for the supported usage metering
   * public API endpoints. Mapping data is updated on a monthly cadence.
   *
   * <p>This endpoint is only accessible to <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;BillingDimensionsMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<BillingDimensionsMappingResponse> getBillingDimensionMappingWithHttpInfo(
      GetBillingDimensionMappingOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    OffsetDateTime filterMonth = parameters.filterMonth;
    String filterView = parameters.filterView;
    // create path and map variables
    String localVarPath = "/api/v2/usage/billing_dimension_mapping";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[month]", filterMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[view]", filterView));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getBillingDimensionMapping",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<BillingDimensionsMappingResponse>() {});
  }

  /**
   * Get billing dimension mapping for usage endpoints.
   *
   * <p>See {@link #getBillingDimensionMappingWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;BillingDimensionsMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<BillingDimensionsMappingResponse>>
      getBillingDimensionMappingWithHttpInfoAsync(
          GetBillingDimensionMappingOptionalParameters parameters) {
    Object localVarPostBody = null;
    OffsetDateTime filterMonth = parameters.filterMonth;
    String filterView = parameters.filterView;
    // create path and map variables
    String localVarPath = "/api/v2/usage/billing_dimension_mapping";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[month]", filterMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[view]", filterView));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getBillingDimensionMapping",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<BillingDimensionsMappingResponse>> result =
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
        new GenericType<BillingDimensionsMappingResponse>() {});
  }

  /** Manage optional parameters to getCostByOrg. */
  public static class GetCostByOrgOptionalParameters {
    private OffsetDateTime endMonth;

    /**
     * Set endMonth.
     *
     * @param endMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
     *     for cost ending this month. (optional)
     * @return GetCostByOrgOptionalParameters
     */
    public GetCostByOrgOptionalParameters endMonth(OffsetDateTime endMonth) {
      this.endMonth = endMonth;
      return this;
    }
  }

  /**
   * Get cost across multi-org account.
   *
   * <p>See {@link #getCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public CostByOrgResponse getCostByOrg(OffsetDateTime startMonth) throws ApiException {
    return getCostByOrgWithHttpInfo(startMonth, new GetCostByOrgOptionalParameters()).getData();
  }

  /**
   * Get cost across multi-org account.
   *
   * <p>See {@link #getCostByOrgWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<CostByOrgResponse> getCostByOrgAsync(OffsetDateTime startMonth) {
    return getCostByOrgWithHttpInfoAsync(startMonth, new GetCostByOrgOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get cost across multi-org account.
   *
   * <p>See {@link #getCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public CostByOrgResponse getCostByOrg(
      OffsetDateTime startMonth, GetCostByOrgOptionalParameters parameters) throws ApiException {
    return getCostByOrgWithHttpInfo(startMonth, parameters).getData();
  }

  /**
   * Get cost across multi-org account.
   *
   * <p>See {@link #getCostByOrgWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<CostByOrgResponse> getCostByOrgAsync(
      OffsetDateTime startMonth, GetCostByOrgOptionalParameters parameters) {
    return getCostByOrgWithHttpInfoAsync(startMonth, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get cost across multi-org account. Cost by org data for a given month becomes available no
   * later than the 16th of the following month. <strong>Note:</strong> This endpoint has been
   * deprecated. Please use the new endpoint <a
   * href="https://docs.datadoghq.com/api/latest/usage-metering/#get-historical-cost-across-your-account">
   * <code>/historical_cost</code></a> instead.
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CostByOrgResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<CostByOrgResponse> getCostByOrgWithHttpInfo(
      OffsetDateTime startMonth, GetCostByOrgOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      throw new ApiException(
          400, "Missing the required parameter 'startMonth' when calling getCostByOrg");
    }
    OffsetDateTime endMonth = parameters.endMonth;
    // create path and map variables
    String localVarPath = "/api/v2/usage/cost_by_org";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getCostByOrg",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CostByOrgResponse>() {});
  }

  /**
   * Get cost across multi-org account.
   *
   * <p>See {@link #getCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CostByOrgResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<CostByOrgResponse>> getCostByOrgWithHttpInfoAsync(
      OffsetDateTime startMonth, GetCostByOrgOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      CompletableFuture<ApiResponse<CostByOrgResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'startMonth' when calling getCostByOrg"));
      return result;
    }
    OffsetDateTime endMonth = parameters.endMonth;
    // create path and map variables
    String localVarPath = "/api/v2/usage/cost_by_org";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getCostByOrg",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CostByOrgResponse>> result = new CompletableFuture<>();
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
        new GenericType<CostByOrgResponse>() {});
  }

  /** Manage optional parameters to getEstimatedCostByOrg. */
  public static class GetEstimatedCostByOrgOptionalParameters {
    private String view;
    private OffsetDateTime startMonth;
    private OffsetDateTime endMonth;
    private OffsetDateTime startDate;
    private OffsetDateTime endDate;
    private CostAggregationType costAggregation;
    private Boolean includeConnectedAccounts;

    /**
     * Set view.
     *
     * @param view String to specify whether cost is broken down at a parent-org level or at the
     *     sub-org level. Available views are <code>summary</code> and <code>sub-org</code>.
     *     Defaults to <code>summary</code>. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters view(String view) {
      this.view = view;
      return this;
    }

    /**
     * Set startMonth.
     *
     * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
     *     for cost beginning this month. <strong>Either start_month or start_date should be
     *     specified, but not both.</strong> (start_month cannot go beyond two months in the past).
     *     Provide an <code>end_month</code> to view month-over-month cost. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters startMonth(OffsetDateTime startMonth) {
      this.startMonth = startMonth;
      return this;
    }

    /**
     * Set endMonth.
     *
     * @param endMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
     *     for cost ending this month. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters endMonth(OffsetDateTime endMonth) {
      this.endMonth = endMonth;
      return this;
    }

    /**
     * Set startDate.
     *
     * @param startDate Datetime in ISO-8601 format, UTC, precise to day: <code>[YYYY-MM-DD]</code>
     *     for cost beginning this day. <strong>Either start_month or start_date should be
     *     specified, but not both.</strong> (start_date cannot go beyond two months in the past).
     *     Provide an <code>end_date</code> to view day-over-day cumulative cost. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters startDate(OffsetDateTime startDate) {
      this.startDate = startDate;
      return this;
    }

    /**
     * Set endDate.
     *
     * @param endDate Datetime in ISO-8601 format, UTC, precise to day: <code>[YYYY-MM-DD]</code>
     *     for cost ending this day. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters endDate(OffsetDateTime endDate) {
      this.endDate = endDate;
      return this;
    }

    /**
     * Set costAggregation.
     *
     * @param costAggregation Controls how costs are aggregated when using <code>start_date</code>.
     *     The <code>cumulative</code> option returns month-to-date running totals. (optional)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters costAggregation(
        CostAggregationType costAggregation) {
      this.costAggregation = costAggregation;
      return this;
    }

    /**
     * Set includeConnectedAccounts.
     *
     * @param includeConnectedAccounts Boolean to specify whether to include accounts connected to
     *     the current account as partner customers in the Datadog partner network program. Defaults
     *     to <code>false</code>. (optional, default to false)
     * @return GetEstimatedCostByOrgOptionalParameters
     */
    public GetEstimatedCostByOrgOptionalParameters includeConnectedAccounts(
        Boolean includeConnectedAccounts) {
      this.includeConnectedAccounts = includeConnectedAccounts;
      return this;
    }
  }

  /**
   * Get estimated cost across your account.
   *
   * <p>See {@link #getEstimatedCostByOrgWithHttpInfo}.
   *
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   */
  public CostByOrgResponse getEstimatedCostByOrg() throws ApiException {
    return getEstimatedCostByOrgWithHttpInfo(new GetEstimatedCostByOrgOptionalParameters())
        .getData();
  }

  /**
   * Get estimated cost across your account.
   *
   * <p>See {@link #getEstimatedCostByOrgWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   */
  public CompletableFuture<CostByOrgResponse> getEstimatedCostByOrgAsync() {
    return getEstimatedCostByOrgWithHttpInfoAsync(new GetEstimatedCostByOrgOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get estimated cost across your account.
   *
   * <p>See {@link #getEstimatedCostByOrgWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   */
  public CostByOrgResponse getEstimatedCostByOrg(GetEstimatedCostByOrgOptionalParameters parameters)
      throws ApiException {
    return getEstimatedCostByOrgWithHttpInfo(parameters).getData();
  }

  /**
   * Get estimated cost across your account.
   *
   * <p>See {@link #getEstimatedCostByOrgWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   */
  public CompletableFuture<CostByOrgResponse> getEstimatedCostByOrgAsync(
      GetEstimatedCostByOrgOptionalParameters parameters) {
    return getEstimatedCostByOrgWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get estimated cost across multi-org and single root-org accounts. Estimated cost data is only
   * available for the current month and previous month and is delayed by up to 72 hours from when
   * it was incurred. To access historical costs prior to this, use the <code>/historical_cost
   * </code> endpoint.
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CostByOrgResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CostByOrgResponse> getEstimatedCostByOrgWithHttpInfo(
      GetEstimatedCostByOrgOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String view = parameters.view;
    OffsetDateTime startMonth = parameters.startMonth;
    OffsetDateTime endMonth = parameters.endMonth;
    OffsetDateTime startDate = parameters.startDate;
    OffsetDateTime endDate = parameters.endDate;
    CostAggregationType costAggregation = parameters.costAggregation;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/estimated_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_date", startDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_date", endDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "cost_aggregation", costAggregation));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getEstimatedCostByOrg",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CostByOrgResponse>() {});
  }

  /**
   * Get estimated cost across your account.
   *
   * <p>See {@link #getEstimatedCostByOrgWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CostByOrgResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CostByOrgResponse>> getEstimatedCostByOrgWithHttpInfoAsync(
      GetEstimatedCostByOrgOptionalParameters parameters) {
    Object localVarPostBody = null;
    String view = parameters.view;
    OffsetDateTime startMonth = parameters.startMonth;
    OffsetDateTime endMonth = parameters.endMonth;
    OffsetDateTime startDate = parameters.startDate;
    OffsetDateTime endDate = parameters.endDate;
    CostAggregationType costAggregation = parameters.costAggregation;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/estimated_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_date", startDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_date", endDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "cost_aggregation", costAggregation));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getEstimatedCostByOrg",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CostByOrgResponse>> result = new CompletableFuture<>();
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
        new GenericType<CostByOrgResponse>() {});
  }

  /** Manage optional parameters to getHistoricalCostByOrg. */
  public static class GetHistoricalCostByOrgOptionalParameters {
    private String view;
    private OffsetDateTime endMonth;
    private Boolean includeConnectedAccounts;

    /**
     * Set view.
     *
     * @param view String to specify whether cost is broken down at a parent-org level or at the
     *     sub-org level. Available views are <code>summary</code> and <code>sub-org</code>.
     *     Defaults to <code>summary</code>. (optional)
     * @return GetHistoricalCostByOrgOptionalParameters
     */
    public GetHistoricalCostByOrgOptionalParameters view(String view) {
      this.view = view;
      return this;
    }

    /**
     * Set endMonth.
     *
     * @param endMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
     *     for cost ending this month. (optional)
     * @return GetHistoricalCostByOrgOptionalParameters
     */
    public GetHistoricalCostByOrgOptionalParameters endMonth(OffsetDateTime endMonth) {
      this.endMonth = endMonth;
      return this;
    }

    /**
     * Set includeConnectedAccounts.
     *
     * @param includeConnectedAccounts Boolean to specify whether to include accounts connected to
     *     the current account as partner customers in the Datadog partner network program. Defaults
     *     to <code>false</code>. (optional, default to false)
     * @return GetHistoricalCostByOrgOptionalParameters
     */
    public GetHistoricalCostByOrgOptionalParameters includeConnectedAccounts(
        Boolean includeConnectedAccounts) {
      this.includeConnectedAccounts = includeConnectedAccounts;
      return this;
    }
  }

  /**
   * Get historical cost across your account.
   *
   * <p>See {@link #getHistoricalCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   */
  public CostByOrgResponse getHistoricalCostByOrg(OffsetDateTime startMonth) throws ApiException {
    return getHistoricalCostByOrgWithHttpInfo(
            startMonth, new GetHistoricalCostByOrgOptionalParameters())
        .getData();
  }

  /**
   * Get historical cost across your account.
   *
   * <p>See {@link #getHistoricalCostByOrgWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   */
  public CompletableFuture<CostByOrgResponse> getHistoricalCostByOrgAsync(
      OffsetDateTime startMonth) {
    return getHistoricalCostByOrgWithHttpInfoAsync(
            startMonth, new GetHistoricalCostByOrgOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get historical cost across your account.
   *
   * <p>See {@link #getHistoricalCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CostByOrgResponse
   * @throws ApiException if fails to make API call
   */
  public CostByOrgResponse getHistoricalCostByOrg(
      OffsetDateTime startMonth, GetHistoricalCostByOrgOptionalParameters parameters)
      throws ApiException {
    return getHistoricalCostByOrgWithHttpInfo(startMonth, parameters).getData();
  }

  /**
   * Get historical cost across your account.
   *
   * <p>See {@link #getHistoricalCostByOrgWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CostByOrgResponse&gt;
   */
  public CompletableFuture<CostByOrgResponse> getHistoricalCostByOrgAsync(
      OffsetDateTime startMonth, GetHistoricalCostByOrgOptionalParameters parameters) {
    return getHistoricalCostByOrgWithHttpInfoAsync(startMonth, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get historical cost across multi-org and single root-org accounts. Cost data for a given month
   * becomes available no later than the 16th of the following month.
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CostByOrgResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CostByOrgResponse> getHistoricalCostByOrgWithHttpInfo(
      OffsetDateTime startMonth, GetHistoricalCostByOrgOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      throw new ApiException(
          400, "Missing the required parameter 'startMonth' when calling getHistoricalCostByOrg");
    }
    String view = parameters.view;
    OffsetDateTime endMonth = parameters.endMonth;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/historical_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getHistoricalCostByOrg",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CostByOrgResponse>() {});
  }

  /**
   * Get historical cost across your account.
   *
   * <p>See {@link #getHistoricalCostByOrgWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning this month. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CostByOrgResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CostByOrgResponse>> getHistoricalCostByOrgWithHttpInfoAsync(
      OffsetDateTime startMonth, GetHistoricalCostByOrgOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      CompletableFuture<ApiResponse<CostByOrgResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'startMonth' when calling getHistoricalCostByOrg"));
      return result;
    }
    String view = parameters.view;
    OffsetDateTime endMonth = parameters.endMonth;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/historical_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getHistoricalCostByOrg",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CostByOrgResponse>> result = new CompletableFuture<>();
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
        new GenericType<CostByOrgResponse>() {});
  }

  /** Manage optional parameters to getHourlyUsage. */
  public static class GetHourlyUsageOptionalParameters {
    private OffsetDateTime filterTimestampEnd;
    private Boolean filterIncludeDescendants;
    private Boolean filterIncludeConnectedAccounts;
    private Boolean filterIncludeBreakdown;
    private String filterVersions;
    private Integer pageLimit;
    private String pageNextRecordId;

    /**
     * Set filterTimestampEnd.
     *
     * @param filterTimestampEnd Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
     *     for usage ending <strong>before</strong> this hour. (optional)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters filterTimestampEnd(OffsetDateTime filterTimestampEnd) {
      this.filterTimestampEnd = filterTimestampEnd;
      return this;
    }

    /**
     * Set filterIncludeDescendants.
     *
     * @param filterIncludeDescendants Include child org usage in the response. Defaults to false.
     *     (optional, default to false)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters filterIncludeDescendants(
        Boolean filterIncludeDescendants) {
      this.filterIncludeDescendants = filterIncludeDescendants;
      return this;
    }

    /**
     * Set filterIncludeConnectedAccounts.
     *
     * @param filterIncludeConnectedAccounts Boolean to specify whether to include accounts
     *     connected to the current account as partner customers in the Datadog partner network
     *     program. Defaults to false. (optional, default to false)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters filterIncludeConnectedAccounts(
        Boolean filterIncludeConnectedAccounts) {
      this.filterIncludeConnectedAccounts = filterIncludeConnectedAccounts;
      return this;
    }

    /**
     * Set filterIncludeBreakdown.
     *
     * @param filterIncludeBreakdown Include breakdown of usage by subcategories where applicable
     *     (for product family logs only). Defaults to false. (optional, default to false)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters filterIncludeBreakdown(Boolean filterIncludeBreakdown) {
      this.filterIncludeBreakdown = filterIncludeBreakdown;
      return this;
    }

    /**
     * Set filterVersions.
     *
     * @param filterVersions Comma separated list of product family versions to use in the format
     *     <code>product_family:version</code>. For example, <code>infra_hosts:1.0.0</code>. If this
     *     parameter is not used, the API will use the latest version of each requested product
     *     family. Currently all families have one version <code>1.0.0</code>. (optional)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters filterVersions(String filterVersions) {
      this.filterVersions = filterVersions;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of results to return (between 1 and 500) - defaults to 500 if
     *     limit not specified. (optional, default to 500)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageNextRecordId.
     *
     * @param pageNextRecordId List following results with a next_record_id provided in the previous
     *     query. (optional)
     * @return GetHourlyUsageOptionalParameters
     */
    public GetHourlyUsageOptionalParameters pageNextRecordId(String pageNextRecordId) {
      this.pageNextRecordId = pageNextRecordId;
      return this;
    }
  }

  /**
   * Get hourly usage by product family.
   *
   * <p>See {@link #getHourlyUsageWithHttpInfo}.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @return HourlyUsageResponse
   * @throws ApiException if fails to make API call
   */
  public HourlyUsageResponse getHourlyUsage(
      OffsetDateTime filterTimestampStart, String filterProductFamilies) throws ApiException {
    return getHourlyUsageWithHttpInfo(
            filterTimestampStart, filterProductFamilies, new GetHourlyUsageOptionalParameters())
        .getData();
  }

  /**
   * Get hourly usage by product family.
   *
   * <p>See {@link #getHourlyUsageWithHttpInfoAsync}.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @return CompletableFuture&lt;HourlyUsageResponse&gt;
   */
  public CompletableFuture<HourlyUsageResponse> getHourlyUsageAsync(
      OffsetDateTime filterTimestampStart, String filterProductFamilies) {
    return getHourlyUsageWithHttpInfoAsync(
            filterTimestampStart, filterProductFamilies, new GetHourlyUsageOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage by product family.
   *
   * <p>See {@link #getHourlyUsageWithHttpInfo}.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return HourlyUsageResponse
   * @throws ApiException if fails to make API call
   */
  public HourlyUsageResponse getHourlyUsage(
      OffsetDateTime filterTimestampStart,
      String filterProductFamilies,
      GetHourlyUsageOptionalParameters parameters)
      throws ApiException {
    return getHourlyUsageWithHttpInfo(filterTimestampStart, filterProductFamilies, parameters)
        .getData();
  }

  /**
   * Get hourly usage by product family.
   *
   * <p>See {@link #getHourlyUsageWithHttpInfoAsync}.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;HourlyUsageResponse&gt;
   */
  public CompletableFuture<HourlyUsageResponse> getHourlyUsageAsync(
      OffsetDateTime filterTimestampStart,
      String filterProductFamilies,
      GetHourlyUsageOptionalParameters parameters) {
    return getHourlyUsageWithHttpInfoAsync(filterTimestampStart, filterProductFamilies, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage by product family.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;HourlyUsageResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<HourlyUsageResponse> getHourlyUsageWithHttpInfo(
      OffsetDateTime filterTimestampStart,
      String filterProductFamilies,
      GetHourlyUsageOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'filterTimestampStart' is set
    if (filterTimestampStart == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterTimestampStart' when calling getHourlyUsage");
    }

    // verify the required parameter 'filterProductFamilies' is set
    if (filterProductFamilies == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterProductFamilies' when calling getHourlyUsage");
    }
    OffsetDateTime filterTimestampEnd = parameters.filterTimestampEnd;
    Boolean filterIncludeDescendants = parameters.filterIncludeDescendants;
    Boolean filterIncludeConnectedAccounts = parameters.filterIncludeConnectedAccounts;
    Boolean filterIncludeBreakdown = parameters.filterIncludeBreakdown;
    String filterVersions = parameters.filterVersions;
    Integer pageLimit = parameters.pageLimit;
    String pageNextRecordId = parameters.pageNextRecordId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/hourly_usage";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timestamp][start]", filterTimestampStart));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[product_families]", filterProductFamilies));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timestamp][end]", filterTimestampEnd));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_descendants]", filterIncludeDescendants));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[include_connected_accounts]", filterIncludeConnectedAccounts));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_breakdown]", filterIncludeBreakdown));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[versions]", filterVersions));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[next_record_id]", pageNextRecordId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getHourlyUsage",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<HourlyUsageResponse>() {});
  }

  /**
   * Get hourly usage by product family.
   *
   * <p>See {@link #getHourlyUsageWithHttpInfo}.
   *
   * @param filterTimestampStart Datetime in ISO-8601 format, UTC, precise to hour: [YYYY-MM-DDThh]
   *     for usage beginning at this hour. (required)
   * @param filterProductFamilies Comma separated list of product families to retrieve. Available
   *     families are <code>all</code>, <code>ai</code>, <code>analyzed_logs</code>, <code>
   *     application_performance_monitoring</code>, <code>application_security</code>, <code>
   *     audit_trail</code>, <code>bits_ai</code>, <code>serverless</code>, <code>ci_app</code>,
   *     <code>cloud_cost_management</code>, <code>cloud_siem</code>, <code>csm_container_enterprise
   *     </code>, <code>csm_host_enterprise</code>, <code>csm_host_pro</code>, <code>cspm</code>,
   *     <code>custom_events</code>, <code>cws</code>, <code>data_observability</code>, <code>dbm
   *     </code>, <code>digital_experience_management</code>, <code>error_tracking</code>, <code>
   *     fargate</code>, <code>infra_hosts</code>, <code>incident_management</code>, <code>
   *     indexed_logs</code>, <code>indexed_spans</code>, <code>infrastructure_monitoring</code>,
   *     <code>ingested_spans</code>, <code>iot</code>, <code>lambda_traced_invocations</code>,
   *     <code>llm_observability</code>, <code>log_management</code>, <code>logs</code>, <code>
   *     network_flows</code>, <code>network_hosts</code>, <code>network_monitoring</code>, <code>
   *     observability_pipelines</code>, <code>online_archive</code>, <code>platform_capabilities
   *     </code>, <code>product_analytics</code>, <code>profiling</code>, <code>rum</code>, <code>
   *     rum_browser_sessions</code>, <code>rum_mobile_sessions</code>, <code>sds</code>, <code>
   *     security</code>, <code>snmp</code>, <code>software_delivery</code>, <code>synthetics_api
   *     </code>, <code>synthetics_browser</code>, <code>synthetics_mobile</code>, <code>
   *     synthetics_parallel_testing</code>, <code>timeseries</code>, <code>vuln_management</code>
   *     and <code>workflow_executions</code>. The following product family has been
   *     <strong>deprecated</strong>: <code>audit_logs</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;HourlyUsageResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<HourlyUsageResponse>> getHourlyUsageWithHttpInfoAsync(
      OffsetDateTime filterTimestampStart,
      String filterProductFamilies,
      GetHourlyUsageOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'filterTimestampStart' is set
    if (filterTimestampStart == null) {
      CompletableFuture<ApiResponse<HourlyUsageResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterTimestampStart' when calling getHourlyUsage"));
      return result;
    }

    // verify the required parameter 'filterProductFamilies' is set
    if (filterProductFamilies == null) {
      CompletableFuture<ApiResponse<HourlyUsageResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterProductFamilies' when calling"
                  + " getHourlyUsage"));
      return result;
    }
    OffsetDateTime filterTimestampEnd = parameters.filterTimestampEnd;
    Boolean filterIncludeDescendants = parameters.filterIncludeDescendants;
    Boolean filterIncludeConnectedAccounts = parameters.filterIncludeConnectedAccounts;
    Boolean filterIncludeBreakdown = parameters.filterIncludeBreakdown;
    String filterVersions = parameters.filterVersions;
    Integer pageLimit = parameters.pageLimit;
    String pageNextRecordId = parameters.pageNextRecordId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/hourly_usage";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timestamp][start]", filterTimestampStart));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[product_families]", filterProductFamilies));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timestamp][end]", filterTimestampEnd));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_descendants]", filterIncludeDescendants));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[include_connected_accounts]", filterIncludeConnectedAccounts));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_breakdown]", filterIncludeBreakdown));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[versions]", filterVersions));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[next_record_id]", pageNextRecordId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getHourlyUsage",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<HourlyUsageResponse>> result = new CompletableFuture<>();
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
        new GenericType<HourlyUsageResponse>() {});
  }

  /** Manage optional parameters to getMonthlyCostAttribution. */
  public static class GetMonthlyCostAttributionOptionalParameters {
    private OffsetDateTime endMonth;
    private SortDirection sortDirection;
    private String sortName;
    private String tagBreakdownKeys;
    private String nextRecordId;
    private Boolean includeDescendants;

    /**
     * Set endMonth.
     *
     * @param endMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
     *     for cost ending this month. (optional)
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters endMonth(OffsetDateTime endMonth) {
      this.endMonth = endMonth;
      return this;
    }

    /**
     * Set sortDirection.
     *
     * @param sortDirection The direction to sort by: <code>[desc, asc]</code>. (optional, default
     *     to "desc")
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters sortDirection(SortDirection sortDirection) {
      this.sortDirection = sortDirection;
      return this;
    }

    /**
     * Set sortName.
     *
     * @param sortName The billing dimension to sort by. Always sorted by total cost. Example:
     *     <code>infra_host</code>. (optional)
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters sortName(String sortName) {
      this.sortName = sortName;
      return this;
    }

    /**
     * Set tagBreakdownKeys.
     *
     * @param tagBreakdownKeys Comma separated list of tag keys used to group cost. If no value is
     *     provided the cost will not be broken down by tags. To see which tags are available, look
     *     for the value of <code>tag_config_source</code> in the API response. (optional)
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters tagBreakdownKeys(String tagBreakdownKeys) {
      this.tagBreakdownKeys = tagBreakdownKeys;
      return this;
    }

    /**
     * Set nextRecordId.
     *
     * @param nextRecordId List following results with a next_record_id provided in the previous
     *     query. (optional)
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters nextRecordId(String nextRecordId) {
      this.nextRecordId = nextRecordId;
      return this;
    }

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Include child org cost in the response. Defaults to <code>true
     *     </code>. (optional, default to true)
     * @return GetMonthlyCostAttributionOptionalParameters
     */
    public GetMonthlyCostAttributionOptionalParameters includeDescendants(
        Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }
  }

  /**
   * Get Monthly Cost Attribution.
   *
   * <p>See {@link #getMonthlyCostAttributionWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @return MonthlyCostAttributionResponse
   * @throws ApiException if fails to make API call
   */
  public MonthlyCostAttributionResponse getMonthlyCostAttribution(
      OffsetDateTime startMonth, String fields) throws ApiException {
    return getMonthlyCostAttributionWithHttpInfo(
            startMonth, fields, new GetMonthlyCostAttributionOptionalParameters())
        .getData();
  }

  /**
   * Get Monthly Cost Attribution.
   *
   * <p>See {@link #getMonthlyCostAttributionWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @return CompletableFuture&lt;MonthlyCostAttributionResponse&gt;
   */
  public CompletableFuture<MonthlyCostAttributionResponse> getMonthlyCostAttributionAsync(
      OffsetDateTime startMonth, String fields) {
    return getMonthlyCostAttributionWithHttpInfoAsync(
            startMonth, fields, new GetMonthlyCostAttributionOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get Monthly Cost Attribution.
   *
   * <p>See {@link #getMonthlyCostAttributionWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @param parameters Optional parameters for the request.
   * @return MonthlyCostAttributionResponse
   * @throws ApiException if fails to make API call
   */
  public MonthlyCostAttributionResponse getMonthlyCostAttribution(
      OffsetDateTime startMonth,
      String fields,
      GetMonthlyCostAttributionOptionalParameters parameters)
      throws ApiException {
    return getMonthlyCostAttributionWithHttpInfo(startMonth, fields, parameters).getData();
  }

  /**
   * Get Monthly Cost Attribution.
   *
   * <p>See {@link #getMonthlyCostAttributionWithHttpInfoAsync}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MonthlyCostAttributionResponse&gt;
   */
  public CompletableFuture<MonthlyCostAttributionResponse> getMonthlyCostAttributionAsync(
      OffsetDateTime startMonth,
      String fields,
      GetMonthlyCostAttributionOptionalParameters parameters) {
    return getMonthlyCostAttributionWithHttpInfoAsync(startMonth, fields, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get monthly cost attribution by tag across multi-org and single root-org accounts. Cost
   * Attribution data for a given month becomes available no later than the 19th of the following
   * month. This API endpoint is paginated. To make sure you receive all records, check if the value
   * of <code>next_record_id</code> is set in the response. If it is, make another request and pass
   * <code>next_record_id</code> as a parameter. Pseudo code example: <code>
   * response := GetMonthlyCostAttribution(start_month, end_month)
   * cursor := response.metadata.pagination.next_record_id
   * WHILE cursor != null BEGIN
   *   sleep(5 seconds)  # Avoid running into rate limit
   *   response := GetMonthlyCostAttribution(start_month, end_month, next_record_id=cursor)
   *   cursor := response.metadata.pagination.next_record_id
   * END</code>
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>. This endpoint is not available in the US2-FED site.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MonthlyCostAttributionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MonthlyCostAttributionResponse> getMonthlyCostAttributionWithHttpInfo(
      OffsetDateTime startMonth,
      String fields,
      GetMonthlyCostAttributionOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'startMonth' when calling getMonthlyCostAttribution");
    }

    // verify the required parameter 'fields' is set
    if (fields == null) {
      throw new ApiException(
          400, "Missing the required parameter 'fields' when calling getMonthlyCostAttribution");
    }
    OffsetDateTime endMonth = parameters.endMonth;
    SortDirection sortDirection = parameters.sortDirection;
    String sortName = parameters.sortName;
    String tagBreakdownKeys = parameters.tagBreakdownKeys;
    String nextRecordId = parameters.nextRecordId;
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath = "/api/v2/cost_by_tag/monthly_cost_attribution";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields", fields));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort_direction", sortDirection));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort_name", sortName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "tag_breakdown_keys", tagBreakdownKeys));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "next_record_id", nextRecordId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getMonthlyCostAttribution",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<MonthlyCostAttributionResponse>() {});
  }

  /**
   * Get Monthly Cost Attribution.
   *
   * <p>See {@link #getMonthlyCostAttributionWithHttpInfo}.
   *
   * @param startMonth Datetime in ISO-8601 format, UTC, precise to month: <code>[YYYY-MM]</code>
   *     for cost beginning in this month. (required)
   * @param fields Comma-separated list specifying cost types (e.g., <code>
   *     &lt;billing_dimension&gt;_on_demand_cost</code>, <code>
   *     &lt;billing_dimension&gt;_committed_cost</code>, <code>&lt;billing_dimension&gt;_total_cost
   *     </code>) and the proportions (<code>&lt;billing_dimension&gt;_percentage_in_org</code>,
   *     <code>&lt;billing_dimension&gt;_percentage_in_account</code>). Use <code>*</code> to
   *     retrieve all fields. Example: <code>
   *     infra_host_on_demand_cost,infra_host_percentage_in_account</code> To obtain the complete
   *     list of active billing dimensions that can be used to replace <code>
   *     &lt;billing_dimension&gt;</code> in the field names, make a request to the <a
   *     href="https://docs.datadoghq.com/api/latest/usage-metering/#get-active-billing-dimensions-for-cost-attribution">Get
   *     active billing dimensions API</a>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MonthlyCostAttributionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MonthlyCostAttributionResponse>>
      getMonthlyCostAttributionWithHttpInfoAsync(
          OffsetDateTime startMonth,
          String fields,
          GetMonthlyCostAttributionOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startMonth' is set
    if (startMonth == null) {
      CompletableFuture<ApiResponse<MonthlyCostAttributionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'startMonth' when calling"
                  + " getMonthlyCostAttribution"));
      return result;
    }

    // verify the required parameter 'fields' is set
    if (fields == null) {
      CompletableFuture<ApiResponse<MonthlyCostAttributionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'fields' when calling getMonthlyCostAttribution"));
      return result;
    }
    OffsetDateTime endMonth = parameters.endMonth;
    SortDirection sortDirection = parameters.sortDirection;
    String sortName = parameters.sortName;
    String tagBreakdownKeys = parameters.tagBreakdownKeys;
    String nextRecordId = parameters.nextRecordId;
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath = "/api/v2/cost_by_tag/monthly_cost_attribution";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_month", startMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields", fields));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_month", endMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort_direction", sortDirection));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort_name", sortName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "tag_breakdown_keys", tagBreakdownKeys));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "next_record_id", nextRecordId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getMonthlyCostAttribution",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MonthlyCostAttributionResponse>> result =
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
        new GenericType<MonthlyCostAttributionResponse>() {});
  }

  /**
   * Get your temporary grant request.
   *
   * <p>See {@link #getMyTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return TemporaryGrantRequestResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestResponse getMyTemporaryGrantRequest(UUID requestId)
      throws ApiException {
    return getMyTemporaryGrantRequestWithHttpInfo(requestId).getData();
  }

  /**
   * Get your temporary grant request.
   *
   * <p>See {@link #getMyTemporaryGrantRequestWithHttpInfoAsync}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;TemporaryGrantRequestResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestResponse> getMyTemporaryGrantRequestAsync(
      UUID requestId) {
    return getMyTemporaryGrantRequestWithHttpInfoAsync(requestId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Read an owned request, its decision, and its linked grant state. Requires an authenticated
   * human user. Service-account credentials are unsupported. Request status remains approved after
   * expiry, revocation, or replacement.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return ApiResponse&lt;TemporaryGrantRequestResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestResponse> getMyTemporaryGrantRequestWithHttpInfo(
      UUID requestId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getMyTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'requestId' when calling getMyTemporaryGrantRequest");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getMyTemporaryGrantRequest",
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /**
   * Get your temporary grant request.
   *
   * <p>See {@link #getMyTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>>
      getMyTemporaryGrantRequestWithHttpInfoAsync(UUID requestId) {
    // Check if unstable operation is enabled
    String operationId = "getMyTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'requestId' when calling"
                  + " getMyTemporaryGrantRequest"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getMyTemporaryGrantRequest",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /** Manage optional parameters to getProjectedCost. */
  public static class GetProjectedCostOptionalParameters {
    private String view;
    private Boolean includeConnectedAccounts;

    /**
     * Set view.
     *
     * @param view String to specify whether cost is broken down at a parent-org level or at the
     *     sub-org level. Available views are <code>summary</code> and <code>sub-org</code>.
     *     Defaults to <code>summary</code>. (optional)
     * @return GetProjectedCostOptionalParameters
     */
    public GetProjectedCostOptionalParameters view(String view) {
      this.view = view;
      return this;
    }

    /**
     * Set includeConnectedAccounts.
     *
     * @param includeConnectedAccounts Boolean to specify whether to include accounts connected to
     *     the current account as partner customers in the Datadog partner network program. Defaults
     *     to <code>false</code>. (optional, default to false)
     * @return GetProjectedCostOptionalParameters
     */
    public GetProjectedCostOptionalParameters includeConnectedAccounts(
        Boolean includeConnectedAccounts) {
      this.includeConnectedAccounts = includeConnectedAccounts;
      return this;
    }
  }

  /**
   * Get projected cost across your account.
   *
   * <p>See {@link #getProjectedCostWithHttpInfo}.
   *
   * @return ProjectedCostResponse
   * @throws ApiException if fails to make API call
   */
  public ProjectedCostResponse getProjectedCost() throws ApiException {
    return getProjectedCostWithHttpInfo(new GetProjectedCostOptionalParameters()).getData();
  }

  /**
   * Get projected cost across your account.
   *
   * <p>See {@link #getProjectedCostWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ProjectedCostResponse&gt;
   */
  public CompletableFuture<ProjectedCostResponse> getProjectedCostAsync() {
    return getProjectedCostWithHttpInfoAsync(new GetProjectedCostOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get projected cost across your account.
   *
   * <p>See {@link #getProjectedCostWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ProjectedCostResponse
   * @throws ApiException if fails to make API call
   */
  public ProjectedCostResponse getProjectedCost(GetProjectedCostOptionalParameters parameters)
      throws ApiException {
    return getProjectedCostWithHttpInfo(parameters).getData();
  }

  /**
   * Get projected cost across your account.
   *
   * <p>See {@link #getProjectedCostWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ProjectedCostResponse&gt;
   */
  public CompletableFuture<ProjectedCostResponse> getProjectedCostAsync(
      GetProjectedCostOptionalParameters parameters) {
    return getProjectedCostWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get projected cost across multi-org and single root-org accounts. Projected cost data is only
   * available for the current month and becomes available around the 12th of the month.
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ProjectedCostResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ProjectedCostResponse> getProjectedCostWithHttpInfo(
      GetProjectedCostOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String view = parameters.view;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/projected_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getProjectedCost",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<ProjectedCostResponse>() {});
  }

  /**
   * Get projected cost across your account.
   *
   * <p>See {@link #getProjectedCostWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ProjectedCostResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ProjectedCostResponse>> getProjectedCostWithHttpInfoAsync(
      GetProjectedCostOptionalParameters parameters) {
    Object localVarPostBody = null;
    String view = parameters.view;
    Boolean includeConnectedAccounts = parameters.includeConnectedAccounts;
    // create path and map variables
    String localVarPath = "/api/v2/usage/projected_cost";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "view", view));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_connected_accounts", includeConnectedAccounts));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getProjectedCost",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ProjectedCostResponse>> result = new CompletableFuture<>();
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
        new GenericType<ProjectedCostResponse>() {});
  }

  /** Manage optional parameters to getQuota. */
  public static class GetQuotaOptionalParameters {
    private Boolean includeDescendants;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Allow access to authorized descendant organizations in the same
     *     data center. When false, an identifier belonging to any other organization returns 403.
     *     Defaults to true for ID-based operations to preserve existing descendant access.
     *     (optional, default to true)
     * @return GetQuotaOptionalParameters
     */
    public GetQuotaOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }
  }

  /**
   * Get a usage quota.
   *
   * <p>See {@link #getQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @return UsageQuotaResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotaResponse getQuota(String quotaNamespace, String id) throws ApiException {
    return getQuotaWithHttpInfo(quotaNamespace, id, new GetQuotaOptionalParameters()).getData();
  }

  /**
   * Get a usage quota.
   *
   * <p>See {@link #getQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @return CompletableFuture&lt;UsageQuotaResponse&gt;
   */
  public CompletableFuture<UsageQuotaResponse> getQuotaAsync(String quotaNamespace, String id) {
    return getQuotaWithHttpInfoAsync(quotaNamespace, id, new GetQuotaOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a usage quota.
   *
   * <p>See {@link #getQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageQuotaResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotaResponse getQuota(
      String quotaNamespace, String id, GetQuotaOptionalParameters parameters) throws ApiException {
    return getQuotaWithHttpInfo(quotaNamespace, id, parameters).getData();
  }

  /**
   * Get a usage quota.
   *
   * <p>See {@link #getQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageQuotaResponse&gt;
   */
  public CompletableFuture<UsageQuotaResponse> getQuotaAsync(
      String quotaNamespace, String id, GetQuotaOptionalParameters parameters) {
    return getQuotaWithHttpInfoAsync(quotaNamespace, id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns a usage quota's current configuration by its opaque identifier. Scheduled limits are
   * returned separately until they take effect, after which they are returned as the current limit.
   *
   * <p>By default, you can retrieve quotas from your organization and authorized descendant
   * organizations in the same data center. Set <code>include_descendants=false</code> to restrict
   * access to your organization.
   *
   * <p>A quota remains readable after its associated user, role, or team is deleted. Requires
   * <code>billing_read</code> or <code>billing_edit</code>.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageQuotaResponse&gt;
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
  public ApiResponse<UsageQuotaResponse> getQuotaWithHttpInfo(
      String quotaNamespace, String id, GetQuotaOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling getQuota");
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getQuota");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getQuota",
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
        new GenericType<UsageQuotaResponse>() {});
  }

  /**
   * Get a usage quota.
   *
   * <p>See {@link #getQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageQuotaResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageQuotaResponse>> getQuotaWithHttpInfoAsync(
      String quotaNamespace, String id, GetQuotaOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'quotaNamespace' when calling getQuota"));
      return result;
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling getQuota"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getQuota",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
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
        new GenericType<UsageQuotaResponse>() {});
  }

  /**
   * Get an organization temporary grant request.
   *
   * <p>See {@link #getTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return TemporaryGrantRequestResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestResponse getTemporaryGrantRequest(UUID requestId)
      throws ApiException {
    return getTemporaryGrantRequestWithHttpInfo(requestId).getData();
  }

  /**
   * Get an organization temporary grant request.
   *
   * <p>See {@link #getTemporaryGrantRequestWithHttpInfoAsync}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;TemporaryGrantRequestResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestResponse> getTemporaryGrantRequestAsync(
      UUID requestId) {
    return getTemporaryGrantRequestWithHttpInfoAsync(requestId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Read an organization request, justification, decision, and linked grant state. Requires Billing
   * Edit. Requires an authenticated human user. Service-account credentials are unsupported.
   * Request status remains approved after expiry, revocation, or replacement.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return ApiResponse&lt;TemporaryGrantRequestResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestResponse> getTemporaryGrantRequestWithHttpInfo(
      UUID requestId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'requestId' when calling getTemporaryGrantRequest");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getTemporaryGrantRequest",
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /**
   * Get an organization temporary grant request.
   *
   * <p>See {@link #getTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>>
      getTemporaryGrantRequestWithHttpInfoAsync(UUID requestId) {
    // Check if unstable operation is enabled
    String operationId = "getTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'requestId' when calling getTemporaryGrantRequest"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getTemporaryGrantRequest",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /** Manage optional parameters to getUsageApplicationSecurityMonitoring. */
  public static class GetUsageApplicationSecurityMonitoringOptionalParameters {
    private OffsetDateTime endHr;

    /**
     * Set endHr.
     *
     * @param endHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
     *     for usage ending <strong>before</strong> this hour. (optional)
     * @return GetUsageApplicationSecurityMonitoringOptionalParameters
     */
    public GetUsageApplicationSecurityMonitoringOptionalParameters endHr(OffsetDateTime endHr) {
      this.endHr = endHr;
      return this;
    }
  }

  /**
   * Get hourly usage for application security.
   *
   * <p>See {@link #getUsageApplicationSecurityMonitoringWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return UsageApplicationSecurityMonitoringResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageApplicationSecurityMonitoringResponse getUsageApplicationSecurityMonitoring(
      OffsetDateTime startHr) throws ApiException {
    return getUsageApplicationSecurityMonitoringWithHttpInfo(
            startHr, new GetUsageApplicationSecurityMonitoringOptionalParameters())
        .getData();
  }

  /**
   * Get hourly usage for application security.
   *
   * <p>See {@link #getUsageApplicationSecurityMonitoringWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return CompletableFuture&lt;UsageApplicationSecurityMonitoringResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageApplicationSecurityMonitoringResponse>
      getUsageApplicationSecurityMonitoringAsync(OffsetDateTime startHr) {
    return getUsageApplicationSecurityMonitoringWithHttpInfoAsync(
            startHr, new GetUsageApplicationSecurityMonitoringOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for application security.
   *
   * <p>See {@link #getUsageApplicationSecurityMonitoringWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageApplicationSecurityMonitoringResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageApplicationSecurityMonitoringResponse getUsageApplicationSecurityMonitoring(
      OffsetDateTime startHr, GetUsageApplicationSecurityMonitoringOptionalParameters parameters)
      throws ApiException {
    return getUsageApplicationSecurityMonitoringWithHttpInfo(startHr, parameters).getData();
  }

  /**
   * Get hourly usage for application security.
   *
   * <p>See {@link #getUsageApplicationSecurityMonitoringWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageApplicationSecurityMonitoringResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageApplicationSecurityMonitoringResponse>
      getUsageApplicationSecurityMonitoringAsync(
          OffsetDateTime startHr,
          GetUsageApplicationSecurityMonitoringOptionalParameters parameters) {
    return getUsageApplicationSecurityMonitoringWithHttpInfoAsync(startHr, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for application security . <strong>Note:</strong> This endpoint has been
   * deprecated. Hourly usage data for all products is now available in the <a
   * href="https://docs.datadoghq.com/api/latest/usage-metering/#get-hourly-usage-by-product-family">Get
   * hourly usage by product family API</a>
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageApplicationSecurityMonitoringResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<UsageApplicationSecurityMonitoringResponse>
      getUsageApplicationSecurityMonitoringWithHttpInfo(
          OffsetDateTime startHr,
          GetUsageApplicationSecurityMonitoringOptionalParameters parameters)
          throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'startHr' when calling"
              + " getUsageApplicationSecurityMonitoring");
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/application_security";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageApplicationSecurityMonitoring",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UsageApplicationSecurityMonitoringResponse>() {});
  }

  /**
   * Get hourly usage for application security.
   *
   * <p>See {@link #getUsageApplicationSecurityMonitoringWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageApplicationSecurityMonitoringResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<UsageApplicationSecurityMonitoringResponse>>
      getUsageApplicationSecurityMonitoringWithHttpInfoAsync(
          OffsetDateTime startHr,
          GetUsageApplicationSecurityMonitoringOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      CompletableFuture<ApiResponse<UsageApplicationSecurityMonitoringResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'startHr' when calling"
                  + " getUsageApplicationSecurityMonitoring"));
      return result;
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/application_security";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageApplicationSecurityMonitoring",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageApplicationSecurityMonitoringResponse>> result =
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
        new GenericType<UsageApplicationSecurityMonitoringResponse>() {});
  }

  /**
   * Get usage attribution types.
   *
   * <p>See {@link #getUsageAttributionTypesWithHttpInfo}.
   *
   * @return UsageAttributionTypesResponse
   * @throws ApiException if fails to make API call
   */
  public UsageAttributionTypesResponse getUsageAttributionTypes() throws ApiException {
    return getUsageAttributionTypesWithHttpInfo().getData();
  }

  /**
   * Get usage attribution types.
   *
   * <p>See {@link #getUsageAttributionTypesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;UsageAttributionTypesResponse&gt;
   */
  public CompletableFuture<UsageAttributionTypesResponse> getUsageAttributionTypesAsync() {
    return getUsageAttributionTypesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get usage attribution types.
   *
   * @return ApiResponse&lt;UsageAttributionTypesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UsageAttributionTypesResponse> getUsageAttributionTypesWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/usage/usage-attribution-types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageAttributionTypes",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UsageAttributionTypesResponse>() {});
  }

  /**
   * Get usage attribution types.
   *
   * <p>See {@link #getUsageAttributionTypesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;UsageAttributionTypesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageAttributionTypesResponse>>
      getUsageAttributionTypesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/usage/usage-attribution-types";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageAttributionTypes",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageAttributionTypesResponse>> result =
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
        new GenericType<UsageAttributionTypesResponse>() {});
  }

  /** Manage optional parameters to getUsageLambdaTracedInvocations. */
  public static class GetUsageLambdaTracedInvocationsOptionalParameters {
    private OffsetDateTime endHr;

    /**
     * Set endHr.
     *
     * @param endHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
     *     for usage ending <strong>before</strong> this hour. (optional)
     * @return GetUsageLambdaTracedInvocationsOptionalParameters
     */
    public GetUsageLambdaTracedInvocationsOptionalParameters endHr(OffsetDateTime endHr) {
      this.endHr = endHr;
      return this;
    }
  }

  /**
   * Get hourly usage for Lambda traced invocations.
   *
   * <p>See {@link #getUsageLambdaTracedInvocationsWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return UsageLambdaTracedInvocationsResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageLambdaTracedInvocationsResponse getUsageLambdaTracedInvocations(
      OffsetDateTime startHr) throws ApiException {
    return getUsageLambdaTracedInvocationsWithHttpInfo(
            startHr, new GetUsageLambdaTracedInvocationsOptionalParameters())
        .getData();
  }

  /**
   * Get hourly usage for Lambda traced invocations.
   *
   * <p>See {@link #getUsageLambdaTracedInvocationsWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return CompletableFuture&lt;UsageLambdaTracedInvocationsResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageLambdaTracedInvocationsResponse>
      getUsageLambdaTracedInvocationsAsync(OffsetDateTime startHr) {
    return getUsageLambdaTracedInvocationsWithHttpInfoAsync(
            startHr, new GetUsageLambdaTracedInvocationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for Lambda traced invocations.
   *
   * <p>See {@link #getUsageLambdaTracedInvocationsWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageLambdaTracedInvocationsResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageLambdaTracedInvocationsResponse getUsageLambdaTracedInvocations(
      OffsetDateTime startHr, GetUsageLambdaTracedInvocationsOptionalParameters parameters)
      throws ApiException {
    return getUsageLambdaTracedInvocationsWithHttpInfo(startHr, parameters).getData();
  }

  /**
   * Get hourly usage for Lambda traced invocations.
   *
   * <p>See {@link #getUsageLambdaTracedInvocationsWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageLambdaTracedInvocationsResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageLambdaTracedInvocationsResponse>
      getUsageLambdaTracedInvocationsAsync(
          OffsetDateTime startHr, GetUsageLambdaTracedInvocationsOptionalParameters parameters) {
    return getUsageLambdaTracedInvocationsWithHttpInfoAsync(startHr, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for Lambda traced invocations. <strong>Note:</strong> This endpoint has been
   * deprecated.. Hourly usage data for all products is now available in the <a
   * href="https://docs.datadoghq.com/api/latest/usage-metering/#get-hourly-usage-by-product-family">Get
   * hourly usage by product family API</a>
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageLambdaTracedInvocationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<UsageLambdaTracedInvocationsResponse>
      getUsageLambdaTracedInvocationsWithHttpInfo(
          OffsetDateTime startHr, GetUsageLambdaTracedInvocationsOptionalParameters parameters)
          throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'startHr' when calling getUsageLambdaTracedInvocations");
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/lambda_traced_invocations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageLambdaTracedInvocations",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UsageLambdaTracedInvocationsResponse>() {});
  }

  /**
   * Get hourly usage for Lambda traced invocations.
   *
   * <p>See {@link #getUsageLambdaTracedInvocationsWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageLambdaTracedInvocationsResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<UsageLambdaTracedInvocationsResponse>>
      getUsageLambdaTracedInvocationsWithHttpInfoAsync(
          OffsetDateTime startHr, GetUsageLambdaTracedInvocationsOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      CompletableFuture<ApiResponse<UsageLambdaTracedInvocationsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'startHr' when calling"
                  + " getUsageLambdaTracedInvocations"));
      return result;
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/lambda_traced_invocations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageLambdaTracedInvocations",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageLambdaTracedInvocationsResponse>> result =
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
        new GenericType<UsageLambdaTracedInvocationsResponse>() {});
  }

  /** Manage optional parameters to getUsageMonthlyResources. */
  public static class GetUsageMonthlyResourcesOptionalParameters {
    private Boolean filterIncludeDescendants;
    private Long pageLimit;
    private String pageNextRecordId;

    /**
     * Set filterIncludeDescendants.
     *
     * @param filterIncludeDescendants Include usage for descendant organizations of the
     *     authenticated organization. (optional, default to false)
     * @return GetUsageMonthlyResourcesOptionalParameters
     */
    public GetUsageMonthlyResourcesOptionalParameters filterIncludeDescendants(
        Boolean filterIncludeDescendants) {
      this.filterIncludeDescendants = filterIncludeDescendants;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of resource records per paginated response. Must be a
     *     positive integer. Values above 100,000 are capped at 100,000. Ignored for billable
     *     queries using 99th-percentile billing, which return the complete result in one response.
     *     (optional, default to 100000)
     * @return GetUsageMonthlyResourcesOptionalParameters
     */
    public GetUsageMonthlyResourcesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageNextRecordId.
     *
     * @param pageNextRecordId Opaque cursor from <code>meta.pagination.next_record_id</code> in the
     *     previous response. Omit for the first request. Ignored for billable queries using
     *     99th-percentile billing, which always return the complete result. (optional)
     * @return GetUsageMonthlyResourcesOptionalParameters
     */
    public GetUsageMonthlyResourcesOptionalParameters pageNextRecordId(String pageNextRecordId) {
      this.pageNextRecordId = pageNextRecordId;
      return this;
    }
  }

  /**
   * Get monthly usage by resource.
   *
   * <p>See {@link #getUsageMonthlyResourcesWithHttpInfo}.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @return MonthlyResourcesResponse
   * @throws ApiException if fails to make API call
   */
  public MonthlyResourcesResponse getUsageMonthlyResources(
      String filterBillingDimension, String filterMonth, MonthlyResourcesView filterView)
      throws ApiException {
    return getUsageMonthlyResourcesWithHttpInfo(
            filterBillingDimension,
            filterMonth,
            filterView,
            new GetUsageMonthlyResourcesOptionalParameters())
        .getData();
  }

  /**
   * Get monthly usage by resource.
   *
   * <p>See {@link #getUsageMonthlyResourcesWithHttpInfoAsync}.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @return CompletableFuture&lt;MonthlyResourcesResponse&gt;
   */
  public CompletableFuture<MonthlyResourcesResponse> getUsageMonthlyResourcesAsync(
      String filterBillingDimension, String filterMonth, MonthlyResourcesView filterView) {
    return getUsageMonthlyResourcesWithHttpInfoAsync(
            filterBillingDimension,
            filterMonth,
            filterView,
            new GetUsageMonthlyResourcesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get monthly usage by resource.
   *
   * <p>See {@link #getUsageMonthlyResourcesWithHttpInfo}.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @param parameters Optional parameters for the request.
   * @return MonthlyResourcesResponse
   * @throws ApiException if fails to make API call
   */
  public MonthlyResourcesResponse getUsageMonthlyResources(
      String filterBillingDimension,
      String filterMonth,
      MonthlyResourcesView filterView,
      GetUsageMonthlyResourcesOptionalParameters parameters)
      throws ApiException {
    return getUsageMonthlyResourcesWithHttpInfo(
            filterBillingDimension, filterMonth, filterView, parameters)
        .getData();
  }

  /**
   * Get monthly usage by resource.
   *
   * <p>See {@link #getUsageMonthlyResourcesWithHttpInfoAsync}.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MonthlyResourcesResponse&gt;
   */
  public CompletableFuture<MonthlyResourcesResponse> getUsageMonthlyResourcesAsync(
      String filterBillingDimension,
      String filterMonth,
      MonthlyResourcesView filterView,
      GetUsageMonthlyResourcesOptionalParameters parameters) {
    return getUsageMonthlyResourcesWithHttpInfoAsync(
            filterBillingDimension, filterMonth, filterView, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get resource-level usage for a billing dimension and month, using the same data as the resource
   * breakdown in Plan &amp; Usage. Supports all host and non-host resource types available in that
   * breakdown. Availability depends on the billing dimension and the organization's usage data.
   *
   * <p>Results are scoped to the authenticated organization. Set <code>filter[include_descendants]
   * </code> to <code>true</code> to also return usage from its descendant organizations in all
   * regions.
   *
   * <p>Set <code>filter[view]</code> to <code>billable</code> to return resources that contribute
   * to billable usage. For dimensions billed at the 99th percentile, this view returns resources at
   * the selected billing hour. For sum-based dimensions, it returns monthly resource usage. Set
   * <code>filter[view]</code> to <code>all</code> to return the full monthly resource breakdown.
   * Requests for unsupported billing dimensions, or dimensions configured with an unsupported
   * billing aggregation method, return a <code>400 Bad Request</code> error.
   *
   * <p>To get the next page of results, pass the <code>meta.pagination.next_record_id</code> value
   * from the previous response as <code>page[next_record_id]</code>, and keep all filters
   * unchanged. A null cursor indicates the last page. Paginated responses contain at most <code>
   * page[limit]</code> resource records, including queries across descendant organizations.
   *
   * <p>Exception: for any billing dimension billed at the 99th percentile, <code>
   * filter[view]=billable</code> returns the complete resource breakdown in one response, including
   * requested descendants. Eligibility depends on the organization's billing configuration for the
   * requested dimension and month, not on the product name. For these queries, <code>page[limit]
   * </code> and <code>page[next_record_id]</code> are ignored, and <code>
   * meta.pagination.next_record_id</code> is null. Sum-based usage and <code>filter[view]=all
   * </code> remain paginated.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MonthlyResourcesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MonthlyResourcesResponse> getUsageMonthlyResourcesWithHttpInfo(
      String filterBillingDimension,
      String filterMonth,
      MonthlyResourcesView filterView,
      GetUsageMonthlyResourcesOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'filterBillingDimension' is set
    if (filterBillingDimension == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterBillingDimension' when calling"
              + " getUsageMonthlyResources");
    }

    // verify the required parameter 'filterMonth' is set
    if (filterMonth == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterMonth' when calling getUsageMonthlyResources");
    }

    // verify the required parameter 'filterView' is set
    if (filterView == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterView' when calling getUsageMonthlyResources");
    }
    Boolean filterIncludeDescendants = parameters.filterIncludeDescendants;
    Long pageLimit = parameters.pageLimit;
    String pageNextRecordId = parameters.pageNextRecordId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/monthly_resources";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[billing_dimension]", filterBillingDimension));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[month]", filterMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[view]", filterView));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_descendants]", filterIncludeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[next_record_id]", pageNextRecordId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageMonthlyResources",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<MonthlyResourcesResponse>() {});
  }

  /**
   * Get monthly usage by resource.
   *
   * <p>See {@link #getUsageMonthlyResourcesWithHttpInfo}.
   *
   * @param filterBillingDimension Billing dimension to retrieve, such as <code>infra_host</code>,
   *     <code>indexed_points</code>, or <code>logs_indexed_30day</code>. (required)
   * @param filterMonth Month of usage to retrieve in <code>YYYY-MM</code> format. (required)
   * @param filterView Set to <code>billable</code> to return resources that contribute to billable
   *     usage, or <code>all</code> to return the full monthly resource breakdown. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MonthlyResourcesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MonthlyResourcesResponse>>
      getUsageMonthlyResourcesWithHttpInfoAsync(
          String filterBillingDimension,
          String filterMonth,
          MonthlyResourcesView filterView,
          GetUsageMonthlyResourcesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'filterBillingDimension' is set
    if (filterBillingDimension == null) {
      CompletableFuture<ApiResponse<MonthlyResourcesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterBillingDimension' when calling"
                  + " getUsageMonthlyResources"));
      return result;
    }

    // verify the required parameter 'filterMonth' is set
    if (filterMonth == null) {
      CompletableFuture<ApiResponse<MonthlyResourcesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterMonth' when calling"
                  + " getUsageMonthlyResources"));
      return result;
    }

    // verify the required parameter 'filterView' is set
    if (filterView == null) {
      CompletableFuture<ApiResponse<MonthlyResourcesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterView' when calling getUsageMonthlyResources"));
      return result;
    }
    Boolean filterIncludeDescendants = parameters.filterIncludeDescendants;
    Long pageLimit = parameters.pageLimit;
    String pageNextRecordId = parameters.pageNextRecordId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/monthly_resources";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[billing_dimension]", filterBillingDimension));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[month]", filterMonth));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[view]", filterView));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_descendants]", filterIncludeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[next_record_id]", pageNextRecordId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageMonthlyResources",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MonthlyResourcesResponse>> result = new CompletableFuture<>();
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
        new GenericType<MonthlyResourcesResponse>() {});
  }

  /** Manage optional parameters to getUsageObservabilityPipelines. */
  public static class GetUsageObservabilityPipelinesOptionalParameters {
    private OffsetDateTime endHr;

    /**
     * Set endHr.
     *
     * @param endHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
     *     for usage ending <strong>before</strong> this hour. (optional)
     * @return GetUsageObservabilityPipelinesOptionalParameters
     */
    public GetUsageObservabilityPipelinesOptionalParameters endHr(OffsetDateTime endHr) {
      this.endHr = endHr;
      return this;
    }
  }

  /**
   * Get hourly usage for observability pipelines.
   *
   * <p>See {@link #getUsageObservabilityPipelinesWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return UsageObservabilityPipelinesResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageObservabilityPipelinesResponse getUsageObservabilityPipelines(OffsetDateTime startHr)
      throws ApiException {
    return getUsageObservabilityPipelinesWithHttpInfo(
            startHr, new GetUsageObservabilityPipelinesOptionalParameters())
        .getData();
  }

  /**
   * Get hourly usage for observability pipelines.
   *
   * <p>See {@link #getUsageObservabilityPipelinesWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @return CompletableFuture&lt;UsageObservabilityPipelinesResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageObservabilityPipelinesResponse> getUsageObservabilityPipelinesAsync(
      OffsetDateTime startHr) {
    return getUsageObservabilityPipelinesWithHttpInfoAsync(
            startHr, new GetUsageObservabilityPipelinesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for observability pipelines.
   *
   * <p>See {@link #getUsageObservabilityPipelinesWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageObservabilityPipelinesResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public UsageObservabilityPipelinesResponse getUsageObservabilityPipelines(
      OffsetDateTime startHr, GetUsageObservabilityPipelinesOptionalParameters parameters)
      throws ApiException {
    return getUsageObservabilityPipelinesWithHttpInfo(startHr, parameters).getData();
  }

  /**
   * Get hourly usage for observability pipelines.
   *
   * <p>See {@link #getUsageObservabilityPipelinesWithHttpInfoAsync}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageObservabilityPipelinesResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<UsageObservabilityPipelinesResponse> getUsageObservabilityPipelinesAsync(
      OffsetDateTime startHr, GetUsageObservabilityPipelinesOptionalParameters parameters) {
    return getUsageObservabilityPipelinesWithHttpInfoAsync(startHr, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get hourly usage for observability pipelines. <strong>Note:</strong> This endpoint has been
   * deprecated. Hourly usage data for all products is now available in the <a
   * href="https://docs.datadoghq.com/api/latest/usage-metering/#get-hourly-usage-by-product-family">Get
   * hourly usage by product family API</a>
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageObservabilityPipelinesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<UsageObservabilityPipelinesResponse>
      getUsageObservabilityPipelinesWithHttpInfo(
          OffsetDateTime startHr, GetUsageObservabilityPipelinesOptionalParameters parameters)
          throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'startHr' when calling getUsageObservabilityPipelines");
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/observability_pipelines";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageObservabilityPipelines",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UsageObservabilityPipelinesResponse>() {});
  }

  /**
   * Get hourly usage for observability pipelines.
   *
   * <p>See {@link #getUsageObservabilityPipelinesWithHttpInfo}.
   *
   * @param startHr Datetime in ISO-8601 format, UTC, precise to hour: <code>[YYYY-MM-DDThh]</code>
   *     for usage beginning at this hour. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageObservabilityPipelinesResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<UsageObservabilityPipelinesResponse>>
      getUsageObservabilityPipelinesWithHttpInfoAsync(
          OffsetDateTime startHr, GetUsageObservabilityPipelinesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'startHr' is set
    if (startHr == null) {
      CompletableFuture<ApiResponse<UsageObservabilityPipelinesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'startHr' when calling"
                  + " getUsageObservabilityPipelines"));
      return result;
    }
    OffsetDateTime endHr = parameters.endHr;
    // create path and map variables
    String localVarPath = "/api/v2/usage/observability_pipelines";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_hr", startHr));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_hr", endHr));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageObservabilityPipelines",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageObservabilityPipelinesResponse>> result =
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
        new GenericType<UsageObservabilityPipelinesResponse>() {});
  }

  /**
   * Get available fields for usage summary.
   *
   * <p>See {@link #getUsageSummaryAvailableFieldsWithHttpInfo}.
   *
   * @return UsageSummaryAvailableFieldsResponse
   * @throws ApiException if fails to make API call
   */
  public UsageSummaryAvailableFieldsResponse getUsageSummaryAvailableFields() throws ApiException {
    return getUsageSummaryAvailableFieldsWithHttpInfo().getData();
  }

  /**
   * Get available fields for usage summary.
   *
   * <p>See {@link #getUsageSummaryAvailableFieldsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;UsageSummaryAvailableFieldsResponse&gt;
   */
  public CompletableFuture<UsageSummaryAvailableFieldsResponse>
      getUsageSummaryAvailableFieldsAsync() {
    return getUsageSummaryAvailableFieldsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the field names returned by <code>GET /api/v1/usage/summary</code> at each of its three
   * response levels. Each list contains every key the data endpoint emits—both typed fields
   * declared in the OpenAPI spec and untyped keys exposed through <code>additionalProperties</code>
   * (the latter used for billing dimensions and usage types added after the v1 schema freeze).
   *
   * <p>This endpoint is only accessible for <a
   * href="https://docs.datadoghq.com/account_management/multi_organization/">parent-level
   * organizations</a>.
   *
   * <p>Go example:
   *
   * <p>```go fields, _, err := api.GetUsageSummaryAvailableFields(ctx) attr :=
   * fields.Data.GetAttributes()
   *
   * <p>// resp is the *UsageSummaryResponse returned by api.GetUsageSummary(ctx, ...) // Layer 1:
   * UsageSummaryResponse for _, key := range attr.GetResponseFields() { if val, ok :=
   * resp.AdditionalProperties[key]; ok { fmt.Println(key, val.(json.Number)) } } // Layer 2:
   * UsageSummaryDate (per month) for _, date := range resp.GetUsage() { for _, key := range
   * attr.GetDateFields() { if val, ok := date.AdditionalProperties[key]; ok { fmt.Println(key,
   * val.(json.Number)) } } // Layer 3: UsageSummaryDateOrg (per org per month) for _, org := range
   * date.GetOrgs() { for _, key := range attr.GetDateOrgFields() { if val, ok :=
   * org.AdditionalProperties[key]; ok { fmt.Println(key, val.(json.Number)) } } } } ```
   *
   * @return ApiResponse&lt;UsageSummaryAvailableFieldsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden - User is not authorized. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UsageSummaryAvailableFieldsResponse>
      getUsageSummaryAvailableFieldsWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/usage/summary/available_fields";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.getUsageSummaryAvailableFields",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json;datetime-format=rfc3339"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UsageSummaryAvailableFieldsResponse>() {});
  }

  /**
   * Get available fields for usage summary.
   *
   * <p>See {@link #getUsageSummaryAvailableFieldsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;UsageSummaryAvailableFieldsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageSummaryAvailableFieldsResponse>>
      getUsageSummaryAvailableFieldsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/usage/summary/available_fields";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.getUsageSummaryAvailableFields",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json;datetime-format=rfc3339"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageSummaryAvailableFieldsResponse>> result =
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
        new GenericType<UsageSummaryAvailableFieldsResponse>() {});
  }

  /** Manage optional parameters to listMyTemporaryGrantRequests. */
  public static class ListMyTemporaryGrantRequestsOptionalParameters {
    private TemporaryGrantRequestStatus filterStatus;
    private Long pageLimit;
    private UUID pageCursor;

    /**
     * Set filterStatus.
     *
     * @param filterStatus Optional status. Defaults to all statuses. (optional)
     * @return ListMyTemporaryGrantRequestsOptionalParameters
     */
    public ListMyTemporaryGrantRequestsOptionalParameters filterStatus(
        TemporaryGrantRequestStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Page size, from 1 to 100. (optional, default to 50)
     * @return ListMyTemporaryGrantRequestsOptionalParameters
     */
    public ListMyTemporaryGrantRequestsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor UUID cursor from meta.page.next_cursor. (optional)
     * @return ListMyTemporaryGrantRequestsOptionalParameters
     */
    public ListMyTemporaryGrantRequestsOptionalParameters pageCursor(UUID pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return TemporaryGrantRequestListResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestListResponse listMyTemporaryGrantRequests() throws ApiException {
    return listMyTemporaryGrantRequestsWithHttpInfo(
            new ListMyTemporaryGrantRequestsOptionalParameters())
        .getData();
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TemporaryGrantRequestListResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestListResponse> listMyTemporaryGrantRequestsAsync() {
    return listMyTemporaryGrantRequestsWithHttpInfoAsync(
            new ListMyTemporaryGrantRequestsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TemporaryGrantRequestListResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestListResponse listMyTemporaryGrantRequests(
      ListMyTemporaryGrantRequestsOptionalParameters parameters) throws ApiException {
    return listMyTemporaryGrantRequestsWithHttpInfo(parameters).getData();
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TemporaryGrantRequestListResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestListResponse> listMyTemporaryGrantRequestsAsync(
      ListMyTemporaryGrantRequestsOptionalParameters parameters) {
    return listMyTemporaryGrantRequestsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;TemporaryGrantRequestData&gt;
   */
  public PaginationIterable<TemporaryGrantRequestData>
      listMyTemporaryGrantRequestsWithPagination() {
    ListMyTemporaryGrantRequestsOptionalParameters parameters =
        new ListMyTemporaryGrantRequestsOptionalParameters();
    return listMyTemporaryGrantRequestsWithPagination(parameters);
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return TemporaryGrantRequestListResponse
   */
  public PaginationIterable<TemporaryGrantRequestData> listMyTemporaryGrantRequestsWithPagination(
      ListMyTemporaryGrantRequestsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageLimit == null) {
      limit = 50l;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listMyTemporaryGrantRequests",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            true,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * List the authenticated user's own requests, including decided requests. Other users' requests
   * are never included. Requires an authenticated human user. Service-account credentials aren't
   * supported. Request status remains approved after the grant's expiry, revocation, or
   * replacement.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TemporaryGrantRequestListResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestListResponse> listMyTemporaryGrantRequestsWithHttpInfo(
      ListMyTemporaryGrantRequestsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listMyTemporaryGrantRequests";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    TemporaryGrantRequestStatus filterStatus = parameters.filterStatus;
    Long pageLimit = parameters.pageLimit;
    UUID pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/usage/temporary-grant-requests";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.listMyTemporaryGrantRequests",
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
        new GenericType<TemporaryGrantRequestListResponse>() {});
  }

  /**
   * List your temporary grant requests.
   *
   * <p>See {@link #listMyTemporaryGrantRequestsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>>
      listMyTemporaryGrantRequestsWithHttpInfoAsync(
          ListMyTemporaryGrantRequestsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listMyTemporaryGrantRequests";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    TemporaryGrantRequestStatus filterStatus = parameters.filterStatus;
    Long pageLimit = parameters.pageLimit;
    UUID pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/usage/temporary-grant-requests";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.listMyTemporaryGrantRequests",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>> result =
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
        new GenericType<TemporaryGrantRequestListResponse>() {});
  }

  /** Manage optional parameters to listQuotas. */
  public static class ListQuotasOptionalParameters {
    private Boolean includeDescendants;
    private String pageCursor;
    private Long pageLimit;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Whether to include quotas configured on descendant organizations in
     *     the caller's organization hierarchy. Only descendants in the same data center are
     *     supported. (optional, default to false)
     * @return ListQuotasOptionalParameters
     */
    public ListQuotasOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor An opaque cursor from a previous response's <code>meta.page.next_cursor
     *     </code> used to retrieve the next page. (optional)
     * @return ListQuotasOptionalParameters
     */
    public ListQuotasOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit The number of usage quotas to return per page. (optional, default to 100)
     * @return ListQuotasOptionalParameters
     */
    public ListQuotasOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @return UsageQuotasListResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotasListResponse listQuotas(String quotaNamespace) throws ApiException {
    return listQuotasWithHttpInfo(quotaNamespace, new ListQuotasOptionalParameters()).getData();
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @return CompletableFuture&lt;UsageQuotasListResponse&gt;
   */
  public CompletableFuture<UsageQuotasListResponse> listQuotasAsync(String quotaNamespace) {
    return listQuotasWithHttpInfoAsync(quotaNamespace, new ListQuotasOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return UsageQuotasListResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotasListResponse listQuotas(
      String quotaNamespace, ListQuotasOptionalParameters parameters) throws ApiException {
    return listQuotasWithHttpInfo(quotaNamespace, parameters).getData();
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageQuotasListResponse&gt;
   */
  public CompletableFuture<UsageQuotasListResponse> listQuotasAsync(
      String quotaNamespace, ListQuotasOptionalParameters parameters) {
    return listQuotasWithHttpInfoAsync(quotaNamespace, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @return PaginationIterable&lt;UsageQuotaResponseData&gt;
   */
  public PaginationIterable<UsageQuotaResponseData> listQuotasWithPagination(
      String quotaNamespace) {
    ListQuotasOptionalParameters parameters = new ListQuotasOptionalParameters();
    return listQuotasWithPagination(quotaNamespace, parameters);
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @return UsageQuotasListResponse
   */
  public PaginationIterable<UsageQuotaResponseData> listQuotasWithPagination(
      String quotaNamespace, ListQuotasOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageLimit == null) {
      limit = 100l;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("quotaNamespace", quotaNamespace);
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listQuotas",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            true,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Lists usage quotas for the caller's organization in a quota namespace. You can optionally
   * include descendant organizations in the same data center as the caller. Requires the <code>
   * billing_read</code> or <code>billing_edit</code> permission.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageQuotasListResponse&gt;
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
  public ApiResponse<UsageQuotasListResponse> listQuotasWithHttpInfo(
      String quotaNamespace, ListQuotasOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listQuotas";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling listQuotas");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    String pageCursor = parameters.pageCursor;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.listQuotas",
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
        new GenericType<UsageQuotasListResponse>() {});
  }

  /**
   * List usage quotas.
   *
   * <p>See {@link #listQuotasWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageQuotasListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageQuotasListResponse>> listQuotasWithHttpInfoAsync(
      String quotaNamespace, ListQuotasOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listQuotas";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<UsageQuotasListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<UsageQuotasListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'quotaNamespace' when calling listQuotas"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    String pageCursor = parameters.pageCursor;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.listQuotas",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageQuotasListResponse>> result = new CompletableFuture<>();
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
        new GenericType<UsageQuotasListResponse>() {});
  }

  /** Manage optional parameters to listTemporaryGrantRequests. */
  public static class ListTemporaryGrantRequestsOptionalParameters {
    private TemporaryGrantRequestStatus filterStatus;
    private Long pageLimit;
    private UUID pageCursor;
    private UUID filterRequestedByUserId;

    /**
     * Set filterStatus.
     *
     * @param filterStatus Optional status. Defaults to all statuses. (optional)
     * @return ListTemporaryGrantRequestsOptionalParameters
     */
    public ListTemporaryGrantRequestsOptionalParameters filterStatus(
        TemporaryGrantRequestStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Page size, from 1 to 100. (optional, default to 50)
     * @return ListTemporaryGrantRequestsOptionalParameters
     */
    public ListTemporaryGrantRequestsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor UUID cursor from meta.page.next_cursor. (optional)
     * @return ListTemporaryGrantRequestsOptionalParameters
     */
    public ListTemporaryGrantRequestsOptionalParameters pageCursor(UUID pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set filterRequestedByUserId.
     *
     * @param filterRequestedByUserId Filter by requester UUID within the authenticated
     *     organization. (optional)
     * @return ListTemporaryGrantRequestsOptionalParameters
     */
    public ListTemporaryGrantRequestsOptionalParameters filterRequestedByUserId(
        UUID filterRequestedByUserId) {
      this.filterRequestedByUserId = filterRequestedByUserId;
      return this;
    }
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return TemporaryGrantRequestListResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestListResponse listTemporaryGrantRequests() throws ApiException {
    return listTemporaryGrantRequestsWithHttpInfo(
            new ListTemporaryGrantRequestsOptionalParameters())
        .getData();
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TemporaryGrantRequestListResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestListResponse> listTemporaryGrantRequestsAsync() {
    return listTemporaryGrantRequestsWithHttpInfoAsync(
            new ListTemporaryGrantRequestsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TemporaryGrantRequestListResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestListResponse listTemporaryGrantRequests(
      ListTemporaryGrantRequestsOptionalParameters parameters) throws ApiException {
    return listTemporaryGrantRequestsWithHttpInfo(parameters).getData();
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TemporaryGrantRequestListResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestListResponse> listTemporaryGrantRequestsAsync(
      ListTemporaryGrantRequestsOptionalParameters parameters) {
    return listTemporaryGrantRequestsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;TemporaryGrantRequestData&gt;
   */
  public PaginationIterable<TemporaryGrantRequestData> listTemporaryGrantRequestsWithPagination() {
    ListTemporaryGrantRequestsOptionalParameters parameters =
        new ListTemporaryGrantRequestsOptionalParameters();
    return listTemporaryGrantRequestsWithPagination(parameters);
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfo}.
   *
   * @return TemporaryGrantRequestListResponse
   */
  public PaginationIterable<TemporaryGrantRequestData> listTemporaryGrantRequestsWithPagination(
      ListTemporaryGrantRequestsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageLimit == null) {
      limit = 50l;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listTemporaryGrantRequests",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            true,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * List all request statuses within the authenticated organization. Filter by pending status for
   * the review queue. Requires Billing Edit, including for reads. Requires an authenticated human
   * user. Service-account credentials are unsupported. Request status remains approved after
   * expiry, revocation, or replacement.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TemporaryGrantRequestListResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestListResponse> listTemporaryGrantRequestsWithHttpInfo(
      ListTemporaryGrantRequestsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listTemporaryGrantRequests";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    TemporaryGrantRequestStatus filterStatus = parameters.filterStatus;
    Long pageLimit = parameters.pageLimit;
    UUID pageCursor = parameters.pageCursor;
    UUID filterRequestedByUserId = parameters.filterRequestedByUserId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/admin/temporary-grant-requests";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[requested_by_user_id]", filterRequestedByUserId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.listTemporaryGrantRequests",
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
        new GenericType<TemporaryGrantRequestListResponse>() {});
  }

  /**
   * List organization temporary grant requests.
   *
   * <p>See {@link #listTemporaryGrantRequestsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>>
      listTemporaryGrantRequestsWithHttpInfoAsync(
          ListTemporaryGrantRequestsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listTemporaryGrantRequests";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    TemporaryGrantRequestStatus filterStatus = parameters.filterStatus;
    Long pageLimit = parameters.pageLimit;
    UUID pageCursor = parameters.pageCursor;
    UUID filterRequestedByUserId = parameters.filterRequestedByUserId;
    // create path and map variables
    String localVarPath = "/api/v2/usage/admin/temporary-grant-requests";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[requested_by_user_id]", filterRequestedByUserId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.listTemporaryGrantRequests",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestListResponse>> result =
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
        new GenericType<TemporaryGrantRequestListResponse>() {});
  }

  /** Manage optional parameters to updateQuota. */
  public static class UpdateQuotaOptionalParameters {
    private Boolean includeDescendants;

    /**
     * Set includeDescendants.
     *
     * @param includeDescendants Allow access to authorized descendant organizations in the same
     *     data center. When false, an identifier belonging to any other organization returns 403.
     *     Defaults to true for ID-based operations to preserve existing descendant access.
     *     (optional, default to true)
     * @return UpdateQuotaOptionalParameters
     */
    public UpdateQuotaOptionalParameters includeDescendants(Boolean includeDescendants) {
      this.includeDescendants = includeDescendants;
      return this;
    }
  }

  /**
   * Update a usage quota.
   *
   * <p>See {@link #updateQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @return UsageQuotaResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotaResponse updateQuota(
      String quotaNamespace, String id, UsageQuotaUpdateRequest body) throws ApiException {
    return updateQuotaWithHttpInfo(quotaNamespace, id, body, new UpdateQuotaOptionalParameters())
        .getData();
  }

  /**
   * Update a usage quota.
   *
   * <p>See {@link #updateQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @return CompletableFuture&lt;UsageQuotaResponse&gt;
   */
  public CompletableFuture<UsageQuotaResponse> updateQuotaAsync(
      String quotaNamespace, String id, UsageQuotaUpdateRequest body) {
    return updateQuotaWithHttpInfoAsync(
            quotaNamespace, id, body, new UpdateQuotaOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a usage quota.
   *
   * <p>See {@link #updateQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @param parameters Optional parameters for the request.
   * @return UsageQuotaResponse
   * @throws ApiException if fails to make API call
   */
  public UsageQuotaResponse updateQuota(
      String quotaNamespace,
      String id,
      UsageQuotaUpdateRequest body,
      UpdateQuotaOptionalParameters parameters)
      throws ApiException {
    return updateQuotaWithHttpInfo(quotaNamespace, id, body, parameters).getData();
  }

  /**
   * Update a usage quota.
   *
   * <p>See {@link #updateQuotaWithHttpInfoAsync}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;UsageQuotaResponse&gt;
   */
  public CompletableFuture<UsageQuotaResponse> updateQuotaAsync(
      String quotaNamespace,
      String id,
      UsageQuotaUpdateRequest body,
      UpdateQuotaOptionalParameters parameters) {
    return updateQuotaWithHttpInfoAsync(quotaNamespace, id, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates the supplied fields on a usage quota. Setting <code>enforced=false</code> clears any
   * pending change atomically, including when enforcement is already disabled. Other immediate
   * updates preserve future pending changes when <code>pending_usage_limit</code> is omitted. For
   * an organization-wide quota, <code>pending_usage_limit</code> schedules a limit for the next
   * usage period. The quota must belong to the caller's organization or one of its descendants, and
   * its opaque identifier must belong to the requested quota namespace. Requires the <code>
   * billing_edit</code> permission.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;UsageQuotaResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request. Returned if the request is malformed, if the &#x60;id&#x60; in the request body does not match the &#x60;id&#x60; in the request path, if none of &#x60;usage_limit&#x60;, &#x60;enforced&#x60;, or &#x60;pending_usage_limit&#x60; is provided, or if &#x60;pending_usage_limit&#x60; is set on a scoped quota. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UsageQuotaResponse> updateQuotaWithHttpInfo(
      String quotaNamespace,
      String id,
      UsageQuotaUpdateRequest body,
      UpdateQuotaOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      throw new ApiException(
          400, "Missing the required parameter 'quotaNamespace' when calling updateQuota");
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling updateQuota");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling updateQuota");
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.updateQuota",
            null,
            localVarPath,
            localVarQueryParams,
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
        new GenericType<UsageQuotaResponse>() {});
  }

  /**
   * Update a usage quota.
   *
   * <p>See {@link #updateQuotaWithHttpInfo}.
   *
   * @param quotaNamespace The product-specific namespace whose usage quotas are being managed.
   *     (required)
   * @param id The opaque quota identifier returned by a previous list or create request. Clients
   *     must pass this value verbatim. (required)
   * @param body The usage quota fields to update. Omitting an attribute leaves its current value
   *     unchanged. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;UsageQuotaResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UsageQuotaResponse>> updateQuotaWithHttpInfoAsync(
      String quotaNamespace,
      String id,
      UsageQuotaUpdateRequest body,
      UpdateQuotaOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "updateQuota";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'quotaNamespace' is set
    if (quotaNamespace == null) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'quotaNamespace' when calling updateQuota"));
      return result;
    }

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling updateQuota"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling updateQuota"));
      return result;
    }
    Boolean includeDescendants = parameters.includeDescendants;
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/quotas/{quota_namespace}/{id}"
            .replaceAll(
                "\\{" + "quota_namespace" + "\\}",
                apiClient.escapeString(quotaNamespace.toString()))
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_descendants", includeDescendants));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.updateQuota",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UsageQuotaResponse>> result = new CompletableFuture<>();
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
        new GenericType<UsageQuotaResponse>() {});
  }

  /**
   * Decide a temporary grant request.
   *
   * <p>See {@link #updateTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @param body (required)
   * @return TemporaryGrantRequestResponse
   * @throws ApiException if fails to make API call
   */
  public TemporaryGrantRequestResponse updateTemporaryGrantRequest(
      UUID requestId, TemporaryGrantRequestDecisionRequest body) throws ApiException {
    return updateTemporaryGrantRequestWithHttpInfo(requestId, body).getData();
  }

  /**
   * Decide a temporary grant request.
   *
   * <p>See {@link #updateTemporaryGrantRequestWithHttpInfoAsync}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;TemporaryGrantRequestResponse&gt;
   */
  public CompletableFuture<TemporaryGrantRequestResponse> updateTemporaryGrantRequestAsync(
      UUID requestId, TemporaryGrantRequestDecisionRequest body) {
    return updateTemporaryGrantRequestWithHttpInfoAsync(requestId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Approve or deny the submitted terms, which are immutable. Approval atomically writes the grant,
   * audit record, and request decision. An expired request can't be approved. Requires the Billing
   * Edit permission. Requires an authenticated human user. Service-account credentials aren't
   * supported. Request status remains approved after the grant's expiry, revocation, or
   * replacement.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @param body (required)
   * @return ApiResponse&lt;TemporaryGrantRequestResponse&gt;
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TemporaryGrantRequestResponse> updateTemporaryGrantRequestWithHttpInfo(
      UUID requestId, TemporaryGrantRequestDecisionRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'requestId' when calling updateTemporaryGrantRequest");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateTemporaryGrantRequest");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}/decision"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "usage-metering",
            com.datadog.api.client.usagemetering.Version.VERSION,
            "v2.UsageMeteringApi.updateTemporaryGrantRequest",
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }

  /**
   * Decide a temporary grant request.
   *
   * <p>See {@link #updateTemporaryGrantRequestWithHttpInfo}.
   *
   * @param requestId The temporary grant request UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TemporaryGrantRequestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>>
      updateTemporaryGrantRequestWithHttpInfoAsync(
          UUID requestId, TemporaryGrantRequestDecisionRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateTemporaryGrantRequest";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'requestId' is set
    if (requestId == null) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'requestId' when calling"
                  + " updateTemporaryGrantRequest"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateTemporaryGrantRequest"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/usage/admin/temporary-grant-requests/{request_id}/decision"
            .replaceAll("\\{" + "request_id" + "\\}", apiClient.escapeString(requestId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "usage-metering",
              com.datadog.api.client.usagemetering.Version.VERSION,
              "v2.UsageMeteringApi.updateTemporaryGrantRequest",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TemporaryGrantRequestResponse>> result =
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
        new GenericType<TemporaryGrantRequestResponse>() {});
  }
}
