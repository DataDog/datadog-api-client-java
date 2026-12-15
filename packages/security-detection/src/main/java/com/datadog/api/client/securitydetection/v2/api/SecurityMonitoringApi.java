package com.datadog.api.client.securitydetection.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.securitydetection.v2.model.ConvertJobResultsToSignalsRequest;
import com.datadog.api.client.securitydetection.v2.model.CreateNotificationRuleParameters;
import com.datadog.api.client.securitydetection.v2.model.EntityContextEntityType;
import com.datadog.api.client.securitydetection.v2.model.EntityContextResponse;
import com.datadog.api.client.securitydetection.v2.model.EntityContextRevisionsMode;
import com.datadog.api.client.securitydetection.v2.model.GetIoCIndicatorResponse;
import com.datadog.api.client.securitydetection.v2.model.GetRemediationGroupResponse;
import com.datadog.api.client.securitydetection.v2.model.GetRuleVersionHistoryResponse;
import com.datadog.api.client.securitydetection.v2.model.GetSuppressionVersionHistoryResponse;
import com.datadog.api.client.securitydetection.v2.model.HistoricalJobResponse;
import com.datadog.api.client.securitydetection.v2.model.IoCExplorerListResponse;
import com.datadog.api.client.securitydetection.v2.model.IoCTriageState;
import com.datadog.api.client.securitydetection.v2.model.IoCTriageWriteRequest;
import com.datadog.api.client.securitydetection.v2.model.IoCTriageWriteResponse;
import com.datadog.api.client.securitydetection.v2.model.JobCreateResponse;
import com.datadog.api.client.securitydetection.v2.model.ListHistoricalJobsResponse;
import com.datadog.api.client.securitydetection.v2.model.MatchingSignalsResponse;
import com.datadog.api.client.securitydetection.v2.model.NotificationRulePreviewResponse;
import com.datadog.api.client.securitydetection.v2.model.NotificationRuleResponse;
import com.datadog.api.client.securitydetection.v2.model.NotificationRulesListResponse;
import com.datadog.api.client.securitydetection.v2.model.PatchNotificationRuleParameters;
import com.datadog.api.client.securitydetection.v2.model.RecentlyUpdatedEntitiesResponse;
import com.datadog.api.client.securitydetection.v2.model.RemediationGroupData;
import com.datadog.api.client.securitydetection.v2.model.RemediationGroupFindingType;
import com.datadog.api.client.securitydetection.v2.model.RemediationGroupInclude;
import com.datadog.api.client.securitydetection.v2.model.RemediationGroupStatus;
import com.datadog.api.client.securitydetection.v2.model.RunHistoricalJobRequest;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationBulkSubscriptionRequest;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationBulkSubscriptionResponse;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationSubscriptionCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationSubscriptionResponse;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationSubscriptionsResponse;
import com.datadog.api.client.securitydetection.v2.model.SampleLogGenerationSubscriptionsStatusFilter;
import com.datadog.api.client.securitydetection.v2.model.SearchRemediationGroupsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityFilterCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityFilterResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityFilterUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityFilterVersionsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityFiltersResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringAWSIdentityCenterAWSAccountsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationPublishRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationPublishResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourceResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourceUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourcesCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourcesCreateResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourcesDeleteRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResourcesListResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringBatchMigrationsListResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringContentPackStatesResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringCriticalAssetCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringCriticalAssetResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringCriticalAssetUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringCriticalAssetsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetCreateResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetDependenciesRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetDependenciesResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetVersionHistoryResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringDatasetsListResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringEntraIdAzureAppRegistrationsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationActivateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationConfigCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationConfigResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationConfigUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationConfigsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationCredentialsValidateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringIntegrationType;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringListRulesResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringPaginatedSuppressionsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleBulkDeletePayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleBulkDeleteResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleBulkExportPayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleConvertBulkPayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleConvertPayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleConvertResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleCreatePayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleProposalResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleProposalStartRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleProposalStartResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleSort;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleTestRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleTestResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleUpdatePayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringRuleValidatePayload;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignal;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalAssigneeUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalIncidentsUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalListRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalListRequestPage;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalStateUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalSuggestedActionsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalTriageUpdateResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsBulkAssigneeUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsBulkStateUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsBulkTriageUpdateResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsBulkUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsListResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSignalsSort;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSuppressionCreateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSuppressionResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSuppressionSort;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSuppressionUpdateRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringSuppressionsResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringTerraformBulkExportRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringTerraformConvertRequest;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringTerraformExportResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityMonitoringTerraformResourceType;
import com.datadog.api.client.securitydetection.v2.model.SignalEntitiesResponse;
import com.datadog.api.client.securitydetection.v2.model.SingleEntityContextResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.io.File;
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
public class SecurityMonitoringApi {
  private ApiClient apiClient;

  public SecurityMonitoringApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public SecurityMonitoringApi(ApiClient apiClient) {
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
   * Activate content pack.
   *
   * <p>See {@link #activateContentPackWithHttpInfo}.
   *
   * @param contentPackId The ID of the content pack to activate (for example, <code>aws-cloudtrail
   *     </code>). (required)
   * @throws ApiException if fails to make API call
   */
  public void activateContentPack(String contentPackId) throws ApiException {
    activateContentPackWithHttpInfo(contentPackId);
  }

  /**
   * Activate content pack.
   *
   * <p>See {@link #activateContentPackWithHttpInfoAsync}.
   *
   * @param contentPackId The ID of the content pack to activate (for example, <code>aws-cloudtrail
   *     </code>). (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> activateContentPackAsync(String contentPackId) {
    return activateContentPackWithHttpInfoAsync(contentPackId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Activate a Cloud SIEM content pack. This operation configures the necessary log filters or
   * security filters depending on the pricing model and updates the content pack activation state.
   *
   * @param contentPackId The ID of the content pack to activate (for example, <code>aws-cloudtrail
   *     </code>). (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> activateContentPackWithHttpInfo(String contentPackId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "activateContentPack";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'contentPackId' when calling activateContentPack");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/content_packs/{content_pack_id}/activate"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.activateContentPack",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Activate content pack.
   *
   * <p>See {@link #activateContentPackWithHttpInfo}.
   *
   * @param contentPackId The ID of the content pack to activate (for example, <code>aws-cloudtrail
   *     </code>). (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> activateContentPackWithHttpInfoAsync(
      String contentPackId) {
    // Check if unstable operation is enabled
    String operationId = "activateContentPack";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'contentPackId' when calling activateContentPack"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/content_packs/{content_pack_id}/activate"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.activateContentPack",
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to activateIntegration. */
  public static class ActivateIntegrationOptionalParameters {
    private SecurityMonitoringIntegrationActivateRequest body;

    /**
     * Set body.
     *
     * @param body Optional configuration overrides for the integration to activate. (optional)
     * @return ActivateIntegrationOptionalParameters
     */
    public ActivateIntegrationOptionalParameters body(
        SecurityMonitoringIntegrationActivateRequest body) {
      this.body = body;
      return this;
    }
  }

  /**
   * Activate an entity context sync integration.
   *
   * <p>See {@link #activateIntegrationWithHttpInfo}.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse activateIntegration(String integrationType)
      throws ApiException {
    return activateIntegrationWithHttpInfo(
            integrationType, new ActivateIntegrationOptionalParameters())
        .getData();
  }

  /**
   * Activate an entity context sync integration.
   *
   * <p>See {@link #activateIntegrationWithHttpInfoAsync}.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse> activateIntegrationAsync(
      String integrationType) {
    return activateIntegrationWithHttpInfoAsync(
            integrationType, new ActivateIntegrationOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Activate an entity context sync integration.
   *
   * <p>See {@link #activateIntegrationWithHttpInfo}.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse activateIntegration(
      String integrationType, ActivateIntegrationOptionalParameters parameters)
      throws ApiException {
    return activateIntegrationWithHttpInfo(integrationType, parameters).getData();
  }

  /**
   * Activate an entity context sync integration.
   *
   * <p>See {@link #activateIntegrationWithHttpInfoAsync}.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse> activateIntegrationAsync(
      String integrationType, ActivateIntegrationOptionalParameters parameters) {
    return activateIntegrationWithHttpInfoAsync(integrationType, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Activate an entity context sync integration for a source type that does not require manually
   * supplied credentials (for example, Entra ID). If an integration of this type already exists, it
   * is returned (re-enabling it first if it was disabled) instead of creating a duplicate.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringIntegrationConfigResponse> activateIntegrationWithHttpInfo(
      String integrationType, ActivateIntegrationOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "activateIntegration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = parameters.body;

    // verify the required parameter 'integrationType' is set
    if (integrationType == null) {
      throw new ApiException(
          400, "Missing the required parameter 'integrationType' when calling activateIntegration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_type}/activate"
            .replaceAll(
                "\\{" + "integration_type" + "\\}",
                apiClient.escapeString(integrationType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.activateIntegration",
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Activate an entity context sync integration.
   *
   * <p>See {@link #activateIntegrationWithHttpInfo}.
   *
   * @param integrationType The integration type to activate (for example, <code>entra_id</code>).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>>
      activateIntegrationWithHttpInfoAsync(
          String integrationType, ActivateIntegrationOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "activateIntegration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = parameters.body;

    // verify the required parameter 'integrationType' is set
    if (integrationType == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationType' when calling activateIntegration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_type}/activate"
            .replaceAll(
                "\\{" + "integration_type" + "\\}",
                apiClient.escapeString(integrationType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.activateIntegration",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Get dataset dependencies.
   *
   * <p>See {@link #batchGetSecurityMonitoringDatasetDependenciesWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringDatasetDependenciesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetDependenciesResponse
      batchGetSecurityMonitoringDatasetDependencies(
          SecurityMonitoringDatasetDependenciesRequest body) throws ApiException {
    return batchGetSecurityMonitoringDatasetDependenciesWithHttpInfo(body).getData();
  }

  /**
   * Get dataset dependencies.
   *
   * <p>See {@link #batchGetSecurityMonitoringDatasetDependenciesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringDatasetDependenciesResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetDependenciesResponse>
      batchGetSecurityMonitoringDatasetDependenciesAsync(
          SecurityMonitoringDatasetDependenciesRequest body) {
    return batchGetSecurityMonitoringDatasetDependenciesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Return, for each of the requested datasets, the list of detection rules that depend on it.
   * Useful for understanding the impact of updating or deleting a dataset.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringDatasetDependenciesResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetDependenciesResponse>
      batchGetSecurityMonitoringDatasetDependenciesWithHttpInfo(
          SecurityMonitoringDatasetDependenciesRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "batchGetSecurityMonitoringDatasetDependencies";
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
              + " batchGetSecurityMonitoringDatasetDependencies");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets/dependencies";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.batchGetSecurityMonitoringDatasetDependencies",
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
        new GenericType<SecurityMonitoringDatasetDependenciesResponse>() {});
  }

  /**
   * Get dataset dependencies.
   *
   * <p>See {@link #batchGetSecurityMonitoringDatasetDependenciesWithHttpInfo}.
   *
   * @param body (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetDependenciesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetDependenciesResponse>>
      batchGetSecurityMonitoringDatasetDependenciesWithHttpInfoAsync(
          SecurityMonitoringDatasetDependenciesRequest body) {
    // Check if unstable operation is enabled
    String operationId = "batchGetSecurityMonitoringDatasetDependencies";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetDependenciesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetDependenciesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " batchGetSecurityMonitoringDatasetDependencies"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets/dependencies";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.batchGetSecurityMonitoringDatasetDependencies",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetDependenciesResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetDependenciesResponse>() {});
  }

  /**
   * Bulk convert rules to Terraform.
   *
   * <p>See {@link #bulkConvertExistingSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return File
   * @throws ApiException if fails to make API call
   */
  public File bulkConvertExistingSecurityMonitoringRules(
      SecurityMonitoringRuleConvertBulkPayload body) throws ApiException {
    return bulkConvertExistingSecurityMonitoringRulesWithHttpInfo(body).getData();
  }

  /**
   * Bulk convert rules to Terraform.
   *
   * <p>See {@link #bulkConvertExistingSecurityMonitoringRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;File&gt;
   */
  public CompletableFuture<File> bulkConvertExistingSecurityMonitoringRulesAsync(
      SecurityMonitoringRuleConvertBulkPayload body) {
    return bulkConvertExistingSecurityMonitoringRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Convert a list of existing security monitoring rules to Terraform for the Datadog provider
   * resource <code>datadog_security_monitoring_rule</code>. Returns a ZIP archive containing one
   * Terraform file per rule. You can convert rules for the following types: - App and API
   * Protection - Cloud SIEM (log detection and signal correlation) - Workload Protection
   *
   * @param body (required)
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<File> bulkConvertExistingSecurityMonitoringRulesWithHttpInfo(
      SecurityMonitoringRuleConvertBulkPayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " bulkConvertExistingSecurityMonitoringRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/convert/bulk";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkConvertExistingSecurityMonitoringRules",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/zip", "application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<File>() {});
  }

  /**
   * Bulk convert rules to Terraform.
   *
   * <p>See {@link #bulkConvertExistingSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;File&gt;&gt;
   */
  public CompletableFuture<ApiResponse<File>>
      bulkConvertExistingSecurityMonitoringRulesWithHttpInfoAsync(
          SecurityMonitoringRuleConvertBulkPayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkConvertExistingSecurityMonitoringRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/convert/bulk";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkConvertExistingSecurityMonitoringRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/zip", "application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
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
        new GenericType<File>() {});
  }

  /**
   * Bulk subscribe to sample log generation.
   *
   * <p>See {@link #bulkCreateSampleLogGenerationSubscriptionsWithHttpInfo}.
   *
   * @param body The content packs to subscribe to and the desired duration of the subscriptions.
   *     (required)
   * @return SampleLogGenerationBulkSubscriptionResponse
   * @throws ApiException if fails to make API call
   */
  public SampleLogGenerationBulkSubscriptionResponse bulkCreateSampleLogGenerationSubscriptions(
      SampleLogGenerationBulkSubscriptionRequest body) throws ApiException {
    return bulkCreateSampleLogGenerationSubscriptionsWithHttpInfo(body).getData();
  }

  /**
   * Bulk subscribe to sample log generation.
   *
   * <p>See {@link #bulkCreateSampleLogGenerationSubscriptionsWithHttpInfoAsync}.
   *
   * @param body The content packs to subscribe to and the desired duration of the subscriptions.
   *     (required)
   * @return CompletableFuture&lt;SampleLogGenerationBulkSubscriptionResponse&gt;
   */
  public CompletableFuture<SampleLogGenerationBulkSubscriptionResponse>
      bulkCreateSampleLogGenerationSubscriptionsAsync(
          SampleLogGenerationBulkSubscriptionRequest body) {
    return bulkCreateSampleLogGenerationSubscriptionsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Subscribe to sample log generation for multiple Cloud SIEM content packs in a single call. Each
   * requested content pack is processed independently; the response includes a per-item status so
   * partial successes can be inspected.
   *
   * <p><strong>Availability</strong>: this endpoint is restricted to Cloud SIEM trial organizations
   * on an eligible pricing model. Non-trial orgs receive <code>403 Forbidden</code>, the feature
   * flag may also reject requests with <code>400 Bad Request</code>, and legacy pricing tiers
   * receive per-item responses with <code>status: not_available</code>.
   *
   * @param body The content packs to subscribe to and the desired duration of the subscriptions.
   *     (required)
   * @return ApiResponse&lt;SampleLogGenerationBulkSubscriptionResponse&gt;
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
  public ApiResponse<SampleLogGenerationBulkSubscriptionResponse>
      bulkCreateSampleLogGenerationSubscriptionsWithHttpInfo(
          SampleLogGenerationBulkSubscriptionRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "bulkCreateSampleLogGenerationSubscriptions";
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
              + " bulkCreateSampleLogGenerationSubscriptions");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions/bulk";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkCreateSampleLogGenerationSubscriptions",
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
        new GenericType<SampleLogGenerationBulkSubscriptionResponse>() {});
  }

  /**
   * Bulk subscribe to sample log generation.
   *
   * <p>See {@link #bulkCreateSampleLogGenerationSubscriptionsWithHttpInfo}.
   *
   * @param body The content packs to subscribe to and the desired duration of the subscriptions.
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SampleLogGenerationBulkSubscriptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SampleLogGenerationBulkSubscriptionResponse>>
      bulkCreateSampleLogGenerationSubscriptionsWithHttpInfoAsync(
          SampleLogGenerationBulkSubscriptionRequest body) {
    // Check if unstable operation is enabled
    String operationId = "bulkCreateSampleLogGenerationSubscriptions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SampleLogGenerationBulkSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SampleLogGenerationBulkSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkCreateSampleLogGenerationSubscriptions"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions/bulk";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkCreateSampleLogGenerationSubscriptions",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SampleLogGenerationBulkSubscriptionResponse>> result =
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
        new GenericType<SampleLogGenerationBulkSubscriptionResponse>() {});
  }

  /**
   * Bulk delete security monitoring rules.
   *
   * <p>See {@link #bulkDeleteSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringRuleBulkDeleteResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleBulkDeleteResponse bulkDeleteSecurityMonitoringRules(
      SecurityMonitoringRuleBulkDeletePayload body) throws ApiException {
    return bulkDeleteSecurityMonitoringRulesWithHttpInfo(body).getData();
  }

  /**
   * Bulk delete security monitoring rules.
   *
   * <p>See {@link #bulkDeleteSecurityMonitoringRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleBulkDeleteResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleBulkDeleteResponse>
      bulkDeleteSecurityMonitoringRulesAsync(SecurityMonitoringRuleBulkDeletePayload body) {
    return bulkDeleteSecurityMonitoringRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete multiple security monitoring rules in a single request. Default rules cannot be deleted.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleBulkDeleteResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleBulkDeleteResponse>
      bulkDeleteSecurityMonitoringRulesWithHttpInfo(SecurityMonitoringRuleBulkDeletePayload body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling bulkDeleteSecurityMonitoringRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/bulk_delete";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkDeleteSecurityMonitoringRules",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityMonitoringRuleBulkDeleteResponse>() {});
  }

  /**
   * Bulk delete security monitoring rules.
   *
   * <p>See {@link #bulkDeleteSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleBulkDeleteResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleBulkDeleteResponse>>
      bulkDeleteSecurityMonitoringRulesWithHttpInfoAsync(
          SecurityMonitoringRuleBulkDeletePayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleBulkDeleteResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkDeleteSecurityMonitoringRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/bulk_delete";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkDeleteSecurityMonitoringRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleBulkDeleteResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<SecurityMonitoringRuleBulkDeleteResponse>() {});
  }

  /**
   * Bulk update security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param body Attributes describing the signal updates. (required)
   * @return SecurityMonitoringSignalsBulkTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsBulkTriageUpdateResponse bulkEditSecurityMonitoringSignals(
      SecurityMonitoringSignalsBulkUpdateRequest body) throws ApiException {
    return bulkEditSecurityMonitoringSignalsWithHttpInfo(body).getData();
  }

  /**
   * Bulk update security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsWithHttpInfoAsync}.
   *
   * @param body Attributes describing the signal updates. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsAsync(SecurityMonitoringSignalsBulkUpdateRequest body) {
    return bulkEditSecurityMonitoringSignalsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the triage state or assignee of multiple security signals at once. The maximum number of
   * signals that can be updated in a single request is 199.
   *
   * @param body Attributes describing the signal updates. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsWithHttpInfo(SecurityMonitoringSignalsBulkUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling bulkEditSecurityMonitoringSignals");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/update";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignals",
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk update security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param body Attributes describing the signal updates. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>>
      bulkEditSecurityMonitoringSignalsWithHttpInfoAsync(
          SecurityMonitoringSignalsBulkUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkEditSecurityMonitoringSignals"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/update";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignals",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk update triage assignee of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfo}.
   *
   * @param body Attributes describing the signal assignee updates. (required)
   * @return SecurityMonitoringSignalsBulkTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsBulkTriageUpdateResponse
      bulkEditSecurityMonitoringSignalsAssignee(
          SecurityMonitoringSignalsBulkAssigneeUpdateRequest body) throws ApiException {
    return bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfo(body).getData();
  }

  /**
   * Bulk update triage assignee of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfoAsync}.
   *
   * @param body Attributes describing the signal assignee updates. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsAssigneeAsync(
          SecurityMonitoringSignalsBulkAssigneeUpdateRequest body) {
    return bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Change the triage assignees of multiple security signals at once. The maximum number of signals
   * that can be updated in a single request is 199.
   *
   * @param body Attributes describing the signal assignee updates. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfo(
          SecurityMonitoringSignalsBulkAssigneeUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " bulkEditSecurityMonitoringSignalsAssignee");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/assignee";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignalsAssignee",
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk update triage assignee of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfo}.
   *
   * @param body Attributes describing the signal assignee updates. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>>
      bulkEditSecurityMonitoringSignalsAssigneeWithHttpInfoAsync(
          SecurityMonitoringSignalsBulkAssigneeUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkEditSecurityMonitoringSignalsAssignee"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/assignee";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignalsAssignee",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk update triage state of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsStateWithHttpInfo}.
   *
   * @param body Attributes describing the signal state updates. (required)
   * @return SecurityMonitoringSignalsBulkTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsBulkTriageUpdateResponse bulkEditSecurityMonitoringSignalsState(
      SecurityMonitoringSignalsBulkStateUpdateRequest body) throws ApiException {
    return bulkEditSecurityMonitoringSignalsStateWithHttpInfo(body).getData();
  }

  /**
   * Bulk update triage state of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsStateWithHttpInfoAsync}.
   *
   * @param body Attributes describing the signal state updates. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsStateAsync(
          SecurityMonitoringSignalsBulkStateUpdateRequest body) {
    return bulkEditSecurityMonitoringSignalsStateWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Change the triage states of multiple security signals at once. The maximum number of signals
   * that can be updated in a single request is 199.
   *
   * @param body Attributes describing the signal state updates. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>
      bulkEditSecurityMonitoringSignalsStateWithHttpInfo(
          SecurityMonitoringSignalsBulkStateUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " bulkEditSecurityMonitoringSignalsState");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/state";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignalsState",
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk update triage state of security signals.
   *
   * <p>See {@link #bulkEditSecurityMonitoringSignalsStateWithHttpInfo}.
   *
   * @param body Attributes describing the signal state updates. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsBulkTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>>
      bulkEditSecurityMonitoringSignalsStateWithHttpInfoAsync(
          SecurityMonitoringSignalsBulkStateUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkEditSecurityMonitoringSignalsState"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/bulk/state";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkEditSecurityMonitoringSignalsState",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsBulkTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsBulkTriageUpdateResponse>() {});
  }

  /**
   * Bulk export security monitoring rules.
   *
   * <p>See {@link #bulkExportSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return File
   * @throws ApiException if fails to make API call
   */
  public File bulkExportSecurityMonitoringRules(SecurityMonitoringRuleBulkExportPayload body)
      throws ApiException {
    return bulkExportSecurityMonitoringRulesWithHttpInfo(body).getData();
  }

  /**
   * Bulk export security monitoring rules.
   *
   * <p>See {@link #bulkExportSecurityMonitoringRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;File&gt;
   */
  public CompletableFuture<File> bulkExportSecurityMonitoringRulesAsync(
      SecurityMonitoringRuleBulkExportPayload body) {
    return bulkExportSecurityMonitoringRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Export a list of security monitoring rules as a ZIP file containing JSON rule definitions. The
   * endpoint accepts a list of rule IDs and returns a ZIP archive where each rule is saved as a
   * separate JSON file named after the rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<File> bulkExportSecurityMonitoringRulesWithHttpInfo(
      SecurityMonitoringRuleBulkExportPayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling bulkExportSecurityMonitoringRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/bulk_export";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkExportSecurityMonitoringRules",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/zip", "application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<File>() {});
  }

  /**
   * Bulk export security monitoring rules.
   *
   * <p>See {@link #bulkExportSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;File&gt;&gt;
   */
  public CompletableFuture<ApiResponse<File>> bulkExportSecurityMonitoringRulesWithHttpInfoAsync(
      SecurityMonitoringRuleBulkExportPayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkExportSecurityMonitoringRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/bulk_export";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkExportSecurityMonitoringRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/zip", "application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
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
        new GenericType<File>() {});
  }

  /**
   * Export security monitoring resources to Terraform.
   *
   * <p>See {@link #bulkExportSecurityMonitoringTerraformResourcesWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource IDs to export. (required)
   * @return File
   * @throws ApiException if fails to make API call
   */
  public File bulkExportSecurityMonitoringTerraformResources(
      SecurityMonitoringTerraformResourceType resourceType,
      SecurityMonitoringTerraformBulkExportRequest body)
      throws ApiException {
    return bulkExportSecurityMonitoringTerraformResourcesWithHttpInfo(resourceType, body).getData();
  }

