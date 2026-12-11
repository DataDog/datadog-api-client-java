package com.datadog.api.client.securityfindings.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.securityfindings.v2.model.AssigneeRequest;
import com.datadog.api.client.securityfindings.v2.model.AssigneeResponse;
import com.datadog.api.client.securityfindings.v2.model.AttachCaseRequest;
import com.datadog.api.client.securityfindings.v2.model.AttachJiraIssueRequest;
import com.datadog.api.client.securityfindings.v2.model.AttachLinearIssueRequest;
import com.datadog.api.client.securityfindings.v2.model.AttachServiceNowTicketRequest;
import com.datadog.api.client.securityfindings.v2.model.CreateCaseRequestArray;
import com.datadog.api.client.securityfindings.v2.model.CreateFindingNotificationRuleRequest;
import com.datadog.api.client.securityfindings.v2.model.CreateJiraIssueRequestArray;
import com.datadog.api.client.securityfindings.v2.model.CreateLinearIssueRequestArray;
import com.datadog.api.client.securityfindings.v2.model.CreateServiceNowTicketRequestArray;
import com.datadog.api.client.securityfindings.v2.model.DefaultInboxRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.DefaultInboxRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.DetachCaseRequest;
import com.datadog.api.client.securityfindings.v2.model.DueDateRuleCreateRequest;
import com.datadog.api.client.securityfindings.v2.model.DueDateRuleReorderRequest;
import com.datadog.api.client.securityfindings.v2.model.DueDateRuleReorderResponse;
import com.datadog.api.client.securityfindings.v2.model.DueDateRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.DueDateRuleUpdateRequest;
import com.datadog.api.client.securityfindings.v2.model.DueDateRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.Finding;
import com.datadog.api.client.securityfindings.v2.model.FindingCaseResponse;
import com.datadog.api.client.securityfindings.v2.model.FindingCaseResponseArray;
import com.datadog.api.client.securityfindings.v2.model.FindingEvaluation;
import com.datadog.api.client.securityfindings.v2.model.FindingNotificationPreviewResponse;
import com.datadog.api.client.securityfindings.v2.model.FindingNotificationRuleListResponse;
import com.datadog.api.client.securityfindings.v2.model.FindingNotificationRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.FindingStatus;
import com.datadog.api.client.securityfindings.v2.model.FindingVulnerabilityType;
import com.datadog.api.client.securityfindings.v2.model.GetFindingResponse;
import com.datadog.api.client.securityfindings.v2.model.InboxRuleCreateRequest;
import com.datadog.api.client.securityfindings.v2.model.InboxRuleReorderRequest;
import com.datadog.api.client.securityfindings.v2.model.InboxRuleReorderResponse;
import com.datadog.api.client.securityfindings.v2.model.InboxRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.InboxRuleUpdateRequest;
import com.datadog.api.client.securityfindings.v2.model.InboxRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.ListFindingsResponse;
import com.datadog.api.client.securityfindings.v2.model.ListSecurityFindingsResponse;
import com.datadog.api.client.securityfindings.v2.model.MuteFindingsRequest;
import com.datadog.api.client.securityfindings.v2.model.MuteFindingsResponse;
import com.datadog.api.client.securityfindings.v2.model.MuteRuleCreateRequest;
import com.datadog.api.client.securityfindings.v2.model.MuteRuleReorderRequest;
import com.datadog.api.client.securityfindings.v2.model.MuteRuleReorderResponse;
import com.datadog.api.client.securityfindings.v2.model.MuteRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.MuteRuleUpdateRequest;
import com.datadog.api.client.securityfindings.v2.model.MuteRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.PreviewFindingNotificationRuleRequest;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsData;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsSearchRequest;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsSearchRequestData;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsSearchRequestDataAttributes;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsSearchRequestPage;
import com.datadog.api.client.securityfindings.v2.model.SecurityFindingsSort;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRuleCreateRequest;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRuleReorderRequest;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRuleReorderResponse;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRuleUpdateRequest;
import com.datadog.api.client.securityfindings.v2.model.SeverityModifierRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.SeverityOverrideRequest;
import com.datadog.api.client.securityfindings.v2.model.SeverityOverrideResponse;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRuleCreateRequest;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRuleReorderRequest;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRuleReorderResponse;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRuleResponse;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRuleUpdateRequest;
import com.datadog.api.client.securityfindings.v2.model.TicketCreationRulesResponse;
import com.datadog.api.client.securityfindings.v2.model.UpdateFindingNotificationRuleRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityFindingsApi {
  private ApiClient apiClient;

  public SecurityFindingsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public SecurityFindingsApi(ApiClient apiClient) {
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
   * Attach security findings to a case.
   *
   * <p>See {@link #attachCaseWithHttpInfo}.
   *
   * @param caseId Unique identifier (UUID) or key (for example, <code>PROJ-123</code>) of the case
   *     to attach security findings to. (required)
   * @param body (required)
   * @return FindingCaseResponse
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponse attachCase(String caseId, AttachCaseRequest body) throws ApiException {
    return attachCaseWithHttpInfo(caseId, body).getData();
  }

  /**
   * Attach security findings to a case.
   *
   * <p>See {@link #attachCaseWithHttpInfoAsync}.
   *
   * @param caseId Unique identifier (UUID) or key (for example, <code>PROJ-123</code>) of the case
   *     to attach security findings to. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponse&gt;
   */
  public CompletableFuture<FindingCaseResponse> attachCaseAsync(
      String caseId, AttachCaseRequest body) {
    return attachCaseWithHttpInfoAsync(caseId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Attach security findings to a case. Identify the existing Case Management case with the <code>
   * case_id</code> path parameter, using the case <code>id</code> or <code>key</code> that <code>
   * SearchCases</code> or <code>CreateCases</code> returns. To open a new case for security
   * findings, use <code>CreateCases</code> instead. You can attach up to 100 security findings per
   * case. Security findings that are already attached to another case will be detached from their
   * previous case and attached to the specified case.
   *
   * @param caseId Unique identifier (UUID) or key (for example, <code>PROJ-123</code>) of the case
   *     to attach security findings to. (required)
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponse> attachCaseWithHttpInfo(
      String caseId, AttachCaseRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'caseId' is set
    if (caseId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'caseId' when calling attachCase");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling attachCase");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/cases/{case_id}"
            .replaceAll("\\{" + "case_id" + "\\}", apiClient.escapeString(caseId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.attachCase",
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a case.
   *
   * <p>See {@link #attachCaseWithHttpInfo}.
   *
   * @param caseId Unique identifier (UUID) or key (for example, <code>PROJ-123</code>) of the case
   *     to attach security findings to. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponse>> attachCaseWithHttpInfoAsync(
      String caseId, AttachCaseRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'caseId' is set
    if (caseId == null) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'caseId' when calling attachCase"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling attachCase"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/cases/{case_id}"
            .replaceAll("\\{" + "case_id" + "\\}", apiClient.escapeString(caseId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.attachCase",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a Jira issue.
   *
   * <p>See {@link #attachJiraIssueWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponse
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponse attachJiraIssue(AttachJiraIssueRequest body) throws ApiException {
    return attachJiraIssueWithHttpInfo(body).getData();
  }

  /**
   * Attach security findings to a Jira issue.
   *
   * <p>See {@link #attachJiraIssueWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponse&gt;
   */
  public CompletableFuture<FindingCaseResponse> attachJiraIssueAsync(AttachJiraIssueRequest body) {
    return attachJiraIssueWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Attach security findings to a Jira issue by providing the Jira issue URL. You can attach up to
   * 100 security findings per Jira issue. If the Jira issue is not linked to any case, this
   * operation will create a case for the security findings and link the Jira issue to the newly
   * created case. To configure the Jira integration, see <a
   * href="https://docs.datadoghq.com/security/ticketing_integrations/#bidirectional-ticket-syncing-with-jira">Bidirectional
   * ticket syncing with Jira</a>. Security findings that are already attached to another Jira issue
   * will be detached from their previous Jira issue and attached to the specified Jira issue.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponse> attachJiraIssueWithHttpInfo(AttachJiraIssueRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling attachJiraIssue");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/jira_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.attachJiraIssue",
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a Jira issue.
   *
   * <p>See {@link #attachJiraIssueWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponse>> attachJiraIssueWithHttpInfoAsync(
      AttachJiraIssueRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling attachJiraIssue"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/jira_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.attachJiraIssue",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a Linear issue.
   *
   * <p>See {@link #attachLinearIssueWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponse
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponse attachLinearIssue(AttachLinearIssueRequest body) throws ApiException {
    return attachLinearIssueWithHttpInfo(body).getData();
  }

  /**
   * Attach security findings to a Linear issue.
   *
   * <p>See {@link #attachLinearIssueWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponse&gt;
   */
  public CompletableFuture<FindingCaseResponse> attachLinearIssueAsync(
      AttachLinearIssueRequest body) {
    return attachLinearIssueWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Attach security findings to a Linear issue by providing the Linear issue URL. You can attach up
   * to 100 security findings per Linear issue. If the Linear issue is not linked to any case, this
   * operation will create a case for the security findings and link the Linear issue to the newly
   * created case. Security findings that are already attached to another Linear issue will be
   * detached from their previous Linear issue and attached to the specified Linear issue.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponse> attachLinearIssueWithHttpInfo(
      AttachLinearIssueRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling attachLinearIssue");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/linear_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.attachLinearIssue",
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a Linear issue.
   *
   * <p>See {@link #attachLinearIssueWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponse>> attachLinearIssueWithHttpInfoAsync(
      AttachLinearIssueRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling attachLinearIssue"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/linear_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.attachLinearIssue",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a ServiceNow ticket.
   *
   * <p>See {@link #attachServiceNowTicketWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponse
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponse attachServiceNowTicket(AttachServiceNowTicketRequest body)
      throws ApiException {
    return attachServiceNowTicketWithHttpInfo(body).getData();
  }

  /**
   * Attach security findings to a ServiceNow ticket.
   *
   * <p>See {@link #attachServiceNowTicketWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponse&gt;
   */
  public CompletableFuture<FindingCaseResponse> attachServiceNowTicketAsync(
      AttachServiceNowTicketRequest body) {
    return attachServiceNowTicketWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Attach security findings to a ServiceNow ticket by providing the ServiceNow ticket URL. You can
   * attach up to 100 security findings per ServiceNow ticket. If the ServiceNow ticket is not
   * linked to any case, this operation will create a case for the security findings and link the
   * ServiceNow ticket to the newly created case. Security findings that are already attached to
   * another ServiceNow ticket will be detached from their previous ServiceNow ticket and attached
   * to the specified ServiceNow ticket.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponse> attachServiceNowTicketWithHttpInfo(
      AttachServiceNowTicketRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling attachServiceNowTicket");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/servicenow_tickets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.attachServiceNowTicket",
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Attach security findings to a ServiceNow ticket.
   *
   * <p>See {@link #attachServiceNowTicketWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponse>>
      attachServiceNowTicketWithHttpInfoAsync(AttachServiceNowTicketRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling attachServiceNowTicket"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/servicenow_tickets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.attachServiceNowTicket",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponse>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponse>() {});
  }

  /**
   * Create cases for security findings.
   *
   * <p>See {@link #createCasesWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponseArray
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponseArray createCases(CreateCaseRequestArray body) throws ApiException {
    return createCasesWithHttpInfo(body).getData();
  }

  /**
   * Create cases for security findings.
   *
   * <p>See {@link #createCasesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponseArray&gt;
   */
  public CompletableFuture<FindingCaseResponseArray> createCasesAsync(CreateCaseRequestArray body) {
    return createCasesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create cases for security findings. To add security findings to a case that already exists, use
   * <code>AttachCase</code> instead. You can create up to 50 cases per request and associate up to
   * 100 security findings per case. Security findings that are already attached to another case
   * will be detached from their previous case and attached to the newly created case.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponseArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponseArray> createCasesWithHttpInfo(CreateCaseRequestArray body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling createCases");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/cases";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createCases",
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create cases for security findings.
   *
   * <p>See {@link #createCasesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponseArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponseArray>> createCasesWithHttpInfoAsync(
      CreateCaseRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling createCases"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/cases";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createCases",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create Jira issues for security findings.
   *
   * <p>See {@link #createJiraIssuesWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponseArray
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponseArray createJiraIssues(CreateJiraIssueRequestArray body)
      throws ApiException {
    return createJiraIssuesWithHttpInfo(body).getData();
  }

  /**
   * Create Jira issues for security findings.
   *
   * <p>See {@link #createJiraIssuesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponseArray&gt;
   */
  public CompletableFuture<FindingCaseResponseArray> createJiraIssuesAsync(
      CreateJiraIssueRequestArray body) {
    return createJiraIssuesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create Jira issues for security findings. This operation creates a case in Datadog and a Jira
   * issue linked to that case for bidirectional sync between Datadog and Jira. To configure the
   * Jira integration, see <a
   * href="https://docs.datadoghq.com/security/ticketing_integrations/#bidirectional-ticket-syncing-with-jira">Bidirectional
   * ticket syncing with Jira</a>. You can create up to 50 Jira issues per request and associate up
   * to 100 security findings per Jira issue. Security findings that are already attached to another
   * Jira issue will be detached from their previous Jira issue and attached to the newly created
   * Jira issue.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponseArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponseArray> createJiraIssuesWithHttpInfo(
      CreateJiraIssueRequestArray body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createJiraIssues");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/jira_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createJiraIssues",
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create Jira issues for security findings.
   *
   * <p>See {@link #createJiraIssuesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponseArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponseArray>> createJiraIssuesWithHttpInfoAsync(
      CreateJiraIssueRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createJiraIssues"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/jira_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createJiraIssues",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create Linear issues for security findings.
   *
   * <p>See {@link #createLinearIssuesWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponseArray
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponseArray createLinearIssues(CreateLinearIssueRequestArray body)
      throws ApiException {
    return createLinearIssuesWithHttpInfo(body).getData();
  }

  /**
   * Create Linear issues for security findings.
   *
   * <p>See {@link #createLinearIssuesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponseArray&gt;
   */
  public CompletableFuture<FindingCaseResponseArray> createLinearIssuesAsync(
      CreateLinearIssueRequestArray body) {
    return createLinearIssuesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create Linear issues for security findings. This operation creates a case in Datadog and a
   * Linear issue linked to that case for bidirectional sync between Datadog and Linear. You can
   * create up to 50 Linear issues per request and associate up to 100 security findings per Linear
   * issue. Security findings that are already attached to another Linear issue will be detached
   * from their previous Linear issue and attached to the newly created Linear issue.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponseArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponseArray> createLinearIssuesWithHttpInfo(
      CreateLinearIssueRequestArray body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createLinearIssues");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/linear_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createLinearIssues",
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create Linear issues for security findings.
   *
   * <p>See {@link #createLinearIssuesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponseArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponseArray>>
      createLinearIssuesWithHttpInfoAsync(CreateLinearIssueRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createLinearIssues"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/linear_issues";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createLinearIssues",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create a due date rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return DueDateRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRuleResponse createSecurityFindingsAutomationDueDateRule(
      DueDateRuleCreateRequest body) throws ApiException {
    return createSecurityFindingsAutomationDueDateRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a due date rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DueDateRuleResponse&gt;
   */
  public CompletableFuture<DueDateRuleResponse> createSecurityFindingsAutomationDueDateRuleAsync(
      DueDateRuleCreateRequest body) {
    return createSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a due date rule for the current organization. The rule sets a due date on every finding
   * that matches <code>rule.finding_types</code>, <code>rule.query</code>, and a severity listed in
   * <code>action.due_days_per_severity</code>. It applies immediately to new findings; Existing
   * findings can take up to two hours to update. Datadog adds the new rule to the end of the
   * evaluation order. To move it, use <code>ReorderSecurityFindingsAutomationDueDateRules</code>.
   * An organization can have at most 1,000 due date rules; creating more fails with a <code>422
   * </code> error.
   *
   * @param body (required)
   * @return ApiResponse&lt;DueDateRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the due date rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DueDateRuleResponse> createSecurityFindingsAutomationDueDateRuleWithHttpInfo(
      DueDateRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationDueDateRule";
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
              + " createSecurityFindingsAutomationDueDateRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsAutomationDueDateRule",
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Create a due date rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DueDateRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DueDateRuleResponse>>
      createSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(DueDateRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsAutomationDueDateRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsAutomationDueDateRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Create an inbox rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return InboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRuleResponse createSecurityFindingsAutomationInboxRule(InboxRuleCreateRequest body)
      throws ApiException {
    return createSecurityFindingsAutomationInboxRuleWithHttpInfo(body).getData();
  }

  /**
   * Create an inbox rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationInboxRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;InboxRuleResponse&gt;
   */
  public CompletableFuture<InboxRuleResponse> createSecurityFindingsAutomationInboxRuleAsync(
      InboxRuleCreateRequest body) {
    return createSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an inbox rule for the current organization. The rule adds every finding that matches
   * <code>rule.finding_types</code> and <code>rule.query</code> to the Security Inbox. It applies
   * immediately to new findings; existing findings can take up to two hours to update. Use inbox
   * rules to surface findings that the Datadog default inbox rules (<code>
   * ListSecurityFindingsAutomationDefaultInboxRules</code>) don't cover. Datadog adds the new rule
   * to the end of the evaluation order. To move it, use <code>
   * ReorderSecurityFindingsAutomationInboxRules</code>. An organization can have at most 1,000
   * inbox rules; creating more fails with a <code>422</code> error.
   *
   * @param body (required)
   * @return ApiResponse&lt;InboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<InboxRuleResponse> createSecurityFindingsAutomationInboxRuleWithHttpInfo(
      InboxRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationInboxRule";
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
              + " createSecurityFindingsAutomationInboxRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsAutomationInboxRule",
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Create an inbox rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;InboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<InboxRuleResponse>>
      createSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(InboxRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsAutomationInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsAutomationInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Create a mute rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return MuteRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRuleResponse createSecurityFindingsAutomationMuteRule(MuteRuleCreateRequest body)
      throws ApiException {
    return createSecurityFindingsAutomationMuteRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a mute rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationMuteRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MuteRuleResponse&gt;
   */
  public CompletableFuture<MuteRuleResponse> createSecurityFindingsAutomationMuteRuleAsync(
      MuteRuleCreateRequest body) {
    return createSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a mute rule for the current organization. The rule mutes every finding that matches
   * <code>rule.finding_types</code> and <code>rule.query</code>, with the reason in <code>
   * action.reason</code>, until <code>action.expire_at</code> if set. It applies immediately to new
   * findings; existing findings can take up to two hours to update. Use a rule to keep muting a
   * class of findings, including ones detected later. To mute or unmute specific findings by ID as
   * a one-time action, use <code>MuteSecurityFindings</code> instead. Mute rules don't change
   * manually muted findings. Datadog adds the new rule to the end of the evaluation order. To move
   * it, use <code>ReorderSecurityFindingsAutomationMuteRules</code>. An organization can have at
   * most 1,000 mute rules; creating more fails with a <code>422</code> error.
   *
   * @param body (required)
   * @return ApiResponse&lt;MuteRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the mute rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteRuleResponse> createSecurityFindingsAutomationMuteRuleWithHttpInfo(
      MuteRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationMuteRule";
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
              + " createSecurityFindingsAutomationMuteRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsAutomationMuteRule",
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Create a mute rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MuteRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteRuleResponse>>
      createSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(MuteRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsAutomationMuteRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsAutomationMuteRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Create a severity modifier rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SeverityModifierRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRuleResponse createSecurityFindingsAutomationSeverityModifierRule(
      SeverityModifierRuleCreateRequest body) throws ApiException {
    return createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a severity modifier rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SeverityModifierRuleResponse&gt;
   */
  public CompletableFuture<SeverityModifierRuleResponse>
      createSecurityFindingsAutomationSeverityModifierRuleAsync(
          SeverityModifierRuleCreateRequest body) {
    return createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a severity modifier rule for the current organization. The rule changes the severity of
   * every finding that matches <code>rule.finding_types</code> and <code>rule.query</code>. It
   * applies immediately to new findings; existing findings can take up to two hours to update. Use
   * a rule to continuously adjust the severity of a class of findings, such as all findings in a
   * development environment. To override the severity of specific findings by ID as a one-time
   * action, use <code>UpdateFindingsSeverity</code> instead. <code>UpdateFindingsSeverity</code>
   * can't override or clear a severity set by a rule. Datadog adds the new rule to the end of the
   * evaluation order. To move it, use <code>ReorderSecurityFindingsAutomationSeverityModifierRules
   * </code>. An organization can have at most 1,000 severity modifier rules; creating more fails
   * with a <code>422</code> error.
   *
   * @param body (required)
   * @return ApiResponse&lt;SeverityModifierRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the severity modifier rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityModifierRuleResponse>
      createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(
          SeverityModifierRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationSeverityModifierRule";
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
              + " createSecurityFindingsAutomationSeverityModifierRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsAutomationSeverityModifierRule",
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Create a severity modifier rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityModifierRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityModifierRuleResponse>>
      createSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(
          SeverityModifierRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsAutomationSeverityModifierRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsAutomationSeverityModifierRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Create a ticket creation rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return TicketCreationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRuleResponse createSecurityFindingsAutomationTicketCreationRule(
      TicketCreationRuleCreateRequest body) throws ApiException {
    return createSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a ticket creation rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TicketCreationRuleResponse&gt;
   */
  public CompletableFuture<TicketCreationRuleResponse>
      createSecurityFindingsAutomationTicketCreationRuleAsync(
          TicketCreationRuleCreateRequest body) {
    return createSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a ticket creation rule for the current organization. The rule automatically creates
   * tickets for new findings that match <code>rule.finding_types</code> and <code>rule.query</code>
   * , in the project set by <code>action.target</code> and <code>action.project_id</code>. It
   * doesn't create tickets for findings that existed before the rule. Use a rule to create tickets
   * for findings continuously as Datadog detects them. To create tickets for specific existing
   * findings, use <code>CreateJiraIssues</code> or <code>CreateCases</code> instead. Datadog adds
   * the new rule to the end of the evaluation order. To move it, use <code>
   * ReorderSecurityFindingsAutomationTicketCreationRules</code>. An organization can have at most
   * 1,000 ticket creation rules; creating more fails with a <code>422</code> error.
   *
   * @param body (required)
   * @return ApiResponse&lt;TicketCreationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the ticket creation rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TicketCreationRuleResponse>
      createSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(
          TicketCreationRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationTicketCreationRule";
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
              + " createSecurityFindingsAutomationTicketCreationRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsAutomationTicketCreationRule",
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Create a ticket creation rule.
   *
   * <p>See {@link #createSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TicketCreationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TicketCreationRuleResponse>>
      createSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(
          TicketCreationRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsAutomationTicketCreationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsAutomationTicketCreationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Create a findings notification rule.
   *
   * <p>See {@link #createSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingNotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationRuleResponse createSecurityFindingsNotificationRule(
      CreateFindingNotificationRuleRequest body) throws ApiException {
    return createSecurityFindingsNotificationRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a findings notification rule.
   *
   * <p>See {@link #createSecurityFindingsNotificationRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingNotificationRuleResponse&gt;
   */
  public CompletableFuture<FindingNotificationRuleResponse>
      createSecurityFindingsNotificationRuleAsync(CreateFindingNotificationRuleRequest body) {
    return createSecurityFindingsNotificationRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a notification rule for security findings and return the created rule. An organization
   * can have at most 1,000 findings notification rules; past that, the request returns 429. Rule
   * names must be unique in the organization (case-insensitive); a duplicate name returns 409.
   * Trial organizations can't use email address targets: the request returns 400.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingNotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Successfully created the notification rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingNotificationRuleResponse>
      createSecurityFindingsNotificationRuleWithHttpInfo(CreateFindingNotificationRuleRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsNotificationRule";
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
              + " createSecurityFindingsNotificationRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createSecurityFindingsNotificationRule",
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }

  /**
   * Create a findings notification rule.
   *
   * <p>See {@link #createSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingNotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingNotificationRuleResponse>>
      createSecurityFindingsNotificationRuleWithHttpInfoAsync(
          CreateFindingNotificationRuleRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityFindingsNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createSecurityFindingsNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }

  /**
   * Create ServiceNow tickets for security findings.
   *
   * <p>See {@link #createServiceNowTicketsWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingCaseResponseArray
   * @throws ApiException if fails to make API call
   */
  public FindingCaseResponseArray createServiceNowTickets(CreateServiceNowTicketRequestArray body)
      throws ApiException {
    return createServiceNowTicketsWithHttpInfo(body).getData();
  }

  /**
   * Create ServiceNow tickets for security findings.
   *
   * <p>See {@link #createServiceNowTicketsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingCaseResponseArray&gt;
   */
  public CompletableFuture<FindingCaseResponseArray> createServiceNowTicketsAsync(
      CreateServiceNowTicketRequestArray body) {
    return createServiceNowTicketsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create ServiceNow tickets for security findings. This operation creates a case in Datadog and a
   * ServiceNow ticket linked to that case for bidirectional sync between Datadog and ServiceNow.
   * You can create up to 50 ServiceNow tickets per request and associate up to 100 security
   * findings per ServiceNow ticket. Security findings that are already attached to another
   * ServiceNow ticket will be detached from their previous ServiceNow ticket and attached to the
   * newly created ServiceNow ticket.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingCaseResponseArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingCaseResponseArray> createServiceNowTicketsWithHttpInfo(
      CreateServiceNowTicketRequestArray body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createServiceNowTickets");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/servicenow_tickets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.createServiceNowTickets",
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Create ServiceNow tickets for security findings.
   *
   * <p>See {@link #createServiceNowTicketsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingCaseResponseArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingCaseResponseArray>>
      createServiceNowTicketsWithHttpInfoAsync(CreateServiceNowTicketRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createServiceNowTickets"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/servicenow_tickets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.createServiceNowTickets",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingCaseResponseArray>> result = new CompletableFuture<>();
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
        new GenericType<FindingCaseResponseArray>() {});
  }

  /**
   * Delete a due date rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsAutomationDueDateRule(UUID ruleId) throws ApiException {
    deleteSecurityFindingsAutomationDueDateRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete a due date rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsAutomationDueDateRuleAsync(UUID ruleId) {
    return deleteSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a due date rule by ID. Deleting the rule removes the due dates it set on findings,
   * unless another due date rule matches them. Existing findings can take up to two hours to
   * update. You can't restore a deleted rule. To stop a rule temporarily, update it with <code>
   * enabled: false</code> instead.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the due date rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsAutomationDueDateRuleWithHttpInfo(UUID ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " deleteSecurityFindingsAutomationDueDateRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationDueDateRule",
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
   * Delete a due date rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityFindingsAutomationDueDateRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationDueDateRule",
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
   * Delete an inbox rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsAutomationInboxRule(UUID ruleId) throws ApiException {
    deleteSecurityFindingsAutomationInboxRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete an inbox rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsAutomationInboxRuleAsync(UUID ruleId) {
    return deleteSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an inbox rule by ID. Datadog removes findings that the rule added from the Security
   * Inbox, unless another inbox rule matches them. Existing findings can take up to two hours to
   * update. You can't restore a deleted rule. To stop a rule temporarily, update it with <code>
   * enabled: false</code> instead.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsAutomationInboxRuleWithHttpInfo(UUID ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " deleteSecurityFindingsAutomationInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationInboxRule",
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
   * Delete an inbox rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityFindingsAutomationInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationInboxRule",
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
   * Delete a mute rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsAutomationMuteRule(UUID ruleId) throws ApiException {
    deleteSecurityFindingsAutomationMuteRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete a mute rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationMuteRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsAutomationMuteRuleAsync(UUID ruleId) {
    return deleteSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a mute rule by ID. Datadog unmutes findings that the rule muted, unless another mute
   * rule matches them. Manually muted findings stay muted. Existing findings can take up to two
   * hours to update. You can't restore a deleted rule. To stop a rule temporarily, update it with
   * <code>enabled: false</code> instead. Disabling a rule has the same effect on findings as
   * deleting it.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the mute rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsAutomationMuteRuleWithHttpInfo(UUID ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " deleteSecurityFindingsAutomationMuteRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationMuteRule",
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
   * Delete a mute rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityFindingsAutomationMuteRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationMuteRule",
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
   * Delete a severity modifier rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsAutomationSeverityModifierRule(UUID ruleId)
      throws ApiException {
    deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete a severity modifier rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsAutomationSeverityModifierRuleAsync(
      UUID ruleId) {
    return deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a severity modifier rule by ID. Unresolved findings whose severity the rule changed go
   * back to their Datadog severity, unless another severity modifier rule matches them. Resolved
   * findings keep the severity they had. Existing findings can take up to two hours to update. You
   * can't restore a deleted rule. To stop a rule temporarily, update it with <code>enabled: false
   * </code> instead.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the severity modifier rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(
      UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " deleteSecurityFindingsAutomationSeverityModifierRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationSeverityModifierRule",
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
   * Delete a severity modifier rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityFindingsAutomationSeverityModifierRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationSeverityModifierRule",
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
   * Delete a ticket creation rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsAutomationTicketCreationRule(UUID ruleId) throws ApiException {
    deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete a ticket creation rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsAutomationTicketCreationRuleAsync(
      UUID ruleId) {
    return deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a ticket creation rule by ID. Tickets that the rule already created stay attached to
   * their findings and aren't deleted. You can't restore a deleted rule. To stop a rule
   * temporarily, update it with <code>enabled: false</code> instead.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the ticket creation rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(
      UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " deleteSecurityFindingsAutomationTicketCreationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationTicketCreationRule",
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
   * Delete a ticket creation rule.
   *
   * <p>See {@link #deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityFindingsAutomationTicketCreationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsAutomationTicketCreationRule",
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
   * Delete a findings notification rule.
   *
   * <p>See {@link #deleteSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityFindingsNotificationRule(String notificationRuleId)
      throws ApiException {
    deleteSecurityFindingsNotificationRuleWithHttpInfo(notificationRuleId);
  }

  /**
   * Delete a findings notification rule.
   *
   * <p>See {@link #deleteSecurityFindingsNotificationRuleWithHttpInfoAsync}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityFindingsNotificationRuleAsync(
      String notificationRuleId) {
    return deleteSecurityFindingsNotificationRuleWithHttpInfoAsync(notificationRuleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a notification rule for security findings.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> Successfully deleted the notification rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteSecurityFindingsNotificationRuleWithHttpInfo(
      String notificationRuleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'notificationRuleId' when calling"
              + " deleteSecurityFindingsNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteSecurityFindingsNotificationRule",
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
   * Delete a findings notification rule.
   *
   * <p>See {@link #deleteSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityFindingsNotificationRuleWithHttpInfoAsync(String notificationRuleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'notificationRuleId' when calling"
                  + " deleteSecurityFindingsNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteSecurityFindingsNotificationRule",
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
   * Detach security findings from their case.
   *
   * <p>See {@link #detachCaseWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void detachCase(DetachCaseRequest body) throws ApiException {
    detachCaseWithHttpInfo(body);
  }

  /**
   * Detach security findings from their case.
   *
   * <p>See {@link #detachCaseWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> detachCaseAsync(DetachCaseRequest body) {
    return detachCaseWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Detach security findings from their case. This operation dissociates security findings from
   * their associated cases without deleting the cases themselves. List the security findings to
   * detach in <code>data.relationships.findings</code>. The API detaches each one from its current
   * case, so you don't need to pass a case ID. You can detach security findings from multiple
   * different cases in a single request, with a limit of 100 security findings per request.
   * Security findings that are not currently attached to any case will be ignored.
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
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> detachCaseWithHttpInfo(DetachCaseRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling detachCase");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/cases";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.detachCase",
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
   * Detach security findings from their case.
   *
   * <p>See {@link #detachCaseWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> detachCaseWithHttpInfoAsync(DetachCaseRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling detachCase"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/cases";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.detachCase",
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
   * Disable a default inbox rule.
   *
   * <p>See {@link #disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return DefaultInboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DefaultInboxRuleResponse disableSecurityFindingsAutomationDefaultInboxRule(String ruleId)
      throws ApiException {
    return disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Disable a default inbox rule.
   *
   * <p>See {@link #disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;DefaultInboxRuleResponse&gt;
   */
  public CompletableFuture<DefaultInboxRuleResponse>
      disableSecurityFindingsAutomationDefaultInboxRuleAsync(String ruleId) {
    return disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Disable a default inbox rule for the current organization. A disabled default rule stops adding
   * the findings that match its <code>rule</code> to the Security Inbox, and Datadog removes
   * findings it added from the inbox unless another inbox rule matches them. Disable a default rule
   * when it doesn't fit how your organization reviews findings. To add your own rules, use <code>
   * CreateSecurityFindingsAutomationInboxRule</code>. Only <code>enabled</code> changes. Existing
   * findings can take up to two hours to update. To turn it back on, use <code>
   * EnableSecurityFindingsAutomationDefaultInboxRule</code>.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return ApiResponse&lt;DefaultInboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully disabled the default inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DefaultInboxRuleResponse>
      disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(String ruleId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "disableSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " disableSecurityFindingsAutomationDefaultInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}/disable"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.disableSecurityFindingsAutomationDefaultInboxRule",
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /**
   * Disable a default inbox rule.
   *
   * <p>See {@link #disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DefaultInboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DefaultInboxRuleResponse>>
      disableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "disableSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " disableSecurityFindingsAutomationDefaultInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}/disable"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.disableSecurityFindingsAutomationDefaultInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /**
   * Enable a default inbox rule.
   *
   * <p>See {@link #enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return DefaultInboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DefaultInboxRuleResponse enableSecurityFindingsAutomationDefaultInboxRule(String ruleId)
      throws ApiException {
    return enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Enable a default inbox rule.
   *
   * <p>See {@link #enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;DefaultInboxRuleResponse&gt;
   */
  public CompletableFuture<DefaultInboxRuleResponse>
      enableSecurityFindingsAutomationDefaultInboxRuleAsync(String ruleId) {
    return enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Enable a default inbox rule for the current organization. An enabled default rule adds the
   * findings that match its <code>rule</code> to the Security Inbox. Default rules are enabled
   * unless the organization disabled them. Only <code>enabled</code> changes; the rule's <code>name
   * </code>, <code>rule</code>, and <code>action</code> stay managed by Datadog. Existing findings
   * can take up to two hours to update. To turn it off again, use <code>
   * DisableSecurityFindingsAutomationDefaultInboxRule</code>.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return ApiResponse&lt;DefaultInboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully enabled the default inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DefaultInboxRuleResponse>
      enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(String ruleId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "enableSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " enableSecurityFindingsAutomationDefaultInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}/enable"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.enableSecurityFindingsAutomationDefaultInboxRule",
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /**
   * Enable a default inbox rule.
   *
   * <p>See {@link #enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DefaultInboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DefaultInboxRuleResponse>>
      enableSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "enableSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " enableSecurityFindingsAutomationDefaultInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}/enable"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.enableSecurityFindingsAutomationDefaultInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /** Manage optional parameters to getFinding. */
  public static class GetFindingOptionalParameters {
    private Long snapshotTimestamp;

    /**
     * Set snapshotTimestamp.
     *
     * @param snapshotTimestamp Return the finding for a given snapshot of time (Unix ms).
     *     (optional)
     * @return GetFindingOptionalParameters
     */
    public GetFindingOptionalParameters snapshotTimestamp(Long snapshotTimestamp) {
      this.snapshotTimestamp = snapshotTimestamp;
      return this;
    }
  }

  /**
   * Get a finding.
   *
   * <p>See {@link #getFindingWithHttpInfo}.
   *
   * @param findingId The ID of the finding. (required)
   * @return GetFindingResponse
   * @throws ApiException if fails to make API call
   */
  public GetFindingResponse getFinding(String findingId) throws ApiException {
    return getFindingWithHttpInfo(findingId, new GetFindingOptionalParameters()).getData();
  }

  /**
   * Get a finding.
   *
   * <p>See {@link #getFindingWithHttpInfoAsync}.
   *
   * @param findingId The ID of the finding. (required)
   * @return CompletableFuture&lt;GetFindingResponse&gt;
   */
  public CompletableFuture<GetFindingResponse> getFindingAsync(String findingId) {
    return getFindingWithHttpInfoAsync(findingId, new GetFindingOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a finding.
   *
   * <p>See {@link #getFindingWithHttpInfo}.
   *
   * @param findingId The ID of the finding. (required)
   * @param parameters Optional parameters for the request.
   * @return GetFindingResponse
   * @throws ApiException if fails to make API call
   */
  public GetFindingResponse getFinding(String findingId, GetFindingOptionalParameters parameters)
      throws ApiException {
    return getFindingWithHttpInfo(findingId, parameters).getData();
  }

  /**
   * Get a finding.
   *
   * <p>See {@link #getFindingWithHttpInfoAsync}.
   *
   * @param findingId The ID of the finding. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetFindingResponse&gt;
   */
  public CompletableFuture<GetFindingResponse> getFindingAsync(
      String findingId, GetFindingOptionalParameters parameters) {
    return getFindingWithHttpInfoAsync(findingId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns a single finding with message and resource configuration.
   *
   * @param findingId The ID of the finding. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetFindingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found: The requested finding cannot be found. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests: The rate limit set by the API has been exceeded. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetFindingResponse> getFindingWithHttpInfo(
      String findingId, GetFindingOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getFinding";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'findingId' is set
    if (findingId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'findingId' when calling getFinding");
    }
    Long snapshotTimestamp = parameters.snapshotTimestamp;
    // create path and map variables
    String localVarPath =
        "/api/v2/posture_management/findings/{finding_id}"
            .replaceAll("\\{" + "finding_id" + "\\}", apiClient.escapeString(findingId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "snapshot_timestamp", snapshotTimestamp));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getFinding",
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
        new GenericType<GetFindingResponse>() {});
  }

  /**
   * Get a finding.
   *
   * <p>See {@link #getFindingWithHttpInfo}.
   *
   * @param findingId The ID of the finding. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetFindingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetFindingResponse>> getFindingWithHttpInfoAsync(
      String findingId, GetFindingOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getFinding";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GetFindingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'findingId' is set
    if (findingId == null) {
      CompletableFuture<ApiResponse<GetFindingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'findingId' when calling getFinding"));
      return result;
    }
    Long snapshotTimestamp = parameters.snapshotTimestamp;
    // create path and map variables
    String localVarPath =
        "/api/v2/posture_management/findings/{finding_id}"
            .replaceAll("\\{" + "finding_id" + "\\}", apiClient.escapeString(findingId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "snapshot_timestamp", snapshotTimestamp));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getFinding",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetFindingResponse>> result = new CompletableFuture<>();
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
        new GenericType<GetFindingResponse>() {});
  }

  /**
   * Get a default inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return DefaultInboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DefaultInboxRuleResponse getSecurityFindingsAutomationDefaultInboxRule(String ruleId)
      throws ApiException {
    return getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a default inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;DefaultInboxRuleResponse&gt;
   */
  public CompletableFuture<DefaultInboxRuleResponse>
      getSecurityFindingsAutomationDefaultInboxRuleAsync(String ruleId) {
    return getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a default inbox rule by ID. Datadog manages default inbox rules. Their name,
   * rule, and action are read-only, and each organization can change only whether they are enabled.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return ApiResponse&lt;DefaultInboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the default inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DefaultInboxRuleResponse>
      getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo(String ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationDefaultInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationDefaultInboxRule",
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /**
   * Get a default inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the default inbox rule. Known default rule IDs include: <code>
   *     identity_risk_default_rule</code>, <code>secret_default_rule</code>, <code>
   *     library_vulnerability_default_rule</code>, <code>attack_path_default_rule</code>, <code>
   *     host_and_container_vulnerability_default_rule</code>, <code>
   *     runtime_code_vulnerability_default_rule</code>, <code>iac_misconfiguration_default_rule
   *     </code>, and <code>misconfiguration_default_rule</code>. Datadog can add new default rules
   *     over time. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DefaultInboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DefaultInboxRuleResponse>>
      getSecurityFindingsAutomationDefaultInboxRuleWithHttpInfoAsync(String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationDefaultInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationDefaultInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/default_inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationDefaultInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DefaultInboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DefaultInboxRuleResponse>() {});
  }

  /**
   * Get a due date rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return DueDateRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRuleResponse getSecurityFindingsAutomationDueDateRule(UUID ruleId)
      throws ApiException {
    return getSecurityFindingsAutomationDueDateRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a due date rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return CompletableFuture&lt;DueDateRuleResponse&gt;
   */
  public CompletableFuture<DueDateRuleResponse> getSecurityFindingsAutomationDueDateRuleAsync(
      UUID ruleId) {
    return getSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a due date rule by ID.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return ApiResponse&lt;DueDateRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the due date rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DueDateRuleResponse> getSecurityFindingsAutomationDueDateRuleWithHttpInfo(
      UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationDueDateRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationDueDateRule",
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Get a due date rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DueDateRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DueDateRuleResponse>>
      getSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationDueDateRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationDueDateRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Get an inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return InboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRuleResponse getSecurityFindingsAutomationInboxRule(UUID ruleId) throws ApiException {
    return getSecurityFindingsAutomationInboxRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get an inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return CompletableFuture&lt;InboxRuleResponse&gt;
   */
  public CompletableFuture<InboxRuleResponse> getSecurityFindingsAutomationInboxRuleAsync(
      UUID ruleId) {
    return getSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of an inbox rule by ID.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return ApiResponse&lt;InboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<InboxRuleResponse> getSecurityFindingsAutomationInboxRuleWithHttpInfo(
      UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationInboxRule",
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Get an inbox rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;InboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<InboxRuleResponse>>
      getSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Get a mute rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return MuteRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRuleResponse getSecurityFindingsAutomationMuteRule(UUID ruleId) throws ApiException {
    return getSecurityFindingsAutomationMuteRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a mute rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationMuteRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return CompletableFuture&lt;MuteRuleResponse&gt;
   */
  public CompletableFuture<MuteRuleResponse> getSecurityFindingsAutomationMuteRuleAsync(
      UUID ruleId) {
    return getSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a mute rule by ID.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return ApiResponse&lt;MuteRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the mute rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteRuleResponse> getSecurityFindingsAutomationMuteRuleWithHttpInfo(
      UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationMuteRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationMuteRule",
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Get a mute rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MuteRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteRuleResponse>>
      getSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationMuteRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationMuteRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Get a severity modifier rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return SeverityModifierRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRuleResponse getSecurityFindingsAutomationSeverityModifierRule(UUID ruleId)
      throws ApiException {
    return getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a severity modifier rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return CompletableFuture&lt;SeverityModifierRuleResponse&gt;
   */
  public CompletableFuture<SeverityModifierRuleResponse>
      getSecurityFindingsAutomationSeverityModifierRuleAsync(UUID ruleId) {
    return getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a severity modifier rule by ID.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return ApiResponse&lt;SeverityModifierRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the severity modifier rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityModifierRuleResponse>
      getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(UUID ruleId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationSeverityModifierRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationSeverityModifierRule",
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Get a severity modifier rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityModifierRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityModifierRuleResponse>>
      getSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationSeverityModifierRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationSeverityModifierRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Get a ticket creation rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return TicketCreationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRuleResponse getSecurityFindingsAutomationTicketCreationRule(UUID ruleId)
      throws ApiException {
    return getSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a ticket creation rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return CompletableFuture&lt;TicketCreationRuleResponse&gt;
   */
  public CompletableFuture<TicketCreationRuleResponse>
      getSecurityFindingsAutomationTicketCreationRuleAsync(UUID ruleId) {
    return getSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a ticket creation rule by ID.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return ApiResponse&lt;TicketCreationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the ticket creation rule </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TicketCreationRuleResponse>
      getSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(UUID ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " getSecurityFindingsAutomationTicketCreationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsAutomationTicketCreationRule",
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Get a ticket creation rule.
   *
   * <p>See {@link #getSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TicketCreationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TicketCreationRuleResponse>>
      getSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(UUID ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityFindingsAutomationTicketCreationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsAutomationTicketCreationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Get a findings notification rule.
   *
   * <p>See {@link #getSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return FindingNotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationRuleResponse getSecurityFindingsNotificationRule(
      String notificationRuleId) throws ApiException {
    return getSecurityFindingsNotificationRuleWithHttpInfo(notificationRuleId).getData();
  }

  /**
   * Get a findings notification rule.
   *
   * <p>See {@link #getSecurityFindingsNotificationRuleWithHttpInfoAsync}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return CompletableFuture&lt;FindingNotificationRuleResponse&gt;
   */
  public CompletableFuture<FindingNotificationRuleResponse>
      getSecurityFindingsNotificationRuleAsync(String notificationRuleId) {
    return getSecurityFindingsNotificationRuleWithHttpInfoAsync(notificationRuleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a notification rule for security findings.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return ApiResponse&lt;FindingNotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the notification rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingNotificationRuleResponse>
      getSecurityFindingsNotificationRuleWithHttpInfo(String notificationRuleId)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'notificationRuleId' when calling"
              + " getSecurityFindingsNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSecurityFindingsNotificationRule",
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }

  /**
   * Get a findings notification rule.
   *
   * <p>See {@link #getSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingNotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingNotificationRuleResponse>>
      getSecurityFindingsNotificationRuleWithHttpInfoAsync(String notificationRuleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'notificationRuleId' when calling"
                  + " getSecurityFindingsNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSecurityFindingsNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }

  /** Manage optional parameters to listFindings. */
  public static class ListFindingsOptionalParameters {
    private Long pageLimit;
    private Long snapshotTimestamp;
    private String pageCursor;
    private String filterTags;
    private String filterEvaluationChangedAt;
    private Boolean filterMuted;
    private String filterRuleId;
    private String filterRuleName;
    private String filterResourceType;
    private String filterResourceId;
    private String filterDiscoveryTimestamp;
    private FindingEvaluation filterEvaluation;
    private FindingStatus filterStatus;
    private List<FindingVulnerabilityType> filterVulnerabilityType;
    private Boolean detailedFindings;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Limit the number of findings returned. Must be &lt;= 1000. (optional,
     *     default to 100)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set snapshotTimestamp.
     *
     * @param snapshotTimestamp Return findings for a given snapshot of time (Unix ms). (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters snapshotTimestamp(Long snapshotTimestamp) {
      this.snapshotTimestamp = snapshotTimestamp;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Return the next page of findings pointed to by the cursor. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Return findings that have these associated tags (repeatable). (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterEvaluationChangedAt.
     *
     * @param filterEvaluationChangedAt Return findings that have changed from pass to fail or vice
     *     versa on a specified date (Unix ms) or date range (using comparison operators).
     *     (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterEvaluationChangedAt(
        String filterEvaluationChangedAt) {
      this.filterEvaluationChangedAt = filterEvaluationChangedAt;
      return this;
    }

    /**
     * Set filterMuted.
     *
     * @param filterMuted Set to <code>true</code> to return findings that are muted. Set to <code>
     *     false</code> to return unmuted findings. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterMuted(Boolean filterMuted) {
      this.filterMuted = filterMuted;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Return findings for the specified rule ID. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleName.
     *
     * @param filterRuleName Return findings for the specified rule. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterRuleName(String filterRuleName) {
      this.filterRuleName = filterRuleName;
      return this;
    }

    /**
     * Set filterResourceType.
     *
     * @param filterResourceType Return only findings for the specified resource type. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterResourceType(String filterResourceType) {
      this.filterResourceType = filterResourceType;
      return this;
    }

    /**
     * Set filterResourceId.
     *
     * @param filterResourceId Return only findings for the specified resource id. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterResourceId(String filterResourceId) {
      this.filterResourceId = filterResourceId;
      return this;
    }

    /**
     * Set filterDiscoveryTimestamp.
     *
     * @param filterDiscoveryTimestamp Return findings that were found on a specified date (Unix ms)
     *     or date range (using comparison operators). (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterDiscoveryTimestamp(
        String filterDiscoveryTimestamp) {
      this.filterDiscoveryTimestamp = filterDiscoveryTimestamp;
      return this;
    }

    /**
     * Set filterEvaluation.
     *
     * @param filterEvaluation Return only <code>pass</code> or <code>fail</code> findings.
     *     (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterEvaluation(FindingEvaluation filterEvaluation) {
      this.filterEvaluation = filterEvaluation;
      return this;
    }

    /**
     * Set filterStatus.
     *
     * @param filterStatus Return only findings with the specified status. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterStatus(FindingStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterVulnerabilityType.
     *
     * @param filterVulnerabilityType Return findings that match the selected vulnerability types
     *     (repeatable). (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters filterVulnerabilityType(
        List<FindingVulnerabilityType> filterVulnerabilityType) {
      this.filterVulnerabilityType = filterVulnerabilityType;
      return this;
    }

    /**
     * Set detailedFindings.
     *
     * @param detailedFindings Return additional fields for some findings. (optional)
     * @return ListFindingsOptionalParameters
     */
    public ListFindingsOptionalParameters detailedFindings(Boolean detailedFindings) {
      this.detailedFindings = detailedFindings;
      return this;
    }
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfo}.
   *
   * @return ListFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public ListFindingsResponse listFindings() throws ApiException {
    return listFindingsWithHttpInfo(new ListFindingsOptionalParameters()).getData();
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListFindingsResponse&gt;
   */
  public CompletableFuture<ListFindingsResponse> listFindingsAsync() {
    return listFindingsWithHttpInfoAsync(new ListFindingsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public ListFindingsResponse listFindings(ListFindingsOptionalParameters parameters)
      throws ApiException {
    return listFindingsWithHttpInfo(parameters).getData();
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListFindingsResponse&gt;
   */
  public CompletableFuture<ListFindingsResponse> listFindingsAsync(
      ListFindingsOptionalParameters parameters) {
    return listFindingsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;Finding&gt;
   */
  public PaginationIterable<Finding> listFindingsWithPagination() {
    ListFindingsOptionalParameters parameters = new ListFindingsOptionalParameters();
    return listFindingsWithPagination(parameters);
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfo}.
   *
   * @return ListFindingsResponse
   */
  public PaginationIterable<Finding> listFindingsWithPagination(
      ListFindingsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getCursor";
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
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listFindings",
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
   * Get a list of findings. These include both misconfigurations and identity risks.
   *
   * <p><strong>Note</strong>: To filter and return only identity risks, add the following query
   * parameter: <code>?filter[tags]=dd_rule_type:ciem</code>
   *
   * <h3>Filtering</h3>
   *
   * <p>Filters can be applied by appending query parameters to the URL.
   *
   * <ul>
   *   <li>Using a single filter: <code>?filter[attribute_key]=attribute_value</code>
   *   <li>Chaining filters: <code>
   *       ?filter[attribute_key]=attribute_value&amp;filter[attribute_key]=attribute_value...
   *       </code>
   *   <li>Filtering on tags: <code>
   *       ?filter[tags]=tag_key:tag_value&amp;filter[tags]=tag_key_2:tag_value_2</code>
   * </ul>
   *
   * <p>Here, <code>attribute_key</code> can be any of the filter keys described further below.
   *
   * <p>Query parameters of type <code>integer</code> support comparison operators (<code>&gt;
   * </code>, <code>&gt;=</code>, <code>&lt;</code>, <code>&lt;=</code>). This is particularly
   * useful when filtering by <code>evaluation_changed_at</code> or <code>
   * resource_discovery_timestamp</code>. For example: <code>
   * ?filter[evaluation_changed_at]=&gt;20123123121</code>.
   *
   * <p>You can also use the negation operator on strings. For example, use <code>
   * filter[resource_type]=-aws*</code> to filter for any non-AWS resources.
   *
   * <p>The operator must come after the equal sign. For example, to filter with the <code>&gt;=
   * </code> operator, add the operator after the equal sign: <code>
   * filter[evaluation_changed_at]=&gt;=1678809373257</code>.
   *
   * <p>Query parameters must be only among the documented ones and with values of correct types.
   * Duplicated query parameters (e.g. <code>filter[status]=low&amp;filter[status]=info</code>) are
   * not allowed.
   *
   * <h3>Additional extension fields</h3>
   *
   * <p>Additional extension fields are available for some findings.
   *
   * <p>The data is available when you include the query parameter <code>?detailed_findings=true
   * </code> in the request.
   *
   * <p>The following fields are available for findings: - <code>external_id</code>: The resource
   * external ID related to the finding. - <code>description</code>: The description and remediation
   * steps for the finding. - <code>datadog_link</code>: The Datadog relative link for the finding.
   * - <code>ip_addresses</code>: The list of private IP addresses for the resource related to the
   * finding.
   *
   * <h3>Response</h3>
   *
   * <p>The response includes an array of finding objects, pagination metadata, and a count of items
   * that match the query.
   *
   * <p>Each finding object contains the following:
   *
   * <ul>
   *   <li>The finding ID that can be used in a <code>GetFinding</code> request to retrieve the full
   *       finding details.
   *   <li>Core attributes, including status, evaluation, high-level resource details, muted state,
   *       and rule details.
   *   <li><code>evaluation_changed_at</code> and <code>resource_discovery_date</code> time stamps.
   *   <li>An array of associated tags.
   * </ul>
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListFindingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found: The requested finding cannot be found. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests: The rate limit set by the API has been exceeded. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ListFindingsResponse> listFindingsWithHttpInfo(
      ListFindingsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listFindings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long snapshotTimestamp = parameters.snapshotTimestamp;
    String pageCursor = parameters.pageCursor;
    String filterTags = parameters.filterTags;
    String filterEvaluationChangedAt = parameters.filterEvaluationChangedAt;
    Boolean filterMuted = parameters.filterMuted;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterResourceType = parameters.filterResourceType;
    String filterResourceId = parameters.filterResourceId;
    String filterDiscoveryTimestamp = parameters.filterDiscoveryTimestamp;
    FindingEvaluation filterEvaluation = parameters.filterEvaluation;
    FindingStatus filterStatus = parameters.filterStatus;
    List<FindingVulnerabilityType> filterVulnerabilityType = parameters.filterVulnerabilityType;
    Boolean detailedFindings = parameters.detailedFindings;
    // create path and map variables
    String localVarPath = "/api/v2/posture_management/findings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "snapshot_timestamp", snapshotTimestamp));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[evaluation_changed_at]", filterEvaluationChangedAt));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[muted]", filterMuted));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[resource_type]", filterResourceType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[@resource_id]", filterResourceId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[discovery_timestamp]", filterDiscoveryTimestamp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[evaluation]", filterEvaluation));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[vulnerability_type]", filterVulnerabilityType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "detailed_findings", detailedFindings));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listFindings",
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
        new GenericType<ListFindingsResponse>() {});
  }

  /**
   * List findings.
   *
   * <p>See {@link #listFindingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListFindingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListFindingsResponse>> listFindingsWithHttpInfoAsync(
      ListFindingsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listFindings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ListFindingsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long snapshotTimestamp = parameters.snapshotTimestamp;
    String pageCursor = parameters.pageCursor;
    String filterTags = parameters.filterTags;
    String filterEvaluationChangedAt = parameters.filterEvaluationChangedAt;
    Boolean filterMuted = parameters.filterMuted;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterResourceType = parameters.filterResourceType;
    String filterResourceId = parameters.filterResourceId;
    String filterDiscoveryTimestamp = parameters.filterDiscoveryTimestamp;
    FindingEvaluation filterEvaluation = parameters.filterEvaluation;
    FindingStatus filterStatus = parameters.filterStatus;
    List<FindingVulnerabilityType> filterVulnerabilityType = parameters.filterVulnerabilityType;
    Boolean detailedFindings = parameters.detailedFindings;
    // create path and map variables
    String localVarPath = "/api/v2/posture_management/findings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "snapshot_timestamp", snapshotTimestamp));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[evaluation_changed_at]", filterEvaluationChangedAt));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[muted]", filterMuted));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[resource_type]", filterResourceType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[@resource_id]", filterResourceId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[discovery_timestamp]", filterDiscoveryTimestamp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[evaluation]", filterEvaluation));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[vulnerability_type]", filterVulnerabilityType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "detailed_findings", detailedFindings));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listFindings",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListFindingsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListFindingsResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindings. */
  public static class ListSecurityFindingsOptionalParameters {
    private String filterQuery;
    private String pageCursor;
    private Long pageLimit;
    private SecurityFindingsSort sort;

    /**
     * Set filterQuery.
     *
     * @param filterQuery The search query following log search syntax. (optional, default to "*")
     * @return ListSecurityFindingsOptionalParameters
     */
    public ListSecurityFindingsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Get the next page of results with a cursor provided in the previous query.
     *     (optional)
     * @return ListSecurityFindingsOptionalParameters
     */
    public ListSecurityFindingsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit The maximum number of findings in the response. (optional, default to 10)
     * @return ListSecurityFindingsOptionalParameters
     */
    public ListSecurityFindingsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sorts by @detection_changed_at. (optional, default to "-@detection_changed_at")
     * @return ListSecurityFindingsOptionalParameters
     */
    public ListSecurityFindingsOptionalParameters sort(SecurityFindingsSort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfo}.
   *
   * @return ListSecurityFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public ListSecurityFindingsResponse listSecurityFindings() throws ApiException {
    return listSecurityFindingsWithHttpInfo(new ListSecurityFindingsOptionalParameters()).getData();
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListSecurityFindingsResponse&gt;
   */
  public CompletableFuture<ListSecurityFindingsResponse> listSecurityFindingsAsync() {
    return listSecurityFindingsWithHttpInfoAsync(new ListSecurityFindingsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListSecurityFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public ListSecurityFindingsResponse listSecurityFindings(
      ListSecurityFindingsOptionalParameters parameters) throws ApiException {
    return listSecurityFindingsWithHttpInfo(parameters).getData();
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListSecurityFindingsResponse&gt;
   */
  public CompletableFuture<ListSecurityFindingsResponse> listSecurityFindingsAsync(
      ListSecurityFindingsOptionalParameters parameters) {
    return listSecurityFindingsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;SecurityFindingsData&gt;
   */
  public PaginationIterable<SecurityFindingsData> listSecurityFindingsWithPagination() {
    ListSecurityFindingsOptionalParameters parameters =
        new ListSecurityFindingsOptionalParameters();
    return listSecurityFindingsWithPagination(parameters);
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfo}.
   *
   * @return ListSecurityFindingsResponse
   */
  public PaginationIterable<SecurityFindingsData> listSecurityFindingsWithPagination(
      ListSecurityFindingsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageLimit == null) {
      limit = 10l;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listSecurityFindings",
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
   * Get a list of security findings that match a search query. <a
   * href="https://docs.datadoghq.com/security/guide/findings-schema/">See the schema for security
   * findings</a>.
   *
   * <p>This endpoint takes the query, sort, and pagination as URL query parameters. <code>
   * SearchSecurityFindings</code> (<code>POST /api/v2/security/findings/search</code>) accepts the
   * same parameters in a JSON request body and returns the same results, so pick by how you want to
   * send them. Use this endpoint when the query fits easily in a URL. To send the query in a JSON
   * body without URL encoding, use <code>SearchSecurityFindings</code> instead. A <code>
   * meta.page.after</code> cursor from either endpoint works on the other.
   *
   * <p>Use this endpoint rather than <code>ListFindings</code> (<code>
   * GET /api/v2/posture_management/findings</code>), which uses the legacy security findings data
   * model and is planned for deprecation.
   *
   * <h3>Query Syntax</h3>
   *
   * <p>This endpoint uses the logs query syntax. Findings attributes (living in the
   * attributes.attributes. namespace) are prefixed by @ when queried. Tags are queried without a
   * prefix.
   *
   * <p>Example: <code>@severity:(critical OR high) @status:open team:platform</code>
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListSecurityFindingsResponse&gt;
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
  public ApiResponse<ListSecurityFindingsResponse> listSecurityFindingsWithHttpInfo(
      ListSecurityFindingsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String pageCursor = parameters.pageCursor;
    Long pageLimit = parameters.pageLimit;
    SecurityFindingsSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindings",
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
        new GenericType<ListSecurityFindingsResponse>() {});
  }

  /**
   * List security findings.
   *
   * <p>See {@link #listSecurityFindingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListSecurityFindingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListSecurityFindingsResponse>>
      listSecurityFindingsWithHttpInfoAsync(ListSecurityFindingsOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String pageCursor = parameters.pageCursor;
    Long pageLimit = parameters.pageLimit;
    SecurityFindingsSort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindings",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListSecurityFindingsResponse>> result =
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
        new GenericType<ListSecurityFindingsResponse>() {});
  }

  /**
   * Get all default inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfo}.
   *
   * @return DefaultInboxRulesResponse
   * @throws ApiException if fails to make API call
   */
  public DefaultInboxRulesResponse listSecurityFindingsAutomationDefaultInboxRules()
      throws ApiException {
    return listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfo().getData();
  }

  /**
   * Get all default inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;DefaultInboxRulesResponse&gt;
   */
  public CompletableFuture<DefaultInboxRulesResponse>
      listSecurityFindingsAutomationDefaultInboxRulesAsync() {
    return listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all default inbox rules for the current organization. Datadog manages default inbox rules.
   * Their name, rule, and action are read-only, and each organization can change only whether they
   * are enabled.
   *
   * @return ApiResponse&lt;DefaultInboxRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of default inbox rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DefaultInboxRulesResponse>
      listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationDefaultInboxRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/default_inbox_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationDefaultInboxRules",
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
        new GenericType<DefaultInboxRulesResponse>() {});
  }

  /**
   * Get all default inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;DefaultInboxRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DefaultInboxRulesResponse>>
      listSecurityFindingsAutomationDefaultInboxRulesWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationDefaultInboxRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DefaultInboxRulesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/default_inbox_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationDefaultInboxRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DefaultInboxRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<DefaultInboxRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsAutomationDueDateRules. */
  public static class ListSecurityFindingsAutomationDueDateRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page. Maximum is 1,000. (optional, default to 1000)
     * @return ListSecurityFindingsAutomationDueDateRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationDueDateRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsAutomationDueDateRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationDueDateRulesOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all due date rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDueDateRulesWithHttpInfo}.
   *
   * @return DueDateRulesResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRulesResponse listSecurityFindingsAutomationDueDateRules() throws ApiException {
    return listSecurityFindingsAutomationDueDateRulesWithHttpInfo(
            new ListSecurityFindingsAutomationDueDateRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all due date rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;DueDateRulesResponse&gt;
   */
  public CompletableFuture<DueDateRulesResponse> listSecurityFindingsAutomationDueDateRulesAsync() {
    return listSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync(
            new ListSecurityFindingsAutomationDueDateRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all due date rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDueDateRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return DueDateRulesResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRulesResponse listSecurityFindingsAutomationDueDateRules(
      ListSecurityFindingsAutomationDueDateRulesOptionalParameters parameters) throws ApiException {
    return listSecurityFindingsAutomationDueDateRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all due date rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;DueDateRulesResponse&gt;
   */
  public CompletableFuture<DueDateRulesResponse> listSecurityFindingsAutomationDueDateRulesAsync(
      ListSecurityFindingsAutomationDueDateRulesOptionalParameters parameters) {
    return listSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all due date rules for the current organization. A due date rule sets a remediation due
   * date on the findings that match its <code>rule</code>: a number of days per severity, counted
   * from <code>action.due_from</code> (when the finding was first seen, or when a fix became
   * available). The response lists rules in evaluation order: Datadog checks each finding against
   * the due date rules in this order and applies the first one that matches. A rule only matches
   * findings whose severity is listed in its <code>action.due_days_per_severity</code>. To change
   * the order, use <code>ReorderSecurityFindingsAutomationDueDateRules</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;DueDateRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of due date rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DueDateRulesResponse> listSecurityFindingsAutomationDueDateRulesWithHttpInfo(
      ListSecurityFindingsAutomationDueDateRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationDueDateRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationDueDateRules",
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
        new GenericType<DueDateRulesResponse>() {});
  }

  /**
   * Get all due date rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationDueDateRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;DueDateRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DueDateRulesResponse>>
      listSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync(
          ListSecurityFindingsAutomationDueDateRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationDueDateRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DueDateRulesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationDueDateRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DueDateRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<DueDateRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsAutomationInboxRules. */
  public static class ListSecurityFindingsAutomationInboxRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page. Maximum is 1,000. (optional, default to 1000)
     * @return ListSecurityFindingsAutomationInboxRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationInboxRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsAutomationInboxRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationInboxRulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationInboxRulesWithHttpInfo}.
   *
   * @return InboxRulesResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRulesResponse listSecurityFindingsAutomationInboxRules() throws ApiException {
    return listSecurityFindingsAutomationInboxRulesWithHttpInfo(
            new ListSecurityFindingsAutomationInboxRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationInboxRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;InboxRulesResponse&gt;
   */
  public CompletableFuture<InboxRulesResponse> listSecurityFindingsAutomationInboxRulesAsync() {
    return listSecurityFindingsAutomationInboxRulesWithHttpInfoAsync(
            new ListSecurityFindingsAutomationInboxRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationInboxRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return InboxRulesResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRulesResponse listSecurityFindingsAutomationInboxRules(
      ListSecurityFindingsAutomationInboxRulesOptionalParameters parameters) throws ApiException {
    return listSecurityFindingsAutomationInboxRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationInboxRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;InboxRulesResponse&gt;
   */
  public CompletableFuture<InboxRulesResponse> listSecurityFindingsAutomationInboxRulesAsync(
      ListSecurityFindingsAutomationInboxRulesOptionalParameters parameters) {
    return listSecurityFindingsAutomationInboxRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all inbox rules for the current organization. An inbox rule adds the findings that match
   * its <code>rule</code> to the Security Inbox. This list doesn't include the default inbox rules
   * that Datadog manages. To get those, use <code>ListSecurityFindingsAutomationDefaultInboxRules
   * </code>. The response lists rules in evaluation order: Datadog checks each finding against the
   * inbox rules in this order and applies the first one that matches. Datadog checks the default
   * inbox rules before these rules. To change the order, use <code>
   * ReorderSecurityFindingsAutomationInboxRules</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;InboxRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of inbox rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<InboxRulesResponse> listSecurityFindingsAutomationInboxRulesWithHttpInfo(
      ListSecurityFindingsAutomationInboxRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationInboxRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationInboxRules",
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
        new GenericType<InboxRulesResponse>() {});
  }

  /**
   * Get all inbox rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationInboxRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;InboxRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<InboxRulesResponse>>
      listSecurityFindingsAutomationInboxRulesWithHttpInfoAsync(
          ListSecurityFindingsAutomationInboxRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationInboxRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<InboxRulesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationInboxRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<InboxRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<InboxRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsAutomationMuteRules. */
  public static class ListSecurityFindingsAutomationMuteRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page. Maximum is 1,000. (optional, default to 1000)
     * @return ListSecurityFindingsAutomationMuteRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationMuteRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsAutomationMuteRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationMuteRulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all mute rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationMuteRulesWithHttpInfo}.
   *
   * @return MuteRulesResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRulesResponse listSecurityFindingsAutomationMuteRules() throws ApiException {
    return listSecurityFindingsAutomationMuteRulesWithHttpInfo(
            new ListSecurityFindingsAutomationMuteRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all mute rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationMuteRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MuteRulesResponse&gt;
   */
  public CompletableFuture<MuteRulesResponse> listSecurityFindingsAutomationMuteRulesAsync() {
    return listSecurityFindingsAutomationMuteRulesWithHttpInfoAsync(
            new ListSecurityFindingsAutomationMuteRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all mute rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationMuteRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MuteRulesResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRulesResponse listSecurityFindingsAutomationMuteRules(
      ListSecurityFindingsAutomationMuteRulesOptionalParameters parameters) throws ApiException {
    return listSecurityFindingsAutomationMuteRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all mute rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationMuteRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MuteRulesResponse&gt;
   */
  public CompletableFuture<MuteRulesResponse> listSecurityFindingsAutomationMuteRulesAsync(
      ListSecurityFindingsAutomationMuteRulesOptionalParameters parameters) {
    return listSecurityFindingsAutomationMuteRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all mute rules for the current organization. A mute rule automatically mutes new and
   * existing findings that match its <code>rule</code> (finding types and query), using the reason
   * in its <code>action</code>. To mute or unmute specific findings by ID as a one-time action, use
   * <code>MuteSecurityFindings</code> instead. The response lists rules in evaluation order:
   * Datadog checks each finding against the mute rules in this order and applies the first one that
   * matches. To change the order, use <code>ReorderSecurityFindingsAutomationMuteRules</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MuteRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of mute rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteRulesResponse> listSecurityFindingsAutomationMuteRulesWithHttpInfo(
      ListSecurityFindingsAutomationMuteRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationMuteRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationMuteRules",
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
        new GenericType<MuteRulesResponse>() {});
  }

  /**
   * Get all mute rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationMuteRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MuteRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteRulesResponse>>
      listSecurityFindingsAutomationMuteRulesWithHttpInfoAsync(
          ListSecurityFindingsAutomationMuteRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationMuteRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MuteRulesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationMuteRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsAutomationSeverityModifierRules. */
  public static class ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page. Maximum is 1,000. (optional, default to 1000)
     * @return ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters pageSize(
        Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all severity modifier rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo}.
   *
   * @return SeverityModifierRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRulesResponse listSecurityFindingsAutomationSeverityModifierRules()
      throws ApiException {
    return listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo(
            new ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all severity modifier rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SeverityModifierRulesResponse&gt;
   */
  public CompletableFuture<SeverityModifierRulesResponse>
      listSecurityFindingsAutomationSeverityModifierRulesAsync() {
    return listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync(
            new ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all severity modifier rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SeverityModifierRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRulesResponse listSecurityFindingsAutomationSeverityModifierRules(
      ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters parameters)
      throws ApiException {
    return listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all severity modifier rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SeverityModifierRulesResponse&gt;
   */
  public CompletableFuture<SeverityModifierRulesResponse>
      listSecurityFindingsAutomationSeverityModifierRulesAsync(
          ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters parameters) {
    return listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all severity modifier rules for the current organization. A severity modifier rule changes
   * the severity of the findings that match its <code>rule</code>: it either sets a fixed severity
   * or shifts it up or down by one rank. Severity modifier rules run before mute, due date, inbox,
   * and ticket creation rules, so those rules see the modified severity. To override the severity
   * of specific findings by ID, use <code>UpdateFindingsSeverity</code> instead. The response lists
   * rules in evaluation order: Datadog checks each finding against the severity modifier rules in
   * this order and applies the first one that would change the severity of the finding. To change
   * the order, use <code>ReorderSecurityFindingsAutomationSeverityModifierRules</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SeverityModifierRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of severity modifier rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityModifierRulesResponse>
      listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo(
          ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationSeverityModifierRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationSeverityModifierRules",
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
        new GenericType<SeverityModifierRulesResponse>() {});
  }

  /**
   * Get all severity modifier rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityModifierRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityModifierRulesResponse>>
      listSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync(
          ListSecurityFindingsAutomationSeverityModifierRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationSeverityModifierRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SeverityModifierRulesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationSeverityModifierRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityModifierRulesResponse>> result =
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
        new GenericType<SeverityModifierRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsAutomationTicketCreationRules. */
  public static class ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page. Maximum is 1,000. (optional, default to 1000)
     * @return ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters pageSize(
        Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters
     */
    public ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all ticket creation rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo}.
   *
   * @return TicketCreationRulesResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRulesResponse listSecurityFindingsAutomationTicketCreationRules()
      throws ApiException {
    return listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo(
            new ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all ticket creation rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TicketCreationRulesResponse&gt;
   */
  public CompletableFuture<TicketCreationRulesResponse>
      listSecurityFindingsAutomationTicketCreationRulesAsync() {
    return listSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync(
            new ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all ticket creation rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TicketCreationRulesResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRulesResponse listSecurityFindingsAutomationTicketCreationRules(
      ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters parameters)
      throws ApiException {
    return listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all ticket creation rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TicketCreationRulesResponse&gt;
   */
  public CompletableFuture<TicketCreationRulesResponse>
      listSecurityFindingsAutomationTicketCreationRulesAsync(
          ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters parameters) {
    return listSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all ticket creation rules for the current organization. A ticket creation rule
   * automatically creates tickets for new findings that match its <code>rule</code>, in Jira,
   * Linear, or Datadog Work Management (<code>action.target</code>; formerly Case Management), up
   * to <code>action.max_tickets_per_day</code>. Each returned rule includes its scope (<code>rule
   * </code>), its target project, assignee, and ticket fields (<code>action</code>), and <code>
   * action.auto_disabled_reason</code> when Datadog disabled the rule after a ticketing integration
   * error. The response lists rules in evaluation order: Datadog checks each finding against the
   * ticket creation rules in this order and applies the first one that matches. To change the
   * order, use <code>ReorderSecurityFindingsAutomationTicketCreationRules</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TicketCreationRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of ticket creation rules </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TicketCreationRulesResponse>
      listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo(
          ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationTicketCreationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsAutomationTicketCreationRules",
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
        new GenericType<TicketCreationRulesResponse>() {});
  }

  /**
   * Get all ticket creation rules.
   *
   * <p>See {@link #listSecurityFindingsAutomationTicketCreationRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TicketCreationRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TicketCreationRulesResponse>>
      listSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync(
          ListSecurityFindingsAutomationTicketCreationRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsAutomationTicketCreationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TicketCreationRulesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsAutomationTicketCreationRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TicketCreationRulesResponse>> result =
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
        new GenericType<TicketCreationRulesResponse>() {});
  }

  /** Manage optional parameters to listSecurityFindingsNotificationRules. */
  public static class ListSecurityFindingsNotificationRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of notification rules per page. Maximum is 1000. (optional,
     *     default to 1000)
     * @return ListSecurityFindingsNotificationRulesOptionalParameters
     */
    public ListSecurityFindingsNotificationRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to return, starting at 0. (optional, default to 0)
     * @return ListSecurityFindingsNotificationRulesOptionalParameters
     */
    public ListSecurityFindingsNotificationRulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * Get all findings notification rules.
   *
   * <p>See {@link #listSecurityFindingsNotificationRulesWithHttpInfo}.
   *
   * @return FindingNotificationRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationRuleListResponse listSecurityFindingsNotificationRules()
      throws ApiException {
    return listSecurityFindingsNotificationRulesWithHttpInfo(
            new ListSecurityFindingsNotificationRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all findings notification rules.
   *
   * <p>See {@link #listSecurityFindingsNotificationRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;FindingNotificationRuleListResponse&gt;
   */
  public CompletableFuture<FindingNotificationRuleListResponse>
      listSecurityFindingsNotificationRulesAsync() {
    return listSecurityFindingsNotificationRulesWithHttpInfoAsync(
            new ListSecurityFindingsNotificationRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all findings notification rules.
   *
   * <p>See {@link #listSecurityFindingsNotificationRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return FindingNotificationRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationRuleListResponse listSecurityFindingsNotificationRules(
      ListSecurityFindingsNotificationRulesOptionalParameters parameters) throws ApiException {
    return listSecurityFindingsNotificationRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all findings notification rules.
   *
   * <p>See {@link #listSecurityFindingsNotificationRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;FindingNotificationRuleListResponse&gt;
   */
  public CompletableFuture<FindingNotificationRuleListResponse>
      listSecurityFindingsNotificationRulesAsync(
          ListSecurityFindingsNotificationRulesOptionalParameters parameters) {
    return listSecurityFindingsNotificationRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the list of notification rules for security findings. Invalid <code>page[number]</code>
   * or <code>page[size]</code> values return a 400.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;FindingNotificationRuleListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved the list of notification rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingNotificationRuleListResponse>
      listSecurityFindingsNotificationRulesWithHttpInfo(
          ListSecurityFindingsNotificationRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsNotificationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listSecurityFindingsNotificationRules",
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
        new GenericType<FindingNotificationRuleListResponse>() {});
  }

  /**
   * Get all findings notification rules.
   *
   * <p>See {@link #listSecurityFindingsNotificationRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;FindingNotificationRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingNotificationRuleListResponse>>
      listSecurityFindingsNotificationRulesWithHttpInfoAsync(
          ListSecurityFindingsNotificationRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityFindingsNotificationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FindingNotificationRuleListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listSecurityFindingsNotificationRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingNotificationRuleListResponse>> result =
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
        new GenericType<FindingNotificationRuleListResponse>() {});
  }

  /**
   * Mute or unmute security findings.
   *
   * <p>See {@link #muteSecurityFindingsWithHttpInfo}.
   *
   * @param body (required)
   * @return MuteFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public MuteFindingsResponse muteSecurityFindings(MuteFindingsRequest body) throws ApiException {
    return muteSecurityFindingsWithHttpInfo(body).getData();
  }

  /**
   * Mute or unmute security findings.
   *
   * <p>See {@link #muteSecurityFindingsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MuteFindingsResponse&gt;
   */
  public CompletableFuture<MuteFindingsResponse> muteSecurityFindingsAsync(
      MuteFindingsRequest body) {
    return muteSecurityFindingsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Mute or unmute security findings. Mute security findings that you want to ignore, such as false
   * positives, accepted risks, or findings with a pending fix. Datadog issue explorers hide muted
   * findings by default, and muted misconfigurations no longer count toward the posture score.
   * Datadog automatically unmutes findings when their <code>expire_at</code> date passes. To unmute
   * them earlier, set <code>is_muted</code> to <code>false</code>. You can mute or unmute up to 100
   * security findings per request. The request body must include <code>is_muted</code> and <code>
   * reason</code> attributes. The allowed reasons depend on whether the finding is being muted or
   * unmuted: - To mute a finding: <code>PENDING_FIX</code>, <code>FALSE_POSITIVE</code>, <code>
   * OTHER</code>, <code>NO_FIX</code>, <code>DUPLICATE</code>, <code>RISK_ACCEPTED</code>. - To
   * unmute a finding: <code>NO_PENDING_FIX</code>, <code>HUMAN_ERROR</code>, <code>
   * NO_LONGER_ACCEPTED_RISK</code>, <code>OTHER</code>.
   *
   * @param body (required)
   * @return ApiResponse&lt;MuteFindingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteFindingsResponse> muteSecurityFindingsWithHttpInfo(
      MuteFindingsRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling muteSecurityFindings");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/mute";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.muteSecurityFindings",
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
        new GenericType<MuteFindingsResponse>() {});
  }

  /**
   * Mute or unmute security findings.
   *
   * <p>See {@link #muteSecurityFindingsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MuteFindingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteFindingsResponse>> muteSecurityFindingsWithHttpInfoAsync(
      MuteFindingsRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MuteFindingsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling muteSecurityFindings"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/mute";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.muteSecurityFindings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteFindingsResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteFindingsResponse>() {});
  }

  /**
   * Reorder due date rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationDueDateRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return DueDateRuleReorderResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRuleReorderResponse reorderSecurityFindingsAutomationDueDateRules(
      DueDateRuleReorderRequest body) throws ApiException {
    return reorderSecurityFindingsAutomationDueDateRulesWithHttpInfo(body).getData();
  }

  /**
   * Reorder due date rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DueDateRuleReorderResponse&gt;
   */
  public CompletableFuture<DueDateRuleReorderResponse>
      reorderSecurityFindingsAutomationDueDateRulesAsync(DueDateRuleReorderRequest body) {
    return reorderSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which due date rules are evaluated for the current organization. Datadog
   * checks each finding against the due date rules in this order and applies only the first rule
   * that matches. A rule only matches findings whose severity is listed in its <code>
   * action.due_days_per_severity</code>. The first item in <code>data</code> is evaluated first.
   * <code>data</code> must list every due date rule exactly once, using the IDs that <code>
   * ListSecurityFindingsAutomationDueDateRules</code> returns. If a rule is missing, unknown, or
   * listed twice, the request fails with a <code>422</code> error and the order doesn't change.
   * Datadog adds rules created later to the end of the evaluation order.
   *
   * @param body (required)
   * @return ApiResponse&lt;DueDateRuleReorderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully reordered the due date rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DueDateRuleReorderResponse>
      reorderSecurityFindingsAutomationDueDateRulesWithHttpInfo(DueDateRuleReorderRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationDueDateRules";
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
              + " reorderSecurityFindingsAutomationDueDateRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationDueDateRules",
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
        new GenericType<DueDateRuleReorderResponse>() {});
  }

  /**
   * Reorder due date rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationDueDateRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DueDateRuleReorderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DueDateRuleReorderResponse>>
      reorderSecurityFindingsAutomationDueDateRulesWithHttpInfoAsync(
          DueDateRuleReorderRequest body) {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationDueDateRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DueDateRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DueDateRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " reorderSecurityFindingsAutomationDueDateRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/due_date_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationDueDateRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DueDateRuleReorderResponse>> result = new CompletableFuture<>();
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
        new GenericType<DueDateRuleReorderResponse>() {});
  }

  /**
   * Reorder inbox rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationInboxRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return InboxRuleReorderResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRuleReorderResponse reorderSecurityFindingsAutomationInboxRules(
      InboxRuleReorderRequest body) throws ApiException {
    return reorderSecurityFindingsAutomationInboxRulesWithHttpInfo(body).getData();
  }

  /**
   * Reorder inbox rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationInboxRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;InboxRuleReorderResponse&gt;
   */
  public CompletableFuture<InboxRuleReorderResponse>
      reorderSecurityFindingsAutomationInboxRulesAsync(InboxRuleReorderRequest body) {
    return reorderSecurityFindingsAutomationInboxRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which inbox rules are evaluated for the current organization. Datadog checks
   * each finding against the inbox rules in this order and applies only the first rule that
   * matches. Datadog checks the default inbox rules (<code>
   * ListSecurityFindingsAutomationDefaultInboxRules</code>) before these rules. The first item in
   * <code>data</code> is evaluated first. <code>data</code> must list every inbox rule exactly
   * once, using the IDs that <code>ListSecurityFindingsAutomationInboxRules</code> returns. If a
   * rule is missing, unknown, or listed twice, the request fails with a <code>422</code> error and
   * the order doesn't change. Datadog adds rules created later to the end of the evaluation order.
   *
   * @param body (required)
   * @return ApiResponse&lt;InboxRuleReorderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully reordered the inbox rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<InboxRuleReorderResponse>
      reorderSecurityFindingsAutomationInboxRulesWithHttpInfo(InboxRuleReorderRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationInboxRules";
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
              + " reorderSecurityFindingsAutomationInboxRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationInboxRules",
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
        new GenericType<InboxRuleReorderResponse>() {});
  }

  /**
   * Reorder inbox rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationInboxRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;InboxRuleReorderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<InboxRuleReorderResponse>>
      reorderSecurityFindingsAutomationInboxRulesWithHttpInfoAsync(InboxRuleReorderRequest body) {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationInboxRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<InboxRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<InboxRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " reorderSecurityFindingsAutomationInboxRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/inbox_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationInboxRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<InboxRuleReorderResponse>> result = new CompletableFuture<>();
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
        new GenericType<InboxRuleReorderResponse>() {});
  }

  /**
   * Reorder mute rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationMuteRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return MuteRuleReorderResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRuleReorderResponse reorderSecurityFindingsAutomationMuteRules(
      MuteRuleReorderRequest body) throws ApiException {
    return reorderSecurityFindingsAutomationMuteRulesWithHttpInfo(body).getData();
  }

  /**
   * Reorder mute rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationMuteRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MuteRuleReorderResponse&gt;
   */
  public CompletableFuture<MuteRuleReorderResponse> reorderSecurityFindingsAutomationMuteRulesAsync(
      MuteRuleReorderRequest body) {
    return reorderSecurityFindingsAutomationMuteRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which mute rules are evaluated for the current organization. Datadog checks
   * each finding against the mute rules in this order and applies only the first rule that matches.
   * The first item in <code>data</code> is evaluated first. <code>data</code> must list every mute
   * rule exactly once, using the IDs that <code>ListSecurityFindingsAutomationMuteRules</code>
   * returns. If a rule is missing, unknown, or listed twice, the request fails with a <code>422
   * </code> error and the order doesn't change. Datadog adds rules created later to the end of the
   * order.
   *
   * @param body (required)
   * @return ApiResponse&lt;MuteRuleReorderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully reordered the mute rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteRuleReorderResponse>
      reorderSecurityFindingsAutomationMuteRulesWithHttpInfo(MuteRuleReorderRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationMuteRules";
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
              + " reorderSecurityFindingsAutomationMuteRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationMuteRules",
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
        new GenericType<MuteRuleReorderResponse>() {});
  }

  /**
   * Reorder mute rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationMuteRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MuteRuleReorderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteRuleReorderResponse>>
      reorderSecurityFindingsAutomationMuteRulesWithHttpInfoAsync(MuteRuleReorderRequest body) {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationMuteRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MuteRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MuteRuleReorderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " reorderSecurityFindingsAutomationMuteRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/mute_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationMuteRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteRuleReorderResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteRuleReorderResponse>() {});
  }

  /**
   * Reorder severity modifier rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return SeverityModifierRuleReorderResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRuleReorderResponse reorderSecurityFindingsAutomationSeverityModifierRules(
      SeverityModifierRuleReorderRequest body) throws ApiException {
    return reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo(body).getData();
  }

  /**
   * Reorder severity modifier rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SeverityModifierRuleReorderResponse&gt;
   */
  public CompletableFuture<SeverityModifierRuleReorderResponse>
      reorderSecurityFindingsAutomationSeverityModifierRulesAsync(
          SeverityModifierRuleReorderRequest body) {
    return reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which severity modifier rules are evaluated for the current organization.
   * Datadog checks each finding against the severity modifier rules in this order and applies only
   * the first rule that would change the severity of the finding. The first item in <code>data
   * </code> is evaluated first. <code>data</code> must list every severity modifier rule exactly
   * once, using the IDs that <code>ListSecurityFindingsAutomationSeverityModifierRules</code>
   * returns. If a rule is missing, unknown, or listed twice, the request fails with a <code>422
   * </code> error and the order doesn't change. Datadog adds rules created later to the end of the
   * order.
   *
   * @param body (required)
   * @return ApiResponse&lt;SeverityModifierRuleReorderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully reordered the severity modifier rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityModifierRuleReorderResponse>
      reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo(
          SeverityModifierRuleReorderRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationSeverityModifierRules";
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
              + " reorderSecurityFindingsAutomationSeverityModifierRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationSeverityModifierRules",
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
        new GenericType<SeverityModifierRuleReorderResponse>() {});
  }

  /**
   * Reorder severity modifier rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityModifierRuleReorderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityModifierRuleReorderResponse>>
      reorderSecurityFindingsAutomationSeverityModifierRulesWithHttpInfoAsync(
          SeverityModifierRuleReorderRequest body) {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationSeverityModifierRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SeverityModifierRuleReorderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SeverityModifierRuleReorderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " reorderSecurityFindingsAutomationSeverityModifierRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/severity_modifier_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationSeverityModifierRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityModifierRuleReorderResponse>> result =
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
        new GenericType<SeverityModifierRuleReorderResponse>() {});
  }

  /**
   * Reorder ticket creation rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return TicketCreationRuleReorderResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRuleReorderResponse reorderSecurityFindingsAutomationTicketCreationRules(
      TicketCreationRuleReorderRequest body) throws ApiException {
    return reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfo(body).getData();
  }

  /**
   * Reorder ticket creation rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TicketCreationRuleReorderResponse&gt;
   */
  public CompletableFuture<TicketCreationRuleReorderResponse>
      reorderSecurityFindingsAutomationTicketCreationRulesAsync(
          TicketCreationRuleReorderRequest body) {
    return reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the order in which ticket creation rules are evaluated for the current organization.
   * Datadog checks each finding against the ticket creation rules in this order and applies only
   * the first rule that matches. The first item in <code>data</code> is evaluated first. <code>data
   * </code> must list every ticket creation rule exactly once, using the IDs that <code>
   * ListSecurityFindingsAutomationTicketCreationRules</code> returns. If a rule is missing,
   * unknown, or listed twice, the request fails with a <code>422</code> error and the order doesn't
   * change. Datadog adds rules created later to the end of the order.
   *
   * @param body (required)
   * @return ApiResponse&lt;TicketCreationRuleReorderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully reordered the ticket creation rules </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TicketCreationRuleReorderResponse>
      reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfo(
          TicketCreationRuleReorderRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationTicketCreationRules";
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
              + " reorderSecurityFindingsAutomationTicketCreationRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationTicketCreationRules",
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
        new GenericType<TicketCreationRuleReorderResponse>() {});
  }

  /**
   * Reorder ticket creation rules.
   *
   * <p>See {@link #reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TicketCreationRuleReorderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TicketCreationRuleReorderResponse>>
      reorderSecurityFindingsAutomationTicketCreationRulesWithHttpInfoAsync(
          TicketCreationRuleReorderRequest body) {
    // Check if unstable operation is enabled
    String operationId = "reorderSecurityFindingsAutomationTicketCreationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TicketCreationRuleReorderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TicketCreationRuleReorderResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " reorderSecurityFindingsAutomationTicketCreationRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/automation/ticket_creation_rules/reorder";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.reorderSecurityFindingsAutomationTicketCreationRules",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TicketCreationRuleReorderResponse>> result =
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
        new GenericType<TicketCreationRuleReorderResponse>() {});
  }

  /**
   * Search security findings.
   *
   * <p>See {@link #searchSecurityFindingsWithHttpInfo}.
   *
   * @param body (required)
   * @return ListSecurityFindingsResponse
   * @throws ApiException if fails to make API call
   */
  public ListSecurityFindingsResponse searchSecurityFindings(SecurityFindingsSearchRequest body)
      throws ApiException {
    return searchSecurityFindingsWithHttpInfo(body).getData();
  }

  /**
   * Search security findings.
   *
   * <p>See {@link #searchSecurityFindingsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ListSecurityFindingsResponse&gt;
   */
  public CompletableFuture<ListSecurityFindingsResponse> searchSecurityFindingsAsync(
      SecurityFindingsSearchRequest body) {
    return searchSecurityFindingsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search security findings.
   *
   * <p>See {@link #searchSecurityFindingsWithHttpInfo}.
   *
   * @param body (required)
   * @return PaginationIterable&lt;SecurityFindingsData&gt;
   */
  public PaginationIterable<SecurityFindingsData> searchSecurityFindingsWithPagination(
      SecurityFindingsSearchRequest body) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "body.getData.getAttributes.getPage.setCursor";
    Boolean valueSetterParamOptional = false;
    Long limit;

    if (body.getData() == null) {
      body.setData(new SecurityFindingsSearchRequestData());
    }

    if (body.getData().getAttributes() == null) {
      body.getData().setAttributes(new SecurityFindingsSearchRequestDataAttributes());
    }

    if (body.getData().getAttributes().getPage() == null) {
      body.getData().getAttributes().setPage(new SecurityFindingsSearchRequestPage());
    }

    if (body.getData().getAttributes().getPage().getLimit() == null) {
      limit = 10l;
      body.getData().getAttributes().getPage().setLimit(limit);
    } else {
      limit = body.getData().getAttributes().getPage().getLimit();
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("body", body);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "searchSecurityFindings",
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
   * Get a list of security findings that match a search query. <a
   * href="https://docs.datadoghq.com/security/guide/findings-schema/">See the schema for security
   * findings</a>.
   *
   * <p>This endpoint takes the query, sort, and pagination in a JSON request body. <code>
   * ListSecurityFindings</code> (<code>GET /api/v2/security/findings</code>) accepts the same
   * parameters as URL query parameters and returns the same results, so pick by how you want to
   * send them. Use this endpoint to send the query without URL encoding, for example when it has
   * many quotes, parentheses, or spaces. To get the next page, send <code>meta.page.after</code> as
   * <code>data.attributes.page.cursor</code> in the request body. The <code>links.next</code> URL
   * always points to <code>ListSecurityFindings</code>, with the query in the URL.
   *
   * <p>Use this endpoint rather than <code>ListFindings</code> (<code>
   * GET /api/v2/posture_management/findings</code>), which uses the legacy security findings data
   * model and is planned for deprecation.
   *
   * <h3>Query Syntax</h3>
   *
   * <p>The API uses the logs query syntax. Findings attributes (living in the
   * attributes.attributes. namespace) are prefixed by @ when queried. Tags are queried without a
   * prefix.
   *
   * <p>Example: <code>@severity:(critical OR high) @status:open team:platform</code>
   *
   * @param body (required)
   * @return ApiResponse&lt;ListSecurityFindingsResponse&gt;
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
  public ApiResponse<ListSecurityFindingsResponse> searchSecurityFindingsWithHttpInfo(
      SecurityFindingsSearchRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling searchSecurityFindings");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.searchSecurityFindings",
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
        new GenericType<ListSecurityFindingsResponse>() {});
  }

  /**
   * Search security findings.
   *
   * <p>See {@link #searchSecurityFindingsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ListSecurityFindingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListSecurityFindingsResponse>>
      searchSecurityFindingsWithHttpInfoAsync(SecurityFindingsSearchRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ListSecurityFindingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling searchSecurityFindings"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.searchSecurityFindings",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListSecurityFindingsResponse>> result =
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
        new GenericType<ListSecurityFindingsResponse>() {});
  }

  /**
   * Send a findings notification preview.
   *
   * <p>See {@link #sendSecurityFindingsNotificationPreviewWithHttpInfo}.
   *
   * @param body (required)
   * @return FindingNotificationPreviewResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationPreviewResponse sendSecurityFindingsNotificationPreview(
      PreviewFindingNotificationRuleRequest body) throws ApiException {
    return sendSecurityFindingsNotificationPreviewWithHttpInfo(body).getData();
  }

  /**
   * Send a findings notification preview.
   *
   * <p>See {@link #sendSecurityFindingsNotificationPreviewWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FindingNotificationPreviewResponse&gt;
   */
  public CompletableFuture<FindingNotificationPreviewResponse>
      sendSecurityFindingsNotificationPreviewAsync(PreviewFindingNotificationRuleRequest body) {
    return sendSecurityFindingsNotificationPreviewWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Send a test notification for an unsaved notification rule, to check that its targets are
   * configured correctly. No rule is saved. Trial organizations can't use email address targets:
   * the request returns 400. For dynamic routing, the test notification is sent to the fallback
   * target. The response has one preview result per finding type in the rule. <code>success</code>
   * means a matching finding was found and the test notification was queued. <code>default</code>
   * means no matching finding was found and a placeholder test notification was queued instead.
   * <code>error</code> means the test notification couldn't be built or queued. A queued
   * notification can still fail to reach its target later, for example when the target's
   * integration isn't configured, and the response doesn't report it.
   *
   * @param body (required)
   * @return ApiResponse&lt;FindingNotificationPreviewResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully sent the notification preview </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingNotificationPreviewResponse>
      sendSecurityFindingsNotificationPreviewWithHttpInfo(
          PreviewFindingNotificationRuleRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "sendSecurityFindingsNotificationPreview";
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
              + " sendSecurityFindingsNotificationPreview");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules/preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.sendSecurityFindingsNotificationPreview",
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
        new GenericType<FindingNotificationPreviewResponse>() {});
  }

  /**
   * Send a findings notification preview.
   *
   * <p>See {@link #sendSecurityFindingsNotificationPreviewWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingNotificationPreviewResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingNotificationPreviewResponse>>
      sendSecurityFindingsNotificationPreviewWithHttpInfoAsync(
          PreviewFindingNotificationRuleRequest body) {
    // Check if unstable operation is enabled
    String operationId = "sendSecurityFindingsNotificationPreview";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FindingNotificationPreviewResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingNotificationPreviewResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " sendSecurityFindingsNotificationPreview"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/notification_rules/preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.sendSecurityFindingsNotificationPreview",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingNotificationPreviewResponse>> result =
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
        new GenericType<FindingNotificationPreviewResponse>() {});
  }

  /**
   * Assign or unassign security findings.
   *
   * <p>See {@link #updateFindingsAssigneeWithHttpInfo}.
   *
   * @param body (required)
   * @return AssigneeResponse
   * @throws ApiException if fails to make API call
   */
  public AssigneeResponse updateFindingsAssignee(AssigneeRequest body) throws ApiException {
    return updateFindingsAssigneeWithHttpInfo(body).getData();
  }

  /**
   * Assign or unassign security findings.
   *
   * <p>See {@link #updateFindingsAssigneeWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;AssigneeResponse&gt;
   */
  public CompletableFuture<AssigneeResponse> updateFindingsAssigneeAsync(AssigneeRequest body) {
    return updateFindingsAssigneeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Assign or unassign security findings. You can assign up to 100 security findings per request.
   * Set <code>assignee_id</code> to the unique identifier of the Datadog user you want to assign
   * the findings to. Omit <code>assignee_id</code> (or set it to <code>null</code>) to unassign the
   * findings. Per-finding warnings and failures are returned in the response <code>meta</code>
   * object.
   *
   * @param body (required)
   * @return ApiResponse&lt;AssigneeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AssigneeResponse> updateFindingsAssigneeWithHttpInfo(AssigneeRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateFindingsAssignee");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/assignee";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateFindingsAssignee",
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
        new GenericType<AssigneeResponse>() {});
  }

  /**
   * Assign or unassign security findings.
   *
   * <p>See {@link #updateFindingsAssigneeWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AssigneeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AssigneeResponse>> updateFindingsAssigneeWithHttpInfoAsync(
      AssigneeRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AssigneeResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateFindingsAssignee"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/assignee";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateFindingsAssignee",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AssigneeResponse>> result = new CompletableFuture<>();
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
        new GenericType<AssigneeResponse>() {});
  }

  /**
   * Override the severity of security findings.
   *
   * <p>See {@link #updateFindingsSeverityWithHttpInfo}.
   *
   * @param body (required)
   * @return SeverityOverrideResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityOverrideResponse updateFindingsSeverity(SeverityOverrideRequest body)
      throws ApiException {
    return updateFindingsSeverityWithHttpInfo(body).getData();
  }

  /**
   * Override the severity of security findings.
   *
   * <p>See {@link #updateFindingsSeverityWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SeverityOverrideResponse&gt;
   */
  public CompletableFuture<SeverityOverrideResponse> updateFindingsSeverityAsync(
      SeverityOverrideRequest body) {
    return updateFindingsSeverityWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set or clear the manual severity override of security findings.
   *
   * <p>You can update up to 100 security findings per request. Use the <code>set</code> action with
   * a <code>value</code> to apply a manual severity override. The allowed values are <code>critical
   * </code>, <code>high</code>, <code>medium</code>, <code>low</code>, and <code>info</code>.
   * <code>value</code> is required for <code>set</code> and must be omitted for <code>clear</code>.
   * The <code>info</code> value sets the lowest severity the finding type allows. Use the <code>
   * clear</code> action to remove a manual severity override. <code>clear</code> does not remove a
   * severity set by an automation rule. The optional <code>description</code> is accepted with both
   * actions and has a limit of 280 characters.
   *
   * <p>Auto-closed findings are excluded. Findings whose severity was set by an automation rule are
   * skipped and listed in the response <code>meta.warnings</code>. If every finding is skipped this
   * way, the request fails with a <code>400</code> error. Findings that cannot be found are skipped
   * without a warning. The request fails with a <code>404</code> error only if none of the findings
   * can be found.
   *
   * @param body (required)
   * @return ApiResponse&lt;SeverityOverrideResponse&gt;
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
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityOverrideResponse> updateFindingsSeverityWithHttpInfo(
      SeverityOverrideRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateFindingsSeverity");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/severity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateFindingsSeverity",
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
        new GenericType<SeverityOverrideResponse>() {});
  }

  /**
   * Override the severity of security findings.
   *
   * <p>See {@link #updateFindingsSeverityWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityOverrideResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityOverrideResponse>>
      updateFindingsSeverityWithHttpInfoAsync(SeverityOverrideRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SeverityOverrideResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateFindingsSeverity"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/findings/severity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateFindingsSeverity",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityOverrideResponse>> result = new CompletableFuture<>();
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
        new GenericType<SeverityOverrideResponse>() {});
  }

  /**
   * Update a due date rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @param body (required)
   * @return DueDateRuleResponse
   * @throws ApiException if fails to make API call
   */
  public DueDateRuleResponse updateSecurityFindingsAutomationDueDateRule(
      UUID ruleId, DueDateRuleUpdateRequest body) throws ApiException {
    return updateSecurityFindingsAutomationDueDateRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update a due date rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;DueDateRuleResponse&gt;
   */
  public CompletableFuture<DueDateRuleResponse> updateSecurityFindingsAutomationDueDateRuleAsync(
      UUID ruleId, DueDateRuleUpdateRequest body) {
    return updateSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a due date rule by ID. This request replaces the whole rule. Send every attribute you
   * want to keep, because the API clears optional fields you omit and saves an omitted <code>
   * enabled</code> as <code>false</code>. The rule keeps its ID and its position in the evaluation
   * order.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;DueDateRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the due date rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DueDateRuleResponse> updateSecurityFindingsAutomationDueDateRuleWithHttpInfo(
      UUID ruleId, DueDateRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " updateSecurityFindingsAutomationDueDateRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsAutomationDueDateRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationDueDateRule",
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Update a due date rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationDueDateRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the due date rule, as returned by <code>
   *     ListSecurityFindingsAutomationDueDateRules</code> or <code>
   *     CreateSecurityFindingsAutomationDueDateRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DueDateRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DueDateRuleResponse>>
      updateSecurityFindingsAutomationDueDateRuleWithHttpInfoAsync(
          UUID ruleId, DueDateRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationDueDateRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityFindingsAutomationDueDateRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsAutomationDueDateRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/due_date_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationDueDateRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DueDateRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<DueDateRuleResponse>() {});
  }

  /**
   * Update an inbox rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @param body (required)
   * @return InboxRuleResponse
   * @throws ApiException if fails to make API call
   */
  public InboxRuleResponse updateSecurityFindingsAutomationInboxRule(
      UUID ruleId, InboxRuleUpdateRequest body) throws ApiException {
    return updateSecurityFindingsAutomationInboxRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update an inbox rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationInboxRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;InboxRuleResponse&gt;
   */
  public CompletableFuture<InboxRuleResponse> updateSecurityFindingsAutomationInboxRuleAsync(
      UUID ruleId, InboxRuleUpdateRequest body) {
    return updateSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an inbox rule by ID. This request replaces the whole rule. Send every attribute you want
   * to keep, because the API clears optional fields you omit and saves an omitted <code>enabled
   * </code> as <code>false</code>. The rule keeps its ID and its position in the evaluation order.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;InboxRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the inbox rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<InboxRuleResponse> updateSecurityFindingsAutomationInboxRuleWithHttpInfo(
      UUID ruleId, InboxRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " updateSecurityFindingsAutomationInboxRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsAutomationInboxRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationInboxRule",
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Update an inbox rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationInboxRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the inbox rule, as returned by <code>
   *     ListSecurityFindingsAutomationInboxRules</code> or <code>
   *     CreateSecurityFindingsAutomationInboxRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;InboxRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<InboxRuleResponse>>
      updateSecurityFindingsAutomationInboxRuleWithHttpInfoAsync(
          UUID ruleId, InboxRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationInboxRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityFindingsAutomationInboxRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsAutomationInboxRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/inbox_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationInboxRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<InboxRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<InboxRuleResponse>() {});
  }

  /**
   * Update a mute rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @param body (required)
   * @return MuteRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MuteRuleResponse updateSecurityFindingsAutomationMuteRule(
      UUID ruleId, MuteRuleUpdateRequest body) throws ApiException {
    return updateSecurityFindingsAutomationMuteRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update a mute rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationMuteRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MuteRuleResponse&gt;
   */
  public CompletableFuture<MuteRuleResponse> updateSecurityFindingsAutomationMuteRuleAsync(
      UUID ruleId, MuteRuleUpdateRequest body) {
    return updateSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a mute rule by ID. This request replaces the whole rule. Send every attribute you want
   * to keep, because the API clears optional fields you omit and saves an omitted <code>enabled
   * </code> as <code>false</code>. The rule keeps its ID and its position in the evaluation order.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;MuteRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the mute rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MuteRuleResponse> updateSecurityFindingsAutomationMuteRuleWithHttpInfo(
      UUID ruleId, MuteRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " updateSecurityFindingsAutomationMuteRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsAutomationMuteRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationMuteRule",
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Update a mute rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationMuteRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the mute rule, as returned by <code>
   *     ListSecurityFindingsAutomationMuteRules</code> or <code>
   *     CreateSecurityFindingsAutomationMuteRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MuteRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MuteRuleResponse>>
      updateSecurityFindingsAutomationMuteRuleWithHttpInfoAsync(
          UUID ruleId, MuteRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationMuteRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityFindingsAutomationMuteRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsAutomationMuteRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/mute_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationMuteRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MuteRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<MuteRuleResponse>() {});
  }

  /**
   * Update a severity modifier rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @param body (required)
   * @return SeverityModifierRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SeverityModifierRuleResponse updateSecurityFindingsAutomationSeverityModifierRule(
      UUID ruleId, SeverityModifierRuleUpdateRequest body) throws ApiException {
    return updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update a severity modifier rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SeverityModifierRuleResponse&gt;
   */
  public CompletableFuture<SeverityModifierRuleResponse>
      updateSecurityFindingsAutomationSeverityModifierRuleAsync(
          UUID ruleId, SeverityModifierRuleUpdateRequest body) {
    return updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a severity modifier rule by ID. This request replaces the whole rule. Send every
   * attribute you want to keep, because the API clears optional fields you omit and saves an
   * omitted <code>enabled</code> as <code>false</code>. The rule keeps its ID and its position in
   * the evaluation order.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;SeverityModifierRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the severity modifier rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SeverityModifierRuleResponse>
      updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo(
          UUID ruleId, SeverityModifierRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " updateSecurityFindingsAutomationSeverityModifierRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsAutomationSeverityModifierRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationSeverityModifierRule",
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Update a severity modifier rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the severity modifier rule, as returned by <code>
   *     ListSecurityFindingsAutomationSeverityModifierRules</code> or <code>
   *     CreateSecurityFindingsAutomationSeverityModifierRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SeverityModifierRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SeverityModifierRuleResponse>>
      updateSecurityFindingsAutomationSeverityModifierRuleWithHttpInfoAsync(
          UUID ruleId, SeverityModifierRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationSeverityModifierRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityFindingsAutomationSeverityModifierRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsAutomationSeverityModifierRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/severity_modifier_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationSeverityModifierRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SeverityModifierRuleResponse>> result =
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
        new GenericType<SeverityModifierRuleResponse>() {});
  }

  /**
   * Update a ticket creation rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @param body (required)
   * @return TicketCreationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TicketCreationRuleResponse updateSecurityFindingsAutomationTicketCreationRule(
      UUID ruleId, TicketCreationRuleUpdateRequest body) throws ApiException {
    return updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update a ticket creation rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;TicketCreationRuleResponse&gt;
   */
  public CompletableFuture<TicketCreationRuleResponse>
      updateSecurityFindingsAutomationTicketCreationRuleAsync(
          UUID ruleId, TicketCreationRuleUpdateRequest body) {
    return updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a ticket creation rule by ID. This request replaces the whole rule. Send every attribute
   * you want to keep, because the API clears optional fields you omit and saves an omitted <code>
   * enabled</code> as <code>false</code>. The rule keeps its ID and its position in the evaluation
   * order. To re-enable a rule that Datadog disabled after a ticketing integration error, update
   * it. Updating a rule clears <code>action.auto_disabled_reason</code>.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;TicketCreationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the ticket creation rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TicketCreationRuleResponse>
      updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfo(
          UUID ruleId, TicketCreationRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling"
              + " updateSecurityFindingsAutomationTicketCreationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsAutomationTicketCreationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationTicketCreationRule",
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Update a ticket creation rule.
   *
   * <p>See {@link #updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the ticket creation rule, as returned by <code>
   *     ListSecurityFindingsAutomationTicketCreationRules</code> or <code>
   *     CreateSecurityFindingsAutomationTicketCreationRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TicketCreationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TicketCreationRuleResponse>>
      updateSecurityFindingsAutomationTicketCreationRuleWithHttpInfoAsync(
          UUID ruleId, TicketCreationRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsAutomationTicketCreationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityFindingsAutomationTicketCreationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsAutomationTicketCreationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/automation/ticket_creation_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsAutomationTicketCreationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TicketCreationRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TicketCreationRuleResponse>() {});
  }

  /**
   * Update a findings notification rule.
   *
   * <p>See {@link #updateSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @param body (required)
   * @return FindingNotificationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public FindingNotificationRuleResponse updateSecurityFindingsNotificationRule(
      String notificationRuleId, UpdateFindingNotificationRuleRequest body) throws ApiException {
    return updateSecurityFindingsNotificationRuleWithHttpInfo(notificationRuleId, body).getData();
  }

  /**
   * Update a findings notification rule.
   *
   * <p>See {@link #updateSecurityFindingsNotificationRuleWithHttpInfoAsync}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FindingNotificationRuleResponse&gt;
   */
  public CompletableFuture<FindingNotificationRuleResponse>
      updateSecurityFindingsNotificationRuleAsync(
          String notificationRuleId, UpdateFindingNotificationRuleRequest body) {
    return updateSecurityFindingsNotificationRuleWithHttpInfoAsync(notificationRuleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a notification rule for security findings by replacing all of its attributes. Rule names
   * must be unique in the organization (case-insensitive); a duplicate name returns 409. Trial
   * organizations can't use email address targets: the request returns 400.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;FindingNotificationRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully updated the notification rule </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FindingNotificationRuleResponse>
      updateSecurityFindingsNotificationRuleWithHttpInfo(
          String notificationRuleId, UpdateFindingNotificationRuleRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'notificationRuleId' when calling"
              + " updateSecurityFindingsNotificationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityFindingsNotificationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.updateSecurityFindingsNotificationRule",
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }

  /**
   * Update a findings notification rule.
   *
   * <p>See {@link #updateSecurityFindingsNotificationRuleWithHttpInfo}.
   *
   * @param notificationRuleId The ID of the notification rule, as returned in <code>data[].id
   *     </code> by <code>ListSecurityFindingsNotificationRules</code> or <code>
   *     CreateSecurityFindingsNotificationRule</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FindingNotificationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FindingNotificationRuleResponse>>
      updateSecurityFindingsNotificationRuleWithHttpInfoAsync(
          String notificationRuleId, UpdateFindingNotificationRuleRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityFindingsNotificationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'notificationRuleId' is set
    if (notificationRuleId == null) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'notificationRuleId' when calling"
                  + " updateSecurityFindingsNotificationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityFindingsNotificationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/findings/notification_rules/{notification_rule_id}"
            .replaceAll(
                "\\{" + "notification_rule_id" + "\\}",
                apiClient.escapeString(notificationRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.updateSecurityFindingsNotificationRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FindingNotificationRuleResponse>> result =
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
        new GenericType<FindingNotificationRuleResponse>() {});
  }
}