  /**
   * Export security monitoring resources to Terraform.
   *
   * <p>See {@link #bulkExportSecurityMonitoringTerraformResourcesWithHttpInfoAsync}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource IDs to export. (required)
   * @return CompletableFuture&lt;File&gt;
   */
  public CompletableFuture<File> bulkExportSecurityMonitoringTerraformResourcesAsync(
      SecurityMonitoringTerraformResourceType resourceType,
      SecurityMonitoringTerraformBulkExportRequest body) {
    return bulkExportSecurityMonitoringTerraformResourcesWithHttpInfoAsync(resourceType, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Export multiple security monitoring resources to Terraform, packaged as a zip archive. The
   * <code>resource_type</code> path parameter specifies the type of resources to export and must be
   * one of <code>suppressions</code>, <code>critical_assets</code>, <code>security_filters</code>,
   * or <code>rules</code>. A maximum of 1000 resources can be exported in a single request. For
   * <code>rules</code>, partner rules cannot be exported and return a 400 error.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource IDs to export. (required)
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<File> bulkExportSecurityMonitoringTerraformResourcesWithHttpInfo(
      SecurityMonitoringTerraformResourceType resourceType,
      SecurityMonitoringTerraformBulkExportRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "bulkExportSecurityMonitoringTerraformResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'resourceType' when calling"
              + " bulkExportSecurityMonitoringTerraformResources");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " bulkExportSecurityMonitoringTerraformResources");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/bulk"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.bulkExportSecurityMonitoringTerraformResources",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/zip", "application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<File>() {});
  }

  /**
   * Export security monitoring resources to Terraform.
   *
   * <p>See {@link #bulkExportSecurityMonitoringTerraformResourcesWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource IDs to export. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;File&gt;&gt;
   */
  public CompletableFuture<ApiResponse<File>>
      bulkExportSecurityMonitoringTerraformResourcesWithHttpInfoAsync(
          SecurityMonitoringTerraformResourceType resourceType,
          SecurityMonitoringTerraformBulkExportRequest body) {
    // Check if unstable operation is enabled
    String operationId = "bulkExportSecurityMonitoringTerraformResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceType' when calling"
                  + " bulkExportSecurityMonitoringTerraformResources"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " bulkExportSecurityMonitoringTerraformResources"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/bulk"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.bulkExportSecurityMonitoringTerraformResources",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/zip", "application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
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
        new GenericType<File>() {});
  }

  /**
   * Cancel a historical job.
   *
   * <p>See {@link #cancelHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @throws ApiException if fails to make API call
   */
  public void cancelHistoricalJob(String jobId) throws ApiException {
    cancelHistoricalJobWithHttpInfo(jobId);
  }

  /**
   * Cancel a historical job.
   *
   * <p>See {@link #cancelHistoricalJobWithHttpInfoAsync}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> cancelHistoricalJobAsync(String jobId) {
    return cancelHistoricalJobWithHttpInfoAsync(jobId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel a historical job.
   *
   * @param jobId The ID of the job. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> cancelHistoricalJobWithHttpInfo(String jobId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "cancelHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'jobId' when calling cancelHistoricalJob");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}/cancel"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.cancelHistoricalJob",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Cancel a historical job.
   *
   * <p>See {@link #cancelHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> cancelHistoricalJobWithHttpInfoAsync(String jobId) {
    // Check if unstable operation is enabled
    String operationId = "cancelHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'jobId' when calling cancelHistoricalJob"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}/cancel"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.cancelHistoricalJob",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Cancel a batch migration.
   *
   * <p>See {@link #cancelSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @throws ApiException if fails to make API call
   */
  public void cancelSecurityMonitoringBatchMigration(UUID batchId) throws ApiException {
    cancelSecurityMonitoringBatchMigrationWithHttpInfo(batchId);
  }

  /**
   * Cancel a batch migration.
   *
   * <p>See {@link #cancelSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> cancelSecurityMonitoringBatchMigrationAsync(UUID batchId) {
    return cancelSecurityMonitoringBatchMigrationWithHttpInfoAsync(batchId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel an <code>in_progress</code> batch migration. Resources that are <code>pending</code> or
   * <code>in_progress</code> become <code>canceled</code>. Resources that are already <code>
   * completed</code> or <code>failed</code> keep their status and output, so completed resources
   * can still be published. Canceling a <code>canceled</code> batch migration succeeds, so the
   * request can be safely retried. Returns <code>409 Conflict</code> if the batch migration is
   * <code>draft</code> or <code>completed</code>.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> cancelSecurityMonitoringBatchMigrationWithHttpInfo(UUID batchId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "cancelSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " cancelSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/cancel"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.cancelSecurityMonitoringBatchMigration",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Cancel a batch migration.
   *
   * <p>See {@link #cancelSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      cancelSecurityMonitoringBatchMigrationWithHttpInfoAsync(UUID batchId) {
    // Check if unstable operation is enabled
    String operationId = "cancelSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " cancelSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/cancel"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.cancelSecurityMonitoringBatchMigration",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Convert an existing rule from JSON to Terraform.
   *
   * <p>See {@link #convertExistingSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return SecurityMonitoringRuleConvertResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleConvertResponse convertExistingSecurityMonitoringRule(String ruleId)
      throws ApiException {
    return convertExistingSecurityMonitoringRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Convert an existing rule from JSON to Terraform.
   *
   * <p>See {@link #convertExistingSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleConvertResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleConvertResponse>
      convertExistingSecurityMonitoringRuleAsync(String ruleId) {
    return convertExistingSecurityMonitoringRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Convert an existing rule from JSON to Terraform for Datadog provider resource <code>
   * datadog_security_monitoring_rule</code>. You can do so for the following rule types: - App and
   * API Protection - Cloud SIEM (log detection and signal correlation) - Workload Protection
   *
   * <p>You can convert Cloud Security configuration rules using Terraform's <a
   * href="https://registry.terraform.io/providers/DataDog/datadog/latest/docs/resources/cloud_configuration_rule">Datadog
   * Cloud Configuration Rule resource</a>.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleConvertResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleConvertResponse>
      convertExistingSecurityMonitoringRuleWithHttpInfo(String ruleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " convertExistingSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/convert"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.convertExistingSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleConvertResponse>() {});
  }

  /**
   * Convert an existing rule from JSON to Terraform.
   *
   * <p>See {@link #convertExistingSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleConvertResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>>
      convertExistingSecurityMonitoringRuleWithHttpInfoAsync(String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " convertExistingSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/convert"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.convertExistingSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>> result =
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
        new GenericType<SecurityMonitoringRuleConvertResponse>() {});
  }

  /**
   * Convert a job result to a signal.
   *
   * <p>See {@link #convertJobResultToSignalWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void convertJobResultToSignal(ConvertJobResultsToSignalsRequest body) throws ApiException {
    convertJobResultToSignalWithHttpInfo(body);
  }

  /**
   * Convert a job result to a signal.
   *
   * <p>See {@link #convertJobResultToSignalWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> convertJobResultToSignalAsync(
      ConvertJobResultsToSignalsRequest body) {
    return convertJobResultToSignalWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Convert a job result to a signal.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> convertJobResultToSignalWithHttpInfo(
      ConvertJobResultsToSignalsRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "convertJobResultToSignal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling convertJobResultToSignal");
    }
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs/signal_convert";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.convertJobResultToSignal",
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
   * Convert a job result to a signal.
   *
   * <p>See {@link #convertJobResultToSignalWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> convertJobResultToSignalWithHttpInfoAsync(
      ConvertJobResultsToSignalsRequest body) {
    // Check if unstable operation is enabled
    String operationId = "convertJobResultToSignal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling convertJobResultToSignal"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs/signal_convert";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.convertJobResultToSignal",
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

  /**
   * Convert a rule from JSON to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringRuleConvertResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleConvertResponse convertSecurityMonitoringRuleFromJSONToTerraform(
      SecurityMonitoringRuleConvertPayload body) throws ApiException {
    return convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfo(body).getData();
  }

  /**
   * Convert a rule from JSON to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleConvertResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleConvertResponse>
      convertSecurityMonitoringRuleFromJSONToTerraformAsync(
          SecurityMonitoringRuleConvertPayload body) {
    return convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Convert a rule that doesn't (yet) exist from JSON to Terraform for Datadog provider resource
   * <code>datadog_security_monitoring_rule</code>. You can do so for the following rule types: -
   * App and API Protection - Cloud SIEM (log detection and signal correlation) - Workload
   * Protection
   *
   * <p>You can convert Cloud Security configuration rules using Terraform's <a
   * href="https://registry.terraform.io/providers/DataDog/datadog/latest/docs/resources/cloud_configuration_rule">Datadog
   * Cloud Configuration Rule resource</a>.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleConvertResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleConvertResponse>
      convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfo(
          SecurityMonitoringRuleConvertPayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " convertSecurityMonitoringRuleFromJSONToTerraform");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/convert";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.convertSecurityMonitoringRuleFromJSONToTerraform",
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
        new GenericType<SecurityMonitoringRuleConvertResponse>() {});
  }

  /**
   * Convert a rule from JSON to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleConvertResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>>
      convertSecurityMonitoringRuleFromJSONToTerraformWithHttpInfoAsync(
          SecurityMonitoringRuleConvertPayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " convertSecurityMonitoringRuleFromJSONToTerraform"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/convert";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.convertSecurityMonitoringRuleFromJSONToTerraform",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleConvertResponse>> result =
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
        new GenericType<SecurityMonitoringRuleConvertResponse>() {});
  }

  /**
   * Convert security monitoring resource to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringTerraformResourceWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource JSON to convert. (required)
   * @return SecurityMonitoringTerraformExportResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringTerraformExportResponse convertSecurityMonitoringTerraformResource(
      SecurityMonitoringTerraformResourceType resourceType,
      SecurityMonitoringTerraformConvertRequest body)
      throws ApiException {
    return convertSecurityMonitoringTerraformResourceWithHttpInfo(resourceType, body).getData();
  }

  /**
   * Convert security monitoring resource to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringTerraformResourceWithHttpInfoAsync}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource JSON to convert. (required)
   * @return CompletableFuture&lt;SecurityMonitoringTerraformExportResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringTerraformExportResponse>
      convertSecurityMonitoringTerraformResourceAsync(
          SecurityMonitoringTerraformResourceType resourceType,
          SecurityMonitoringTerraformConvertRequest body) {
    return convertSecurityMonitoringTerraformResourceWithHttpInfoAsync(resourceType, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Convert a security monitoring resource that doesn't (yet) exist from JSON to Terraform. The
   * <code>resource_type</code> path parameter specifies the type of resource to convert and must be
   * one of <code>suppressions</code>, <code>critical_assets</code>, <code>security_filters</code>,
   * or <code>rules</code>.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource JSON to convert. (required)
   * @return ApiResponse&lt;SecurityMonitoringTerraformExportResponse&gt;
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
  public ApiResponse<SecurityMonitoringTerraformExportResponse>
      convertSecurityMonitoringTerraformResourceWithHttpInfo(
          SecurityMonitoringTerraformResourceType resourceType,
          SecurityMonitoringTerraformConvertRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "convertSecurityMonitoringTerraformResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'resourceType' when calling"
              + " convertSecurityMonitoringTerraformResource");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " convertSecurityMonitoringTerraformResource");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/convert"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.convertSecurityMonitoringTerraformResource",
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
        new GenericType<SecurityMonitoringTerraformExportResponse>() {});
  }

  /**
   * Convert security monitoring resource to Terraform.
   *
   * <p>See {@link #convertSecurityMonitoringTerraformResourceWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param body The resource JSON to convert. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringTerraformExportResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>>
      convertSecurityMonitoringTerraformResourceWithHttpInfoAsync(
          SecurityMonitoringTerraformResourceType resourceType,
          SecurityMonitoringTerraformConvertRequest body) {
    // Check if unstable operation is enabled
    String operationId = "convertSecurityMonitoringTerraformResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceType' when calling"
                  + " convertSecurityMonitoringTerraformResource"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " convertSecurityMonitoringTerraformResource"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/convert"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.convertSecurityMonitoringTerraformResource",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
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
        new GenericType<SecurityMonitoringTerraformExportResponse>() {});
  }

  /**
   * Create or update an indicator triage state.
   *
   * <p>See {@link #createIoCTriageStateWithHttpInfo}.
   *
   * @param body The triage state to set for the indicator. (required)
   * @return IoCTriageWriteResponse
   * @throws ApiException if fails to make API call
   */
  public IoCTriageWriteResponse createIoCTriageState(IoCTriageWriteRequest body)
      throws ApiException {
    return createIoCTriageStateWithHttpInfo(body).getData();
  }

  /**
   * Create or update an indicator triage state.
   *
   * <p>See {@link #createIoCTriageStateWithHttpInfoAsync}.
   *
   * @param body The triage state to set for the indicator. (required)
   * @return CompletableFuture&lt;IoCTriageWriteResponse&gt;
   */
  public CompletableFuture<IoCTriageWriteResponse> createIoCTriageStateAsync(
      IoCTriageWriteRequest body) {
    return createIoCTriageStateWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the triage state of an indicator of compromise (IoC). This creates or updates the triage
   * state for the indicator in your organization.
   *
   * @param body The triage state to set for the indicator. (required)
   * @return ApiResponse&lt;IoCTriageWriteResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<IoCTriageWriteResponse> createIoCTriageStateWithHttpInfo(
      IoCTriageWriteRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createIoCTriageState";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createIoCTriageState");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer/triage";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createIoCTriageState",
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
        new GenericType<IoCTriageWriteResponse>() {});
  }

  /**
   * Create or update an indicator triage state.
   *
   * <p>See {@link #createIoCTriageStateWithHttpInfo}.
   *
   * @param body The triage state to set for the indicator. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IoCTriageWriteResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IoCTriageWriteResponse>>
      createIoCTriageStateWithHttpInfoAsync(IoCTriageWriteRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createIoCTriageState";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IoCTriageWriteResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IoCTriageWriteResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createIoCTriageState"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer/triage";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createIoCTriageState",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IoCTriageWriteResponse>> result = new CompletableFuture<>();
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
        new GenericType<IoCTriageWriteResponse>() {});
  }

  /**
   * Subscribe to sample log generation.
   *
   * <p>See {@link #createSampleLogGenerationSubscriptionWithHttpInfo}.
   *
   * @param body The content pack to subscribe to and the desired duration of the subscription.
   *     (required)
   * @return SampleLogGenerationSubscriptionResponse
   * @throws ApiException if fails to make API call
   */
  public SampleLogGenerationSubscriptionResponse createSampleLogGenerationSubscription(
      SampleLogGenerationSubscriptionCreateRequest body) throws ApiException {
    return createSampleLogGenerationSubscriptionWithHttpInfo(body).getData();
  }

  /**
   * Subscribe to sample log generation.
   *
   * <p>See {@link #createSampleLogGenerationSubscriptionWithHttpInfoAsync}.
   *
   * @param body The content pack to subscribe to and the desired duration of the subscription.
   *     (required)
   * @return CompletableFuture&lt;SampleLogGenerationSubscriptionResponse&gt;
   */
  public CompletableFuture<SampleLogGenerationSubscriptionResponse>
      createSampleLogGenerationSubscriptionAsync(
          SampleLogGenerationSubscriptionCreateRequest body) {
    return createSampleLogGenerationSubscriptionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Subscribe to sample log generation for a Cloud SIEM content pack. Sample logs for the requested
   * content pack are injected into the Logs platform for the duration of the subscription, so
   * detection rules can be exercised without onboarding the underlying integration first.
   *
   * <p><strong>Availability</strong>: this endpoint is restricted to Cloud SIEM trial organizations
   * on an eligible pricing model. Non-trial orgs receive <code>403 Forbidden</code>, the feature
   * flag may also reject requests with <code>400 Bad Request</code>, and legacy pricing tiers
   * receive a response with <code>status: not_available</code>.
   *
   * @param body The content pack to subscribe to and the desired duration of the subscription.
   *     (required)
   * @return ApiResponse&lt;SampleLogGenerationSubscriptionResponse&gt;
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
  public ApiResponse<SampleLogGenerationSubscriptionResponse>
      createSampleLogGenerationSubscriptionWithHttpInfo(
          SampleLogGenerationSubscriptionCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSampleLogGenerationSubscription";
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
              + " createSampleLogGenerationSubscription");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSampleLogGenerationSubscription",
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
        new GenericType<SampleLogGenerationSubscriptionResponse>() {});
  }

  /**
   * Subscribe to sample log generation.
   *
   * <p>See {@link #createSampleLogGenerationSubscriptionWithHttpInfo}.
   *
   * @param body The content pack to subscribe to and the desired duration of the subscription.
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SampleLogGenerationSubscriptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>>
      createSampleLogGenerationSubscriptionWithHttpInfoAsync(
          SampleLogGenerationSubscriptionCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSampleLogGenerationSubscription";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSampleLogGenerationSubscription"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSampleLogGenerationSubscription",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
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
        new GenericType<SampleLogGenerationSubscriptionResponse>() {});
  }

  /**
   * Create a security filter.
   *
   * <p>See {@link #createSecurityFilterWithHttpInfo}.
   *
   * @param body The definition of the new security filter. (required)
   * @return SecurityFilterResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityFilterResponse createSecurityFilter(SecurityFilterCreateRequest body)
      throws ApiException {
    return createSecurityFilterWithHttpInfo(body).getData();
  }

  /**
   * Create a security filter.
   *
   * <p>See {@link #createSecurityFilterWithHttpInfoAsync}.
   *
   * @param body The definition of the new security filter. (required)
   * @return CompletableFuture&lt;SecurityFilterResponse&gt;
   */
  public CompletableFuture<SecurityFilterResponse> createSecurityFilterAsync(
      SecurityFilterCreateRequest body) {
    return createSecurityFilterWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a security filter.
   *
   * <p>See the <a
   * href="https://docs.datadoghq.com/security_platform/guide/how-to-setup-security-filters-using-security-monitoring-api/">security
   * filter guide</a> for more examples.
   *
   * @param body The definition of the new security filter. (required)
   * @return ApiResponse&lt;SecurityFilterResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityFilterResponse> createSecurityFilterWithHttpInfo(
      SecurityFilterCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSecurityFilter");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFilter",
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Create a security filter.
   *
   * <p>See {@link #createSecurityFilterWithHttpInfo}.
   *
   * @param body The definition of the new security filter. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityFilterResponse>>
      createSecurityFilterWithHttpInfoAsync(SecurityFilterCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createSecurityFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFilter",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Create a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringBatchMigrationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResponse createSecurityMonitoringBatchMigration(
      SecurityMonitoringBatchMigrationCreateRequest body) throws ApiException {
    return createSecurityMonitoringBatchMigrationWithHttpInfo(body).getData();
  }

  /**
   * Create a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResponse>
      createSecurityMonitoringBatchMigrationAsync(
          SecurityMonitoringBatchMigrationCreateRequest body) {
    return createSecurityMonitoringBatchMigrationWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a batch migration in the <code>draft</code> status, together with 1 to 100 initial
   * resources. Each resource holds one source rule to translate into a Cloud SIEM detection rule.
   * To load more rules, add them with the add resources endpoint before starting the batch
   * migration. A batch migration can hold up to 1000 resources. The response does not include the
   * created resources: list the resources of the batch migration to retrieve them. Alternatively,
   * use the start-a-rule-proposal endpoint to get a single proposed rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationResponse>
      createSecurityMonitoringBatchMigrationWithHttpInfo(
          SecurityMonitoringBatchMigrationCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringBatchMigration";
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
              + " createSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/batch-migrations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringBatchMigration",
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
        new GenericType<SecurityMonitoringBatchMigrationResponse>() {});
  }

  /**
   * Create a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>>
      createSecurityMonitoringBatchMigrationWithHttpInfoAsync(
          SecurityMonitoringBatchMigrationCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/batch-migrations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringBatchMigration",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationResponse>() {});
  }

  /**
   * Add resources to a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return SecurityMonitoringBatchMigrationResourcesCreateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResourcesCreateResponse
      createSecurityMonitoringBatchMigrationResources(
          UUID batchId, SecurityMonitoringBatchMigrationResourcesCreateRequest body)
          throws ApiException {
    return createSecurityMonitoringBatchMigrationResourcesWithHttpInfo(batchId, body).getData();
  }

  /**
   * Add resources to a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResourcesCreateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResourcesCreateResponse>
      createSecurityMonitoringBatchMigrationResourcesAsync(
          UUID batchId, SecurityMonitoringBatchMigrationResourcesCreateRequest body) {
    return createSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(batchId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Add 1 to 1000 resources to a <code>draft</code> batch migration. Returns <code>409 Conflict
   * </code> if the batch migration is not <code>draft</code>, and <code>400 Bad Request</code> if
   * the batch migration would contain more than 1000 resources.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationResourcesCreateResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>
      createSecurityMonitoringBatchMigrationResourcesWithHttpInfo(
          UUID batchId, SecurityMonitoringBatchMigrationResourcesCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " createSecurityMonitoringBatchMigrationResources");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createSecurityMonitoringBatchMigrationResources");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringBatchMigrationResources",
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
        new GenericType<SecurityMonitoringBatchMigrationResourcesCreateResponse>() {});
  }

  /**
   * Add resources to a batch migration.
   *
   * <p>See {@link #createSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationResourcesCreateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>>
      createSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(
          UUID batchId, SecurityMonitoringBatchMigrationResourcesCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>>
          result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>>
          result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " createSecurityMonitoringBatchMigrationResources"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>>
          result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringBatchMigrationResources"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringBatchMigrationResources",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesCreateResponse>>
          result = new CompletableFuture<>();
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
        new GenericType<SecurityMonitoringBatchMigrationResourcesCreateResponse>() {});
  }

  /**
   * Create a critical asset.
   *
   * <p>See {@link #createSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param body The definition of the new critical asset. (required)
   * @return SecurityMonitoringCriticalAssetResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringCriticalAssetResponse createSecurityMonitoringCriticalAsset(
      SecurityMonitoringCriticalAssetCreateRequest body) throws ApiException {
    return createSecurityMonitoringCriticalAssetWithHttpInfo(body).getData();
  }

  /**
   * Create a critical asset.
   *
   * <p>See {@link #createSecurityMonitoringCriticalAssetWithHttpInfoAsync}.
   *
   * @param body The definition of the new critical asset. (required)
   * @return CompletableFuture&lt;SecurityMonitoringCriticalAssetResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringCriticalAssetResponse>
      createSecurityMonitoringCriticalAssetAsync(
          SecurityMonitoringCriticalAssetCreateRequest body) {
    return createSecurityMonitoringCriticalAssetWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new dynamic severity rule (previously called critical assets).
   *
   * @param body The definition of the new critical asset. (required)
   * @return ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringCriticalAssetResponse>
      createSecurityMonitoringCriticalAssetWithHttpInfo(
          SecurityMonitoringCriticalAssetCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createSecurityMonitoringCriticalAsset");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/critical_assets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringCriticalAsset",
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Create a critical asset.
   *
   * <p>See {@link #createSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param body The definition of the new critical asset. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>>
      createSecurityMonitoringCriticalAssetWithHttpInfoAsync(
          SecurityMonitoringCriticalAssetCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringCriticalAsset"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/critical_assets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringCriticalAsset",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Create a dataset.
   *
   * <p>See {@link #createSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringDatasetCreateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetCreateResponse createSecurityMonitoringDataset(
      SecurityMonitoringDatasetCreateRequest body) throws ApiException {
    return createSecurityMonitoringDatasetWithHttpInfo(body).getData();
  }

  /**
   * Create a dataset.
   *
   * <p>See {@link #createSecurityMonitoringDatasetWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringDatasetCreateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetCreateResponse>
      createSecurityMonitoringDatasetAsync(SecurityMonitoringDatasetCreateRequest body) {
    return createSecurityMonitoringDatasetWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new Cloud SIEM dataset. A dataset bundles a data source, a set of indexes, and a
   * search query that can be referenced from detection rules.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringDatasetCreateResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetCreateResponse>
      createSecurityMonitoringDatasetWithHttpInfo(SecurityMonitoringDatasetCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringDataset";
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
          "Missing the required parameter 'body' when calling createSecurityMonitoringDataset");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringDataset",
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
        new GenericType<SecurityMonitoringDatasetCreateResponse>() {});
  }

  /**
   * Create a dataset.
   *
   * <p>See {@link #createSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetCreateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetCreateResponse>>
      createSecurityMonitoringDatasetWithHttpInfoAsync(
          SecurityMonitoringDatasetCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetCreateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetCreateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringDataset",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetCreateResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetCreateResponse>() {});
  }

  /**
   * Create an entity context sync configuration.
   *
   * <p>See {@link #createSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param body The definition of the new integration configuration. (required)
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse createSecurityMonitoringIntegrationConfig(
      SecurityMonitoringIntegrationConfigCreateRequest body) throws ApiException {
    return createSecurityMonitoringIntegrationConfigWithHttpInfo(body).getData();
  }

  /**
   * Create an entity context sync configuration.
   *
   * <p>See {@link #createSecurityMonitoringIntegrationConfigWithHttpInfoAsync}.
   *
   * @param body The definition of the new integration configuration. (required)
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse>
      createSecurityMonitoringIntegrationConfigAsync(
          SecurityMonitoringIntegrationConfigCreateRequest body) {
    return createSecurityMonitoringIntegrationConfigWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new entity context sync configuration so Cloud SIEM can ingest entities from an
   * external source. The credentials provided in <code>secrets</code> are validated against the
   * source before the configuration is stored and never returned in subsequent responses.
   *
   * @param body The definition of the new integration configuration. (required)
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;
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
  public ApiResponse<SecurityMonitoringIntegrationConfigResponse>
      createSecurityMonitoringIntegrationConfigWithHttpInfo(
          SecurityMonitoringIntegrationConfigCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringIntegrationConfig";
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
              + " createSecurityMonitoringIntegrationConfig");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringIntegrationConfig",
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Create an entity context sync configuration.
   *
   * <p>See {@link #createSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param body The definition of the new integration configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>>
      createSecurityMonitoringIntegrationConfigWithHttpInfoAsync(
          SecurityMonitoringIntegrationConfigCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringIntegrationConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringIntegrationConfig",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Create a detection rule.
   *
   * <p>See {@link #createSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleResponse createSecurityMonitoringRule(
      SecurityMonitoringRuleCreatePayload body) throws ApiException {
    return createSecurityMonitoringRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a detection rule.
   *
   * <p>See {@link #createSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleResponse> createSecurityMonitoringRuleAsync(
      SecurityMonitoringRuleCreatePayload body) {
    return createSecurityMonitoringRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a detection rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleResponse&gt;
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
  public ApiResponse<SecurityMonitoringRuleResponse> createSecurityMonitoringRuleWithHttpInfo(
      SecurityMonitoringRuleCreatePayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Create a detection rule.
   *
   * <p>See {@link #createSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>>
      createSecurityMonitoringRuleWithHttpInfoAsync(SecurityMonitoringRuleCreatePayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Create a suppression rule.
   *
   * <p>See {@link #createSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param body The definition of the new suppression rule. (required)
   * @return SecurityMonitoringSuppressionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSuppressionResponse createSecurityMonitoringSuppression(
      SecurityMonitoringSuppressionCreateRequest body) throws ApiException {
    return createSecurityMonitoringSuppressionWithHttpInfo(body).getData();
  }

  /**
   * Create a suppression rule.
   *
   * <p>See {@link #createSecurityMonitoringSuppressionWithHttpInfoAsync}.
   *
   * @param body The definition of the new suppression rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSuppressionResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSuppressionResponse>
      createSecurityMonitoringSuppressionAsync(SecurityMonitoringSuppressionCreateRequest body) {
    return createSecurityMonitoringSuppressionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new suppression rule.
   *
   * @param body The definition of the new suppression rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSuppressionResponse>
      createSecurityMonitoringSuppressionWithHttpInfo(
          SecurityMonitoringSuppressionCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createSecurityMonitoringSuppression");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityMonitoringSuppression",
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /**
   * Create a suppression rule.
   *
   * <p>See {@link #createSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param body The definition of the new suppression rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>>
      createSecurityMonitoringSuppressionWithHttpInfoAsync(
          SecurityMonitoringSuppressionCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityMonitoringSuppression"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityMonitoringSuppression",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /**
   * Create a new signal-based notification rule.
   *
   * <p>See {@link #createSignalNotificationRuleWithHttpInfo}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse createSignalNotificationRule(
      CreateNotificationRuleParameters body) throws ApiException {
    return createSignalNotificationRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a new signal-based notification rule.
   *
   * <p>See {@link #createSignalNotificationRuleWithHttpInfoAsync}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> createSignalNotificationRuleAsync(
      CreateNotificationRuleParameters body) {
    return createSignalNotificationRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new notification rule for security signals and return the created rule. Set <code>
   * selectors.trigger_source</code> to <code>security_signals</code>. The signal routes only return
   * rules with that trigger source, so a rule with <code>security_findings</code> is read through
   * <code>GetVulnerabilityNotificationRules</code> instead. To notify on security findings, use
   * <code>CreateVulnerabilityNotificationRule</code>. <code>selectors.rule_types</code> accepts the
   * signal rule types <code>application_security</code>, <code>log_detection</code>, <code>
   * workload_security</code>, and <code>signal_correlation</code>. Give at least one; finding rule
   * types are rejected. <code>selectors.severities</code> accepts <code>critical</code>, <code>high
   * </code>, <code>medium</code>, <code>low</code>, and <code>info</code>; <code>unknown</code> is
   * rejected. <code>selectors.query</code> is at most 6,000 characters. Each entry in <code>targets
   * </code> is a handle that starts with <code>@</code>, such as an email address (<code>
   * @john.doe@email.com</code>) or an integration handle (<code>@slack-&lt;VALUES&gt;</code>); see
   * <code>targets</code>. <code>time_aggregation</code> is only available for finding-based rules:
   * omit it or set it to <code>0</code>. Trial organizations can't use email address targets: the
   * request returns 400. Rule names must be unique in the organization (case-insensitive); a
   * duplicate name returns 409. An organization can have at most 1,000 signal-based rules; past
   * that, the request returns 429.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the notification rule. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> createSignalNotificationRuleWithHttpInfo(
      CreateNotificationRuleParameters body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSignalNotificationRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/signals/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createSignalNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Create a new signal-based notification rule.
   *
   * <p>See {@link #createSignalNotificationRuleWithHttpInfo}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      createSignalNotificationRuleWithHttpInfoAsync(CreateNotificationRuleParameters body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createSignalNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/signals/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createSignalNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Create a new vulnerability-based notification rule.
   *
   * <p>See {@link #createVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse createVulnerabilityNotificationRule(
      CreateNotificationRuleParameters body) throws ApiException {
    return createVulnerabilityNotificationRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a new vulnerability-based notification rule.
   *
   * <p>See {@link #createVulnerabilityNotificationRuleWithHttpInfoAsync}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> createVulnerabilityNotificationRuleAsync(
      CreateNotificationRuleParameters body) {
    return createVulnerabilityNotificationRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new notification rule for security findings and return the created rule. Set <code>
   * selectors.trigger_source</code> to <code>security_findings</code>. The finding routes only
   * return rules with that trigger source, so a rule with <code>security_signals</code> is read
   * through <code>GetSignalNotificationRules</code> instead. To notify on security signals, use
   * <code>CreateSignalNotificationRule</code>. <code>selectors.rule_types</code> accepts the
   * finding rule types <code>application_code_vulnerability</code>, <code>
   * application_library_vulnerability</code>, <code>attack_path</code>, <code>
   * container_image_vulnerability</code>, <code>identity_risk</code>, <code>misconfiguration</code>
   * , <code>api_security</code>, <code>host_vulnerability</code>, <code>iac_misconfiguration</code>
   * , <code>sast_vulnerability</code>, <code>secret_vulnerability</code>, <code>workload_activity
   * </code>, <code>sensitive_data</code>, and <code>serverless_function_code_vulnerability</code>.
   * Give at least one; signal rule types are rejected. <code>selectors.severities</code> accepts
   * <code>critical</code>, <code>high</code>, <code>medium</code>, <code>low</code>, and <code>info
   * </code>; <code>unknown</code> is rejected. <code>selectors.query</code> is at most 6,000
   * characters, and can't filter on attributes in the <code>@workflow</code> or <code>@_dd</code>
   * namespaces, on <code>@status</code>, or on <code>@compliance.evaluation</code>. Each entry in
   * <code>targets</code> is a handle that starts with <code>@</code>, such as an email address (
   * <code>@john.doe@email.com</code>) or an integration handle (<code>@slack-&lt;VALUES&gt;</code>
   * ); see <code>targets</code>. <code>time_aggregation</code> is a rolling window in seconds, from
   * <code>1800</code> (30 minutes) to <code>2592000</code> (30 days); omit it or set it to <code>0
   * </code> for no aggregation. Trial organizations can't use email address targets: the request
   * returns 400. Rule names must be unique in the organization (case-insensitive); a duplicate name
   * returns 409. An organization can have at most 1,000 finding-based rules; past that, the request
   * returns 429.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the notification rule. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> createVulnerabilityNotificationRuleWithHttpInfo(
      CreateNotificationRuleParameters body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createVulnerabilityNotificationRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.createVulnerabilityNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Create a new vulnerability-based notification rule.
   *
   * <p>See {@link #createVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param body The body of the create notification rule request is composed of the rule type and
   *     the rule attributes: the rule name, the selectors, the notification targets, and the rule
   *     enabled status. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      createVulnerabilityNotificationRuleWithHttpInfoAsync(CreateNotificationRuleParameters body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createVulnerabilityNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.createVulnerabilityNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Deactivate content pack.
   *
   * <p>See {@link #deactivateContentPackWithHttpInfo}.
   *
   * @param contentPackId The ID of the content pack to deactivate (for example, <code>
   *     aws-cloudtrail</code>). (required)
   * @throws ApiException if fails to make API call
   */
  public void deactivateContentPack(String contentPackId) throws ApiException {
    deactivateContentPackWithHttpInfo(contentPackId);
  }

  /**
   * Deactivate content pack.
   *
   * <p>See {@link #deactivateContentPackWithHttpInfoAsync}.
   *
   * @param contentPackId The ID of the content pack to deactivate (for example, <code>
   *     aws-cloudtrail</code>). (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deactivateContentPackAsync(String contentPackId) {
    return deactivateContentPackWithHttpInfoAsync(contentPackId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deactivate a Cloud SIEM content pack. This operation removes the content pack's configuration
   * from log filters or security filters and updates the content pack activation state.
   *
   * @param contentPackId The ID of the content pack to deactivate (for example, <code>
   *     aws-cloudtrail</code>). (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deactivateContentPackWithHttpInfo(String contentPackId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deactivateContentPack";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'contentPackId' when calling deactivateContentPack");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/content_packs/{content_pack_id}/deactivate"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deactivateContentPack",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Deactivate content pack.
   *
   * <p>See {@link #deactivateContentPackWithHttpInfo}.
   *
   * @param contentPackId The ID of the content pack to deactivate (for example, <code>
   *     aws-cloudtrail</code>). (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deactivateContentPackWithHttpInfoAsync(
      String contentPackId) {
    // Check if unstable operation is enabled
    String operationId = "deactivateContentPack";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'contentPackId' when calling deactivateContentPack"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/content_packs/{content_pack_id}/deactivate"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deactivateContentPack",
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Deactivate an entity context sync integration.
   *
   * <p>See {@link #deactivateIntegrationWithHttpInfo}.
   *
   * @param integrationType The integration type to deactivate (for example, <code>entra_id</code>).
   *     (required)
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse deactivateIntegration(String integrationType)
      throws ApiException {
    return deactivateIntegrationWithHttpInfo(integrationType).getData();
  }

  /**
   * Deactivate an entity context sync integration.
   *
   * <p>See {@link #deactivateIntegrationWithHttpInfoAsync}.
   *
   * @param integrationType The integration type to deactivate (for example, <code>entra_id</code>).
   *     (required)
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse> deactivateIntegrationAsync(
      String integrationType) {
    return deactivateIntegrationWithHttpInfoAsync(integrationType)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deactivate all active entity context sync integrations of the given source type (for example,
   * Entra ID).
   *
   * @param integrationType The integration type to deactivate (for example, <code>entra_id</code>).
   *     (required)
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringIntegrationConfigResponse> deactivateIntegrationWithHttpInfo(
      String integrationType) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deactivateIntegration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationType' is set
    if (integrationType == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integrationType' when calling deactivateIntegration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_type}/deactivate"
            .replaceAll(
                "\\{" + "integration_type" + "\\}",
                apiClient.escapeString(integrationType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deactivateIntegration",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Deactivate an entity context sync integration.
   *
   * <p>See {@link #deactivateIntegrationWithHttpInfo}.
   *
   * @param integrationType The integration type to deactivate (for example, <code>entra_id</code>).
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>>
      deactivateIntegrationWithHttpInfoAsync(String integrationType) {
    // Check if unstable operation is enabled
    String operationId = "deactivateIntegration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationType' is set
    if (integrationType == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationType' when calling"
                  + " deactivateIntegration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_type}/deactivate"
            .replaceAll(
                "\\{" + "integration_type" + "\\}",
                apiClient.escapeString(integrationType.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deactivateIntegration",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Delete an existing job.
   *
   * <p>See {@link #deleteHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteHistoricalJob(String jobId) throws ApiException {
    deleteHistoricalJobWithHttpInfo(jobId);
  }

  /**
   * Delete an existing job.
   *
   * <p>See {@link #deleteHistoricalJobWithHttpInfoAsync}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteHistoricalJobAsync(String jobId) {
    return deleteHistoricalJobWithHttpInfoAsync(jobId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an existing job.
   *
   * @param jobId The ID of the job. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteHistoricalJobWithHttpInfo(String jobId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'jobId' when calling deleteHistoricalJob");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteHistoricalJob",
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
   * Delete an existing job.
   *
   * <p>See {@link #deleteHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteHistoricalJobWithHttpInfoAsync(String jobId) {
    // Check if unstable operation is enabled
    String operationId = "deleteHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'jobId' when calling deleteHistoricalJob"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteHistoricalJob",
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
   * Unsubscribe from sample log generation.
   *
   * <p>See {@link #deleteSampleLogGenerationSubscriptionWithHttpInfo}.
   *
   * @param contentPackId The identifier of the Cloud SIEM content pack to operate on (for example,
   *     <code>aws-cloudtrail</code>). (required)
   * @return SampleLogGenerationSubscriptionResponse
   * @throws ApiException if fails to make API call
   */
  public SampleLogGenerationSubscriptionResponse deleteSampleLogGenerationSubscription(
      String contentPackId) throws ApiException {
    return deleteSampleLogGenerationSubscriptionWithHttpInfo(contentPackId).getData();
  }

  /**
   * Unsubscribe from sample log generation.
   *
   * <p>See {@link #deleteSampleLogGenerationSubscriptionWithHttpInfoAsync}.
   *
   * @param contentPackId The identifier of the Cloud SIEM content pack to operate on (for example,
   *     <code>aws-cloudtrail</code>). (required)
   * @return CompletableFuture&lt;SampleLogGenerationSubscriptionResponse&gt;
   */
  public CompletableFuture<SampleLogGenerationSubscriptionResponse>
      deleteSampleLogGenerationSubscriptionAsync(String contentPackId) {
    return deleteSampleLogGenerationSubscriptionWithHttpInfoAsync(contentPackId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Unsubscribe from sample log generation for a Cloud SIEM content pack. After unsubscribing, no
   * more sample logs are generated for the requested content pack.
   *
   * <p><strong>Availability</strong>: this endpoint is restricted to Cloud SIEM trial organizations
   * on an eligible pricing model. Non-trial orgs receive <code>403 Forbidden</code>, the feature
   * flag may also reject requests with <code>400 Bad Request</code>, and legacy pricing tiers
   * receive a response with <code>status: not_available</code>.
   *
   * @param contentPackId The identifier of the Cloud SIEM content pack to operate on (for example,
   *     <code>aws-cloudtrail</code>). (required)
   * @return ApiResponse&lt;SampleLogGenerationSubscriptionResponse&gt;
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
  public ApiResponse<SampleLogGenerationSubscriptionResponse>
      deleteSampleLogGenerationSubscriptionWithHttpInfo(String contentPackId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSampleLogGenerationSubscription";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'contentPackId' when calling"
              + " deleteSampleLogGenerationSubscription");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/sample_log_generation/subscriptions/{content_pack_id}"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSampleLogGenerationSubscription",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SampleLogGenerationSubscriptionResponse>() {});
  }

  /**
   * Unsubscribe from sample log generation.
   *
   * <p>See {@link #deleteSampleLogGenerationSubscriptionWithHttpInfo}.
   *
   * @param contentPackId The identifier of the Cloud SIEM content pack to operate on (for example,
   *     <code>aws-cloudtrail</code>). (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SampleLogGenerationSubscriptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>>
      deleteSampleLogGenerationSubscriptionWithHttpInfoAsync(String contentPackId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSampleLogGenerationSubscription";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'contentPackId' is set
    if (contentPackId == null) {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'contentPackId' when calling"
                  + " deleteSampleLogGenerationSubscription"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/sample_log_generation/subscriptions/{content_pack_id}"
            .replaceAll(
                "\\{" + "content_pack_id" + "\\}",
                apiClient.escapeString(contentPackId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSampleLogGenerationSubscription",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<SampleLogGenerationSubscriptionResponse>() {});
  }

  /**
   * Delete a security filter.
   *
   * <p>See {@link #deleteSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFilter(String securityFilterId) throws ApiException {
    deleteSecurityFilterWithHttpInfo(securityFilterId);
  }

  /**
   * Delete a security filter.
   *
   * <p>See {@link #deleteSecurityFilterWithHttpInfoAsync}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFilterAsync(String securityFilterId) {
    return deleteSecurityFilterWithHttpInfoAsync(securityFilterId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific security filter.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFilterWithHttpInfo(String securityFilterId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'securityFilterId' when calling deleteSecurityFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFilter",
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
   * Delete a security filter.
   *
   * <p>See {@link #deleteSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityFilterWithHttpInfoAsync(
      String securityFilterId) {
    Object localVarPostBody = null;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'securityFilterId' when calling"
                  + " deleteSecurityFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFilter",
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
   * Delete a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringBatchMigration(UUID batchId) throws ApiException {
    deleteSecurityMonitoringBatchMigrationWithHttpInfo(batchId);
  }

  /**
   * Delete a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringBatchMigrationAsync(UUID batchId) {
    return deleteSecurityMonitoringBatchMigrationWithHttpInfoAsync(batchId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a batch migration and its resources. Detection rules that were already published are not
   * deleted. Returns <code>409 Conflict</code> while any resource is <code>in_progress</code> or
   * <code>publishing</code>: cancel the batch migration, or wait for publishing to finish, and then
   * try again.
   *
   * @param batchId The UUID of the batch migration. (required)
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
  public ApiResponse<Void> deleteSecurityMonitoringBatchMigrationWithHttpInfo(UUID batchId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " deleteSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringBatchMigration",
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
   * Delete a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityMonitoringBatchMigrationWithHttpInfoAsync(UUID batchId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " deleteSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringBatchMigration",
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
   * Delete resources from a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringBatchMigrationResources(
      UUID batchId, SecurityMonitoringBatchMigrationResourcesDeleteRequest body)
      throws ApiException {
    deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfo(batchId, body);
  }

  /**
   * Delete resources from a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringBatchMigrationResourcesAsync(
      UUID batchId, SecurityMonitoringBatchMigrationResourcesDeleteRequest body) {
    return deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(batchId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete resources from a batch migration. The request is all-or-nothing: it returns <code>
   * 404 Not Found</code> if any resource does not exist, and <code>409 Conflict</code> if any
   * resource is <code>in_progress</code> or <code>publishing</code>. In both cases nothing is
   * deleted. Duplicate resource IDs are ignored. Detection rules already published from the deleted
   * resources are not deleted.
   *
   * @param batchId The UUID of the batch migration. (required)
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
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfo(
      UUID batchId, SecurityMonitoringBatchMigrationResourcesDeleteRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " deleteSecurityMonitoringBatchMigrationResources");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " deleteSecurityMonitoringBatchMigrationResources");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringBatchMigrationResources",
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
   * Delete resources from a batch migration.
   *
   * <p>See {@link #deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(
          UUID batchId, SecurityMonitoringBatchMigrationResourcesDeleteRequest body) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " deleteSecurityMonitoringBatchMigrationResources"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " deleteSecurityMonitoringBatchMigrationResources"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringBatchMigrationResources",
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

  /**
   * Delete a critical asset.
   *
   * <p>See {@link #deleteSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringCriticalAsset(String criticalAssetId) throws ApiException {
    deleteSecurityMonitoringCriticalAssetWithHttpInfo(criticalAssetId);
  }

  /**
   * Delete a critical asset.
   *
   * <p>See {@link #deleteSecurityMonitoringCriticalAssetWithHttpInfoAsync}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringCriticalAssetAsync(
      String criticalAssetId) {
    return deleteSecurityMonitoringCriticalAssetWithHttpInfoAsync(criticalAssetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific dynamic severity rule (previously called critical assets).
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityMonitoringCriticalAssetWithHttpInfo(String criticalAssetId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'criticalAssetId' when calling"
              + " deleteSecurityMonitoringCriticalAsset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringCriticalAsset",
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
   * Delete a critical asset.
   *
   * <p>See {@link #deleteSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityMonitoringCriticalAssetWithHttpInfoAsync(String criticalAssetId) {
    Object localVarPostBody = null;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'criticalAssetId' when calling"
                  + " deleteSecurityMonitoringCriticalAsset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringCriticalAsset",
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
   * Delete a dataset.
   *
   * <p>See {@link #deleteSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringDataset(String datasetId) throws ApiException {
    deleteSecurityMonitoringDatasetWithHttpInfo(datasetId);
  }

  /**
   * Delete a dataset.
   *
   * <p>See {@link #deleteSecurityMonitoringDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringDatasetAsync(String datasetId) {
    return deleteSecurityMonitoringDatasetWithHttpInfoAsync(datasetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Cloud SIEM dataset. Out-of-the-box datasets cannot be deleted and deleting a dataset
   * that is referenced by a detection rule is rejected.
   *
   * @param datasetId The UUID of the dataset. (required)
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
  public ApiResponse<Void> deleteSecurityMonitoringDatasetWithHttpInfo(String datasetId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling"
              + " deleteSecurityMonitoringDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringDataset",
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
   * Delete a dataset.
   *
   * <p>See {@link #deleteSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityMonitoringDatasetWithHttpInfoAsync(
      String datasetId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " deleteSecurityMonitoringDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringDataset",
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
   * Delete an entity context sync configuration.
   *
   * <p>See {@link #deleteSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringIntegrationConfig(String integrationConfigId)
      throws ApiException {
    deleteSecurityMonitoringIntegrationConfigWithHttpInfo(integrationConfigId);
  }

  /**
   * Delete an entity context sync configuration.
   *
   * <p>See {@link #deleteSecurityMonitoringIntegrationConfigWithHttpInfoAsync}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringIntegrationConfigAsync(
      String integrationConfigId) {
    return deleteSecurityMonitoringIntegrationConfigWithHttpInfoAsync(integrationConfigId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an entity context sync configuration. Cloud SIEM stops ingesting entities from this
   * source, and the credentials stored for the configuration are removed from the secrets store.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityMonitoringIntegrationConfigWithHttpInfo(
      String integrationConfigId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integrationConfigId' when calling"
              + " deleteSecurityMonitoringIntegrationConfig");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringIntegrationConfig",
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
   * Delete an entity context sync configuration.
   *
   * <p>See {@link #deleteSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityMonitoringIntegrationConfigWithHttpInfoAsync(String integrationConfigId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationConfigId' when calling"
                  + " deleteSecurityMonitoringIntegrationConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringIntegrationConfig",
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
   * Delete an existing rule.
   *
   * <p>See {@link #deleteSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringRule(String ruleId) throws ApiException {
    deleteSecurityMonitoringRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete an existing rule.
   *
   * <p>See {@link #deleteSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringRuleAsync(String ruleId) {
    return deleteSecurityMonitoringRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an existing rule. Default rules cannot be deleted.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityMonitoringRuleWithHttpInfo(String ruleId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling deleteSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringRule",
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
   * Delete an existing rule.
   *
   * <p>See {@link #deleteSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityMonitoringRuleWithHttpInfoAsync(
      String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling deleteSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringRule",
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
   * Delete a suppression rule.
   *
   * <p>See {@link #deleteSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityMonitoringSuppression(String suppressionId) throws ApiException {
    deleteSecurityMonitoringSuppressionWithHttpInfo(suppressionId);
  }

  /**
   * Delete a suppression rule.
   *
   * <p>See {@link #deleteSecurityMonitoringSuppressionWithHttpInfoAsync}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityMonitoringSuppressionAsync(String suppressionId) {
    return deleteSecurityMonitoringSuppressionWithHttpInfoAsync(suppressionId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific suppression rule.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityMonitoringSuppressionWithHttpInfo(String suppressionId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'suppressionId' when calling"
              + " deleteSecurityMonitoringSuppression");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityMonitoringSuppression",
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
   * Delete a suppression rule.
   *
   * <p>See {@link #deleteSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityMonitoringSuppressionWithHttpInfoAsync(
      String suppressionId) {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'suppressionId' when calling"
                  + " deleteSecurityMonitoringSuppression"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityMonitoringSuppression",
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
   * Delete a signal-based notification rule.
   *
   * <p>See {@link #deleteSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSignalNotificationRule(String id) throws ApiException {
    deleteSignalNotificationRuleWithHttpInfo(id);
  }

  /**
   * Delete a signal-based notification rule.
   *
   * <p>See {@link #deleteSignalNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSignalNotificationRuleAsync(String id) {
    return deleteSignalNotificationRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a notification rule for security signals. Get the rule <code>id</code> from <code>
   * GetSignalNotificationRules</code>. This route doesn't check the rule's <code>trigger_source
   * </code>, so make sure the <code>id</code> belongs to a signal rule. To stop notifications
   * without deleting the rule, set <code>enabled</code> to <code>false</code> with <code>
   * PatchSignalNotificationRule</code> instead.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Rule successfully deleted. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSignalNotificationRuleWithHttpInfo(String id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteSignalNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSignalNotificationRule",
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
   * Delete a signal-based notification rule.
   *
   * <p>See {@link #deleteSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSignalNotificationRuleWithHttpInfoAsync(
      String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling deleteSignalNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSignalNotificationRule",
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
   * Delete a vulnerability-based notification rule.
   *
   * <p>See {@link #deleteVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteVulnerabilityNotificationRule(String id) throws ApiException {
    deleteVulnerabilityNotificationRuleWithHttpInfo(id);
  }

  /**
   * Delete a vulnerability-based notification rule.
   *
   * <p>See {@link #deleteVulnerabilityNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteVulnerabilityNotificationRuleAsync(String id) {
    return deleteVulnerabilityNotificationRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a notification rule for security findings. Get the rule <code>id</code> from <code>
   * GetVulnerabilityNotificationRules</code>. This route doesn't check the rule's <code>
   * trigger_source</code>, so make sure the <code>id</code> belongs to a finding rule. To stop
   * notifications without deleting the rule, set <code>enabled</code> to <code>false</code> with
   * <code>PatchVulnerabilityNotificationRule</code> instead.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Rule successfully deleted. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteVulnerabilityNotificationRuleWithHttpInfo(String id)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'id' when calling deleteVulnerabilityNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteVulnerabilityNotificationRule",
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
   * Delete a vulnerability-based notification rule.
   *
   * <p>See {@link #deleteVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteVulnerabilityNotificationRuleWithHttpInfoAsync(
      String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling"
                  + " deleteVulnerabilityNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteVulnerabilityNotificationRule",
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
   * Update security signal triage state or assignee.
   *
   * <p>See {@link #editSecurityMonitoringSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal triage state or assignee update. (required)
   * @return SecurityMonitoringSignalTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalTriageUpdateResponse editSecurityMonitoringSignal(
      String signalId, SecurityMonitoringSignalUpdateRequest body) throws ApiException {
    return editSecurityMonitoringSignalWithHttpInfo(signalId, body).getData();
  }

  /**
   * Update security signal triage state or assignee.
   *
   * <p>See {@link #editSecurityMonitoringSignalWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal triage state or assignee update. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalAsync(
          String signalId, SecurityMonitoringSignalUpdateRequest body) {
    return editSecurityMonitoringSignalWithHttpInfoAsync(signalId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the triage state or assignee of a security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal triage state or assignee update. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalWithHttpInfo(
          String signalId, SecurityMonitoringSignalUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling editSecurityMonitoringSignal");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling editSecurityMonitoringSignal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/update"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.editSecurityMonitoringSignal",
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Update security signal triage state or assignee.
   *
   * <p>See {@link #editSecurityMonitoringSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal triage state or assignee update. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>>
      editSecurityMonitoringSignalWithHttpInfoAsync(
          String signalId, SecurityMonitoringSignalUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " editSecurityMonitoringSignal"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling editSecurityMonitoringSignal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/update"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.editSecurityMonitoringSignal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Modify the triage assignee of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalAssigneeWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return SecurityMonitoringSignalTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalTriageUpdateResponse editSecurityMonitoringSignalAssignee(
      String signalId, SecurityMonitoringSignalAssigneeUpdateRequest body) throws ApiException {
    return editSecurityMonitoringSignalAssigneeWithHttpInfo(signalId, body).getData();
  }

  /**
   * Modify the triage assignee of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalAssigneeWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalAssigneeAsync(
          String signalId, SecurityMonitoringSignalAssigneeUpdateRequest body) {
    return editSecurityMonitoringSignalAssigneeWithHttpInfoAsync(signalId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Modify the triage assignee of a security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalAssigneeWithHttpInfo(
          String signalId, SecurityMonitoringSignalAssigneeUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling"
              + " editSecurityMonitoringSignalAssignee");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " editSecurityMonitoringSignalAssignee");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/assignee"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.editSecurityMonitoringSignalAssignee",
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Modify the triage assignee of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalAssigneeWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>>
      editSecurityMonitoringSignalAssigneeWithHttpInfoAsync(
          String signalId, SecurityMonitoringSignalAssigneeUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " editSecurityMonitoringSignalAssignee"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " editSecurityMonitoringSignalAssignee"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/assignee"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.editSecurityMonitoringSignalAssignee",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Change the related incidents of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalIncidentsWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return SecurityMonitoringSignalTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalTriageUpdateResponse editSecurityMonitoringSignalIncidents(
      String signalId, SecurityMonitoringSignalIncidentsUpdateRequest body) throws ApiException {
    return editSecurityMonitoringSignalIncidentsWithHttpInfo(signalId, body).getData();
  }

  /**
   * Change the related incidents of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalIncidentsWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalIncidentsAsync(
          String signalId, SecurityMonitoringSignalIncidentsUpdateRequest body) {
    return editSecurityMonitoringSignalIncidentsWithHttpInfoAsync(signalId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Change the related incidents for a security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalIncidentsWithHttpInfo(
          String signalId, SecurityMonitoringSignalIncidentsUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling"
              + " editSecurityMonitoringSignalIncidents");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " editSecurityMonitoringSignalIncidents");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/incidents"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.editSecurityMonitoringSignalIncidents",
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Change the related incidents of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalIncidentsWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>>
      editSecurityMonitoringSignalIncidentsWithHttpInfoAsync(
          String signalId, SecurityMonitoringSignalIncidentsUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " editSecurityMonitoringSignalIncidents"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " editSecurityMonitoringSignalIncidents"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/incidents"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.editSecurityMonitoringSignalIncidents",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Change the triage state of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalStateWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return SecurityMonitoringSignalTriageUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalTriageUpdateResponse editSecurityMonitoringSignalState(
      String signalId, SecurityMonitoringSignalStateUpdateRequest body) throws ApiException {
    return editSecurityMonitoringSignalStateWithHttpInfo(signalId, body).getData();
  }

  /**
   * Change the triage state of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalStateWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalStateAsync(
          String signalId, SecurityMonitoringSignalStateUpdateRequest body) {
    return editSecurityMonitoringSignalStateWithHttpInfoAsync(signalId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Change the triage state of a security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>
      editSecurityMonitoringSignalStateWithHttpInfo(
          String signalId, SecurityMonitoringSignalStateUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling"
              + " editSecurityMonitoringSignalState");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling editSecurityMonitoringSignalState");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/state"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.editSecurityMonitoringSignalState",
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Change the triage state of a security signal.
   *
   * <p>See {@link #editSecurityMonitoringSignalStateWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param body Attributes describing the signal update. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalTriageUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>>
      editSecurityMonitoringSignalStateWithHttpInfoAsync(
          String signalId, SecurityMonitoringSignalStateUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " editSecurityMonitoringSignalState"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " editSecurityMonitoringSignalState"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/state"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.editSecurityMonitoringSignalState",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalTriageUpdateResponse>> result =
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
        new GenericType<SecurityMonitoringSignalTriageUpdateResponse>() {});
  }

  /**
   * Export security monitoring resource to Terraform.
   *
   * <p>See {@link #exportSecurityMonitoringTerraformResourceWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param resourceId The ID of the security monitoring resource to export. (required)
   * @return SecurityMonitoringTerraformExportResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringTerraformExportResponse exportSecurityMonitoringTerraformResource(
      SecurityMonitoringTerraformResourceType resourceType, String resourceId) throws ApiException {
    return exportSecurityMonitoringTerraformResourceWithHttpInfo(resourceType, resourceId)
        .getData();
  }

  /**
   * Export security monitoring resource to Terraform.
   *
   * <p>See {@link #exportSecurityMonitoringTerraformResourceWithHttpInfoAsync}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param resourceId The ID of the security monitoring resource to export. (required)
   * @return CompletableFuture&lt;SecurityMonitoringTerraformExportResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringTerraformExportResponse>
      exportSecurityMonitoringTerraformResourceAsync(
          SecurityMonitoringTerraformResourceType resourceType, String resourceId) {
    return exportSecurityMonitoringTerraformResourceWithHttpInfoAsync(resourceType, resourceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Export a security monitoring resource to a Terraform configuration. The <code>resource_type
   * </code> path parameter specifies the type of resource to export and must be one of <code>
   * suppressions</code>, <code>critical_assets</code>, <code>security_filters</code>, or <code>
   * rules</code>. For <code>rules</code>, partner rules cannot be exported and return a 400 error.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param resourceId The ID of the security monitoring resource to export. (required)
   * @return ApiResponse&lt;SecurityMonitoringTerraformExportResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringTerraformExportResponse>
      exportSecurityMonitoringTerraformResourceWithHttpInfo(
          SecurityMonitoringTerraformResourceType resourceType, String resourceId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "exportSecurityMonitoringTerraformResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'resourceType' when calling"
              + " exportSecurityMonitoringTerraformResource");
    }

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'resourceId' when calling"
              + " exportSecurityMonitoringTerraformResource");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/{resource_id}"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()))
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.exportSecurityMonitoringTerraformResource",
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
        new GenericType<SecurityMonitoringTerraformExportResponse>() {});
  }

  /**
   * Export security monitoring resource to Terraform.
   *
   * <p>See {@link #exportSecurityMonitoringTerraformResourceWithHttpInfo}.
   *
   * @param resourceType The type of security monitoring resource to export. (required)
   * @param resourceId The ID of the security monitoring resource to export. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringTerraformExportResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>>
      exportSecurityMonitoringTerraformResourceWithHttpInfoAsync(
          SecurityMonitoringTerraformResourceType resourceType, String resourceId) {
    // Check if unstable operation is enabled
    String operationId = "exportSecurityMonitoringTerraformResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'resourceType' is set
    if (resourceType == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceType' when calling"
                  + " exportSecurityMonitoringTerraformResource"));
      return result;
    }

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceId' when calling"
                  + " exportSecurityMonitoringTerraformResource"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/terraform/{resource_type}/{resource_id}"
            .replaceAll(
                "\\{" + "resource_type" + "\\}", apiClient.escapeString(resourceType.toString()))
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.exportSecurityMonitoringTerraformResource",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringTerraformExportResponse>> result =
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
        new GenericType<SecurityMonitoringTerraformExportResponse>() {});
  }

  /**
   * Get AWS IAM Identity Center account prerequisites.
   *
   * <p>See {@link #getAWSIdentityCenterAWSAccountsWithHttpInfo}.
   *
   * @return SecurityMonitoringAWSIdentityCenterAWSAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringAWSIdentityCenterAWSAccountsResponse getAWSIdentityCenterAWSAccounts()
      throws ApiException {
    return getAWSIdentityCenterAWSAccountsWithHttpInfo().getData();
  }

  /**
   * Get AWS IAM Identity Center account prerequisites.
   *
   * <p>See {@link #getAWSIdentityCenterAWSAccountsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringAWSIdentityCenterAWSAccountsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>
      getAWSIdentityCenterAWSAccountsAsync() {
    return getAWSIdentityCenterAWSAccountsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the integrated AWS accounts that the AWS IAM Identity Center entity context sync reads
   * users from, and whether users have been collected from them. Collected users are a prerequisite
   * for creating or enabling the AWS IAM Identity Center entity context sync configuration. The
   * accounts include AWS Organization management accounts and any accounts that users were
   * collected from.
   *
   * @return ApiResponse&lt;SecurityMonitoringAWSIdentityCenterAWSAccountsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>
      getAWSIdentityCenterAWSAccountsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getAWSIdentityCenterAWSAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/aws_identity_center/aws_accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getAWSIdentityCenterAWSAccounts",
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
        new GenericType<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>() {});
  }

  /**
   * Get AWS IAM Identity Center account prerequisites.
   *
   * <p>See {@link #getAWSIdentityCenterAWSAccountsWithHttpInfo}.
   *
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringAWSIdentityCenterAWSAccountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>>
      getAWSIdentityCenterAWSAccountsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getAWSIdentityCenterAWSAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>>
          result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/aws_identity_center/aws_accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getAWSIdentityCenterAWSAccounts",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>>
          result = new CompletableFuture<>();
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
        new GenericType<SecurityMonitoringAWSIdentityCenterAWSAccountsResponse>() {});
  }

  /**
   * Get content pack states.
   *
   * <p>See {@link #getContentPacksStatesWithHttpInfo}.
   *
   * @return SecurityMonitoringContentPackStatesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringContentPackStatesResponse getContentPacksStates() throws ApiException {
    return getContentPacksStatesWithHttpInfo().getData();
  }

  /**
   * Get content pack states.
   *
   * <p>See {@link #getContentPacksStatesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringContentPackStatesResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringContentPackStatesResponse>
      getContentPacksStatesAsync() {
    return getContentPacksStatesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the activation state, integration status, and log collection status for all Cloud SIEM
   * content packs.
   *
   * @return ApiResponse&lt;SecurityMonitoringContentPackStatesResponse&gt;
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
  public ApiResponse<SecurityMonitoringContentPackStatesResponse>
      getContentPacksStatesWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getContentPacksStates";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/content_packs/states";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getContentPacksStates",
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
        new GenericType<SecurityMonitoringContentPackStatesResponse>() {});
  }

  /**
   * Get content pack states.
   *
   * <p>See {@link #getContentPacksStatesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringContentPackStatesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringContentPackStatesResponse>>
      getContentPacksStatesWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getContentPacksStates";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringContentPackStatesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/content_packs/states";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getContentPacksStates",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringContentPackStatesResponse>> result =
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
        new GenericType<SecurityMonitoringContentPackStatesResponse>() {});
  }

  /**
   * Get critical assets affecting a specific rule.
   *
   * <p>See {@link #getCriticalAssetsAffectingRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return SecurityMonitoringCriticalAssetsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringCriticalAssetsResponse getCriticalAssetsAffectingRule(String ruleId)
      throws ApiException {
    return getCriticalAssetsAffectingRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get critical assets affecting a specific rule.
   *
   * <p>See {@link #getCriticalAssetsAffectingRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringCriticalAssetsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringCriticalAssetsResponse>
      getCriticalAssetsAffectingRuleAsync(String ruleId) {
    return getCriticalAssetsAffectingRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of dynamic severity rules (previously called critical assets) that affect a
   * specific existing rule by the rule's ID.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringCriticalAssetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringCriticalAssetsResponse>
      getCriticalAssetsAffectingRuleWithHttpInfo(String ruleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling getCriticalAssetsAffectingRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getCriticalAssetsAffectingRule",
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
        new GenericType<SecurityMonitoringCriticalAssetsResponse>() {});
  }

  /**
   * Get critical assets affecting a specific rule.
   *
   * <p>See {@link #getCriticalAssetsAffectingRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringCriticalAssetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetsResponse>>
      getCriticalAssetsAffectingRuleWithHttpInfoAsync(String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getCriticalAssetsAffectingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getCriticalAssetsAffectingRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetsResponse>> result =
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
        new GenericType<SecurityMonitoringCriticalAssetsResponse>() {});
  }

  /** Manage optional parameters to getEntityContext. */
  public static class GetEntityContextOptionalParameters {
    private String query;
    private EntityContextEntityType entityType;
    private String from;
    private String to;
    private String asOf;
    private Long limit;
    private String pageToken;

    /**
     * Set query.
     *
     * @param query A free-text query (for example, an email address or principal ID) used to filter
     *     the entities returned. (optional)
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set entityType.
     *
     * @param entityType The type of entity to retrieve. Only <code>siem_entity_identity</code> is
     *     currently supported. Defaults to <code>siem_entity_identity</code>. (optional, default to
     *     "siem_entity_identity")
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters entityType(EntityContextEntityType entityType) {
      this.entityType = entityType;
      return this;
    }

    /**
     * Set from.
     *
     * @param from The start of the time range to query, as an RFC3339 timestamp or a relative time
     *     (for example, <code>now-7d</code>). Defaults to <code>now-7d</code>. Ignored when <code>
     *     as_of</code> is set. (optional, default to "now-7d")
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters from(String from) {
      this.from = from;
      return this;
    }

    /**
     * Set to.
     *
     * @param to The end of the time range to query, as an RFC3339 timestamp or a relative time (for
     *     example, <code>now</code>). Defaults to <code>now</code>. Ignored when <code>as_of</code>
     *     is set. (optional, default to "now")
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters to(String to) {
      this.to = to;
      return this;
    }

    /**
     * Set asOf.
     *
     * @param asOf A point in time at which to query the entity revisions, as an RFC3339 timestamp,
     *     a Unix timestamp (in seconds), or a relative time (for example, <code>now-1d</code>).
     *     When set, <code>from</code> and <code>to</code> are ignored. Cannot be combined with
     *     custom <code>from</code> / <code>to</code> values. (optional)
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters asOf(String asOf) {
      this.asOf = asOf;
      return this;
    }

    /**
     * Set limit.
     *
     * @param limit The maximum number of entities to return. (optional, default to 250)
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters limit(Long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set pageToken.
     *
     * @param pageToken An opaque token used to fetch the next page of results, as returned in
     *     <code>meta.page.next_token</code> of a previous response. (optional)
     * @return GetEntityContextOptionalParameters
     */
    public GetEntityContextOptionalParameters pageToken(String pageToken) {
      this.pageToken = pageToken;
      return this;
    }
  }

  /**
   * Get entity context.
   *
   * <p>See {@link #getEntityContextWithHttpInfo}.
   *
   * @return EntityContextResponse
   * @throws ApiException if fails to make API call
   */
  public EntityContextResponse getEntityContext() throws ApiException {
    return getEntityContextWithHttpInfo(new GetEntityContextOptionalParameters()).getData();
  }

  /**
   * Get entity context.
   *
   * <p>See {@link #getEntityContextWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;EntityContextResponse&gt;
   */
  public CompletableFuture<EntityContextResponse> getEntityContextAsync() {
    return getEntityContextWithHttpInfoAsync(new GetEntityContextOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get entity context.
   *
   * <p>See {@link #getEntityContextWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return EntityContextResponse
   * @throws ApiException if fails to make API call
   */
  public EntityContextResponse getEntityContext(GetEntityContextOptionalParameters parameters)
      throws ApiException {
    return getEntityContextWithHttpInfo(parameters).getData();
  }

  /**
   * Get entity context.
   *
   * <p>See {@link #getEntityContextWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EntityContextResponse&gt;
   */
  public CompletableFuture<EntityContextResponse> getEntityContextAsync(
      GetEntityContextOptionalParameters parameters) {
    return getEntityContextWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search the Cloud SIEM entity context store for entities that match a query, and return the
   * historical revisions of each entity in the requested time range. The endpoint can either return
   * revisions across an interval (<code>from</code> / <code>to</code>) or the snapshot of each
   * entity at a single point in time (<code>as_of</code>); the two modes are mutually exclusive.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EntityContextResponse&gt;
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
  public ApiResponse<EntityContextResponse> getEntityContextWithHttpInfo(
      GetEntityContextOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEntityContext";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String query = parameters.query;
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    String asOf = parameters.asOf;
    Long limit = parameters.limit;
    String pageToken = parameters.pageToken;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/entity_context";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "as_of", asOf));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page_token", pageToken));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getEntityContext",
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
        new GenericType<EntityContextResponse>() {});
  }

  /**
   * Get entity context.
   *
   * <p>See {@link #getEntityContextWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EntityContextResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EntityContextResponse>> getEntityContextWithHttpInfoAsync(
      GetEntityContextOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getEntityContext";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EntityContextResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String query = parameters.query;
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    String asOf = parameters.asOf;
    Long limit = parameters.limit;
    String pageToken = parameters.pageToken;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/entity_context";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "as_of", asOf));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page_token", pageToken));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getEntityContext",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EntityContextResponse>> result = new CompletableFuture<>();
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
        new GenericType<EntityContextResponse>() {});
  }

  /** Manage optional parameters to getEntityContextRecentlyUpdated. */
  public static class GetEntityContextRecentlyUpdatedOptionalParameters {
    private String query;
    private EntityContextEntityType entityType;
    private String from;
    private String to;
    private Long limit;
    private EntityContextRevisionsMode revisions;

    /**
     * Set query.
     *
     * @param query A free-text query (for example, an email address or principal ID) used to filter
     *     the entities returned. (optional)
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set entityType.
     *
     * @param entityType The type of entity to retrieve. Only <code>siem_entity_identity</code> is
     *     currently supported. Defaults to <code>siem_entity_identity</code>. (optional, default to
     *     "siem_entity_identity")
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters entityType(
        EntityContextEntityType entityType) {
      this.entityType = entityType;
      return this;
    }

    /**
     * Set from.
     *
     * @param from The start of the time range to query, as an RFC3339 timestamp or a relative time
     *     (for example, <code>now-7d</code>). Defaults to <code>now-7d</code>. (optional, default
     *     to "now-7d")
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters from(String from) {
      this.from = from;
      return this;
    }

    /**
     * Set to.
     *
     * @param to The end of the time range to query, as an RFC3339 timestamp or a relative time (for
     *     example, <code>now</code>). Defaults to <code>now</code>. Entities are ranked by their
     *     most recent revision within <code>[from, to]</code>. (optional, default to "now")
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters to(String to) {
      this.to = to;
      return this;
    }

    /**
     * Set limit.
     *
     * @param limit The number of entities to return. Must be between 1 and 100. (optional, default
     *     to 50)
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters limit(Long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set revisions.
     *
     * @param revisions Which revisions to return for each entity: <code>latest</code> returns only
     *     the latest revision of each entity as of <code>to</code>, and <code>all</code> returns
     *     every revision in the requested time range. (optional, default to "latest")
     * @return GetEntityContextRecentlyUpdatedOptionalParameters
     */
    public GetEntityContextRecentlyUpdatedOptionalParameters revisions(
        EntityContextRevisionsMode revisions) {
      this.revisions = revisions;
      return this;
    }
  }

  /**
   * Get recently updated entity context.
   *
   * <p>See {@link #getEntityContextRecentlyUpdatedWithHttpInfo}.
   *
   * @return RecentlyUpdatedEntitiesResponse
   * @throws ApiException if fails to make API call
   */
  public RecentlyUpdatedEntitiesResponse getEntityContextRecentlyUpdated() throws ApiException {
    return getEntityContextRecentlyUpdatedWithHttpInfo(
            new GetEntityContextRecentlyUpdatedOptionalParameters())
        .getData();
  }

  /**
   * Get recently updated entity context.
   *
   * <p>See {@link #getEntityContextRecentlyUpdatedWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;RecentlyUpdatedEntitiesResponse&gt;
   */
  public CompletableFuture<RecentlyUpdatedEntitiesResponse> getEntityContextRecentlyUpdatedAsync() {
    return getEntityContextRecentlyUpdatedWithHttpInfoAsync(
            new GetEntityContextRecentlyUpdatedOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get recently updated entity context.
   *
   * <p>See {@link #getEntityContextRecentlyUpdatedWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return RecentlyUpdatedEntitiesResponse
   * @throws ApiException if fails to make API call
   */
  public RecentlyUpdatedEntitiesResponse getEntityContextRecentlyUpdated(
      GetEntityContextRecentlyUpdatedOptionalParameters parameters) throws ApiException {
    return getEntityContextRecentlyUpdatedWithHttpInfo(parameters).getData();
  }

  /**
   * Get recently updated entity context.
   *
   * <p>See {@link #getEntityContextRecentlyUpdatedWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;RecentlyUpdatedEntitiesResponse&gt;
   */
  public CompletableFuture<RecentlyUpdatedEntitiesResponse> getEntityContextRecentlyUpdatedAsync(
      GetEntityContextRecentlyUpdatedOptionalParameters parameters) {
    return getEntityContextRecentlyUpdatedWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the entities with the most recent updates in the Cloud SIEM entity context store. Entities
   * are ranked by the time of their most recent revision in the requested time range, and the top
   * <code>limit</code> entities are returned in that order. This endpoint is not paginated.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;RecentlyUpdatedEntitiesResponse&gt;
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
  public ApiResponse<RecentlyUpdatedEntitiesResponse> getEntityContextRecentlyUpdatedWithHttpInfo(
      GetEntityContextRecentlyUpdatedOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEntityContextRecentlyUpdated";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String query = parameters.query;
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    Long limit = parameters.limit;
    EntityContextRevisionsMode revisions = parameters.revisions;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/entity_context/recently_updated";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "revisions", revisions));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getEntityContextRecentlyUpdated",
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
        new GenericType<RecentlyUpdatedEntitiesResponse>() {});
  }

  /**
   * Get recently updated entity context.
   *
   * <p>See {@link #getEntityContextRecentlyUpdatedWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;RecentlyUpdatedEntitiesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RecentlyUpdatedEntitiesResponse>>
      getEntityContextRecentlyUpdatedWithHttpInfoAsync(
          GetEntityContextRecentlyUpdatedOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getEntityContextRecentlyUpdated";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<RecentlyUpdatedEntitiesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String query = parameters.query;
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    Long limit = parameters.limit;
    EntityContextRevisionsMode revisions = parameters.revisions;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/entity_context/recently_updated";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "revisions", revisions));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getEntityContextRecentlyUpdated",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RecentlyUpdatedEntitiesResponse>> result =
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
        new GenericType<RecentlyUpdatedEntitiesResponse>() {});
  }

  /**
   * Get Entra ID Azure App Registration prerequisites.
   *
   * <p>See {@link #getEntraIdAzureAppRegistrationsWithHttpInfo}.
   *
   * @return SecurityMonitoringEntraIdAzureAppRegistrationsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringEntraIdAzureAppRegistrationsResponse getEntraIdAzureAppRegistrations()
      throws ApiException {
    return getEntraIdAzureAppRegistrationsWithHttpInfo().getData();
  }

  /**
   * Get Entra ID Azure App Registration prerequisites.
   *
   * <p>See {@link #getEntraIdAzureAppRegistrationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringEntraIdAzureAppRegistrationsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>
      getEntraIdAzureAppRegistrationsAsync() {
    return getEntraIdAzureAppRegistrationsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the Azure App Registrations discovered for the organization and whether at least one of
   * them has resource collection enabled, which is a prerequisite for activating the Entra ID
   * entity context sync integration.
   *
   * @return ApiResponse&lt;SecurityMonitoringEntraIdAzureAppRegistrationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>
      getEntraIdAzureAppRegistrationsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEntraIdAzureAppRegistrations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/entra_id/azure_app_registrations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getEntraIdAzureAppRegistrations",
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
        new GenericType<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>() {});
  }

  /**
   * Get Entra ID Azure App Registration prerequisites.
   *
   * <p>See {@link #getEntraIdAzureAppRegistrationsWithHttpInfo}.
   *
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringEntraIdAzureAppRegistrationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>>
      getEntraIdAzureAppRegistrationsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getEntraIdAzureAppRegistrations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>>
          result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/entra_id/azure_app_registrations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getEntraIdAzureAppRegistrations",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>>
          result = new CompletableFuture<>();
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
        new GenericType<SecurityMonitoringEntraIdAzureAppRegistrationsResponse>() {});
  }

  /**
   * Get a job&#39;s details.
   *
   * <p>See {@link #getHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @return HistoricalJobResponse
   * @throws ApiException if fails to make API call
   */
  public HistoricalJobResponse getHistoricalJob(String jobId) throws ApiException {
    return getHistoricalJobWithHttpInfo(jobId).getData();
  }

  /**
   * Get a job&#39;s details.
   *
   * <p>See {@link #getHistoricalJobWithHttpInfoAsync}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture&lt;HistoricalJobResponse&gt;
   */
  public CompletableFuture<HistoricalJobResponse> getHistoricalJobAsync(String jobId) {
    return getHistoricalJobWithHttpInfoAsync(jobId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a job's details.
   *
   * @param jobId The ID of the job. (required)
   * @return ApiResponse&lt;HistoricalJobResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<HistoricalJobResponse> getHistoricalJobWithHttpInfo(String jobId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'jobId' when calling getHistoricalJob");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getHistoricalJob",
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
        new GenericType<HistoricalJobResponse>() {});
  }

  /**
   * Get a job&#39;s details.
   *
   * <p>See {@link #getHistoricalJobWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;HistoricalJobResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<HistoricalJobResponse>> getHistoricalJobWithHttpInfoAsync(
      String jobId) {
    // Check if unstable operation is enabled
    String operationId = "getHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<HistoricalJobResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      CompletableFuture<ApiResponse<HistoricalJobResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'jobId' when calling getHistoricalJob"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getHistoricalJob",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<HistoricalJobResponse>> result = new CompletableFuture<>();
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
        new GenericType<HistoricalJobResponse>() {});
  }

  /** Manage optional parameters to getIndicatorOfCompromise. */
  public static class GetIndicatorOfCompromiseOptionalParameters {
    private Boolean ocsf;
    private Boolean includeTriageHistory;
    private Integer triageHistoryLimit;
    private Integer triageHistoryOffset;

    /**
     * Set ocsf.
     *
     * @param ocsf When true, return only OCSF field-based matches. When false, return
     *     regex/message-based matches. (optional, default to true)
     * @return GetIndicatorOfCompromiseOptionalParameters
     */
    public GetIndicatorOfCompromiseOptionalParameters ocsf(Boolean ocsf) {
      this.ocsf = ocsf;
      return this;
    }

    /**
     * Set includeTriageHistory.
     *
     * @param includeTriageHistory Include full triage history for the indicator. (optional, default
     *     to false)
     * @return GetIndicatorOfCompromiseOptionalParameters
     */
    public GetIndicatorOfCompromiseOptionalParameters includeTriageHistory(
        Boolean includeTriageHistory) {
      this.includeTriageHistory = includeTriageHistory;
      return this;
    }

    /**
     * Set triageHistoryLimit.
     *
     * @param triageHistoryLimit Maximum number of triage history events returned. Only applied when
     *     <code>include_triage_history</code> is true. (optional, default to 50)
     * @return GetIndicatorOfCompromiseOptionalParameters
     */
    public GetIndicatorOfCompromiseOptionalParameters triageHistoryLimit(
        Integer triageHistoryLimit) {
      this.triageHistoryLimit = triageHistoryLimit;
      return this;
    }

    /**
     * Set triageHistoryOffset.
     *
     * @param triageHistoryOffset Pagination offset into the triage history. Only applied when
     *     <code>include_triage_history</code> is true. (optional, default to 0)
     * @return GetIndicatorOfCompromiseOptionalParameters
     */
    public GetIndicatorOfCompromiseOptionalParameters triageHistoryOffset(
        Integer triageHistoryOffset) {
      this.triageHistoryOffset = triageHistoryOffset;
      return this;
    }
  }

  /**
   * Get an indicator of compromise.
   *
   * <p>See {@link #getIndicatorOfCompromiseWithHttpInfo}.
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @return GetIoCIndicatorResponse
   * @throws ApiException if fails to make API call
   */
  public GetIoCIndicatorResponse getIndicatorOfCompromise(String indicator) throws ApiException {
    return getIndicatorOfCompromiseWithHttpInfo(
            indicator, new GetIndicatorOfCompromiseOptionalParameters())
        .getData();
  }

  /**
   * Get an indicator of compromise.
   *
   * <p>See {@link #getIndicatorOfCompromiseWithHttpInfoAsync}.
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @return CompletableFuture&lt;GetIoCIndicatorResponse&gt;
   */
  public CompletableFuture<GetIoCIndicatorResponse> getIndicatorOfCompromiseAsync(
      String indicator) {
    return getIndicatorOfCompromiseWithHttpInfoAsync(
            indicator, new GetIndicatorOfCompromiseOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an indicator of compromise.
   *
   * <p>See {@link #getIndicatorOfCompromiseWithHttpInfo}.
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return GetIoCIndicatorResponse
   * @throws ApiException if fails to make API call
   */
  public GetIoCIndicatorResponse getIndicatorOfCompromise(
      String indicator, GetIndicatorOfCompromiseOptionalParameters parameters) throws ApiException {
    return getIndicatorOfCompromiseWithHttpInfo(indicator, parameters).getData();
  }

  /**
   * Get an indicator of compromise.
   *
   * <p>See {@link #getIndicatorOfCompromiseWithHttpInfoAsync}.
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetIoCIndicatorResponse&gt;
   */
  public CompletableFuture<GetIoCIndicatorResponse> getIndicatorOfCompromiseAsync(
      String indicator, GetIndicatorOfCompromiseOptionalParameters parameters) {
    return getIndicatorOfCompromiseWithHttpInfoAsync(indicator, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get detailed information about a specific indicator of compromise (IoC).
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetIoCIndicatorResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetIoCIndicatorResponse> getIndicatorOfCompromiseWithHttpInfo(
      String indicator, GetIndicatorOfCompromiseOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getIndicatorOfCompromise";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'indicator' is set
    if (indicator == null) {
      throw new ApiException(
          400, "Missing the required parameter 'indicator' when calling getIndicatorOfCompromise");
    }
    Boolean ocsf = parameters.ocsf;
    Boolean includeTriageHistory = parameters.includeTriageHistory;
    Integer triageHistoryLimit = parameters.triageHistoryLimit;
    Integer triageHistoryOffset = parameters.triageHistoryOffset;
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer/indicator";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "indicator", indicator));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ocsf", ocsf));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_triage_history", includeTriageHistory));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "triage_history_limit", triageHistoryLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "triage_history_offset", triageHistoryOffset));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getIndicatorOfCompromise",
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
        new GenericType<GetIoCIndicatorResponse>() {});
  }

  /**
   * Get an indicator of compromise.
   *
   * <p>See {@link #getIndicatorOfCompromiseWithHttpInfo}.
   *
   * @param indicator The indicator value to look up (for example, an IP address or domain).
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetIoCIndicatorResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetIoCIndicatorResponse>>
      getIndicatorOfCompromiseWithHttpInfoAsync(
          String indicator, GetIndicatorOfCompromiseOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getIndicatorOfCompromise";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GetIoCIndicatorResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'indicator' is set
    if (indicator == null) {
      CompletableFuture<ApiResponse<GetIoCIndicatorResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'indicator' when calling getIndicatorOfCompromise"));
      return result;
    }
    Boolean ocsf = parameters.ocsf;
    Boolean includeTriageHistory = parameters.includeTriageHistory;
    Integer triageHistoryLimit = parameters.triageHistoryLimit;
    Integer triageHistoryOffset = parameters.triageHistoryOffset;
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer/indicator";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "indicator", indicator));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ocsf", ocsf));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "include_triage_history", includeTriageHistory));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "triage_history_limit", triageHistoryLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "triage_history_offset", triageHistoryOffset));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getIndicatorOfCompromise",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetIoCIndicatorResponse>> result = new CompletableFuture<>();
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
        new GenericType<GetIoCIndicatorResponse>() {});
  }

  /**
   * Get investigation queries for a signal.
   *
   * <p>See {@link #getInvestigationLogQueriesMatchingSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return SecurityMonitoringSignalSuggestedActionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalSuggestedActionsResponse getInvestigationLogQueriesMatchingSignal(
      String signalId) throws ApiException {
    return getInvestigationLogQueriesMatchingSignalWithHttpInfo(signalId).getData();
  }

  /**
   * Get investigation queries for a signal.
   *
   * <p>See {@link #getInvestigationLogQueriesMatchingSignalWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalSuggestedActionsResponse>
      getInvestigationLogQueriesMatchingSignalAsync(String signalId) {
    return getInvestigationLogQueriesMatchingSignalWithHttpInfoAsync(signalId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of investigation log queries available for a given security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>
      getInvestigationLogQueriesMatchingSignalWithHttpInfo(String signalId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling"
              + " getInvestigationLogQueriesMatchingSignal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/investigation_queries"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getInvestigationLogQueriesMatchingSignal",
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
        new GenericType<SecurityMonitoringSignalSuggestedActionsResponse>() {});
  }

  /**
   * Get investigation queries for a signal.
   *
   * <p>See {@link #getInvestigationLogQueriesMatchingSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>>
      getInvestigationLogQueriesMatchingSignalWithHttpInfoAsync(String signalId) {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " getInvestigationLogQueriesMatchingSignal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/investigation_queries"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getInvestigationLogQueriesMatchingSignal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>> result =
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
        new GenericType<SecurityMonitoringSignalSuggestedActionsResponse>() {});
  }

  /**
   * Get signals matching an event.
   *
   * <p>See {@link #getMatchingSignalsWithHttpInfo}.
   *
   * @param eventId The ID of the event to find matching signals for. (required)
   * @param track The product track that the event belongs to. (required)
   * @return MatchingSignalsResponse
   * @throws ApiException if fails to make API call
   */
  public MatchingSignalsResponse getMatchingSignals(String eventId, String track)
      throws ApiException {
    return getMatchingSignalsWithHttpInfo(eventId, track).getData();
  }

  /**
   * Get signals matching an event.
   *
   * <p>See {@link #getMatchingSignalsWithHttpInfoAsync}.
   *
   * @param eventId The ID of the event to find matching signals for. (required)
   * @param track The product track that the event belongs to. (required)
   * @return CompletableFuture&lt;MatchingSignalsResponse&gt;
   */
  public CompletableFuture<MatchingSignalsResponse> getMatchingSignalsAsync(
      String eventId, String track) {
    return getMatchingSignalsWithHttpInfoAsync(eventId, track)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the list of security signals that match a given event on the given track.
   *
   * @param eventId The ID of the event to find matching signals for. (required)
   * @param track The product track that the event belongs to. (required)
   * @return ApiResponse&lt;MatchingSignalsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MatchingSignalsResponse> getMatchingSignalsWithHttpInfo(
      String eventId, String track) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getMatchingSignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'eventId' is set
    if (eventId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'eventId' when calling getMatchingSignals");
    }

    // verify the required parameter 'track' is set
    if (track == null) {
      throw new ApiException(
          400, "Missing the required parameter 'track' when calling getMatchingSignals");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/events/{event_id}/matching_signals"
            .replaceAll("\\{" + "event_id" + "\\}", apiClient.escapeString(eventId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "track", track));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getMatchingSignals",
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
        new GenericType<MatchingSignalsResponse>() {});
  }

  /**
   * Get signals matching an event.
   *
   * <p>See {@link #getMatchingSignalsWithHttpInfo}.
   *
   * @param eventId The ID of the event to find matching signals for. (required)
   * @param track The product track that the event belongs to. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MatchingSignalsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MatchingSignalsResponse>>
      getMatchingSignalsWithHttpInfoAsync(String eventId, String track) {
    // Check if unstable operation is enabled
    String operationId = "getMatchingSignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MatchingSignalsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'eventId' is set
    if (eventId == null) {
      CompletableFuture<ApiResponse<MatchingSignalsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'eventId' when calling getMatchingSignals"));
      return result;
    }

    // verify the required parameter 'track' is set
    if (track == null) {
      CompletableFuture<ApiResponse<MatchingSignalsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'track' when calling getMatchingSignals"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/events/{event_id}/matching_signals"
            .replaceAll("\\{" + "event_id" + "\\}", apiClient.escapeString(eventId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "track", track));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getMatchingSignals",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MatchingSignalsResponse>> result = new CompletableFuture<>();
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
        new GenericType<MatchingSignalsResponse>() {});
  }

  /**
   * Get a remediation group.
   *
   * <p>See {@link #getRemediationGroupWithHttpInfo}.
   *
   * @param remediationGroupId ID of the remediation group, the <code>id</code> that the search
   *     remediation groups endpoint returns in <code>data[].id</code>. Treat it as an opaque
   *     string. (required)
   * @return GetRemediationGroupResponse
   * @throws ApiException if fails to make API call
   */
  public GetRemediationGroupResponse getRemediationGroup(String remediationGroupId)
      throws ApiException {
    return getRemediationGroupWithHttpInfo(remediationGroupId).getData();
  }

  /**
   * Get a remediation group.
   *
   * <p>See {@link #getRemediationGroupWithHttpInfoAsync}.
   *
   * @param remediationGroupId ID of the remediation group, the <code>id</code> that the search
   *     remediation groups endpoint returns in <code>data[].id</code>. Treat it as an opaque
   *     string. (required)
   * @return CompletableFuture&lt;GetRemediationGroupResponse&gt;
   */
  public CompletableFuture<GetRemediationGroupResponse> getRemediationGroupAsync(
      String remediationGroupId) {
    return getRemediationGroupWithHttpInfoAsync(remediationGroupId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a remediation group of your organization. A remediation group gathers the security findings
   * that one change fixes, such as updating a package in a repository or upgrading an image.
   *
   * <p>The group has the same attributes as in a search, with these differences:
   *
   * <ul>
   *   <li>The group's case is always added to <code>included</code>.
   *   <li>Its owner lists list up to 100 owners instead of 5.
   *   <li>When the group has no open findings left, its counts and its kind object cover its
   *       auto-closed findings.
   *   <li>When the group has no findings left, open or auto-closed, but has a case, it is returned
   *       with zero counts. Its kind object has zero counts and no <code>target_version</code>.
   *   <li>When the group has neither findings nor a case, the request returns 404.
   * </ul>
   *
   * <p>This endpoint requires the <code>cases_read</code> permission and one of the permissions
   * listed below.
   *
   * @param remediationGroupId ID of the remediation group, the <code>id</code> that the search
   *     remediation groups endpoint returns in <code>data[].id</code>. Treat it as an opaque
   *     string. (required)
   * @return ApiResponse&lt;GetRemediationGroupResponse&gt;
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
  public ApiResponse<GetRemediationGroupResponse> getRemediationGroupWithHttpInfo(
      String remediationGroupId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getRemediationGroup";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'remediationGroupId' is set
    if (remediationGroupId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'remediationGroupId' when calling getRemediationGroup");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/remediation_groups/{remediation_group_id}"
            .replaceAll(
                "\\{" + "remediation_group_id" + "\\}",
                apiClient.escapeString(remediationGroupId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getRemediationGroup",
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
        new GenericType<GetRemediationGroupResponse>() {});
  }

  /**
   * Get a remediation group.
   *
   * <p>See {@link #getRemediationGroupWithHttpInfo}.
   *
   * @param remediationGroupId ID of the remediation group, the <code>id</code> that the search
   *     remediation groups endpoint returns in <code>data[].id</code>. Treat it as an opaque
   *     string. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GetRemediationGroupResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetRemediationGroupResponse>>
      getRemediationGroupWithHttpInfoAsync(String remediationGroupId) {
    // Check if unstable operation is enabled
    String operationId = "getRemediationGroup";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GetRemediationGroupResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'remediationGroupId' is set
    if (remediationGroupId == null) {
      CompletableFuture<ApiResponse<GetRemediationGroupResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'remediationGroupId' when calling"
                  + " getRemediationGroup"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/remediation_groups/{remediation_group_id}"
            .replaceAll(
                "\\{" + "remediation_group_id" + "\\}",
                apiClient.escapeString(remediationGroupId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getRemediationGroup",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetRemediationGroupResponse>> result =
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
        new GenericType<GetRemediationGroupResponse>() {});
  }

  /** Manage optional parameters to getRuleVersionHistory. */
  public static class GetRuleVersionHistoryOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return GetRuleVersionHistoryOptionalParameters
     */
    public GetRuleVersionHistoryOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return GetRuleVersionHistoryOptionalParameters
     */
    public GetRuleVersionHistoryOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get a rule&#39;s version history.
   *
   * <p>See {@link #getRuleVersionHistoryWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return GetRuleVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public GetRuleVersionHistoryResponse getRuleVersionHistory(String ruleId) throws ApiException {
    return getRuleVersionHistoryWithHttpInfo(ruleId, new GetRuleVersionHistoryOptionalParameters())
        .getData();
  }

  /**
   * Get a rule&#39;s version history.
   *
   * <p>See {@link #getRuleVersionHistoryWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;GetRuleVersionHistoryResponse&gt;
   */
  public CompletableFuture<GetRuleVersionHistoryResponse> getRuleVersionHistoryAsync(
      String ruleId) {
    return getRuleVersionHistoryWithHttpInfoAsync(
            ruleId, new GetRuleVersionHistoryOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a rule&#39;s version history.
   *
   * <p>See {@link #getRuleVersionHistoryWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param parameters Optional parameters for the request.
   * @return GetRuleVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public GetRuleVersionHistoryResponse getRuleVersionHistory(
      String ruleId, GetRuleVersionHistoryOptionalParameters parameters) throws ApiException {
    return getRuleVersionHistoryWithHttpInfo(ruleId, parameters).getData();
  }

  /**
   * Get a rule&#39;s version history.
   *
   * <p>See {@link #getRuleVersionHistoryWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetRuleVersionHistoryResponse&gt;
   */
  public CompletableFuture<GetRuleVersionHistoryResponse> getRuleVersionHistoryAsync(
      String ruleId, GetRuleVersionHistoryOptionalParameters parameters) {
    return getRuleVersionHistoryWithHttpInfoAsync(ruleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a rule's version history.
   *
   * @param ruleId The ID of the rule. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetRuleVersionHistoryResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetRuleVersionHistoryResponse> getRuleVersionHistoryWithHttpInfo(
      String ruleId, GetRuleVersionHistoryOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling getRuleVersionHistory");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/version_history"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getRuleVersionHistory",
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
        new GenericType<GetRuleVersionHistoryResponse>() {});
  }

  /**
   * Get a rule&#39;s version history.
   *
   * <p>See {@link #getRuleVersionHistoryWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetRuleVersionHistoryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetRuleVersionHistoryResponse>>
      getRuleVersionHistoryWithHttpInfoAsync(
          String ruleId, GetRuleVersionHistoryOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<GetRuleVersionHistoryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'ruleId' when calling getRuleVersionHistory"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/version_history"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getRuleVersionHistory",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetRuleVersionHistoryResponse>> result =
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
        new GenericType<GetRuleVersionHistoryResponse>() {});
  }

  /**
   * Get a security filter.
   *
   * <p>See {@link #getSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return SecurityFilterResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityFilterResponse getSecurityFilter(String securityFilterId) throws ApiException {
    return getSecurityFilterWithHttpInfo(securityFilterId).getData();
  }

  /**
   * Get a security filter.
   *
   * <p>See {@link #getSecurityFilterWithHttpInfoAsync}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return CompletableFuture&lt;SecurityFilterResponse&gt;
   */
  public CompletableFuture<SecurityFilterResponse> getSecurityFilterAsync(String securityFilterId) {
    return getSecurityFilterWithHttpInfoAsync(securityFilterId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific security filter.
   *
   * <p>See the <a
   * href="https://docs.datadoghq.com/security_platform/guide/how-to-setup-security-filters-using-security-monitoring-api/">security
   * filter guide</a> for more examples.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return ApiResponse&lt;SecurityFilterResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityFilterResponse> getSecurityFilterWithHttpInfo(String securityFilterId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'securityFilterId' when calling getSecurityFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFilter",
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Get a security filter.
   *
   * <p>See {@link #getSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityFilterResponse>> getSecurityFilterWithHttpInfoAsync(
      String securityFilterId) {
    Object localVarPostBody = null;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'securityFilterId' when calling getSecurityFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFilter",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Get a critical asset.
   *
   * <p>See {@link #getSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return SecurityMonitoringCriticalAssetResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringCriticalAssetResponse getSecurityMonitoringCriticalAsset(
      String criticalAssetId) throws ApiException {
    return getSecurityMonitoringCriticalAssetWithHttpInfo(criticalAssetId).getData();
  }

  /**
   * Get a critical asset.
   *
   * <p>See {@link #getSecurityMonitoringCriticalAssetWithHttpInfoAsync}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return CompletableFuture&lt;SecurityMonitoringCriticalAssetResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringCriticalAssetResponse>
      getSecurityMonitoringCriticalAssetAsync(String criticalAssetId) {
    return getSecurityMonitoringCriticalAssetWithHttpInfoAsync(criticalAssetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific dynamic severity rule (previously called critical assets).
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringCriticalAssetResponse>
      getSecurityMonitoringCriticalAssetWithHttpInfo(String criticalAssetId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'criticalAssetId' when calling"
              + " getSecurityMonitoringCriticalAsset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringCriticalAsset",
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Get a critical asset.
   *
   * <p>See {@link #getSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>>
      getSecurityMonitoringCriticalAssetWithHttpInfoAsync(String criticalAssetId) {
    Object localVarPostBody = null;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'criticalAssetId' when calling"
                  + " getSecurityMonitoringCriticalAsset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringCriticalAsset",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Get a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return SecurityMonitoringDatasetResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetResponse getSecurityMonitoringDataset(String datasetId)
      throws ApiException {
    return getSecurityMonitoringDatasetWithHttpInfo(datasetId).getData();
  }

  /**
   * Get a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return CompletableFuture&lt;SecurityMonitoringDatasetResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetResponse> getSecurityMonitoringDatasetAsync(
      String datasetId) {
    return getSecurityMonitoringDatasetWithHttpInfoAsync(datasetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the current version of a Cloud SIEM dataset by ID.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return ApiResponse&lt;SecurityMonitoringDatasetResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetResponse> getSecurityMonitoringDatasetWithHttpInfo(
      String datasetId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling getSecurityMonitoringDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringDataset",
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
        new GenericType<SecurityMonitoringDatasetResponse>() {});
  }

  /**
   * Get a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>>
      getSecurityMonitoringDatasetWithHttpInfoAsync(String datasetId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " getSecurityMonitoringDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringDataset",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetResponse>() {});
  }

  /**
   * Get a dataset at a specific version.
   *
   * <p>See {@link #getSecurityMonitoringDatasetByVersionWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param version The version number of the dataset to retrieve. (required)
   * @return SecurityMonitoringDatasetResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetResponse getSecurityMonitoringDatasetByVersion(
      String datasetId, Long version) throws ApiException {
    return getSecurityMonitoringDatasetByVersionWithHttpInfo(datasetId, version).getData();
  }

  /**
   * Get a dataset at a specific version.
   *
   * <p>See {@link #getSecurityMonitoringDatasetByVersionWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param version The version number of the dataset to retrieve. (required)
   * @return CompletableFuture&lt;SecurityMonitoringDatasetResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetResponse>
      getSecurityMonitoringDatasetByVersionAsync(String datasetId, Long version) {
    return getSecurityMonitoringDatasetByVersionWithHttpInfoAsync(datasetId, version)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a specific historical version of a Cloud SIEM dataset.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param version The version number of the dataset to retrieve. (required)
   * @return ApiResponse&lt;SecurityMonitoringDatasetResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetResponse>
      getSecurityMonitoringDatasetByVersionWithHttpInfo(String datasetId, Long version)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDatasetByVersion";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling"
              + " getSecurityMonitoringDatasetByVersion");
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'version' when calling"
              + " getSecurityMonitoringDatasetByVersion");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}/version/{version}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringDatasetByVersion",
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
        new GenericType<SecurityMonitoringDatasetResponse>() {});
  }

  /**
   * Get a dataset at a specific version.
   *
   * <p>See {@link #getSecurityMonitoringDatasetByVersionWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param version The version number of the dataset to retrieve. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>>
      getSecurityMonitoringDatasetByVersionWithHttpInfoAsync(String datasetId, Long version) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDatasetByVersion";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " getSecurityMonitoringDatasetByVersion"));
      return result;
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'version' when calling"
                  + " getSecurityMonitoringDatasetByVersion"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}/version/{version}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringDatasetByVersion",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetResponse>() {});
  }

  /** Manage optional parameters to getSecurityMonitoringDatasetVersionHistory. */
  public static class GetSecurityMonitoringDatasetVersionHistoryOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize Size for a given page. The maximum allowed value is 100. (optional, default
     *     to 10)
     * @return GetSecurityMonitoringDatasetVersionHistoryOptionalParameters
     */
    public GetSecurityMonitoringDatasetVersionHistoryOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return GetSecurityMonitoringDatasetVersionHistoryOptionalParameters
     */
    public GetSecurityMonitoringDatasetVersionHistoryOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get the version history of a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetVersionHistoryWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return SecurityMonitoringDatasetVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetVersionHistoryResponse getSecurityMonitoringDatasetVersionHistory(
      String datasetId) throws ApiException {
    return getSecurityMonitoringDatasetVersionHistoryWithHttpInfo(
            datasetId, new GetSecurityMonitoringDatasetVersionHistoryOptionalParameters())
        .getData();
  }

  /**
   * Get the version history of a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetVersionHistoryWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @return CompletableFuture&lt;SecurityMonitoringDatasetVersionHistoryResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetVersionHistoryResponse>
      getSecurityMonitoringDatasetVersionHistoryAsync(String datasetId) {
    return getSecurityMonitoringDatasetVersionHistoryWithHttpInfoAsync(
            datasetId, new GetSecurityMonitoringDatasetVersionHistoryOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the version history of a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetVersionHistoryWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringDatasetVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetVersionHistoryResponse getSecurityMonitoringDatasetVersionHistory(
      String datasetId, GetSecurityMonitoringDatasetVersionHistoryOptionalParameters parameters)
      throws ApiException {
    return getSecurityMonitoringDatasetVersionHistoryWithHttpInfo(datasetId, parameters).getData();
  }

  /**
   * Get the version history of a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetVersionHistoryWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringDatasetVersionHistoryResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetVersionHistoryResponse>
      getSecurityMonitoringDatasetVersionHistoryAsync(
          String datasetId,
          GetSecurityMonitoringDatasetVersionHistoryOptionalParameters parameters) {
    return getSecurityMonitoringDatasetVersionHistoryWithHttpInfoAsync(datasetId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve the version history of a Cloud SIEM dataset, including the changes made at each
   * version.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringDatasetVersionHistoryResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetVersionHistoryResponse>
      getSecurityMonitoringDatasetVersionHistoryWithHttpInfo(
          String datasetId, GetSecurityMonitoringDatasetVersionHistoryOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDatasetVersionHistory";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling"
              + " getSecurityMonitoringDatasetVersionHistory");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}/version_history"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringDatasetVersionHistory",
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
        new GenericType<SecurityMonitoringDatasetVersionHistoryResponse>() {});
  }

  /**
   * Get the version history of a dataset.
   *
   * <p>See {@link #getSecurityMonitoringDatasetVersionHistoryWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetVersionHistoryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetVersionHistoryResponse>>
      getSecurityMonitoringDatasetVersionHistoryWithHttpInfoAsync(
          String datasetId,
          GetSecurityMonitoringDatasetVersionHistoryOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringDatasetVersionHistory";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetVersionHistoryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetVersionHistoryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " getSecurityMonitoringDatasetVersionHistory"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}/version_history"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringDatasetVersionHistory",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetVersionHistoryResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetVersionHistoryResponse>() {});
  }

  /**
   * Get a hist signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalWithHttpInfo}.
   *
   * @param histsignalId The ID of the historical signal. (required)
   * @return SecurityMonitoringSignalResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalResponse getSecurityMonitoringHistsignal(String histsignalId)
      throws ApiException {
    return getSecurityMonitoringHistsignalWithHttpInfo(histsignalId).getData();
  }

  /**
   * Get a hist signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalWithHttpInfoAsync}.
   *
   * @param histsignalId The ID of the historical signal. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalResponse> getSecurityMonitoringHistsignalAsync(
      String histsignalId) {
    return getSecurityMonitoringHistsignalWithHttpInfoAsync(histsignalId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a hist signal's details.
   *
   * @param histsignalId The ID of the historical signal. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalResponse> getSecurityMonitoringHistsignalWithHttpInfo(
      String histsignalId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringHistsignal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'histsignalId' is set
    if (histsignalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'histsignalId' when calling"
              + " getSecurityMonitoringHistsignal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/histsignals/{histsignal_id}"
            .replaceAll(
                "\\{" + "histsignal_id" + "\\}", apiClient.escapeString(histsignalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringHistsignal",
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
        new GenericType<SecurityMonitoringSignalResponse>() {});
  }

  /**
   * Get a hist signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalWithHttpInfo}.
   *
   * @param histsignalId The ID of the historical signal. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>>
      getSecurityMonitoringHistsignalWithHttpInfoAsync(String histsignalId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringHistsignal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'histsignalId' is set
    if (histsignalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'histsignalId' when calling"
                  + " getSecurityMonitoringHistsignal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/histsignals/{histsignal_id}"
            .replaceAll(
                "\\{" + "histsignal_id" + "\\}", apiClient.escapeString(histsignalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringHistsignal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>> result =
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
        new GenericType<SecurityMonitoringSignalResponse>() {});
  }

  /** Manage optional parameters to getSecurityMonitoringHistsignalsByJobId. */
  public static class GetSecurityMonitoringHistsignalsByJobIdOptionalParameters {
    private String filterQuery;
    private OffsetDateTime filterFrom;
    private OffsetDateTime filterTo;
    private SecurityMonitoringSignalsSort sort;
    private String pageCursor;
    private Integer pageLimit;

    /**
     * Set filterQuery.
     *
     * @param filterQuery The search query for security signals. (optional)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters filterQuery(
        String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom The minimum timestamp for requested security signals. (optional)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters filterFrom(
        OffsetDateTime filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo The maximum timestamp for requested security signals. (optional)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters filterTo(
        OffsetDateTime filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort The order of the security signals in results. (optional)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters sort(
        SecurityMonitoringSignalsSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor A list of results using the cursor provided in the previous query.
     *     (optional)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit The maximum number of security signals in the response. (optional, default
     *     to 10)
     * @return GetSecurityMonitoringHistsignalsByJobIdOptionalParameters
     */
    public GetSecurityMonitoringHistsignalsByJobIdOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * Get a job&#39;s hist signals.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalsByJobIdWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse getSecurityMonitoringHistsignalsByJobId(String jobId)
      throws ApiException {
    return getSecurityMonitoringHistsignalsByJobIdWithHttpInfo(
            jobId, new GetSecurityMonitoringHistsignalsByJobIdOptionalParameters())
        .getData();
  }

  /**
   * Get a job&#39;s hist signals.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalsByJobIdWithHttpInfoAsync}.
   *
   * @param jobId The ID of the job. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      getSecurityMonitoringHistsignalsByJobIdAsync(String jobId) {
    return getSecurityMonitoringHistsignalsByJobIdWithHttpInfoAsync(
            jobId, new GetSecurityMonitoringHistsignalsByJobIdOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a job&#39;s hist signals.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalsByJobIdWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse getSecurityMonitoringHistsignalsByJobId(
      String jobId, GetSecurityMonitoringHistsignalsByJobIdOptionalParameters parameters)
      throws ApiException {
    return getSecurityMonitoringHistsignalsByJobIdWithHttpInfo(jobId, parameters).getData();
  }

  /**
   * Get a job&#39;s hist signals.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalsByJobIdWithHttpInfoAsync}.
   *
   * @param jobId The ID of the job. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      getSecurityMonitoringHistsignalsByJobIdAsync(
          String jobId, GetSecurityMonitoringHistsignalsByJobIdOptionalParameters parameters) {
    return getSecurityMonitoringHistsignalsByJobIdWithHttpInfoAsync(jobId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a job's hist signals.
   *
   * @param jobId The ID of the job. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalsListResponse>
      getSecurityMonitoringHistsignalsByJobIdWithHttpInfo(
          String jobId, GetSecurityMonitoringHistsignalsByJobIdOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringHistsignalsByJobId";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'jobId' when calling"
              + " getSecurityMonitoringHistsignalsByJobId");
    }
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}/histsignals"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringHistsignalsByJobId",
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Get a job&#39;s hist signals.
   *
   * <p>See {@link #getSecurityMonitoringHistsignalsByJobIdWithHttpInfo}.
   *
   * @param jobId The ID of the job. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>>
      getSecurityMonitoringHistsignalsByJobIdWithHttpInfoAsync(
          String jobId, GetSecurityMonitoringHistsignalsByJobIdOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringHistsignalsByJobId";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'jobId' is set
    if (jobId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'jobId' when calling"
                  + " getSecurityMonitoringHistsignalsByJobId"));
      return result;
    }
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/siem-historical-detections/jobs/{job_id}/histsignals"
            .replaceAll("\\{" + "job_id" + "\\}", apiClient.escapeString(jobId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringHistsignalsByJobId",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Get an entity context sync configuration.
   *
   * <p>See {@link #getSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse getSecurityMonitoringIntegrationConfig(
      String integrationConfigId) throws ApiException {
    return getSecurityMonitoringIntegrationConfigWithHttpInfo(integrationConfigId).getData();
  }

  /**
   * Get an entity context sync configuration.
   *
   * <p>See {@link #getSecurityMonitoringIntegrationConfigWithHttpInfoAsync}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse>
      getSecurityMonitoringIntegrationConfigAsync(String integrationConfigId) {
    return getSecurityMonitoringIntegrationConfigWithHttpInfoAsync(integrationConfigId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific entity context sync configuration.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringIntegrationConfigResponse>
      getSecurityMonitoringIntegrationConfigWithHttpInfo(String integrationConfigId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integrationConfigId' when calling"
              + " getSecurityMonitoringIntegrationConfig");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringIntegrationConfig",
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Get an entity context sync configuration.
   *
   * <p>See {@link #getSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>>
      getSecurityMonitoringIntegrationConfigWithHttpInfoAsync(String integrationConfigId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationConfigId' when calling"
                  + " getSecurityMonitoringIntegrationConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringIntegrationConfig",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Get a rule&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return SecurityMonitoringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleResponse getSecurityMonitoringRule(String ruleId)
      throws ApiException {
    return getSecurityMonitoringRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a rule&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleResponse> getSecurityMonitoringRuleAsync(
      String ruleId) {
    return getSecurityMonitoringRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a rule's details.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleResponse> getSecurityMonitoringRuleWithHttpInfo(
      String ruleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling getSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Get a rule&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>>
      getSecurityMonitoringRuleWithHttpInfoAsync(String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling getSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Get a rule proposal.
   *
   * <p>See {@link #getSecurityMonitoringRuleProposalWithHttpInfo}.
   *
   * @param proposalId The ID of the rule proposal, returned by the start a rule proposal endpoint.
   *     (required)
   * @return SecurityMonitoringRuleProposalResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleProposalResponse getSecurityMonitoringRuleProposal(UUID proposalId)
      throws ApiException {
    return getSecurityMonitoringRuleProposalWithHttpInfo(proposalId).getData();
  }

  /**
   * Get a rule proposal.
   *
   * <p>See {@link #getSecurityMonitoringRuleProposalWithHttpInfoAsync}.
   *
   * @param proposalId The ID of the rule proposal, returned by the start a rule proposal endpoint.
   *     (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleProposalResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleProposalResponse>
      getSecurityMonitoringRuleProposalAsync(UUID proposalId) {
    return getSecurityMonitoringRuleProposalWithHttpInfoAsync(proposalId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the status of a rule proposal started with the start-a-rule-proposal endpoint. While the
   * status is <code>pending</code> or <code>in_progress</code>, the proposed rule is still being
   * generated. Poll this endpoint again later. If the status is <code>completed</code>, the
   * response's <code>rule</code> field contains the proposed Cloud SIEM detection rule. If the
   * status is <code>failed</code>, the response's <code>error</code> field contains the reason a
   * rule could not be generated.
   *
   * <p>This endpoint does not create or modify any detection rules in Cloud SIEM. To create the
   * proposed rule, use the create-a-detection-rule endpoint.
   *
   * @param proposalId The ID of the rule proposal, returned by the start a rule proposal endpoint.
   *     (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleProposalResponse&gt;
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
  public ApiResponse<SecurityMonitoringRuleProposalResponse>
      getSecurityMonitoringRuleProposalWithHttpInfo(UUID proposalId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringRuleProposal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'proposalId' is set
    if (proposalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'proposalId' when calling"
              + " getSecurityMonitoringRuleProposal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/proposals/{proposal_id}"
            .replaceAll(
                "\\{" + "proposal_id" + "\\}", apiClient.escapeString(proposalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringRuleProposal",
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
        new GenericType<SecurityMonitoringRuleProposalResponse>() {});
  }

  /**
   * Get a rule proposal.
   *
   * <p>See {@link #getSecurityMonitoringRuleProposalWithHttpInfo}.
   *
   * @param proposalId The ID of the rule proposal, returned by the start a rule proposal endpoint.
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleProposalResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalResponse>>
      getSecurityMonitoringRuleProposalWithHttpInfoAsync(UUID proposalId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityMonitoringRuleProposal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'proposalId' is set
    if (proposalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'proposalId' when calling"
                  + " getSecurityMonitoringRuleProposal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/proposals/{proposal_id}"
            .replaceAll(
                "\\{" + "proposal_id" + "\\}", apiClient.escapeString(proposalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringRuleProposal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalResponse>> result =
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
        new GenericType<SecurityMonitoringRuleProposalResponse>() {});
  }

  /**
   * Get a signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return SecurityMonitoringSignalResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalResponse getSecurityMonitoringSignal(String signalId)
      throws ApiException {
    return getSecurityMonitoringSignalWithHttpInfo(signalId).getData();
  }

  /**
   * Get a signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringSignalWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalResponse> getSecurityMonitoringSignalAsync(
      String signalId) {
    return getSecurityMonitoringSignalWithHttpInfoAsync(signalId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a signal's details.
   *
   * @param signalId The ID of the signal. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalResponse> getSecurityMonitoringSignalWithHttpInfo(
      String signalId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling getSecurityMonitoringSignal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringSignal",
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
        new GenericType<SecurityMonitoringSignalResponse>() {});
  }

  /**
   * Get a signal&#39;s details.
   *
   * <p>See {@link #getSecurityMonitoringSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>>
      getSecurityMonitoringSignalWithHttpInfoAsync(String signalId) {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " getSecurityMonitoringSignal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringSignal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalResponse>> result =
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
        new GenericType<SecurityMonitoringSignalResponse>() {});
  }

  /**
   * Get a suppression rule.
   *
   * <p>See {@link #getSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return SecurityMonitoringSuppressionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSuppressionResponse getSecurityMonitoringSuppression(
      String suppressionId) throws ApiException {
    return getSecurityMonitoringSuppressionWithHttpInfo(suppressionId).getData();
  }

  /**
   * Get a suppression rule.
   *
   * <p>See {@link #getSecurityMonitoringSuppressionWithHttpInfoAsync}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return CompletableFuture&lt;SecurityMonitoringSuppressionResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSuppressionResponse>
      getSecurityMonitoringSuppressionAsync(String suppressionId) {
    return getSecurityMonitoringSuppressionWithHttpInfoAsync(suppressionId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific suppression rule.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSuppressionResponse>
      getSecurityMonitoringSuppressionWithHttpInfo(String suppressionId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'suppressionId' when calling"
              + " getSecurityMonitoringSuppression");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityMonitoringSuppression",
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /**
   * Get a suppression rule.
   *
   * <p>See {@link #getSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>>
      getSecurityMonitoringSuppressionWithHttpInfoAsync(String suppressionId) {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'suppressionId' when calling"
                  + " getSecurityMonitoringSuppression"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityMonitoringSuppression",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /** Manage optional parameters to getSignalEntities. */
  public static class GetSignalEntitiesOptionalParameters {
    private Integer limit;

    /**
     * Set limit.
     *
     * @param limit The maximum number of entities to return. (optional, default to 10)
     * @return GetSignalEntitiesOptionalParameters
     */
    public GetSignalEntitiesOptionalParameters limit(Integer limit) {
      this.limit = limit;
      return this;
    }
  }

  /**
   * Get entities related to a signal.
   *
   * <p>See {@link #getSignalEntitiesWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return SignalEntitiesResponse
   * @throws ApiException if fails to make API call
   */
  public SignalEntitiesResponse getSignalEntities(String signalId) throws ApiException {
    return getSignalEntitiesWithHttpInfo(signalId, new GetSignalEntitiesOptionalParameters())
        .getData();
  }

  /**
   * Get entities related to a signal.
   *
   * <p>See {@link #getSignalEntitiesWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @return CompletableFuture&lt;SignalEntitiesResponse&gt;
   */
  public CompletableFuture<SignalEntitiesResponse> getSignalEntitiesAsync(String signalId) {
    return getSignalEntitiesWithHttpInfoAsync(signalId, new GetSignalEntitiesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get entities related to a signal.
   *
   * <p>See {@link #getSignalEntitiesWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param parameters Optional parameters for the request.
   * @return SignalEntitiesResponse
   * @throws ApiException if fails to make API call
   */
  public SignalEntitiesResponse getSignalEntities(
      String signalId, GetSignalEntitiesOptionalParameters parameters) throws ApiException {
    return getSignalEntitiesWithHttpInfo(signalId, parameters).getData();
  }

  /**
   * Get entities related to a signal.
   *
   * <p>See {@link #getSignalEntitiesWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SignalEntitiesResponse&gt;
   */
  public CompletableFuture<SignalEntitiesResponse> getSignalEntitiesAsync(
      String signalId, GetSignalEntitiesOptionalParameters parameters) {
    return getSignalEntitiesWithHttpInfoAsync(signalId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of entities related to a security signal, captured at the signal's timestamp.
   *
   * @param signalId The ID of the signal. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SignalEntitiesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SignalEntitiesResponse> getSignalEntitiesWithHttpInfo(
      String signalId, GetSignalEntitiesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSignalEntities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'signalId' when calling getSignalEntities");
    }
    Integer limit = parameters.limit;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/entities"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSignalEntities",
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
        new GenericType<SignalEntitiesResponse>() {});
  }

  /**
   * Get entities related to a signal.
   *
   * <p>See {@link #getSignalEntitiesWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SignalEntitiesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SignalEntitiesResponse>> getSignalEntitiesWithHttpInfoAsync(
      String signalId, GetSignalEntitiesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSignalEntities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SignalEntitiesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SignalEntitiesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'signalId' when calling getSignalEntities"));
      return result;
    }
    Integer limit = parameters.limit;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/entities"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSignalEntities",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SignalEntitiesResponse>> result = new CompletableFuture<>();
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
        new GenericType<SignalEntitiesResponse>() {});
  }

  /**
   * Get details of a signal-based notification rule.
   *
   * <p>See {@link #getSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse getSignalNotificationRule(String id) throws ApiException {
    return getSignalNotificationRuleWithHttpInfo(id).getData();
  }

  /**
   * Get details of a signal-based notification rule.
   *
   * <p>See {@link #getSignalNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> getSignalNotificationRuleAsync(String id) {
    return getSignalNotificationRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a notification rule for security signals. Get the rule <code>id</code> from
   * <code>GetSignalNotificationRules</code>. Returns 404 when the rule's <code>trigger_source
   * </code> is <code>security_findings</code>; read that rule with <code>
   * GetVulnerabilityNotificationRule</code> instead.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Notification rule details. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> getSignalNotificationRuleWithHttpInfo(String id)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getSignalNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSignalNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Get details of a signal-based notification rule.
   *
   * <p>See {@link #getSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      getSignalNotificationRuleWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getSignalNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSignalNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Get the list of signal-based notification rules.
   *
   * <p>See {@link #getSignalNotificationRulesWithHttpInfo}.
   *
   * @return NotificationRulesListResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRulesListResponse getSignalNotificationRules() throws ApiException {
    return getSignalNotificationRulesWithHttpInfo().getData();
  }

  /**
   * Get the list of signal-based notification rules.
   *
   * <p>See {@link #getSignalNotificationRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;NotificationRulesListResponse&gt;
   */
  public CompletableFuture<NotificationRulesListResponse> getSignalNotificationRulesAsync() {
    return getSignalNotificationRulesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the list of notification rules for security signals. A signal-based notification rule
   * sends a notification to its <code>targets</code> when a security signal matches its selectors
   * (rule types, severities, and query), so you don't have to set up notifications on each
   * detection rule. Use the signal routes for rules whose <code>trigger_source</code> is <code>
   * security_signals</code>. For rules on security findings, such as vulnerabilities and
   * misconfigurations (<code>trigger_source</code> <code>security_findings</code>), use <code>
   * GetVulnerabilityNotificationRules</code>. This route only returns rules whose <code>
   * trigger_source</code> is <code>security_signals</code>. The response isn't paginated: it
   * contains every such rule in the organization, and the route takes no paging parameters.
   *
   * @return ApiResponse&lt;NotificationRulesListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> The list of notification rules. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRulesListResponse> getSignalNotificationRulesWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/signals/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSignalNotificationRules",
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
        new GenericType<NotificationRulesListResponse>() {});
  }

  /**
   * Get the list of signal-based notification rules.
   *
   * <p>See {@link #getSignalNotificationRulesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRulesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRulesListResponse>>
      getSignalNotificationRulesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/signals/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSignalNotificationRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRulesListResponse>> result =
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
        new GenericType<NotificationRulesListResponse>() {});
  }

  /** Manage optional parameters to getSingleEntityContext. */
  public static class GetSingleEntityContextOptionalParameters {
    private EntityContextEntityType entityType;
    private String from;
    private String to;
    private String asOf;

    /**
     * Set entityType.
     *
     * @param entityType The type of entity to retrieve. Only <code>siem_entity_identity</code> is
     *     currently supported. Defaults to <code>siem_entity_identity</code>. (optional, default to
     *     "siem_entity_identity")
     * @return GetSingleEntityContextOptionalParameters
     */
    public GetSingleEntityContextOptionalParameters entityType(EntityContextEntityType entityType) {
      this.entityType = entityType;
      return this;
    }

    /**
     * Set from.
     *
     * @param from The start of the time range to query, as an RFC3339 timestamp or a relative time
     *     (for example, <code>now-7d</code>). Defaults to <code>now-7d</code>. Ignored when <code>
     *     as_of</code> is set. (optional, default to "now-7d")
     * @return GetSingleEntityContextOptionalParameters
     */
    public GetSingleEntityContextOptionalParameters from(String from) {
      this.from = from;
      return this;
    }

    /**
     * Set to.
     *
     * @param to The end of the time range to query, as an RFC3339 timestamp or a relative time (for
     *     example, <code>now</code>). Defaults to <code>now</code>. Ignored when <code>as_of</code>
     *     is set. (optional, default to "now")
     * @return GetSingleEntityContextOptionalParameters
     */
    public GetSingleEntityContextOptionalParameters to(String to) {
      this.to = to;
      return this;
    }

    /**
     * Set asOf.
     *
     * @param asOf A point in time at which to query the entity revisions, as an RFC3339 timestamp,
     *     a Unix timestamp (in seconds), or a relative time (for example, <code>now-1d</code>).
     *     When set, <code>from</code> and <code>to</code> are ignored. Cannot be combined with
     *     custom <code>from</code> / <code>to</code> values. (optional)
     * @return GetSingleEntityContextOptionalParameters
     */
    public GetSingleEntityContextOptionalParameters asOf(String asOf) {
      this.asOf = asOf;
      return this;
    }
  }

  /**
   * Get a single entity context.
   *
   * <p>See {@link #getSingleEntityContextWithHttpInfo}.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @return SingleEntityContextResponse
   * @throws ApiException if fails to make API call
   */
  public SingleEntityContextResponse getSingleEntityContext(String id) throws ApiException {
    return getSingleEntityContextWithHttpInfo(id, new GetSingleEntityContextOptionalParameters())
        .getData();
  }

  /**
   * Get a single entity context.
   *
   * <p>See {@link #getSingleEntityContextWithHttpInfoAsync}.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @return CompletableFuture&lt;SingleEntityContextResponse&gt;
   */
  public CompletableFuture<SingleEntityContextResponse> getSingleEntityContextAsync(String id) {
    return getSingleEntityContextWithHttpInfoAsync(
            id, new GetSingleEntityContextOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single entity context.
   *
   * <p>See {@link #getSingleEntityContextWithHttpInfo}.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @param parameters Optional parameters for the request.
   * @return SingleEntityContextResponse
   * @throws ApiException if fails to make API call
   */
  public SingleEntityContextResponse getSingleEntityContext(
      String id, GetSingleEntityContextOptionalParameters parameters) throws ApiException {
    return getSingleEntityContextWithHttpInfo(id, parameters).getData();
  }

  /**
   * Get a single entity context.
   *
   * <p>See {@link #getSingleEntityContextWithHttpInfoAsync}.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SingleEntityContextResponse&gt;
   */
  public CompletableFuture<SingleEntityContextResponse> getSingleEntityContextAsync(
      String id, GetSingleEntityContextOptionalParameters parameters) {
    return getSingleEntityContextWithHttpInfoAsync(id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single entity from the Cloud SIEM entity context store by its identifier, returning the
   * historical revisions of the entity in the requested time range. The endpoint can either return
   * revisions across an interval (<code>from</code> / <code>to</code>) or the snapshot of the
   * entity at a single point in time (<code>as_of</code>); the two modes are mutually exclusive.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SingleEntityContextResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SingleEntityContextResponse> getSingleEntityContextWithHttpInfo(
      String id, GetSingleEntityContextOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSingleEntityContext";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getSingleEntityContext");
    }
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    String asOf = parameters.asOf;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/entity_context/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "as_of", asOf));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSingleEntityContext",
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
        new GenericType<SingleEntityContextResponse>() {});
  }

  /**
   * Get a single entity context.
   *
   * <p>See {@link #getSingleEntityContextWithHttpInfo}.
   *
   * @param id The unique identifier of the entity to retrieve. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SingleEntityContextResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SingleEntityContextResponse>>
      getSingleEntityContextWithHttpInfoAsync(
          String id, GetSingleEntityContextOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSingleEntityContext";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SingleEntityContextResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<SingleEntityContextResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getSingleEntityContext"));
      return result;
    }
    EntityContextEntityType entityType = parameters.entityType;
    String from = parameters.from;
    String to = parameters.to;
    String asOf = parameters.asOf;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/entity_context/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "entity_type", entityType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "as_of", asOf));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSingleEntityContext",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SingleEntityContextResponse>> result =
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
        new GenericType<SingleEntityContextResponse>() {});
  }

  /**
   * Get suggested actions for a signal.
   *
   * <p>See {@link #getSuggestedActionsMatchingSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return SecurityMonitoringSignalSuggestedActionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalSuggestedActionsResponse getSuggestedActionsMatchingSignal(
      String signalId) throws ApiException {
    return getSuggestedActionsMatchingSignalWithHttpInfo(signalId).getData();
  }

  /**
   * Get suggested actions for a signal.
   *
   * <p>See {@link #getSuggestedActionsMatchingSignalWithHttpInfoAsync}.
   *
   * @param signalId The ID of the signal. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalSuggestedActionsResponse>
      getSuggestedActionsMatchingSignalAsync(String signalId) {
    return getSuggestedActionsMatchingSignalWithHttpInfoAsync(signalId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of suggested actions for a given security signal.
   *
   * @param signalId The ID of the signal. (required)
   * @return ApiResponse&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>
      getSuggestedActionsMatchingSignalWithHttpInfo(String signalId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'signalId' when calling"
              + " getSuggestedActionsMatchingSignal");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/suggested_actions"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSuggestedActionsMatchingSignal",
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
        new GenericType<SecurityMonitoringSignalSuggestedActionsResponse>() {});
  }

  /**
   * Get suggested actions for a signal.
   *
   * <p>See {@link #getSuggestedActionsMatchingSignalWithHttpInfo}.
   *
   * @param signalId The ID of the signal. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalSuggestedActionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>>
      getSuggestedActionsMatchingSignalWithHttpInfoAsync(String signalId) {
    Object localVarPostBody = null;

    // verify the required parameter 'signalId' is set
    if (signalId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'signalId' when calling"
                  + " getSuggestedActionsMatchingSignal"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/signals/{signal_id}/suggested_actions"
            .replaceAll("\\{" + "signal_id" + "\\}", apiClient.escapeString(signalId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSuggestedActionsMatchingSignal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalSuggestedActionsResponse>> result =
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
        new GenericType<SecurityMonitoringSignalSuggestedActionsResponse>() {});
  }

  /**
   * Get suppressions affecting future rule.
   *
   * <p>See {@link #getSuppressionsAffectingFutureRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringSuppressionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSuppressionsResponse getSuppressionsAffectingFutureRule(
      SecurityMonitoringRuleCreatePayload body) throws ApiException {
    return getSuppressionsAffectingFutureRuleWithHttpInfo(body).getData();
  }

  /**
   * Get suppressions affecting future rule.
   *
   * <p>See {@link #getSuppressionsAffectingFutureRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringSuppressionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSuppressionsResponse>
      getSuppressionsAffectingFutureRuleAsync(SecurityMonitoringRuleCreatePayload body) {
    return getSuppressionsAffectingFutureRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of suppressions that would affect a rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringSuppressionsResponse&gt;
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
  public ApiResponse<SecurityMonitoringSuppressionsResponse>
      getSuppressionsAffectingFutureRuleWithHttpInfo(SecurityMonitoringRuleCreatePayload body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling getSuppressionsAffectingFutureRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSuppressionsAffectingFutureRule",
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
        new GenericType<SecurityMonitoringSuppressionsResponse>() {});
  }

  /**
   * Get suppressions affecting future rule.
   *
   * <p>See {@link #getSuppressionsAffectingFutureRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSuppressionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>>
      getSuppressionsAffectingFutureRuleWithHttpInfoAsync(
          SecurityMonitoringRuleCreatePayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " getSuppressionsAffectingFutureRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSuppressionsAffectingFutureRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>> result =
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
        new GenericType<SecurityMonitoringSuppressionsResponse>() {});
  }

  /**
   * Get suppressions affecting a specific rule.
   *
   * <p>See {@link #getSuppressionsAffectingRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return SecurityMonitoringSuppressionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSuppressionsResponse getSuppressionsAffectingRule(String ruleId)
      throws ApiException {
    return getSuppressionsAffectingRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get suppressions affecting a specific rule.
   *
   * <p>See {@link #getSuppressionsAffectingRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSuppressionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSuppressionsResponse>
      getSuppressionsAffectingRuleAsync(String ruleId) {
    return getSuppressionsAffectingRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of suppressions that affect a specific existing rule by its ID.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringSuppressionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSuppressionsResponse>
      getSuppressionsAffectingRuleWithHttpInfo(String ruleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling getSuppressionsAffectingRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSuppressionsAffectingRule",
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
        new GenericType<SecurityMonitoringSuppressionsResponse>() {});
  }

  /**
   * Get suppressions affecting a specific rule.
   *
   * <p>See {@link #getSuppressionsAffectingRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSuppressionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>>
      getSuppressionsAffectingRuleWithHttpInfoAsync(String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling getSuppressionsAffectingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSuppressionsAffectingRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionsResponse>> result =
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
        new GenericType<SecurityMonitoringSuppressionsResponse>() {});
  }

  /** Manage optional parameters to getSuppressionVersionHistory. */
  public static class GetSuppressionVersionHistoryOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return GetSuppressionVersionHistoryOptionalParameters
     */
    public GetSuppressionVersionHistoryOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return GetSuppressionVersionHistoryOptionalParameters
     */
    public GetSuppressionVersionHistoryOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get a suppression&#39;s version history.
   *
   * <p>See {@link #getSuppressionVersionHistoryWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return GetSuppressionVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public GetSuppressionVersionHistoryResponse getSuppressionVersionHistory(String suppressionId)
      throws ApiException {
    return getSuppressionVersionHistoryWithHttpInfo(
            suppressionId, new GetSuppressionVersionHistoryOptionalParameters())
        .getData();
  }

  /**
   * Get a suppression&#39;s version history.
   *
   * <p>See {@link #getSuppressionVersionHistoryWithHttpInfoAsync}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @return CompletableFuture&lt;GetSuppressionVersionHistoryResponse&gt;
   */
  public CompletableFuture<GetSuppressionVersionHistoryResponse> getSuppressionVersionHistoryAsync(
      String suppressionId) {
    return getSuppressionVersionHistoryWithHttpInfoAsync(
            suppressionId, new GetSuppressionVersionHistoryOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a suppression&#39;s version history.
   *
   * <p>See {@link #getSuppressionVersionHistoryWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param parameters Optional parameters for the request.
   * @return GetSuppressionVersionHistoryResponse
   * @throws ApiException if fails to make API call
   */
  public GetSuppressionVersionHistoryResponse getSuppressionVersionHistory(
      String suppressionId, GetSuppressionVersionHistoryOptionalParameters parameters)
      throws ApiException {
    return getSuppressionVersionHistoryWithHttpInfo(suppressionId, parameters).getData();
  }

  /**
   * Get a suppression&#39;s version history.
   *
   * <p>See {@link #getSuppressionVersionHistoryWithHttpInfoAsync}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetSuppressionVersionHistoryResponse&gt;
   */
  public CompletableFuture<GetSuppressionVersionHistoryResponse> getSuppressionVersionHistoryAsync(
      String suppressionId, GetSuppressionVersionHistoryOptionalParameters parameters) {
    return getSuppressionVersionHistoryWithHttpInfoAsync(suppressionId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a suppression's version history.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetSuppressionVersionHistoryResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetSuppressionVersionHistoryResponse> getSuppressionVersionHistoryWithHttpInfo(
      String suppressionId, GetSuppressionVersionHistoryOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'suppressionId' when calling"
              + " getSuppressionVersionHistory");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}/version_history"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getSuppressionVersionHistory",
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
        new GenericType<GetSuppressionVersionHistoryResponse>() {});
  }

  /**
   * Get a suppression&#39;s version history.
   *
   * <p>See {@link #getSuppressionVersionHistoryWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetSuppressionVersionHistoryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetSuppressionVersionHistoryResponse>>
      getSuppressionVersionHistoryWithHttpInfoAsync(
          String suppressionId, GetSuppressionVersionHistoryOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      CompletableFuture<ApiResponse<GetSuppressionVersionHistoryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'suppressionId' when calling"
                  + " getSuppressionVersionHistory"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}/version_history"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getSuppressionVersionHistory",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetSuppressionVersionHistoryResponse>> result =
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
        new GenericType<GetSuppressionVersionHistoryResponse>() {});
  }

  /**
   * Get details of a vulnerability notification rule.
   *
   * <p>See {@link #getVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse getVulnerabilityNotificationRule(String id) throws ApiException {
    return getVulnerabilityNotificationRuleWithHttpInfo(id).getData();
  }

  /**
   * Get details of a vulnerability notification rule.
   *
   * <p>See {@link #getVulnerabilityNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> getVulnerabilityNotificationRuleAsync(
      String id) {
    return getVulnerabilityNotificationRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a notification rule for security findings. Get the rule <code>id</code> from
   * <code>GetVulnerabilityNotificationRules</code>. Returns 404 when the rule's <code>
   * trigger_source</code> is <code>security_signals</code>; read that rule with <code>
   * GetSignalNotificationRule</code> instead.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Notification rule details. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> getVulnerabilityNotificationRuleWithHttpInfo(
      String id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getVulnerabilityNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getVulnerabilityNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Get details of a vulnerability notification rule.
   *
   * <p>See {@link #getVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      getVulnerabilityNotificationRuleWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling getVulnerabilityNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getVulnerabilityNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Get the list of vulnerability notification rules.
   *
   * <p>See {@link #getVulnerabilityNotificationRulesWithHttpInfo}.
   *
   * @return NotificationRulesListResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRulesListResponse getVulnerabilityNotificationRules() throws ApiException {
    return getVulnerabilityNotificationRulesWithHttpInfo().getData();
  }

  /**
   * Get the list of vulnerability notification rules.
   *
   * <p>See {@link #getVulnerabilityNotificationRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;NotificationRulesListResponse&gt;
   */
  public CompletableFuture<NotificationRulesListResponse> getVulnerabilityNotificationRulesAsync() {
    return getVulnerabilityNotificationRulesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the list of notification rules for security findings. A finding-based notification rule
   * sends a notification to its <code>targets</code> when a security finding, such as a
   * vulnerability or a misconfiguration, matches its selectors (rule types, severities, and query).
   * It can group notifications over a <code>time_aggregation</code> window. Use the finding routes
   * (under <code>/api/v2/security/vulnerabilities/</code>) for rules whose <code>trigger_source
   * </code> is <code>security_findings</code>. For rules on security signals (<code>trigger_source
   * </code> <code>security_signals</code>), use <code>GetSignalNotificationRules</code>. This route
   * only returns rules whose <code>trigger_source</code> is <code>security_findings</code>. The
   * response isn't paginated: it contains every such rule in the organization, and the route takes
   * no paging parameters.
   *
   * @return ApiResponse&lt;NotificationRulesListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> The list of notification rules. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRulesListResponse> getVulnerabilityNotificationRulesWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.getVulnerabilityNotificationRules",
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
        new GenericType<NotificationRulesListResponse>() {});
  }

  /**
   * Get the list of vulnerability notification rules.
   *
   * <p>See {@link #getVulnerabilityNotificationRulesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRulesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRulesListResponse>>
      getVulnerabilityNotificationRulesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.getVulnerabilityNotificationRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRulesListResponse>> result =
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
        new GenericType<NotificationRulesListResponse>() {});
  }

  /** Manage optional parameters to listHistoricalJobs. */
  public static class ListHistoricalJobsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String sort;
    private String filterQuery;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListHistoricalJobsOptionalParameters
     */
    public ListHistoricalJobsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListHistoricalJobsOptionalParameters
     */
    public ListHistoricalJobsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort The order of the jobs in results. (optional)
     * @return ListHistoricalJobsOptionalParameters
     */
    public ListHistoricalJobsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Query used to filter items from the fetched list. (optional)
     * @return ListHistoricalJobsOptionalParameters
     */
    public ListHistoricalJobsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }
  }

  /**
   * List historical jobs.
   *
   * <p>See {@link #listHistoricalJobsWithHttpInfo}.
   *
   * @return ListHistoricalJobsResponse
   * @throws ApiException if fails to make API call
   */
  public ListHistoricalJobsResponse listHistoricalJobs() throws ApiException {
    return listHistoricalJobsWithHttpInfo(new ListHistoricalJobsOptionalParameters()).getData();
  }

  /**
   * List historical jobs.
   *
   * <p>See {@link #listHistoricalJobsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListHistoricalJobsResponse&gt;
   */
  public CompletableFuture<ListHistoricalJobsResponse> listHistoricalJobsAsync() {
    return listHistoricalJobsWithHttpInfoAsync(new ListHistoricalJobsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List historical jobs.
   *
   * <p>See {@link #listHistoricalJobsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListHistoricalJobsResponse
   * @throws ApiException if fails to make API call
   */
  public ListHistoricalJobsResponse listHistoricalJobs(
      ListHistoricalJobsOptionalParameters parameters) throws ApiException {
    return listHistoricalJobsWithHttpInfo(parameters).getData();
  }

  /**
   * List historical jobs.
   *
   * <p>See {@link #listHistoricalJobsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListHistoricalJobsResponse&gt;
   */
  public CompletableFuture<ListHistoricalJobsResponse> listHistoricalJobsAsync(
      ListHistoricalJobsOptionalParameters parameters) {
    return listHistoricalJobsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List historical jobs.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListHistoricalJobsResponse&gt;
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
  public ApiResponse<ListHistoricalJobsResponse> listHistoricalJobsWithHttpInfo(
      ListHistoricalJobsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listHistoricalJobs";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String sort = parameters.sort;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listHistoricalJobs",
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
        new GenericType<ListHistoricalJobsResponse>() {});
  }

  /**
   * List historical jobs.
   *
   * <p>See {@link #listHistoricalJobsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListHistoricalJobsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListHistoricalJobsResponse>>
      listHistoricalJobsWithHttpInfoAsync(ListHistoricalJobsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listHistoricalJobs";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ListHistoricalJobsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String sort = parameters.sort;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listHistoricalJobs",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListHistoricalJobsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListHistoricalJobsResponse>() {});
  }

  /** Manage optional parameters to listIndicatorsOfCompromise. */
  public static class ListIndicatorsOfCompromiseOptionalParameters {
    private Integer limit;
    private Integer offset;
    private String query;
    private String sortColumn;
    private String sortOrder;
    private Boolean ocsf;
    private String workedBy;
    private IoCTriageState triageState;

    /**
     * Set limit.
     *
     * @param limit Number of results per page. (optional, default to 50)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters limit(Integer limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set offset.
     *
     * @param offset Pagination offset. (optional, default to 0)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters offset(Integer offset) {
      this.offset = offset;
      return this;
    }

    /**
     * Set query.
     *
     * @param query Search/filter query (supports field:value syntax). (optional)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set sortColumn.
     *
     * @param sortColumn Sort column: score, first_seen_ts_epoch, last_seen_ts_epoch, indicator,
     *     indicator_type, signal_count, log_count, category, as_type. (optional, default to
     *     "score")
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters sortColumn(String sortColumn) {
      this.sortColumn = sortColumn;
      return this;
    }

    /**
     * Set sortOrder.
     *
     * @param sortOrder Sort order: asc or desc. (optional, default to "desc")
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters sortOrder(String sortOrder) {
      this.sortOrder = sortOrder;
      return this;
    }

    /**
     * Set ocsf.
     *
     * @param ocsf When true, return only OCSF field-based matches. When false, return
     *     regex/message-based matches. (optional, default to true)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters ocsf(Boolean ocsf) {
      this.ocsf = ocsf;
      return this;
    }

    /**
     * Set workedBy.
     *
     * @param workedBy Filter indicators whose triage state was updated by a specific user
     *     identified by their handle. (optional)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters workedBy(String workedBy) {
      this.workedBy = workedBy;
      return this;
    }

    /**
     * Set triageState.
     *
     * @param triageState Filter by triage state. (optional)
     * @return ListIndicatorsOfCompromiseOptionalParameters
     */
    public ListIndicatorsOfCompromiseOptionalParameters triageState(IoCTriageState triageState) {
      this.triageState = triageState;
      return this;
    }
  }

  /**
   * List indicators of compromise.
   *
   * <p>See {@link #listIndicatorsOfCompromiseWithHttpInfo}.
   *
   * @return IoCExplorerListResponse
   * @throws ApiException if fails to make API call
   */
  public IoCExplorerListResponse listIndicatorsOfCompromise() throws ApiException {
    return listIndicatorsOfCompromiseWithHttpInfo(
            new ListIndicatorsOfCompromiseOptionalParameters())
        .getData();
  }

  /**
   * List indicators of compromise.
   *
   * <p>See {@link #listIndicatorsOfCompromiseWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;IoCExplorerListResponse&gt;
   */
  public CompletableFuture<IoCExplorerListResponse> listIndicatorsOfCompromiseAsync() {
    return listIndicatorsOfCompromiseWithHttpInfoAsync(
            new ListIndicatorsOfCompromiseOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List indicators of compromise.
   *
   * <p>See {@link #listIndicatorsOfCompromiseWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return IoCExplorerListResponse
   * @throws ApiException if fails to make API call
   */
  public IoCExplorerListResponse listIndicatorsOfCompromise(
      ListIndicatorsOfCompromiseOptionalParameters parameters) throws ApiException {
    return listIndicatorsOfCompromiseWithHttpInfo(parameters).getData();
  }

  /**
   * List indicators of compromise.
   *
   * <p>See {@link #listIndicatorsOfCompromiseWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IoCExplorerListResponse&gt;
   */
  public CompletableFuture<IoCExplorerListResponse> listIndicatorsOfCompromiseAsync(
      ListIndicatorsOfCompromiseOptionalParameters parameters) {
    return listIndicatorsOfCompromiseWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of indicators of compromise (IoCs) matching the specified filters.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IoCExplorerListResponse&gt;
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
  public ApiResponse<IoCExplorerListResponse> listIndicatorsOfCompromiseWithHttpInfo(
      ListIndicatorsOfCompromiseOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listIndicatorsOfCompromise";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Integer limit = parameters.limit;
    Integer offset = parameters.offset;
    String query = parameters.query;
    String sortColumn = parameters.sortColumn;
    String sortOrder = parameters.sortOrder;
    Boolean ocsf = parameters.ocsf;
    String workedBy = parameters.workedBy;
    IoCTriageState triageState = parameters.triageState;
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "offset", offset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort[column]", sortColumn));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort[order]", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ocsf", ocsf));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "worked_by", workedBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "triage_state", triageState));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listIndicatorsOfCompromise",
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
        new GenericType<IoCExplorerListResponse>() {});
  }

  /**
   * List indicators of compromise.
   *
   * <p>See {@link #listIndicatorsOfCompromiseWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IoCExplorerListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IoCExplorerListResponse>>
      listIndicatorsOfCompromiseWithHttpInfoAsync(
          ListIndicatorsOfCompromiseOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listIndicatorsOfCompromise";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IoCExplorerListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Integer limit = parameters.limit;
    Integer offset = parameters.offset;
    String query = parameters.query;
    String sortColumn = parameters.sortColumn;
    String sortOrder = parameters.sortOrder;
    Boolean ocsf = parameters.ocsf;
    String workedBy = parameters.workedBy;
    IoCTriageState triageState = parameters.triageState;
    // create path and map variables
    String localVarPath = "/api/v2/security/siem/ioc-explorer";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "offset", offset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort[column]", sortColumn));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort[order]", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ocsf", ocsf));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "worked_by", workedBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "triage_state", triageState));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listIndicatorsOfCompromise",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IoCExplorerListResponse>> result = new CompletableFuture<>();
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
        new GenericType<IoCExplorerListResponse>() {});
  }

  /** Manage optional parameters to listSampleLogGenerationSubscriptions. */
  public static class ListSampleLogGenerationSubscriptionsOptionalParameters {
    private SampleLogGenerationSubscriptionsStatusFilter status;
    private OffsetDateTime startTimestamp;
    private OffsetDateTime endTimestamp;

    /**
     * Set status.
     *
     * @param status Filter the subscriptions by status. Use <code>active</code> to return only
     *     currently active subscriptions, or <code>all</code> to return every subscription
     *     including expired ones. Ignored when <code>start_timestamp</code> is provided. Defaults
     *     to <code>active</code>. (optional, default to "active")
     * @return ListSampleLogGenerationSubscriptionsOptionalParameters
     */
    public ListSampleLogGenerationSubscriptionsOptionalParameters status(
        SampleLogGenerationSubscriptionsStatusFilter status) {
      this.status = status;
      return this;
    }

    /**
     * Set startTimestamp.
     *
     * @param startTimestamp The start of the time range, as an RFC3339 timestamp. When provided,
     *     the response includes every subscription that was active at any point in <code>
     *     [start_timestamp, end_timestamp]</code>, and the <code>status</code> filter is ignored.
     *     (optional)
     * @return ListSampleLogGenerationSubscriptionsOptionalParameters
     */
    public ListSampleLogGenerationSubscriptionsOptionalParameters startTimestamp(
        OffsetDateTime startTimestamp) {
      this.startTimestamp = startTimestamp;
      return this;
    }

    /**
     * Set endTimestamp.
     *
     * @param endTimestamp The end of the time range, as an RFC3339 timestamp. Ignored unless <code>
     *     start_timestamp</code> is set. Defaults to the current time when <code>start_timestamp
     *     </code> is provided. (optional)
     * @return ListSampleLogGenerationSubscriptionsOptionalParameters
     */
    public ListSampleLogGenerationSubscriptionsOptionalParameters endTimestamp(
        OffsetDateTime endTimestamp) {
      this.endTimestamp = endTimestamp;
      return this;
    }
  }

  /**
   * Get sample log generation subscriptions.
   *
   * <p>See {@link #listSampleLogGenerationSubscriptionsWithHttpInfo}.
   *
   * @return SampleLogGenerationSubscriptionsResponse
   * @throws ApiException if fails to make API call
   */
  public SampleLogGenerationSubscriptionsResponse listSampleLogGenerationSubscriptions()
      throws ApiException {
    return listSampleLogGenerationSubscriptionsWithHttpInfo(
            new ListSampleLogGenerationSubscriptionsOptionalParameters())
        .getData();
  }

  /**
   * Get sample log generation subscriptions.
   *
   * <p>See {@link #listSampleLogGenerationSubscriptionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SampleLogGenerationSubscriptionsResponse&gt;
   */
  public CompletableFuture<SampleLogGenerationSubscriptionsResponse>
      listSampleLogGenerationSubscriptionsAsync() {
    return listSampleLogGenerationSubscriptionsWithHttpInfoAsync(
            new ListSampleLogGenerationSubscriptionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get sample log generation subscriptions.
   *
   * <p>See {@link #listSampleLogGenerationSubscriptionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SampleLogGenerationSubscriptionsResponse
   * @throws ApiException if fails to make API call
   */
  public SampleLogGenerationSubscriptionsResponse listSampleLogGenerationSubscriptions(
      ListSampleLogGenerationSubscriptionsOptionalParameters parameters) throws ApiException {
    return listSampleLogGenerationSubscriptionsWithHttpInfo(parameters).getData();
  }

  /**
   * Get sample log generation subscriptions.
   *
   * <p>See {@link #listSampleLogGenerationSubscriptionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SampleLogGenerationSubscriptionsResponse&gt;
   */
  public CompletableFuture<SampleLogGenerationSubscriptionsResponse>
      listSampleLogGenerationSubscriptionsAsync(
          ListSampleLogGenerationSubscriptionsOptionalParameters parameters) {
    return listSampleLogGenerationSubscriptionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the sample log generation subscriptions for the organization. Sample log generation injects
   * representative example logs for a given Cloud SIEM content pack into the Logs platform, which
   * can be used to test detection rules without onboarding the underlying integration first.
   *
   * <p><strong>Availability</strong>: this endpoint is restricted to Cloud SIEM trial organizations
   * on an eligible pricing model. Other organizations receive a <code>403 Forbidden</code>
   * (non-trial orgs) or a <code>400 Bad Request</code> (feature disabled), and legacy pricing tiers
   * receive a response with <code>status: not_available</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SampleLogGenerationSubscriptionsResponse&gt;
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
  public ApiResponse<SampleLogGenerationSubscriptionsResponse>
      listSampleLogGenerationSubscriptionsWithHttpInfo(
          ListSampleLogGenerationSubscriptionsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSampleLogGenerationSubscriptions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    SampleLogGenerationSubscriptionsStatusFilter status = parameters.status;
    OffsetDateTime startTimestamp = parameters.startTimestamp;
    OffsetDateTime endTimestamp = parameters.endTimestamp;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_timestamp", startTimestamp));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_timestamp", endTimestamp));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSampleLogGenerationSubscriptions",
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
        new GenericType<SampleLogGenerationSubscriptionsResponse>() {});
  }

  /**
   * Get sample log generation subscriptions.
   *
   * <p>See {@link #listSampleLogGenerationSubscriptionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SampleLogGenerationSubscriptionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionsResponse>>
      listSampleLogGenerationSubscriptionsWithHttpInfoAsync(
          ListSampleLogGenerationSubscriptionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSampleLogGenerationSubscriptions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    SampleLogGenerationSubscriptionsStatusFilter status = parameters.status;
    OffsetDateTime startTimestamp = parameters.startTimestamp;
    OffsetDateTime endTimestamp = parameters.endTimestamp;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/sample_log_generation/subscriptions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "start_timestamp", startTimestamp));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "end_timestamp", endTimestamp));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSampleLogGenerationSubscriptions",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SampleLogGenerationSubscriptionsResponse>> result =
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
        new GenericType<SampleLogGenerationSubscriptionsResponse>() {});
  }

  /**
   * Get all security filters.
   *
   * <p>See {@link #listSecurityFiltersWithHttpInfo}.
   *
   * @return SecurityFiltersResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityFiltersResponse listSecurityFilters() throws ApiException {
    return listSecurityFiltersWithHttpInfo().getData();
  }

  /**
   * Get all security filters.
   *
   * <p>See {@link #listSecurityFiltersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityFiltersResponse&gt;
   */
  public CompletableFuture<SecurityFiltersResponse> listSecurityFiltersAsync() {
    return listSecurityFiltersWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of configured security filters with their definitions.
   *
   * @return ApiResponse&lt;SecurityFiltersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityFiltersResponse> listSecurityFiltersWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFilters",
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
        new GenericType<SecurityFiltersResponse>() {});
  }

  /**
   * Get all security filters.
   *
   * <p>See {@link #listSecurityFiltersWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityFiltersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityFiltersResponse>>
      listSecurityFiltersWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFilters",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityFiltersResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityFiltersResponse>() {});
  }

  /**
   * Get the version history of security filters.
   *
   * <p>See {@link #listSecurityFilterVersionsWithHttpInfo}.
   *
   * @return SecurityFilterVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityFilterVersionsResponse listSecurityFilterVersions() throws ApiException {
    return listSecurityFilterVersionsWithHttpInfo().getData();
  }

  /**
   * Get the version history of security filters.
   *
   * <p>See {@link #listSecurityFilterVersionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityFilterVersionsResponse&gt;
   */
  public CompletableFuture<SecurityFilterVersionsResponse> listSecurityFilterVersionsAsync() {
    return listSecurityFilterVersionsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the configured security filters at each historical version of the configuration. Each entry
   * in the response represents the set of all security filters at a given version, ordered from the
   * most recent version to the oldest.
   *
   * @return ApiResponse&lt;SecurityFilterVersionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityFilterVersionsResponse> listSecurityFilterVersionsWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters/versions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFilterVersions",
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
        new GenericType<SecurityFilterVersionsResponse>() {});
  }

  /**
   * Get the version history of security filters.
   *
   * <p>See {@link #listSecurityFilterVersionsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityFilterVersionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityFilterVersionsResponse>>
      listSecurityFilterVersionsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/security_filters/versions";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFilterVersions",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityFilterVersionsResponse>> result =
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
        new GenericType<SecurityFilterVersionsResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringBatchMigrationResources. */
  public static class ListSecurityMonitoringBatchMigrationResourcesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterQuery;

    /**
     * Set pageSize.
     *
     * @param pageSize Size for a given page. The maximum allowed value is 500. (optional, default
     *     to 50)
     * @return ListSecurityMonitoringBatchMigrationResourcesOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationResourcesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return, starting at 1. (optional, default to 1)
     * @return ListSecurityMonitoringBatchMigrationResourcesOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationResourcesOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery A search query in Datadog search syntax to filter resources, such as
     *     <code>status:completed</code>. Filterable attributes are <code>id</code>, <code>name
     *     </code>, <code>description</code>, <code>inputType</code>, <code>status</code>, <code>
     *     input</code>, <code>createdBy</code>, and <code>lastUpdatedBy</code>. Free text matches
     *     the resource name. (optional)
     * @return ListSecurityMonitoringBatchMigrationResourcesOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationResourcesOptionalParameters filterQuery(
        String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }
  }

  /**
   * List batch migration resources.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return SecurityMonitoringBatchMigrationResourcesListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResourcesListResponse
      listSecurityMonitoringBatchMigrationResources(UUID batchId) throws ApiException {
    return listSecurityMonitoringBatchMigrationResourcesWithHttpInfo(
            batchId, new ListSecurityMonitoringBatchMigrationResourcesOptionalParameters())
        .getData();
  }

  /**
   * List batch migration resources.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResourcesListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResourcesListResponse>
      listSecurityMonitoringBatchMigrationResourcesAsync(UUID batchId) {
    return listSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(
            batchId, new ListSecurityMonitoringBatchMigrationResourcesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List batch migration resources.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringBatchMigrationResourcesListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResourcesListResponse
      listSecurityMonitoringBatchMigrationResources(
          UUID batchId, ListSecurityMonitoringBatchMigrationResourcesOptionalParameters parameters)
          throws ApiException {
    return listSecurityMonitoringBatchMigrationResourcesWithHttpInfo(batchId, parameters).getData();
  }

  /**
   * List batch migration resources.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResourcesListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResourcesListResponse>
      listSecurityMonitoringBatchMigrationResourcesAsync(
          UUID batchId,
          ListSecurityMonitoringBatchMigrationResourcesOptionalParameters parameters) {
    return listSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(batchId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the resources of a batch migration, including the input of each source rule and, once
   * translated, the proposed Cloud SIEM detection rule in <code>output</code>.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationResourcesListResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationResourcesListResponse>
      listSecurityMonitoringBatchMigrationResourcesWithHttpInfo(
          UUID batchId, ListSecurityMonitoringBatchMigrationResourcesOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " listSecurityMonitoringBatchMigrationResources");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringBatchMigrationResources",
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
        new GenericType<SecurityMonitoringBatchMigrationResourcesListResponse>() {});
  }

  /**
   * List batch migration resources.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationResourcesWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationResourcesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesListResponse>>
      listSecurityMonitoringBatchMigrationResourcesWithHttpInfoAsync(
          UUID batchId,
          ListSecurityMonitoringBatchMigrationResourcesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringBatchMigrationResources";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " listSecurityMonitoringBatchMigrationResources"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringBatchMigrationResources",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourcesListResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationResourcesListResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringBatchMigrations. */
  public static class ListSecurityMonitoringBatchMigrationsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterQuery;

    /**
     * Set pageSize.
     *
     * @param pageSize Size for a given page. The maximum allowed value is 500. (optional, default
     *     to 50)
     * @return ListSecurityMonitoringBatchMigrationsOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return, starting at 1. (optional, default to 1)
     * @return ListSecurityMonitoringBatchMigrationsOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery A search query in Datadog search syntax to filter batch migrations, such
     *     as <code>status:completed</code>. Filterable attributes are <code>id</code>, <code>name
     *     </code>, <code>description</code>, <code>status</code>, <code>createdBy</code>, and
     *     <code>lastUpdatedBy</code>. Free text matches the batch migration name. (optional)
     * @return ListSecurityMonitoringBatchMigrationsOptionalParameters
     */
    public ListSecurityMonitoringBatchMigrationsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }
  }

  /**
   * List batch migrations.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationsWithHttpInfo}.
   *
   * @return SecurityMonitoringBatchMigrationsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationsListResponse listSecurityMonitoringBatchMigrations()
      throws ApiException {
    return listSecurityMonitoringBatchMigrationsWithHttpInfo(
            new ListSecurityMonitoringBatchMigrationsOptionalParameters())
        .getData();
  }

  /**
   * List batch migrations.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationsListResponse>
      listSecurityMonitoringBatchMigrationsAsync() {
    return listSecurityMonitoringBatchMigrationsWithHttpInfoAsync(
            new ListSecurityMonitoringBatchMigrationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List batch migrations.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringBatchMigrationsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationsListResponse listSecurityMonitoringBatchMigrations(
      ListSecurityMonitoringBatchMigrationsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringBatchMigrationsWithHttpInfo(parameters).getData();
  }

  /**
   * List batch migrations.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationsListResponse>
      listSecurityMonitoringBatchMigrationsAsync(
          ListSecurityMonitoringBatchMigrationsOptionalParameters parameters) {
    return listSecurityMonitoringBatchMigrationsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the batch migrations of your organization. A batch migration groups detection rules from
   * another SIEM that the Datadog Detection Agent translates into Cloud SIEM detection rules. To
   * retrieve a single batch migration, filter by its ID with <code>
   * filter[query]=id:&lt;batch_id&gt;</code>. Poll this endpoint to follow the progress of a batch
   * migration through its <code>status</code> and <code>resourceStatusCounts</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationsListResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationsListResponse>
      listSecurityMonitoringBatchMigrationsWithHttpInfo(
          ListSecurityMonitoringBatchMigrationsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringBatchMigrations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/batch-migrations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringBatchMigrations",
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
        new GenericType<SecurityMonitoringBatchMigrationsListResponse>() {});
  }

  /**
   * List batch migrations.
   *
   * <p>See {@link #listSecurityMonitoringBatchMigrationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationsListResponse>>
      listSecurityMonitoringBatchMigrationsWithHttpInfoAsync(
          ListSecurityMonitoringBatchMigrationsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringBatchMigrations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/batch-migrations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringBatchMigrations",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationsListResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationsListResponse>() {});
  }

  /**
   * Get all critical assets.
   *
   * <p>See {@link #listSecurityMonitoringCriticalAssetsWithHttpInfo}.
   *
   * @return SecurityMonitoringCriticalAssetsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringCriticalAssetsResponse listSecurityMonitoringCriticalAssets()
      throws ApiException {
    return listSecurityMonitoringCriticalAssetsWithHttpInfo().getData();
  }

  /**
   * Get all critical assets.
   *
   * <p>See {@link #listSecurityMonitoringCriticalAssetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringCriticalAssetsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringCriticalAssetsResponse>
      listSecurityMonitoringCriticalAssetsAsync() {
    return listSecurityMonitoringCriticalAssetsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of all dynamic severity rules (previously called critical assets).
   *
   * @return ApiResponse&lt;SecurityMonitoringCriticalAssetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringCriticalAssetsResponse>
      listSecurityMonitoringCriticalAssetsWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/critical_assets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringCriticalAssets",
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
        new GenericType<SecurityMonitoringCriticalAssetsResponse>() {});
  }

  /**
   * Get all critical assets.
   *
   * <p>See {@link #listSecurityMonitoringCriticalAssetsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringCriticalAssetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetsResponse>>
      listSecurityMonitoringCriticalAssetsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/critical_assets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringCriticalAssets",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetsResponse>> result =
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
        new GenericType<SecurityMonitoringCriticalAssetsResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringDatasets. */
  public static class ListSecurityMonitoringDatasetsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String sort;
    private String filterQuery;

    /**
     * Set pageSize.
     *
     * @param pageSize Size for a given page. The maximum allowed value is 100. (optional, default
     *     to 50)
     * @return ListSecurityMonitoringDatasetsOptionalParameters
     */
    public ListSecurityMonitoringDatasetsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 1)
     * @return ListSecurityMonitoringDatasetsOptionalParameters
     */
    public ListSecurityMonitoringDatasetsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Attribute used to sort datasets. Prefix with <code>-</code> to sort in descending
     *     order. (optional)
     * @return ListSecurityMonitoringDatasetsOptionalParameters
     */
    public ListSecurityMonitoringDatasetsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery A search query to filter datasets by name or description. (optional)
     * @return ListSecurityMonitoringDatasetsOptionalParameters
     */
    public ListSecurityMonitoringDatasetsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }
  }

  /**
   * List datasets.
   *
   * <p>See {@link #listSecurityMonitoringDatasetsWithHttpInfo}.
   *
   * @return SecurityMonitoringDatasetsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetsListResponse listSecurityMonitoringDatasets()
      throws ApiException {
    return listSecurityMonitoringDatasetsWithHttpInfo(
            new ListSecurityMonitoringDatasetsOptionalParameters())
        .getData();
  }

  /**
   * List datasets.
   *
   * <p>See {@link #listSecurityMonitoringDatasetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringDatasetsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetsListResponse>
      listSecurityMonitoringDatasetsAsync() {
    return listSecurityMonitoringDatasetsWithHttpInfoAsync(
            new ListSecurityMonitoringDatasetsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List datasets.
   *
   * <p>See {@link #listSecurityMonitoringDatasetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringDatasetsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringDatasetsListResponse listSecurityMonitoringDatasets(
      ListSecurityMonitoringDatasetsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringDatasetsWithHttpInfo(parameters).getData();
  }

  /**
   * List datasets.
   *
   * <p>See {@link #listSecurityMonitoringDatasetsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringDatasetsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringDatasetsListResponse>
      listSecurityMonitoringDatasetsAsync(
          ListSecurityMonitoringDatasetsOptionalParameters parameters) {
    return listSecurityMonitoringDatasetsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all Cloud SIEM datasets available to the organization, including both customer-defined
   * datasets and Datadog out-of-the-box datasets.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringDatasetsListResponse&gt;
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
  public ApiResponse<SecurityMonitoringDatasetsListResponse>
      listSecurityMonitoringDatasetsWithHttpInfo(
          ListSecurityMonitoringDatasetsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringDatasets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String sort = parameters.sort;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringDatasets",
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
        new GenericType<SecurityMonitoringDatasetsListResponse>() {});
  }

  /**
   * List datasets.
   *
   * <p>See {@link #listSecurityMonitoringDatasetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringDatasetsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringDatasetsListResponse>>
      listSecurityMonitoringDatasetsWithHttpInfoAsync(
          ListSecurityMonitoringDatasetsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringDatasets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String sort = parameters.sort;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/datasets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringDatasets",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringDatasetsListResponse>> result =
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
        new GenericType<SecurityMonitoringDatasetsListResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringHistsignals. */
  public static class ListSecurityMonitoringHistsignalsOptionalParameters {
    private String filterQuery;
    private OffsetDateTime filterFrom;
    private OffsetDateTime filterTo;
    private SecurityMonitoringSignalsSort sort;
    private String pageCursor;
    private Integer pageLimit;

    /**
     * Set filterQuery.
     *
     * @param filterQuery The search query for security signals. (optional)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom The minimum timestamp for requested security signals. (optional)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters filterFrom(
        OffsetDateTime filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo The maximum timestamp for requested security signals. (optional)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters filterTo(OffsetDateTime filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort The order of the security signals in results. (optional)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters sort(
        SecurityMonitoringSignalsSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor A list of results using the cursor provided in the previous query.
     *     (optional)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit The maximum number of security signals in the response. (optional, default
     *     to 10)
     * @return ListSecurityMonitoringHistsignalsOptionalParameters
     */
    public ListSecurityMonitoringHistsignalsOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List hist signals.
   *
   * <p>See {@link #listSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse listSecurityMonitoringHistsignals()
      throws ApiException {
    return listSecurityMonitoringHistsignalsWithHttpInfo(
            new ListSecurityMonitoringHistsignalsOptionalParameters())
        .getData();
  }

  /**
   * List hist signals.
   *
   * <p>See {@link #listSecurityMonitoringHistsignalsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringHistsignalsAsync() {
    return listSecurityMonitoringHistsignalsWithHttpInfoAsync(
            new ListSecurityMonitoringHistsignalsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List hist signals.
   *
   * <p>See {@link #listSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse listSecurityMonitoringHistsignals(
      ListSecurityMonitoringHistsignalsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringHistsignalsWithHttpInfo(parameters).getData();
  }

  /**
   * List hist signals.
   *
   * <p>See {@link #listSecurityMonitoringHistsignalsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringHistsignalsAsync(
          ListSecurityMonitoringHistsignalsOptionalParameters parameters) {
    return listSecurityMonitoringHistsignalsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List hist signals.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringHistsignalsWithHttpInfo(
          ListSecurityMonitoringHistsignalsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringHistsignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/histsignals";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringHistsignals",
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * List hist signals.
   *
   * <p>See {@link #listSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>>
      listSecurityMonitoringHistsignalsWithHttpInfoAsync(
          ListSecurityMonitoringHistsignalsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringHistsignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/histsignals";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringHistsignals",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringIntegrationConfigs. */
  public static class ListSecurityMonitoringIntegrationConfigsOptionalParameters {
    private SecurityMonitoringIntegrationType filterIntegrationType;

    /**
     * Set filterIntegrationType.
     *
     * @param filterIntegrationType Filter the entity context sync configurations by source type.
     *     (optional)
     * @return ListSecurityMonitoringIntegrationConfigsOptionalParameters
     */
    public ListSecurityMonitoringIntegrationConfigsOptionalParameters filterIntegrationType(
        SecurityMonitoringIntegrationType filterIntegrationType) {
      this.filterIntegrationType = filterIntegrationType;
      return this;
    }
  }

  /**
   * List entity context sync configurations.
   *
   * <p>See {@link #listSecurityMonitoringIntegrationConfigsWithHttpInfo}.
   *
   * @return SecurityMonitoringIntegrationConfigsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigsResponse listSecurityMonitoringIntegrationConfigs()
      throws ApiException {
    return listSecurityMonitoringIntegrationConfigsWithHttpInfo(
            new ListSecurityMonitoringIntegrationConfigsOptionalParameters())
        .getData();
  }

  /**
   * List entity context sync configurations.
   *
   * <p>See {@link #listSecurityMonitoringIntegrationConfigsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigsResponse>
      listSecurityMonitoringIntegrationConfigsAsync() {
    return listSecurityMonitoringIntegrationConfigsWithHttpInfoAsync(
            new ListSecurityMonitoringIntegrationConfigsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List entity context sync configurations.
   *
   * <p>See {@link #listSecurityMonitoringIntegrationConfigsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringIntegrationConfigsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigsResponse listSecurityMonitoringIntegrationConfigs(
      ListSecurityMonitoringIntegrationConfigsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringIntegrationConfigsWithHttpInfo(parameters).getData();
  }

  /**
   * List entity context sync configurations.
   *
   * <p>See {@link #listSecurityMonitoringIntegrationConfigsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigsResponse>
      listSecurityMonitoringIntegrationConfigsAsync(
          ListSecurityMonitoringIntegrationConfigsOptionalParameters parameters) {
    return listSecurityMonitoringIntegrationConfigsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the entity context sync configurations for Cloud SIEM. Each configuration connects Cloud
   * SIEM to an external source that provides entities (for example, users from an identity
   * provider) for use in signals and the entity explorer.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringIntegrationConfigsResponse>
      listSecurityMonitoringIntegrationConfigsWithHttpInfo(
          ListSecurityMonitoringIntegrationConfigsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringIntegrationConfigs";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    SecurityMonitoringIntegrationType filterIntegrationType = parameters.filterIntegrationType;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[integration_type]", filterIntegrationType));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringIntegrationConfigs",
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
        new GenericType<SecurityMonitoringIntegrationConfigsResponse>() {});
  }

  /**
   * List entity context sync configurations.
   *
   * <p>See {@link #listSecurityMonitoringIntegrationConfigsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigsResponse>>
      listSecurityMonitoringIntegrationConfigsWithHttpInfoAsync(
          ListSecurityMonitoringIntegrationConfigsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityMonitoringIntegrationConfigs";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    SecurityMonitoringIntegrationType filterIntegrationType = parameters.filterIntegrationType;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[integration_type]", filterIntegrationType));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringIntegrationConfigs",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigsResponse>> result =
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
        new GenericType<SecurityMonitoringIntegrationConfigsResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringRules. */
  public static class ListSecurityMonitoringRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String query;
    private SecurityMonitoringRuleSort sort;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListSecurityMonitoringRulesOptionalParameters
     */
    public ListSecurityMonitoringRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListSecurityMonitoringRulesOptionalParameters
     */
    public ListSecurityMonitoringRulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A search query to filter security rules. You can filter by attributes such as
     *     <code>type</code>, <code>source</code>, <code>tags</code>. (optional)
     * @return ListSecurityMonitoringRulesOptionalParameters
     */
    public ListSecurityMonitoringRulesOptionalParameters query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Attribute used to sort rules. Prefix with <code>-</code> to sort in descending
     *     order. (optional)
     * @return ListSecurityMonitoringRulesOptionalParameters
     */
    public ListSecurityMonitoringRulesOptionalParameters sort(SecurityMonitoringRuleSort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List rules.
   *
   * <p>See {@link #listSecurityMonitoringRulesWithHttpInfo}.
   *
   * @return SecurityMonitoringListRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringListRulesResponse listSecurityMonitoringRules() throws ApiException {
    return listSecurityMonitoringRulesWithHttpInfo(
            new ListSecurityMonitoringRulesOptionalParameters())
        .getData();
  }

  /**
   * List rules.
   *
   * <p>See {@link #listSecurityMonitoringRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringListRulesResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringListRulesResponse> listSecurityMonitoringRulesAsync() {
    return listSecurityMonitoringRulesWithHttpInfoAsync(
            new ListSecurityMonitoringRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List rules.
   *
   * <p>See {@link #listSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringListRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringListRulesResponse listSecurityMonitoringRules(
      ListSecurityMonitoringRulesOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List rules.
   *
   * <p>See {@link #listSecurityMonitoringRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringListRulesResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringListRulesResponse> listSecurityMonitoringRulesAsync(
      ListSecurityMonitoringRulesOptionalParameters parameters) {
    return listSecurityMonitoringRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List rules.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringListRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringListRulesResponse> listSecurityMonitoringRulesWithHttpInfo(
      ListSecurityMonitoringRulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String query = parameters.query;
    SecurityMonitoringRuleSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringRules",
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
        new GenericType<SecurityMonitoringListRulesResponse>() {});
  }

  /**
   * List rules.
   *
   * <p>See {@link #listSecurityMonitoringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringListRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringListRulesResponse>>
      listSecurityMonitoringRulesWithHttpInfoAsync(
          ListSecurityMonitoringRulesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String query = parameters.query;
    SecurityMonitoringRuleSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringListRulesResponse>> result =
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
        new GenericType<SecurityMonitoringListRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringSignals. */
  public static class ListSecurityMonitoringSignalsOptionalParameters {
    private String filterQuery;
    private OffsetDateTime filterFrom;
    private OffsetDateTime filterTo;
    private SecurityMonitoringSignalsSort sort;
    private String pageCursor;
    private Integer pageLimit;

    /**
     * Set filterQuery.
     *
     * @param filterQuery The search query for security signals. (optional)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom The minimum timestamp for requested security signals. (optional)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters filterFrom(OffsetDateTime filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo The maximum timestamp for requested security signals. (optional)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters filterTo(OffsetDateTime filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort The order of the security signals in results. (optional)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters sort(
        SecurityMonitoringSignalsSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor A list of results using the cursor provided in the previous query.
     *     (optional)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit The maximum number of security signals in the response. (optional, default
     *     to 10)
     * @return ListSecurityMonitoringSignalsOptionalParameters
     */
    public ListSecurityMonitoringSignalsOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse listSecurityMonitoringSignals() throws ApiException {
    return listSecurityMonitoringSignalsWithHttpInfo(
            new ListSecurityMonitoringSignalsOptionalParameters())
        .getData();
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringSignalsAsync() {
    return listSecurityMonitoringSignalsWithHttpInfoAsync(
            new ListSecurityMonitoringSignalsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse listSecurityMonitoringSignals(
      ListSecurityMonitoringSignalsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringSignalsWithHttpInfo(parameters).getData();
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringSignalsAsync(
          ListSecurityMonitoringSignalsOptionalParameters parameters) {
    return listSecurityMonitoringSignalsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;SecurityMonitoringSignal&gt;
   */
  public PaginationIterable<SecurityMonitoringSignal>
      listSecurityMonitoringSignalsWithPagination() {
    ListSecurityMonitoringSignalsOptionalParameters parameters =
        new ListSecurityMonitoringSignalsOptionalParameters();
    return listSecurityMonitoringSignalsWithPagination(parameters);
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   */
  public PaginationIterable<SecurityMonitoringSignal> listSecurityMonitoringSignalsWithPagination(
      ListSecurityMonitoringSignalsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.pageLimit == null) {
      limit = 10;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listSecurityMonitoringSignals",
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
   * The list endpoint returns security signals that match a search query. Both this endpoint and
   * the POST endpoint can be used interchangeably when listing security signals.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalsListResponse>
      listSecurityMonitoringSignalsWithHttpInfo(
          ListSecurityMonitoringSignalsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringSignals",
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Get a quick list of security signals.
   *
   * <p>See {@link #listSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>>
      listSecurityMonitoringSignalsWithHttpInfoAsync(
          ListSecurityMonitoringSignalsOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    OffsetDateTime filterFrom = parameters.filterFrom;
    OffsetDateTime filterTo = parameters.filterTo;
    SecurityMonitoringSignalsSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringSignals",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /** Manage optional parameters to listSecurityMonitoringSuppressions. */
  public static class ListSecurityMonitoringSuppressionsOptionalParameters {
    private String query;
    private SecurityMonitoringSuppressionSort sort;
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set query.
     *
     * @param query Query string. (optional)
     * @return ListSecurityMonitoringSuppressionsOptionalParameters
     */
    public ListSecurityMonitoringSuppressionsOptionalParameters query(String query) {
      this.query = query;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Attribute used to sort the list of suppression rules. Prefix with <code>-</code>
     *     to sort in descending order. (optional)
     * @return ListSecurityMonitoringSuppressionsOptionalParameters
     */
    public ListSecurityMonitoringSuppressionsOptionalParameters sort(
        SecurityMonitoringSuppressionSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Size for a given page. Use <code>-1</code> to return all items. (optional,
     *     default to -1)
     * @return ListSecurityMonitoringSuppressionsOptionalParameters
     */
    public ListSecurityMonitoringSuppressionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListSecurityMonitoringSuppressionsOptionalParameters
     */
    public ListSecurityMonitoringSuppressionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all suppression rules.
   *
   * <p>See {@link #listSecurityMonitoringSuppressionsWithHttpInfo}.
   *
   * @return SecurityMonitoringPaginatedSuppressionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringPaginatedSuppressionsResponse listSecurityMonitoringSuppressions()
      throws ApiException {
    return listSecurityMonitoringSuppressionsWithHttpInfo(
            new ListSecurityMonitoringSuppressionsOptionalParameters())
        .getData();
  }

  /**
   * Get all suppression rules.
   *
   * <p>See {@link #listSecurityMonitoringSuppressionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringPaginatedSuppressionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringPaginatedSuppressionsResponse>
      listSecurityMonitoringSuppressionsAsync() {
    return listSecurityMonitoringSuppressionsWithHttpInfoAsync(
            new ListSecurityMonitoringSuppressionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all suppression rules.
   *
   * <p>See {@link #listSecurityMonitoringSuppressionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringPaginatedSuppressionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringPaginatedSuppressionsResponse listSecurityMonitoringSuppressions(
      ListSecurityMonitoringSuppressionsOptionalParameters parameters) throws ApiException {
    return listSecurityMonitoringSuppressionsWithHttpInfo(parameters).getData();
  }

  /**
   * Get all suppression rules.
   *
   * <p>See {@link #listSecurityMonitoringSuppressionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringPaginatedSuppressionsResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringPaginatedSuppressionsResponse>
      listSecurityMonitoringSuppressionsAsync(
          ListSecurityMonitoringSuppressionsOptionalParameters parameters) {
    return listSecurityMonitoringSuppressionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of all suppression rules.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringPaginatedSuppressionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringPaginatedSuppressionsResponse>
      listSecurityMonitoringSuppressionsWithHttpInfo(
          ListSecurityMonitoringSuppressionsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String query = parameters.query;
    SecurityMonitoringSuppressionSort sort = parameters.sort;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityMonitoringSuppressions",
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
        new GenericType<SecurityMonitoringPaginatedSuppressionsResponse>() {});
  }

  /**
   * Get all suppression rules.
   *
   * <p>See {@link #listSecurityMonitoringSuppressionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringPaginatedSuppressionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringPaginatedSuppressionsResponse>>
      listSecurityMonitoringSuppressionsWithHttpInfoAsync(
          ListSecurityMonitoringSuppressionsOptionalParameters parameters) {
    Object localVarPostBody = null;
    String query = parameters.query;
    SecurityMonitoringSuppressionSort sort = parameters.sort;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityMonitoringSuppressions",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringPaginatedSuppressionsResponse>> result =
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
        new GenericType<SecurityMonitoringPaginatedSuppressionsResponse>() {});
  }

  /**
   * Patch a signal-based notification rule.
   *
   * <p>See {@link #patchSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @param body (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse patchSignalNotificationRule(
      String id, PatchNotificationRuleParameters body) throws ApiException {
    return patchSignalNotificationRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Patch a signal-based notification rule.
   *
   * <p>See {@link #patchSignalNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> patchSignalNotificationRuleAsync(
      String id, PatchNotificationRuleParameters body) {
    return patchSignalNotificationRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Partially update the notification rule. All fields except <code>version</code> are optional; if
   * a field is not provided, it is not updated. Give at least one field to change. Get the rule
   * <code>id</code> from <code>GetSignalNotificationRules</code>, then read the rule with <code>
   * GetSignalNotificationRule</code> and send its current <code>version</code>. The <code>version
   * </code> is incremented each time the rule is modified. A <code>version</code> that isn't the
   * current one returns 409: fetch the rule again and retry. A missing or <code>0</code> <code>
   * version</code> is rejected. If you send <code>selectors</code>, it must include <code>
   * trigger_source</code>, and every entry in <code>selectors.rule_types</code> must match that
   * trigger source (give at least one). For <code>security_findings</code>, the rule types are
   * <code>application_code_vulnerability</code>, <code>application_library_vulnerability</code>,
   * <code>attack_path</code>, <code>container_image_vulnerability</code>, <code>identity_risk
   * </code>, <code>misconfiguration</code>, <code>api_security</code>, <code>host_vulnerability
   * </code>, <code>iac_misconfiguration</code>, <code>sast_vulnerability</code>, <code>
   * secret_vulnerability</code>, <code>workload_activity</code>, <code>sensitive_data</code>, and
   * <code>serverless_function_code_vulnerability</code>. For <code>security_signals</code>, they
   * are <code>application_security</code>, <code>log_detection</code>, <code>workload_security
   * </code>, and <code>signal_correlation</code>. Changing <code>trigger_source</code> moves the
   * rule to the other family's routes, and the change counts toward that family's limit of 1,000
   * rules. <code>selectors.severities</code> accepts <code>critical</code>, <code>high</code>,
   * <code>medium</code>, <code>low</code>, and <code>info</code>; <code>unknown</code> is rejected.
   * <code>selectors.query</code> is at most 6,000 characters. Finding-based rules can't filter on
   * attributes in the <code>@workflow</code> or <code>@_dd</code> namespaces, on <code>@status
   * </code>, or on <code>@compliance.evaluation</code>. Each entry in <code>targets</code> is a
   * handle that starts with <code>@</code>, such as an email address (<code>@john.doe@email.com
   * </code>) or an integration handle (<code>@slack-&lt;VALUES&gt;</code>); see <code>targets
   * </code>. Trial organizations can't use email address targets: the request returns 400.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Notification rule successfully patched. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> The server cannot process the request because it contains invalid data. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> patchSignalNotificationRuleWithHttpInfo(
      String id, PatchNotificationRuleParameters body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling patchSignalNotificationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling patchSignalNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.patchSignalNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Patch a signal-based notification rule.
   *
   * <p>See {@link #patchSignalNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetSignalNotificationRules</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      patchSignalNotificationRuleWithHttpInfoAsync(
          String id, PatchNotificationRuleParameters body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling patchSignalNotificationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling patchSignalNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/signals/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.patchSignalNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Patch a vulnerability-based notification rule.
   *
   * <p>See {@link #patchVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @param body (required)
   * @return NotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRuleResponse patchVulnerabilityNotificationRule(
      String id, PatchNotificationRuleParameters body) throws ApiException {
    return patchVulnerabilityNotificationRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Patch a vulnerability-based notification rule.
   *
   * <p>See {@link #patchVulnerabilityNotificationRuleWithHttpInfoAsync}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;NotificationRuleResponse&gt;
   */
  public CompletableFuture<NotificationRuleResponse> patchVulnerabilityNotificationRuleAsync(
      String id, PatchNotificationRuleParameters body) {
    return patchVulnerabilityNotificationRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Partially update the notification rule. All fields except <code>version</code> are optional; if
   * a field is not provided, it is not updated. Give at least one field to change. Get the rule
   * <code>id</code> from <code>GetVulnerabilityNotificationRules</code>, then read the rule with
   * <code>GetVulnerabilityNotificationRule</code> and send its current <code>version</code>. The
   * <code>version</code> is incremented each time the rule is modified. A <code>version</code> that
   * isn't the current one returns 409: fetch the rule again and retry. A missing or <code>0</code>
   * <code>version</code> is rejected. If you send <code>selectors</code>, it must include <code>
   * trigger_source</code>, and every entry in <code>selectors.rule_types</code> must match that
   * trigger source (give at least one). For <code>security_findings</code>, the rule types are
   * <code>application_code_vulnerability</code>, <code>application_library_vulnerability</code>,
   * <code>attack_path</code>, <code>container_image_vulnerability</code>, <code>identity_risk
   * </code>, <code>misconfiguration</code>, <code>api_security</code>, <code>host_vulnerability
   * </code>, <code>iac_misconfiguration</code>, <code>sast_vulnerability</code>, <code>
   * secret_vulnerability</code>, <code>workload_activity</code>, <code>sensitive_data</code>, and
   * <code>serverless_function_code_vulnerability</code>. For <code>security_signals</code>, they
   * are <code>application_security</code>, <code>log_detection</code>, <code>workload_security
   * </code>, and <code>signal_correlation</code>. Changing <code>trigger_source</code> moves the
   * rule to the other family's routes, and the change counts toward that family's limit of 1,000
   * rules. <code>selectors.severities</code> accepts <code>critical</code>, <code>high</code>,
   * <code>medium</code>, <code>low</code>, and <code>info</code>; <code>unknown</code> is rejected.
   * <code>selectors.query</code> is at most 6,000 characters. Finding-based rules can't filter on
   * attributes in the <code>@workflow</code> or <code>@_dd</code> namespaces, on <code>@status
   * </code>, or on <code>@compliance.evaluation</code>. Each entry in <code>targets</code> is a
   * handle that starts with <code>@</code>, such as an email address (<code>@john.doe@email.com
   * </code>) or an integration handle (<code>@slack-&lt;VALUES&gt;</code>); see <code>targets
   * </code>. Trial organizations can't use email address targets: the request returns 400.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;NotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Notification rule successfully patched. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> The server cannot process the request because it contains invalid data. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<NotificationRuleResponse> patchVulnerabilityNotificationRuleWithHttpInfo(
      String id, PatchNotificationRuleParameters body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'id' when calling patchVulnerabilityNotificationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling patchVulnerabilityNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.patchVulnerabilityNotificationRule",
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Patch a vulnerability-based notification rule.
   *
   * <p>See {@link #patchVulnerabilityNotificationRuleWithHttpInfo}.
   *
   * @param id ID of the notification rule, as returned in <code>data[].id</code> by <code>
   *     GetVulnerabilityNotificationRules</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRuleResponse>>
      patchVulnerabilityNotificationRuleWithHttpInfoAsync(
          String id, PatchNotificationRuleParameters body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling"
                  + " patchVulnerabilityNotificationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " patchVulnerabilityNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/vulnerabilities/notification_rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.patchVulnerabilityNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<NotificationRuleResponse>() {});
  }

  /**
   * Publish a batch migration.
   *
   * <p>See {@link #publishSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return SecurityMonitoringBatchMigrationPublishResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationPublishResponse publishSecurityMonitoringBatchMigration(
      UUID batchId, SecurityMonitoringBatchMigrationPublishRequest body) throws ApiException {
    return publishSecurityMonitoringBatchMigrationWithHttpInfo(batchId, body).getData();
  }

  /**
   * Publish a batch migration.
   *
   * <p>See {@link #publishSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationPublishResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationPublishResponse>
      publishSecurityMonitoringBatchMigrationAsync(
          UUID batchId, SecurityMonitoringBatchMigrationPublishRequest body) {
    return publishSecurityMonitoringBatchMigrationWithHttpInfoAsync(batchId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a Cloud SIEM detection rule from the <code>output</code> of each selected <code>
   * completed</code> resource of a batch migration. Completed resources can be published while the
   * rest of the batch migration is still being translated. When <code>resourceIds</code> is omitted
   * or empty, every <code>completed</code> resource is published. Published rules are created
   * disabled.
   *
   * <p>Every requested resource must be publishable: <code>completed</code>, or left in <code>
   * publishing</code> for more than one minute after an uncertain result. Otherwise, the request
   * returns <code>409 Conflict</code> and nothing is published. Already published resources are not
   * publishable.
   *
   * <p>The response reports the outcome of each resource, and some resources can be published while
   * others fail. A <code>failed</code> result that contains a <code>ruleId</code> means the rule
   * was created: do not retry that resource. Publishing a rule with a <code>block_ip</code> or
   * <code>block_user</code> action requires the <code>appsec_protect_write</code> permission.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationPublishResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>
      publishSecurityMonitoringBatchMigrationWithHttpInfo(
          UUID batchId, SecurityMonitoringBatchMigrationPublishRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "publishSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " publishSecurityMonitoringBatchMigration");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " publishSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/publish"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.publishSecurityMonitoringBatchMigration",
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
        new GenericType<SecurityMonitoringBatchMigrationPublishResponse>() {});
  }

  /**
   * Publish a batch migration.
   *
   * <p>See {@link #publishSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationPublishResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>>
      publishSecurityMonitoringBatchMigrationWithHttpInfoAsync(
          UUID batchId, SecurityMonitoringBatchMigrationPublishRequest body) {
    // Check if unstable operation is enabled
    String operationId = "publishSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " publishSecurityMonitoringBatchMigration"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " publishSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/publish"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.publishSecurityMonitoringBatchMigration",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationPublishResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationPublishResponse>() {});
  }

  /**
   * Restore a rule to a historical version.
   *
   * <p>See {@link #restoreSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param version The historical version number of the rule. (required)
   * @return SecurityMonitoringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleResponse restoreSecurityMonitoringRule(String ruleId, Long version)
      throws ApiException {
    return restoreSecurityMonitoringRuleWithHttpInfo(ruleId, version).getData();
  }

  /**
   * Restore a rule to a historical version.
   *
   * <p>See {@link #restoreSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param version The historical version number of the rule. (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleResponse> restoreSecurityMonitoringRuleAsync(
      String ruleId, Long version) {
    return restoreSecurityMonitoringRuleWithHttpInfoAsync(ruleId, version)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Restores a custom detection rule to a previously saved historical version. Only custom rules
   * can be restored. Default and partner rules return 400. The restore creates a new version entry;
   * it does not overwrite history.
   *
   * @param ruleId The ID of the rule. (required)
   * @param version The historical version number of the rule. (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleResponse> restoreSecurityMonitoringRuleWithHttpInfo(
      String ruleId, Long version) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling restoreSecurityMonitoringRule");
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'version' when calling restoreSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/restore/{version}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.restoreSecurityMonitoringRule",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Restore a rule to a historical version.
   *
   * <p>See {@link #restoreSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param version The historical version number of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>>
      restoreSecurityMonitoringRuleWithHttpInfoAsync(String ruleId, Long version) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " restoreSecurityMonitoringRule"));
      return result;
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'version' when calling"
                  + " restoreSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/restore/{version}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.restoreSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Run a historical job.
   *
   * <p>See {@link #runHistoricalJobWithHttpInfo}.
   *
   * @param body (required)
   * @return JobCreateResponse
   * @throws ApiException if fails to make API call
   */
  public JobCreateResponse runHistoricalJob(RunHistoricalJobRequest body) throws ApiException {
    return runHistoricalJobWithHttpInfo(body).getData();
  }

  /**
   * Run a historical job.
   *
   * <p>See {@link #runHistoricalJobWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;JobCreateResponse&gt;
   */
  public CompletableFuture<JobCreateResponse> runHistoricalJobAsync(RunHistoricalJobRequest body) {
    return runHistoricalJobWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Run a historical job.
   *
   * @param body (required)
   * @return ApiResponse&lt;JobCreateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Status created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<JobCreateResponse> runHistoricalJobWithHttpInfo(RunHistoricalJobRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "runHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling runHistoricalJob");
    }
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.runHistoricalJob",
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
        new GenericType<JobCreateResponse>() {});
  }

  /**
   * Run a historical job.
   *
   * <p>See {@link #runHistoricalJobWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;JobCreateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<JobCreateResponse>> runHistoricalJobWithHttpInfoAsync(
      RunHistoricalJobRequest body) {
    // Check if unstable operation is enabled
    String operationId = "runHistoricalJob";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<JobCreateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<JobCreateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling runHistoricalJob"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/jobs";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.runHistoricalJob",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<JobCreateResponse>> result = new CompletableFuture<>();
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
        new GenericType<JobCreateResponse>() {});
  }

  /** Manage optional parameters to searchRemediationGroups. */
  public static class SearchRemediationGroupsOptionalParameters {
    private List<RemediationGroupFindingType> filterFindingType;
    private String filterQuery;
    private List<RemediationGroupStatus> filterStatus;
    private List<String> filterAssigneeId;
    private String sort;
    private Long pageSize;
    private Long pageNumber;
    private RemediationGroupInclude include;

    /**
     * Set filterFindingType.
     *
     * @param filterFindingType Returns only groups whose grouping definition covers this <code>
     *     @finding_type</code> value. To match more than one finding type, repeat the parameter.
     *     (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters filterFindingType(
        List<RemediationGroupFindingType> filterFindingType) {
      this.filterFindingType = filterFindingType;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Returns only groups with at least one open finding that matches the query.
     *     Use the security findings search syntax with attributes from the <a
     *     href="https://docs.datadoghq.com/security/guide/findings-schema/">security findings
     *     schema</a>, prefixed by <code>@</code>. For example, <code>@severity:(critical OR high)
     *     </code> returns groups with at least one critical or high finding. The group's counts
     *     still include every finding in the group. The query can be at most 2048 bytes after JSON
     *     encoding, and the parameter can appear only once. (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterStatus.
     *
     * @param filterStatus Returns only groups with this status. To match more than one status,
     *     repeat the parameter. Without it, groups of every status are returned. A closed group
     *     with neither open nor auto-closed findings is returned with zero counts, unless the
     *     request has <code>filter[query]</code>. (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters filterStatus(
        List<RemediationGroupStatus> filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterAssigneeId.
     *
     * @param filterAssigneeId Returns only groups whose case is assigned to this user, given as a
     *     user UUID. <code>unassigned</code> returns the groups whose case has no assignee and the
     *     groups with no case. To match more than one assignee, repeat the parameter, with at most
     *     50 distinct values. (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters filterAssigneeId(
        List<String> filterAssigneeId) {
      this.filterAssigneeId = filterAssigneeId;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated list of sort fields. Prefix a field with <code>-</code> to sort
     *     in descending order. <code>findings.by_severity</code> sorts by the critical count, then
     *     high, medium, low, info, none, and unknown. <code>findings.total</code> sorts by the
     *     total finding count. By default, groups are sorted by critical count, then high count,
     *     then total finding count, all in descending order. Closed groups with no open findings
     *     come after the other groups, the group whose case changed most recently first. (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of groups in a page. (optional, default to 50)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page to return, starting at 1. (optional, default to 1)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Adds each group's case to <code>included</code>. <code>case</code> is the only
     *     supported value. (optional)
     * @return SearchRemediationGroupsOptionalParameters
     */
    public SearchRemediationGroupsOptionalParameters include(RemediationGroupInclude include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfo}.
   *
   * @return SearchRemediationGroupsResponse
   * @throws ApiException if fails to make API call
   */
  public SearchRemediationGroupsResponse searchRemediationGroups() throws ApiException {
    return searchRemediationGroupsWithHttpInfo(new SearchRemediationGroupsOptionalParameters())
        .getData();
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SearchRemediationGroupsResponse&gt;
   */
  public CompletableFuture<SearchRemediationGroupsResponse> searchRemediationGroupsAsync() {
    return searchRemediationGroupsWithHttpInfoAsync(new SearchRemediationGroupsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SearchRemediationGroupsResponse
   * @throws ApiException if fails to make API call
   */
  public SearchRemediationGroupsResponse searchRemediationGroups(
      SearchRemediationGroupsOptionalParameters parameters) throws ApiException {
    return searchRemediationGroupsWithHttpInfo(parameters).getData();
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SearchRemediationGroupsResponse&gt;
   */
  public CompletableFuture<SearchRemediationGroupsResponse> searchRemediationGroupsAsync(
      SearchRemediationGroupsOptionalParameters parameters) {
    return searchRemediationGroupsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;RemediationGroupData&gt;
   */
  public PaginationIterable<RemediationGroupData> searchRemediationGroupsWithPagination() {
    SearchRemediationGroupsOptionalParameters parameters =
        new SearchRemediationGroupsOptionalParameters();
    return searchRemediationGroupsWithPagination(parameters);
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfo}.
   *
   * @return SearchRemediationGroupsResponse
   */
  public PaginationIterable<RemediationGroupData> searchRemediationGroupsWithPagination(
      SearchRemediationGroupsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(1l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = 50l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "searchRemediationGroups",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            1);

    return iterator;
  }

  /**
   * Search the remediation groups of your organization. A remediation group gathers the open
   * security findings that one change fixes, such as updating a package in a repository or
   * upgrading an image.
   *
   * <p>Each group comes from a grouping definition, which sets the finding type it covers and the
   * remediation kind object the group returns:
   *
   * <p>| Grouping definition | Finding type | Remediation kind object | | ---------------------- |
   * ---------------------------------- | ----------------------- | | <code>sca.package_update
   * </code> | <code>library_vulnerability</code> | <code>package_update</code> | | <code>
   * cloudvm.image_update</code> | <code>host_and_container_vulnerability</code> | <code>
   * image_update</code> |
   *
   * <p>Groups are computed from the attributes of security findings, described in the <a
   * href="https://docs.datadoghq.com/security/guide/findings-schema/">security findings schema</a>.
   * The description of each remediation kind object lists the findings its grouping definition
   * reads and the attribute each field comes from.
   *
   * <p>For a closed group with no open findings, the counts and query cover its auto-closed
   * findings.
   *
   * <p>In addition to one of the permissions listed below, this endpoint requires the <code>
   * cases_read</code> permission.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SearchRemediationGroupsResponse&gt;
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
  public ApiResponse<SearchRemediationGroupsResponse> searchRemediationGroupsWithHttpInfo(
      SearchRemediationGroupsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "searchRemediationGroups";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    List<RemediationGroupFindingType> filterFindingType = parameters.filterFindingType;
    String filterQuery = parameters.filterQuery;
    List<RemediationGroupStatus> filterStatus = parameters.filterStatus;
    List<String> filterAssigneeId = parameters.filterAssigneeId;
    String sort = parameters.sort;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    RemediationGroupInclude include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/security/remediation_groups";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[finding_type]", filterFindingType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[assignee_id]", filterAssigneeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.searchRemediationGroups",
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
        new GenericType<SearchRemediationGroupsResponse>() {});
  }

  /**
   * Search remediation groups.
   *
   * <p>See {@link #searchRemediationGroupsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SearchRemediationGroupsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SearchRemediationGroupsResponse>>
      searchRemediationGroupsWithHttpInfoAsync(
          SearchRemediationGroupsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "searchRemediationGroups";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SearchRemediationGroupsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    List<RemediationGroupFindingType> filterFindingType = parameters.filterFindingType;
    String filterQuery = parameters.filterQuery;
    List<RemediationGroupStatus> filterStatus = parameters.filterStatus;
    List<String> filterAssigneeId = parameters.filterAssigneeId;
    String sort = parameters.sort;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    RemediationGroupInclude include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/security/remediation_groups";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[finding_type]", filterFindingType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[assignee_id]", filterAssigneeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.searchRemediationGroups",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SearchRemediationGroupsResponse>> result =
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
        new GenericType<SearchRemediationGroupsResponse>() {});
  }

  /** Manage optional parameters to searchSecurityMonitoringHistsignals. */
  public static class SearchSecurityMonitoringHistsignalsOptionalParameters {
    private SecurityMonitoringSignalListRequest body;

    /**
     * Set body.
     *
     * @param body (optional)
     * @return SearchSecurityMonitoringHistsignalsOptionalParameters
     */
    public SearchSecurityMonitoringHistsignalsOptionalParameters body(
        SecurityMonitoringSignalListRequest body) {
      this.body = body;
      return this;
    }
  }

  /**
   * Search hist signals.
   *
   * <p>See {@link #searchSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse searchSecurityMonitoringHistsignals()
      throws ApiException {
    return searchSecurityMonitoringHistsignalsWithHttpInfo(
            new SearchSecurityMonitoringHistsignalsOptionalParameters())
        .getData();
  }

  /**
   * Search hist signals.
   *
   * <p>See {@link #searchSecurityMonitoringHistsignalsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringHistsignalsAsync() {
    return searchSecurityMonitoringHistsignalsWithHttpInfoAsync(
            new SearchSecurityMonitoringHistsignalsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search hist signals.
   *
   * <p>See {@link #searchSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse searchSecurityMonitoringHistsignals(
      SearchSecurityMonitoringHistsignalsOptionalParameters parameters) throws ApiException {
    return searchSecurityMonitoringHistsignalsWithHttpInfo(parameters).getData();
  }

  /**
   * Search hist signals.
   *
   * <p>See {@link #searchSecurityMonitoringHistsignalsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringHistsignalsAsync(
          SearchSecurityMonitoringHistsignalsOptionalParameters parameters) {
    return searchSecurityMonitoringHistsignalsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search hist signals.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringHistsignalsWithHttpInfo(
          SearchSecurityMonitoringHistsignalsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "searchSecurityMonitoringHistsignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/histsignals/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.searchSecurityMonitoringHistsignals",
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Search hist signals.
   *
   * <p>See {@link #searchSecurityMonitoringHistsignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>>
      searchSecurityMonitoringHistsignalsWithHttpInfoAsync(
          SearchSecurityMonitoringHistsignalsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "searchSecurityMonitoringHistsignals";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/siem-historical-detections/histsignals/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.searchSecurityMonitoringHistsignals",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /** Manage optional parameters to searchSecurityMonitoringSignals. */
  public static class SearchSecurityMonitoringSignalsOptionalParameters {
    private SecurityMonitoringSignalListRequest body;

    /**
     * Set body.
     *
     * @param body (optional)
     * @return SearchSecurityMonitoringSignalsOptionalParameters
     */
    public SearchSecurityMonitoringSignalsOptionalParameters body(
        SecurityMonitoringSignalListRequest body) {
      this.body = body;
      return this;
    }
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse searchSecurityMonitoringSignals()
      throws ApiException {
    return searchSecurityMonitoringSignalsWithHttpInfo(
            new SearchSecurityMonitoringSignalsOptionalParameters())
        .getData();
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringSignalsAsync() {
    return searchSecurityMonitoringSignalsWithHttpInfoAsync(
            new SearchSecurityMonitoringSignalsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityMonitoringSignalsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSignalsListResponse searchSecurityMonitoringSignals(
      SearchSecurityMonitoringSignalsOptionalParameters parameters) throws ApiException {
    return searchSecurityMonitoringSignalsWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityMonitoringSignalsListResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringSignalsAsync(
          SearchSecurityMonitoringSignalsOptionalParameters parameters) {
    return searchSecurityMonitoringSignalsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;SecurityMonitoringSignal&gt;
   */
  public PaginationIterable<SecurityMonitoringSignal>
      searchSecurityMonitoringSignalsWithPagination() {
    SearchSecurityMonitoringSignalsOptionalParameters parameters =
        new SearchSecurityMonitoringSignalsOptionalParameters();
    return searchSecurityMonitoringSignalsWithPagination(parameters);
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @return SecurityMonitoringSignalsListResponse
   */
  public PaginationIterable<SecurityMonitoringSignal> searchSecurityMonitoringSignalsWithPagination(
      SearchSecurityMonitoringSignalsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "body.getPage.setCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.body == null) {
      parameters.body(new SecurityMonitoringSignalListRequest());
    }

    if (parameters.body.getPage() == null) {
      parameters.body.setPage(new SecurityMonitoringSignalListRequestPage());
    }

    if (parameters.body.getPage().getLimit() == null) {
      limit = 10;
      parameters.body.getPage().setLimit(limit);
    } else {
      limit = parameters.body.getPage().getLimit();
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "searchSecurityMonitoringSignals",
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
   * Returns security signals that match a search query. Both this endpoint and the GET endpoint can
   * be used interchangeably for listing security signals.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;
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
  public ApiResponse<SecurityMonitoringSignalsListResponse>
      searchSecurityMonitoringSignalsWithHttpInfo(
          SearchSecurityMonitoringSignalsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.searchSecurityMonitoringSignals",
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Get a list of security signals.
   *
   * <p>See {@link #searchSecurityMonitoringSignalsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSignalsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>>
      searchSecurityMonitoringSignalsWithHttpInfoAsync(
          SearchSecurityMonitoringSignalsOptionalParameters parameters) {
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/signals/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.searchSecurityMonitoringSignals",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSignalsListResponse>> result =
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
        new GenericType<SecurityMonitoringSignalsListResponse>() {});
  }

  /**
   * Test a notification rule.
   *
   * <p>See {@link #sendSecurityMonitoringNotificationPreviewWithHttpInfo}.
   *
   * @param body (required)
   * @return NotificationRulePreviewResponse
   * @throws ApiException if fails to make API call
   */
  public NotificationRulePreviewResponse sendSecurityMonitoringNotificationPreview(
      CreateNotificationRuleParameters body) throws ApiException {
    return sendSecurityMonitoringNotificationPreviewWithHttpInfo(body).getData();
  }

  /**
   * Test a notification rule.
   *
   * <p>See {@link #sendSecurityMonitoringNotificationPreviewWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;NotificationRulePreviewResponse&gt;
   */
  public CompletableFuture<NotificationRulePreviewResponse>
      sendSecurityMonitoringNotificationPreviewAsync(CreateNotificationRuleParameters body) {
    return sendSecurityMonitoringNotificationPreviewWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Send a notification preview to test that a notification rule's targets are properly configured.
   * The request body has the same shape as the body of <code>CreateSignalNotificationRule</code>
   * and <code>CreateVulnerabilityNotificationRule</code>. The preview sends test notifications to
   * the targets but doesn't save a notification rule. To save the rule, use <code>
   * CreateSignalNotificationRule</code> or <code>CreateVulnerabilityNotificationRule</code>.
   *
   * <p>Fields to set in <code>data.attributes</code>: - <code>selectors.trigger_source</code>:
   * <code>security_signals</code> for a signal-based rule, or <code>security_findings</code> for a
   * rule on security findings and vulnerabilities. - <code>selectors.rule_types</code>: with <code>
   * security_signals</code>, any of <code>application_security</code>, <code>log_detection</code>,
   * <code>workload_security</code> and <code>signal_correlation</code>. With <code>
   * security_findings</code>, any of <code>application_code_vulnerability</code>, <code>
   * application_library_vulnerability</code>, <code>attack_path</code>, <code>
   * container_image_vulnerability</code>, <code>identity_risk</code>, <code>misconfiguration</code>
   * , <code>api_security</code>, <code>host_vulnerability</code>, <code>iac_misconfiguration</code>
   * , <code>sast_vulnerability</code>, <code>secret_vulnerability</code>, <code>workload_activity
   * </code>, <code>sensitive_data</code> and <code>serverless_function_code_vulnerability</code>.
   * Set at least one rule type. An empty list, or a rule type that doesn't match <code>
   * selectors.trigger_source</code>, is rejected with HTTP 400. The preview runs once for each rule
   * type in this list. - <code>selectors.severities</code>: any of <code>critical</code>, <code>
   * high</code>, <code>medium</code>, <code>low</code> and <code>info</code>. The value <code>
   * unknown</code> is rejected with HTTP 400. - <code>selectors.query</code>: one or several <code>
   * key:value</code> pairs on tags and attributes, for example <code>env:prod</code>, up to 6,000
   * characters. - <code>targets</code>: a list of 1 to 20 notification handles, each starting with
   * <code>@</code> and up to 500 characters. Use <code>@&lt;EMAIL&gt;</code> for an email address,
   * <code>@slack-&lt;CHANNEL&gt;</code> or <code>@slack-&lt;ACCOUNT&gt;-&lt;CHANNEL&gt;</code> for
   * a Slack channel, <code>@pagerduty-&lt;SERVICE_NAME&gt;</code> for a PagerDuty service, and
   * <code>@webhook-&lt;WEBHOOK_NAME&gt;</code> for a webhook. Other integrations use <code>
   * @&lt;INTEGRATION_NAME&gt;-&lt;VALUES&gt;</code>, such as <code>@teams-</code> or <code>@jira-
   * </code>. Handles that contain parentheses <code>()</code> are not supported. In HIPAA-compliant
   * organizations, webhook targets are rejected with a 403. With <code>security_findings</code>,
   * <code>@case-</code>, <code>@incident-</code>, <code>@jira-</code> and <code>@linear-</code>
   * targets are rejected with HTTP 400. - <code>time_aggregation</code>: with <code>
   * security_signals</code>, leave it out or set it to <code>0</code>. With <code>security_findings
   * </code>, leave it out, set it to <code>0</code>, or set it between 1,800 and 2,592,000 seconds
   * (30 minutes to 30 days). <code>@workflow-</code> targets are rejected when it's greater than
   * <code>0</code>.
   *
   * <p>The integration behind each target (Slack, PagerDuty, and so on) must already be configured
   * in Datadog. The response has one result per rule type. <code>SUCCESS</code> means a matching
   * event was found and the test notification was queued. <code>DEFAULT</code> means no matching
   * event was found and a placeholder test notification was queued instead. <code>ERROR</code>
   * means the test notification couldn't be built or queued. A queued notification can still fail
   * to reach its target later, for example when the target's integration isn't configured or a
   * target team doesn't exist, and the response doesn't report it.
   *
   * @param body (required)
   * @return ApiResponse&lt;NotificationRulePreviewResponse&gt;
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
  public ApiResponse<NotificationRulePreviewResponse>
      sendSecurityMonitoringNotificationPreviewWithHttpInfo(CreateNotificationRuleParameters body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " sendSecurityMonitoringNotificationPreview");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/notification_rules/send_notification_preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.sendSecurityMonitoringNotificationPreview",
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
        new GenericType<NotificationRulePreviewResponse>() {});
  }

  /**
   * Test a notification rule.
   *
   * <p>See {@link #sendSecurityMonitoringNotificationPreviewWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;NotificationRulePreviewResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<NotificationRulePreviewResponse>>
      sendSecurityMonitoringNotificationPreviewWithHttpInfoAsync(
          CreateNotificationRuleParameters body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<NotificationRulePreviewResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " sendSecurityMonitoringNotificationPreview"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/notification_rules/send_notification_preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.sendSecurityMonitoringNotificationPreview",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<NotificationRulePreviewResponse>> result =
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
        new GenericType<NotificationRulePreviewResponse>() {});
  }

  /**
   * Start a batch migration.
   *
   * <p>See {@link #startSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @throws ApiException if fails to make API call
   */
  public void startSecurityMonitoringBatchMigration(UUID batchId) throws ApiException {
    startSecurityMonitoringBatchMigrationWithHttpInfo(batchId);
  }

  /**
   * Start a batch migration.
   *
   * <p>See {@link #startSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> startSecurityMonitoringBatchMigrationAsync(UUID batchId) {
    return startSecurityMonitoringBatchMigrationWithHttpInfoAsync(batchId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start translating the <code>pending</code> resources of a <code>draft</code> batch migration
   * into Cloud SIEM detection rules. The batch migration moves to <code>in_progress</code>, and its
   * resources are translated asynchronously. Once no resource is <code>pending</code> or <code>
   * in_progress</code>, the batch migration moves to <code>completed</code>. Starting an <code>
   * in_progress</code> batch migration again does not queue duplicate work, so the request can be
   * safely retried, including after a timeout or a <code>5xx</code> error. Returns <code>
   * 409 Conflict</code> if the batch migration is <code>completed</code> or <code>canceled</code>.
   *
   * <p>An organization can translate up to 2000 resources in total across all of its batch
   * migrations. Resources that were already processed count toward this limit even after they are
   * deleted, and <code>pending</code> resources of <code>in_progress</code> batch migrations
   * reserve capacity. Returns <code>409 Conflict</code> if starting the batch migration would
   * exceed this limit. To request a higher limit for your organization, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> startSecurityMonitoringBatchMigrationWithHttpInfo(UUID batchId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "startSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " startSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/start"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.startSecurityMonitoringBatchMigration",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Start a batch migration.
   *
   * <p>See {@link #startSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      startSecurityMonitoringBatchMigrationWithHttpInfoAsync(UUID batchId) {
    // Check if unstable operation is enabled
    String operationId = "startSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " startSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/start"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.startSecurityMonitoringBatchMigration",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Start a rule proposal.
   *
   * <p>See {@link #startSecurityMonitoringRuleProposalWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringRuleProposalStartResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleProposalStartResponse startSecurityMonitoringRuleProposal(
      SecurityMonitoringRuleProposalStartRequest body) throws ApiException {
    return startSecurityMonitoringRuleProposalWithHttpInfo(body).getData();
  }

  /**
   * Start a rule proposal.
   *
   * <p>See {@link #startSecurityMonitoringRuleProposalWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleProposalStartResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleProposalStartResponse>
      startSecurityMonitoringRuleProposalAsync(SecurityMonitoringRuleProposalStartRequest body) {
    return startSecurityMonitoringRuleProposalWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start generating a proposed Cloud SIEM detection rule from a natural-language description, or
   * from an SPL or KQL rule. The proposal is based on your organization's log sources, log fields,
   * and existing detection rules. When logs from the matching source are available, the proposed
   * query is tested against your recent logs.
   *
   * <p>The proposed rule is generated asynchronously. This endpoint returns a proposal <code>id
   * </code> with the status <code>pending</code>. To get the proposed rule, pass this <code>id
   * </code> to the get-a-rule-proposal endpoint and poll the endpoint until the status is <code>
   * completed</code> or <code>failed</code>. A proposal usually takes a few minutes, and up to 10
   * minutes.
   *
   * <p>This endpoint does not create or modify any detection rules in Cloud SIEM. To translate many
   * rules at once, use batch migrations instead.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleProposalStartResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleProposalStartResponse>
      startSecurityMonitoringRuleProposalWithHttpInfo(
          SecurityMonitoringRuleProposalStartRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "startSecurityMonitoringRuleProposal";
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
          "Missing the required parameter 'body' when calling startSecurityMonitoringRuleProposal");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/proposals";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.startSecurityMonitoringRuleProposal",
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
        new GenericType<SecurityMonitoringRuleProposalStartResponse>() {});
  }

  /**
   * Start a rule proposal.
   *
   * <p>See {@link #startSecurityMonitoringRuleProposalWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleProposalStartResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalStartResponse>>
      startSecurityMonitoringRuleProposalWithHttpInfoAsync(
          SecurityMonitoringRuleProposalStartRequest body) {
    // Check if unstable operation is enabled
    String operationId = "startSecurityMonitoringRuleProposal";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalStartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalStartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " startSecurityMonitoringRuleProposal"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/proposals";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.startSecurityMonitoringRuleProposal",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleProposalStartResponse>> result =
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
        new GenericType<SecurityMonitoringRuleProposalStartResponse>() {});
  }

  /**
   * Test an existing rule.
   *
   * <p>See {@link #testExistingSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return SecurityMonitoringRuleTestResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleTestResponse testExistingSecurityMonitoringRule(
      String ruleId, SecurityMonitoringRuleTestRequest body) throws ApiException {
    return testExistingSecurityMonitoringRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Test an existing rule.
   *
   * <p>See {@link #testExistingSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleTestResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleTestResponse>
      testExistingSecurityMonitoringRuleAsync(
          String ruleId, SecurityMonitoringRuleTestRequest body) {
    return testExistingSecurityMonitoringRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Test an existing rule.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleTestResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleTestResponse>
      testExistingSecurityMonitoringRuleWithHttpInfo(
          String ruleId, SecurityMonitoringRuleTestRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " testExistingSecurityMonitoringRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling testExistingSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/test"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.testExistingSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleTestResponse>() {});
  }

  /**
   * Test an existing rule.
   *
   * <p>See {@link #testExistingSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleTestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>>
      testExistingSecurityMonitoringRuleWithHttpInfoAsync(
          String ruleId, SecurityMonitoringRuleTestRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " testExistingSecurityMonitoringRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " testExistingSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}/test"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.testExistingSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>> result =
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
        new GenericType<SecurityMonitoringRuleTestResponse>() {});
  }

  /**
   * Test a rule.
   *
   * <p>See {@link #testSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityMonitoringRuleTestResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleTestResponse testSecurityMonitoringRule(
      SecurityMonitoringRuleTestRequest body) throws ApiException {
    return testSecurityMonitoringRuleWithHttpInfo(body).getData();
  }

  /**
   * Test a rule.
   *
   * <p>See {@link #testSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleTestResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleTestResponse> testSecurityMonitoringRuleAsync(
      SecurityMonitoringRuleTestRequest body) {
    return testSecurityMonitoringRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Test a rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleTestResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleTestResponse> testSecurityMonitoringRuleWithHttpInfo(
      SecurityMonitoringRuleTestRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling testSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/test";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.testSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleTestResponse>() {});
  }

  /**
   * Test a rule.
   *
   * <p>See {@link #testSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleTestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>>
      testSecurityMonitoringRuleWithHttpInfoAsync(SecurityMonitoringRuleTestRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling testSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/test";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.testSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleTestResponse>> result =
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
        new GenericType<SecurityMonitoringRuleTestResponse>() {});
  }

  /**
   * Update a security filter.
   *
   * <p>See {@link #updateSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @param body New definition of the security filter. (required)
   * @return SecurityFilterResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityFilterResponse updateSecurityFilter(
      String securityFilterId, SecurityFilterUpdateRequest body) throws ApiException {
    return updateSecurityFilterWithHttpInfo(securityFilterId, body).getData();
  }

  /**
   * Update a security filter.
   *
   * <p>See {@link #updateSecurityFilterWithHttpInfoAsync}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @param body New definition of the security filter. (required)
   * @return CompletableFuture&lt;SecurityFilterResponse&gt;
   */
  public CompletableFuture<SecurityFilterResponse> updateSecurityFilterAsync(
      String securityFilterId, SecurityFilterUpdateRequest body) {
    return updateSecurityFilterWithHttpInfoAsync(securityFilterId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific security filter. Returns the security filter object when the request is
   * successful.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @param body New definition of the security filter. (required)
   * @return ApiResponse&lt;SecurityFilterResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityFilterResponse> updateSecurityFilterWithHttpInfo(
      String securityFilterId, SecurityFilterUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'securityFilterId' when calling updateSecurityFilter");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFilter",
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Update a security filter.
   *
   * <p>See {@link #updateSecurityFilterWithHttpInfo}.
   *
   * @param securityFilterId The ID of the security filter. (required)
   * @param body New definition of the security filter. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityFilterResponse>>
      updateSecurityFilterWithHttpInfoAsync(
          String securityFilterId, SecurityFilterUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'securityFilterId' is set
    if (securityFilterId == null) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'securityFilterId' when calling"
                  + " updateSecurityFilter"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateSecurityFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/security_filters/{security_filter_id}"
            .replaceAll(
                "\\{" + "security_filter_id" + "\\}",
                apiClient.escapeString(securityFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFilter",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityFilterResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityFilterResponse>() {});
  }

  /**
   * Update a batch migration.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return SecurityMonitoringBatchMigrationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResponse updateSecurityMonitoringBatchMigration(
      UUID batchId, SecurityMonitoringBatchMigrationUpdateRequest body) throws ApiException {
    return updateSecurityMonitoringBatchMigrationWithHttpInfo(batchId, body).getData();
  }

  /**
   * Update a batch migration.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResponse>
      updateSecurityMonitoringBatchMigrationAsync(
          UUID batchId, SecurityMonitoringBatchMigrationUpdateRequest body) {
    return updateSecurityMonitoringBatchMigrationWithHttpInfoAsync(batchId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the name, description, or tags of a batch migration, in any status. At least one of
   * these attributes must be provided. Omitted attributes are left unchanged, and <code>tags</code>
   * replaces the full list of tags.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationResponse>
      updateSecurityMonitoringBatchMigrationWithHttpInfo(
          UUID batchId, SecurityMonitoringBatchMigrationUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " updateSecurityMonitoringBatchMigration");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityMonitoringBatchMigration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringBatchMigration",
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
        new GenericType<SecurityMonitoringBatchMigrationResponse>() {});
  }

  /**
   * Update a batch migration.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>>
      updateSecurityMonitoringBatchMigrationWithHttpInfoAsync(
          UUID batchId, SecurityMonitoringBatchMigrationUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringBatchMigration";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " updateSecurityMonitoringBatchMigration"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringBatchMigration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringBatchMigration",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationResponse>() {});
  }

  /**
   * Update a batch migration resource.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationResourceWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param resourceId The UUID of the batch migration resource. (required)
   * @param body (required)
   * @return SecurityMonitoringBatchMigrationResourceResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringBatchMigrationResourceResponse
      updateSecurityMonitoringBatchMigrationResource(
          UUID batchId, UUID resourceId, SecurityMonitoringBatchMigrationResourceUpdateRequest body)
          throws ApiException {
    return updateSecurityMonitoringBatchMigrationResourceWithHttpInfo(batchId, resourceId, body)
        .getData();
  }

  /**
   * Update a batch migration resource.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationResourceWithHttpInfoAsync}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param resourceId The UUID of the batch migration resource. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringBatchMigrationResourceResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringBatchMigrationResourceResponse>
      updateSecurityMonitoringBatchMigrationResourceAsync(
          UUID batchId,
          UUID resourceId,
          SecurityMonitoringBatchMigrationResourceUpdateRequest body) {
    return updateSecurityMonitoringBatchMigrationResourceWithHttpInfoAsync(
            batchId, resourceId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a resource of a batch migration. At least one of <code>name</code>, <code>description
   * </code>, <code>inputType</code>, or <code>input</code> must be provided. <code>name</code> and
   * <code>description</code> can be updated at any time. <code>inputType</code> and <code>input
   * </code> can only be updated while the resource is <code>pending</code>; otherwise, the request
   * returns <code>409 Conflict</code>. The translated <code>output</code> cannot be edited.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param resourceId The UUID of the batch migration resource. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringBatchMigrationResourceResponse&gt;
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
  public ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>
      updateSecurityMonitoringBatchMigrationResourceWithHttpInfo(
          UUID batchId, UUID resourceId, SecurityMonitoringBatchMigrationResourceUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringBatchMigrationResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'batchId' when calling"
              + " updateSecurityMonitoringBatchMigrationResource");
    }

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'resourceId' when calling"
              + " updateSecurityMonitoringBatchMigrationResource");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityMonitoringBatchMigrationResource");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources/{resource_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()))
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringBatchMigrationResource",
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
        new GenericType<SecurityMonitoringBatchMigrationResourceResponse>() {});
  }

  /**
   * Update a batch migration resource.
   *
   * <p>See {@link #updateSecurityMonitoringBatchMigrationResourceWithHttpInfo}.
   *
   * @param batchId The UUID of the batch migration. (required)
   * @param resourceId The UUID of the batch migration resource. (required)
   * @param body (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringBatchMigrationResourceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>>
      updateSecurityMonitoringBatchMigrationResourceWithHttpInfoAsync(
          UUID batchId,
          UUID resourceId,
          SecurityMonitoringBatchMigrationResourceUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringBatchMigrationResource";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'batchId' is set
    if (batchId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'batchId' when calling"
                  + " updateSecurityMonitoringBatchMigrationResource"));
      return result;
    }

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceId' when calling"
                  + " updateSecurityMonitoringBatchMigrationResource"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringBatchMigrationResource"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/batch-migrations/{batch_id}/resources/{resource_id}"
            .replaceAll("\\{" + "batch_id" + "\\}", apiClient.escapeString(batchId.toString()))
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringBatchMigrationResource",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringBatchMigrationResourceResponse>> result =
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
        new GenericType<SecurityMonitoringBatchMigrationResourceResponse>() {});
  }

  /**
   * Update a critical asset.
   *
   * <p>See {@link #updateSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @param body New definition of the critical asset. Supports partial updates. (required)
   * @return SecurityMonitoringCriticalAssetResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringCriticalAssetResponse updateSecurityMonitoringCriticalAsset(
      String criticalAssetId, SecurityMonitoringCriticalAssetUpdateRequest body)
      throws ApiException {
    return updateSecurityMonitoringCriticalAssetWithHttpInfo(criticalAssetId, body).getData();
  }

  /**
   * Update a critical asset.
   *
   * <p>See {@link #updateSecurityMonitoringCriticalAssetWithHttpInfoAsync}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @param body New definition of the critical asset. Supports partial updates. (required)
   * @return CompletableFuture&lt;SecurityMonitoringCriticalAssetResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringCriticalAssetResponse>
      updateSecurityMonitoringCriticalAssetAsync(
          String criticalAssetId, SecurityMonitoringCriticalAssetUpdateRequest body) {
    return updateSecurityMonitoringCriticalAssetWithHttpInfoAsync(criticalAssetId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific dynamic severity rule (previously called critical assets).
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @param body New definition of the critical asset. Supports partial updates. (required)
   * @return ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringCriticalAssetResponse>
      updateSecurityMonitoringCriticalAssetWithHttpInfo(
          String criticalAssetId, SecurityMonitoringCriticalAssetUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'criticalAssetId' when calling"
              + " updateSecurityMonitoringCriticalAsset");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityMonitoringCriticalAsset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringCriticalAsset",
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Update a critical asset.
   *
   * <p>See {@link #updateSecurityMonitoringCriticalAssetWithHttpInfo}.
   *
   * @param criticalAssetId The ID of the critical asset. (required)
   * @param body New definition of the critical asset. Supports partial updates. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringCriticalAssetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>>
      updateSecurityMonitoringCriticalAssetWithHttpInfoAsync(
          String criticalAssetId, SecurityMonitoringCriticalAssetUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'criticalAssetId' is set
    if (criticalAssetId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'criticalAssetId' when calling"
                  + " updateSecurityMonitoringCriticalAsset"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringCriticalAsset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/critical_assets/{critical_asset_id}"
            .replaceAll(
                "\\{" + "critical_asset_id" + "\\}",
                apiClient.escapeString(criticalAssetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringCriticalAsset",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringCriticalAssetResponse>> result =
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
        new GenericType<SecurityMonitoringCriticalAssetResponse>() {});
  }

  /**
   * Update a dataset.
   *
   * <p>See {@link #updateSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void updateSecurityMonitoringDataset(
      String datasetId, SecurityMonitoringDatasetUpdateRequest body) throws ApiException {
    updateSecurityMonitoringDatasetWithHttpInfo(datasetId, body);
  }

  /**
   * Update a dataset.
   *
   * <p>See {@link #updateSecurityMonitoringDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> updateSecurityMonitoringDatasetAsync(
      String datasetId, SecurityMonitoringDatasetUpdateRequest body) {
    return updateSecurityMonitoringDatasetWithHttpInfoAsync(datasetId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing Cloud SIEM dataset. The current version of the dataset can be provided to
   * detect concurrent modifications.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param body (required)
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
  public ApiResponse<Void> updateSecurityMonitoringDatasetWithHttpInfo(
      String datasetId, SecurityMonitoringDatasetUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling"
              + " updateSecurityMonitoringDataset");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateSecurityMonitoringDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringDataset",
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
   * Update a dataset.
   *
   * <p>See {@link #updateSecurityMonitoringDatasetWithHttpInfo}.
   *
   * @param datasetId The UUID of the dataset. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> updateSecurityMonitoringDatasetWithHttpInfoAsync(
      String datasetId, SecurityMonitoringDatasetUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " updateSecurityMonitoringDataset"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringDataset",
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
   * Update an entity context sync configuration.
   *
   * <p>See {@link #updateSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @param body The fields to update on the integration configuration. (required)
   * @return SecurityMonitoringIntegrationConfigResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringIntegrationConfigResponse updateSecurityMonitoringIntegrationConfig(
      String integrationConfigId, SecurityMonitoringIntegrationConfigUpdateRequest body)
      throws ApiException {
    return updateSecurityMonitoringIntegrationConfigWithHttpInfo(integrationConfigId, body)
        .getData();
  }

  /**
   * Update an entity context sync configuration.
   *
   * <p>See {@link #updateSecurityMonitoringIntegrationConfigWithHttpInfoAsync}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @param body The fields to update on the integration configuration. (required)
   * @return CompletableFuture&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringIntegrationConfigResponse>
      updateSecurityMonitoringIntegrationConfigAsync(
          String integrationConfigId, SecurityMonitoringIntegrationConfigUpdateRequest body) {
    return updateSecurityMonitoringIntegrationConfigWithHttpInfoAsync(integrationConfigId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing entity context sync configuration. Supports partial updates; only the fields
   * provided in the request body are modified.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @param body The fields to update on the integration configuration. (required)
   * @return ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringIntegrationConfigResponse>
      updateSecurityMonitoringIntegrationConfigWithHttpInfo(
          String integrationConfigId, SecurityMonitoringIntegrationConfigUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integrationConfigId' when calling"
              + " updateSecurityMonitoringIntegrationConfig");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityMonitoringIntegrationConfig");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringIntegrationConfig",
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Update an entity context sync configuration.
   *
   * <p>See {@link #updateSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @param body The fields to update on the integration configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringIntegrationConfigResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>>
      updateSecurityMonitoringIntegrationConfigWithHttpInfoAsync(
          String integrationConfigId, SecurityMonitoringIntegrationConfigUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationConfigId' when calling"
                  + " updateSecurityMonitoringIntegrationConfig"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringIntegrationConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringIntegrationConfig",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringIntegrationConfigResponse>> result =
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
        new GenericType<SecurityMonitoringIntegrationConfigResponse>() {});
  }

  /**
   * Update an existing rule.
   *
   * <p>See {@link #updateSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return SecurityMonitoringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringRuleResponse updateSecurityMonitoringRule(
      String ruleId, SecurityMonitoringRuleUpdatePayload body) throws ApiException {
    return updateSecurityMonitoringRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update an existing rule.
   *
   * <p>See {@link #updateSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityMonitoringRuleResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringRuleResponse> updateSecurityMonitoringRuleAsync(
      String ruleId, SecurityMonitoringRuleUpdatePayload body) {
    return updateSecurityMonitoringRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing rule. When updating <code>cases</code>, <code>queries</code> or <code>
   * options</code>, the whole field must be included. For example, when modifying a query all
   * queries must be included. Default rules can only be updated to be enabled, to change
   * notifications, or to update the tags (default tags cannot be removed).
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityMonitoringRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringRuleResponse> updateSecurityMonitoringRuleWithHttpInfo(
      String ruleId, SecurityMonitoringRuleUpdatePayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling updateSecurityMonitoringRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringRule",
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Update an existing rule.
   *
   * <p>See {@link #updateSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>>
      updateSecurityMonitoringRuleWithHttpInfoAsync(
          String ruleId, SecurityMonitoringRuleUpdatePayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling updateSecurityMonitoringRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringRuleResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<SecurityMonitoringRuleResponse>() {});
  }

  /**
   * Update a suppression rule.
   *
   * <p>See {@link #updateSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param body New definition of the suppression rule. Supports partial updates. (required)
   * @return SecurityMonitoringSuppressionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityMonitoringSuppressionResponse updateSecurityMonitoringSuppression(
      String suppressionId, SecurityMonitoringSuppressionUpdateRequest body) throws ApiException {
    return updateSecurityMonitoringSuppressionWithHttpInfo(suppressionId, body).getData();
  }

  /**
   * Update a suppression rule.
   *
   * <p>See {@link #updateSecurityMonitoringSuppressionWithHttpInfoAsync}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param body New definition of the suppression rule. Supports partial updates. (required)
   * @return CompletableFuture&lt;SecurityMonitoringSuppressionResponse&gt;
   */
  public CompletableFuture<SecurityMonitoringSuppressionResponse>
      updateSecurityMonitoringSuppressionAsync(
          String suppressionId, SecurityMonitoringSuppressionUpdateRequest body) {
    return updateSecurityMonitoringSuppressionWithHttpInfoAsync(suppressionId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific suppression rule.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param body New definition of the suppression rule. Supports partial updates. (required)
   * @return ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityMonitoringSuppressionResponse>
      updateSecurityMonitoringSuppressionWithHttpInfo(
          String suppressionId, SecurityMonitoringSuppressionUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'suppressionId' when calling"
              + " updateSecurityMonitoringSuppression");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateSecurityMonitoringSuppression");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityMonitoringSuppression",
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /**
   * Update a suppression rule.
   *
   * <p>See {@link #updateSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param suppressionId The ID of the suppression rule (required)
   * @param body New definition of the suppression rule. Supports partial updates. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityMonitoringSuppressionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>>
      updateSecurityMonitoringSuppressionWithHttpInfoAsync(
          String suppressionId, SecurityMonitoringSuppressionUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'suppressionId' is set
    if (suppressionId == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'suppressionId' when calling"
                  + " updateSecurityMonitoringSuppression"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityMonitoringSuppression"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/suppressions/{suppression_id}"
            .replaceAll(
                "\\{" + "suppression_id" + "\\}", apiClient.escapeString(suppressionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityMonitoringSuppression",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityMonitoringSuppressionResponse>> result =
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
        new GenericType<SecurityMonitoringSuppressionResponse>() {});
  }

  /**
   * Validate an entity context sync configuration.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @throws ApiException if fails to make API call
   */
  public void validateSecurityMonitoringIntegrationConfig(String integrationConfigId)
      throws ApiException {
    validateSecurityMonitoringIntegrationConfigWithHttpInfo(integrationConfigId);
  }

  /**
   * Validate an entity context sync configuration.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationConfigWithHttpInfoAsync}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> validateSecurityMonitoringIntegrationConfigAsync(
      String integrationConfigId) {
    return validateSecurityMonitoringIntegrationConfigWithHttpInfoAsync(integrationConfigId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Validate the credentials currently stored on an existing entity context sync configuration.
   * Returns a 200 status code if the credentials are still valid against the external entity
   * source.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> validateSecurityMonitoringIntegrationConfigWithHttpInfo(
      String integrationConfigId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integrationConfigId' when calling"
              + " validateSecurityMonitoringIntegrationConfig");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}/validate"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.validateSecurityMonitoringIntegrationConfig",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Validate an entity context sync configuration.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationConfigWithHttpInfo}.
   *
   * @param integrationConfigId The ID of the entity context sync configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      validateSecurityMonitoringIntegrationConfigWithHttpInfoAsync(String integrationConfigId) {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityMonitoringIntegrationConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integrationConfigId' is set
    if (integrationConfigId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integrationConfigId' when calling"
                  + " validateSecurityMonitoringIntegrationConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/configuration/integration_config/{integration_config_id}/validate"
            .replaceAll(
                "\\{" + "integration_config_id" + "\\}",
                apiClient.escapeString(integrationConfigId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.validateSecurityMonitoringIntegrationConfig",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Validate entity context sync credentials.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationCredentialsWithHttpInfo}.
   *
   * @param body The credentials to validate. (required)
   * @throws ApiException if fails to make API call
   */
  public void validateSecurityMonitoringIntegrationCredentials(
      SecurityMonitoringIntegrationCredentialsValidateRequest body) throws ApiException {
    validateSecurityMonitoringIntegrationCredentialsWithHttpInfo(body);
  }

  /**
   * Validate entity context sync credentials.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationCredentialsWithHttpInfoAsync}.
   *
   * @param body The credentials to validate. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> validateSecurityMonitoringIntegrationCredentialsAsync(
      SecurityMonitoringIntegrationCredentialsValidateRequest body) {
    return validateSecurityMonitoringIntegrationCredentialsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Validate a set of credentials against the external entity source before creating a sync
   * configuration. Returns a 200 status code if the credentials are valid.
   *
   * @param body The credentials to validate. (required)
   * @return ApiResponse&lt;Void&gt;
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
  public ApiResponse<Void> validateSecurityMonitoringIntegrationCredentialsWithHttpInfo(
      SecurityMonitoringIntegrationCredentialsValidateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityMonitoringIntegrationCredentials";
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
              + " validateSecurityMonitoringIntegrationCredentials");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config/validate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.validateSecurityMonitoringIntegrationCredentials",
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
   * Validate entity context sync credentials.
   *
   * <p>See {@link #validateSecurityMonitoringIntegrationCredentialsWithHttpInfo}.
   *
   * @param body The credentials to validate. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      validateSecurityMonitoringIntegrationCredentialsWithHttpInfoAsync(
          SecurityMonitoringIntegrationCredentialsValidateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityMonitoringIntegrationCredentials";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " validateSecurityMonitoringIntegrationCredentials"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/integration_config/validate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.validateSecurityMonitoringIntegrationCredentials",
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

  /**
   * Validate a detection rule.
   *
   * <p>See {@link #validateSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void validateSecurityMonitoringRule(SecurityMonitoringRuleValidatePayload body)
      throws ApiException {
    validateSecurityMonitoringRuleWithHttpInfo(body);
  }

  /**
   * Validate a detection rule.
   *
   * <p>See {@link #validateSecurityMonitoringRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> validateSecurityMonitoringRuleAsync(
      SecurityMonitoringRuleValidatePayload body) {
    return validateSecurityMonitoringRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Validate a detection rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> validateSecurityMonitoringRuleWithHttpInfo(
      SecurityMonitoringRuleValidatePayload body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling validateSecurityMonitoringRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/validation";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.validateSecurityMonitoringRule",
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
   * Validate a detection rule.
   *
   * <p>See {@link #validateSecurityMonitoringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> validateSecurityMonitoringRuleWithHttpInfoAsync(
      SecurityMonitoringRuleValidatePayload body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling validateSecurityMonitoringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/rules/validation";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.validateSecurityMonitoringRule",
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

  /**
   * Validate a suppression rule.
   *
   * <p>See {@link #validateSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void validateSecurityMonitoringSuppression(SecurityMonitoringSuppressionCreateRequest body)
      throws ApiException {
    validateSecurityMonitoringSuppressionWithHttpInfo(body);
  }

  /**
   * Validate a suppression rule.
   *
   * <p>See {@link #validateSecurityMonitoringSuppressionWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> validateSecurityMonitoringSuppressionAsync(
      SecurityMonitoringSuppressionCreateRequest body) {
    return validateSecurityMonitoringSuppressionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Validate a suppression rule.
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> validateSecurityMonitoringSuppressionWithHttpInfo(
      SecurityMonitoringSuppressionCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " validateSecurityMonitoringSuppression");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions/validation";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.SecurityMonitoringApi.validateSecurityMonitoringSuppression",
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
   * Validate a suppression rule.
   *
   * <p>See {@link #validateSecurityMonitoringSuppressionWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      validateSecurityMonitoringSuppressionWithHttpInfoAsync(
          SecurityMonitoringSuppressionCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " validateSecurityMonitoringSuppression"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/configuration/suppressions/validation";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.SecurityMonitoringApi.validateSecurityMonitoringSuppression",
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
}
