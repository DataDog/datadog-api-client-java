package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.EntityData;
import com.datadog.api.client.v2.model.EntityResponseArray;
import com.datadog.api.client.v2.model.IncludeType;
import com.datadog.api.client.v2.model.KindData;
import com.datadog.api.client.v2.model.ListEntityCatalogResponse;
import com.datadog.api.client.v2.model.ListKindCatalogResponse;
import com.datadog.api.client.v2.model.ListRelationCatalogResponse;
import com.datadog.api.client.v2.model.RelationIncludeType;
import com.datadog.api.client.v2.model.RelationResponse;
import com.datadog.api.client.v2.model.RelationType;
import com.datadog.api.client.v2.model.UpdateCatalogEntityRequest;
import com.datadog.api.client.v2.model.UpdateCatalogEntityResponse;
import com.datadog.api.client.v2.model.UpsertCatalogEntityRequest;
import com.datadog.api.client.v2.model.UpsertCatalogEntityResponse;
import com.datadog.api.client.v2.model.UpsertCatalogKindRequest;
import com.datadog.api.client.v2.model.UpsertCatalogKindResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SoftwareCatalogApi {
  private ApiClient apiClient;

  public SoftwareCatalogApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public SoftwareCatalogApi(ApiClient apiClient) {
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
   * Delete a single entity.
   *
   * <p>See {@link #deleteCatalogEntityWithHttpInfo}.
   *
   * @param entityId UUID or Entity Ref. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCatalogEntity(String entityId) throws ApiException {
    deleteCatalogEntityWithHttpInfo(entityId);
  }

  /**
   * Delete a single entity.
   *
   * <p>See {@link #deleteCatalogEntityWithHttpInfoAsync}.
   *
   * @param entityId UUID or Entity Ref. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCatalogEntityAsync(String entityId) {
    return deleteCatalogEntityWithHttpInfoAsync(entityId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a single entity in Software Catalog.
   *
   * @param entityId UUID or Entity Ref. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCatalogEntityWithHttpInfo(String entityId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'entityId' when calling deleteCatalogEntity");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/catalog/entity/{entity_id}"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.deleteCatalogEntity",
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
   * Delete a single entity.
   *
   * <p>See {@link #deleteCatalogEntityWithHttpInfo}.
   *
   * @param entityId UUID or Entity Ref. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCatalogEntityWithHttpInfoAsync(
      String entityId) {
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'entityId' when calling deleteCatalogEntity"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/catalog/entity/{entity_id}"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.deleteCatalogEntity",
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
   * Delete a single kind.
   *
   * <p>See {@link #deleteCatalogKindWithHttpInfo}.
   *
   * @param kindId Entity kind. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCatalogKind(String kindId) throws ApiException {
    deleteCatalogKindWithHttpInfo(kindId);
  }

  /**
   * Delete a single kind.
   *
   * <p>See {@link #deleteCatalogKindWithHttpInfoAsync}.
   *
   * @param kindId Entity kind. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCatalogKindAsync(String kindId) {
    return deleteCatalogKindWithHttpInfoAsync(kindId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a single kind in Software Catalog.
   *
   * @param kindId Entity kind. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCatalogKindWithHttpInfo(String kindId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'kindId' is set
    if (kindId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'kindId' when calling deleteCatalogKind");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/catalog/kind/{kind_id}"
            .replaceAll("\\{" + "kind_id" + "\\}", apiClient.escapeString(kindId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.deleteCatalogKind",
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
   * Delete a single kind.
   *
   * <p>See {@link #deleteCatalogKindWithHttpInfo}.
   *
   * @param kindId Entity kind. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCatalogKindWithHttpInfoAsync(String kindId) {
    Object localVarPostBody = null;

    // verify the required parameter 'kindId' is set
    if (kindId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'kindId' when calling deleteCatalogKind"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/catalog/kind/{kind_id}"
            .replaceAll("\\{" + "kind_id" + "\\}", apiClient.escapeString(kindId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.deleteCatalogKind",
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

  /** Manage optional parameters to listCatalogEntity. */
  public static class ListCatalogEntityOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterId;
    private String filterRef;
    private String filterName;
    private String filterKind;
    private String filterOwner;
    private RelationType filterRelationType;
    private String filterExcludeSnapshot;
    private IncludeType include;
    private Boolean includeDiscovered;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Specific offset to use as the beginning of the returned page. (optional,
     *     default to 0)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of entities in the response. (optional, default to 100)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Filter entities by UUID. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterId(String filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterRef.
     *
     * @param filterRef Filter entities by reference (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterRef(String filterRef) {
      this.filterRef = filterRef;
      return this;
    }

    /**
     * Set filterName.
     *
     * @param filterName Filter entities by name. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterName(String filterName) {
      this.filterName = filterName;
      return this;
    }

    /**
     * Set filterKind.
     *
     * @param filterKind Filter entities by kind. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterKind(String filterKind) {
      this.filterKind = filterKind;
      return this;
    }

    /**
     * Set filterOwner.
     *
     * @param filterOwner Filter entities by owner. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterOwner(String filterOwner) {
      this.filterOwner = filterOwner;
      return this;
    }

    /**
     * Set filterRelationType.
     *
     * @param filterRelationType Filter entities by relation type. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterRelationType(RelationType filterRelationType) {
      this.filterRelationType = filterRelationType;
      return this;
    }

    /**
     * Set filterExcludeSnapshot.
     *
     * @param filterExcludeSnapshot Filter entities by excluding snapshotted entities. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters filterExcludeSnapshot(String filterExcludeSnapshot) {
      this.filterExcludeSnapshot = filterExcludeSnapshot;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Include relationship data. (optional)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters include(IncludeType include) {
      this.include = include;
      return this;
    }

    /**
     * Set includeDiscovered.
     *
     * @param includeDiscovered If true, includes discovered services from APM and USM that do not
     *     have entity definitions. (optional, default to false)
     * @return ListCatalogEntityOptionalParameters
     */
    public ListCatalogEntityOptionalParameters includeDiscovered(Boolean includeDiscovered) {
      this.includeDiscovered = includeDiscovered;
      return this;
    }
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfo}.
   *
   * @return ListEntityCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListEntityCatalogResponse listCatalogEntity() throws ApiException {
    return listCatalogEntityWithHttpInfo(new ListCatalogEntityOptionalParameters()).getData();
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListEntityCatalogResponse&gt;
   */
  public CompletableFuture<ListEntityCatalogResponse> listCatalogEntityAsync() {
    return listCatalogEntityWithHttpInfoAsync(new ListCatalogEntityOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListEntityCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListEntityCatalogResponse listCatalogEntity(ListCatalogEntityOptionalParameters parameters)
      throws ApiException {
    return listCatalogEntityWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListEntityCatalogResponse&gt;
   */
  public CompletableFuture<ListEntityCatalogResponse> listCatalogEntityAsync(
      ListCatalogEntityOptionalParameters parameters) {
    return listCatalogEntityWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfo}.
   *
   * @return PaginationIterable&lt;EntityData&gt;
   */
  public PaginationIterable<EntityData> listCatalogEntityWithPagination() {
    ListCatalogEntityOptionalParameters parameters = new ListCatalogEntityOptionalParameters();
    return listCatalogEntityWithPagination(parameters);
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfo}.
   *
   * @return ListEntityCatalogResponse
   */
  public PaginationIterable<EntityData> listCatalogEntityWithPagination(
      ListCatalogEntityOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageOffset";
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
            "listCatalogEntity",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Get a list of entities from Software Catalog.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListEntityCatalogResponse&gt;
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
  public ApiResponse<ListEntityCatalogResponse> listCatalogEntityWithHttpInfo(
      ListCatalogEntityOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterId = parameters.filterId;
    String filterRef = parameters.filterRef;
    String filterName = parameters.filterName;
    String filterKind = parameters.filterKind;
    String filterOwner = parameters.filterOwner;
    RelationType filterRelationType = parameters.filterRelationType;
    String filterExcludeSnapshot = parameters.filterExcludeSnapshot;
    IncludeType include = parameters.include;
    Boolean includeDiscovered = parameters.includeDiscovered;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[ref]", filterRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[kind]", filterKind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[owner]", filterOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[relation][type]", filterRelationType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[exclude_snapshot]", filterExcludeSnapshot));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "includeDiscovered", includeDiscovered));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.listCatalogEntity",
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
        new GenericType<ListEntityCatalogResponse>() {});
  }

  /**
   * Get a list of entities.
   *
   * <p>See {@link #listCatalogEntityWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListEntityCatalogResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListEntityCatalogResponse>>
      listCatalogEntityWithHttpInfoAsync(ListCatalogEntityOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterId = parameters.filterId;
    String filterRef = parameters.filterRef;
    String filterName = parameters.filterName;
    String filterKind = parameters.filterKind;
    String filterOwner = parameters.filterOwner;
    RelationType filterRelationType = parameters.filterRelationType;
    String filterExcludeSnapshot = parameters.filterExcludeSnapshot;
    IncludeType include = parameters.include;
    Boolean includeDiscovered = parameters.includeDiscovered;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[ref]", filterRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[kind]", filterKind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[owner]", filterOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[relation][type]", filterRelationType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[exclude_snapshot]", filterExcludeSnapshot));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "includeDiscovered", includeDiscovered));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.listCatalogEntity",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListEntityCatalogResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListEntityCatalogResponse>() {});
  }

  /** Manage optional parameters to listCatalogKind. */
  public static class ListCatalogKindOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterId;
    private String filterName;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Specific offset to use as the beginning of the returned page. (optional,
     *     default to 0)
     * @return ListCatalogKindOptionalParameters
     */
    public ListCatalogKindOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of kinds in the response. (optional, default to 100)
     * @return ListCatalogKindOptionalParameters
     */
    public ListCatalogKindOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Filter entities by UUID. (optional)
     * @return ListCatalogKindOptionalParameters
     */
    public ListCatalogKindOptionalParameters filterId(String filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterName.
     *
     * @param filterName Filter entities by name. (optional)
     * @return ListCatalogKindOptionalParameters
     */
    public ListCatalogKindOptionalParameters filterName(String filterName) {
      this.filterName = filterName;
      return this;
    }
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfo}.
   *
   * @return ListKindCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListKindCatalogResponse listCatalogKind() throws ApiException {
    return listCatalogKindWithHttpInfo(new ListCatalogKindOptionalParameters()).getData();
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListKindCatalogResponse&gt;
   */
  public CompletableFuture<ListKindCatalogResponse> listCatalogKindAsync() {
    return listCatalogKindWithHttpInfoAsync(new ListCatalogKindOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListKindCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListKindCatalogResponse listCatalogKind(ListCatalogKindOptionalParameters parameters)
      throws ApiException {
    return listCatalogKindWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListKindCatalogResponse&gt;
   */
  public CompletableFuture<ListKindCatalogResponse> listCatalogKindAsync(
      ListCatalogKindOptionalParameters parameters) {
    return listCatalogKindWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfo}.
   *
   * @return PaginationIterable&lt;KindData&gt;
   */
  public PaginationIterable<KindData> listCatalogKindWithPagination() {
    ListCatalogKindOptionalParameters parameters = new ListCatalogKindOptionalParameters();
    return listCatalogKindWithPagination(parameters);
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfo}.
   *
   * @return ListKindCatalogResponse
   */
  public PaginationIterable<KindData> listCatalogKindWithPagination(
      ListCatalogKindOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageOffset";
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
            "listCatalogKind",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Get a list of entity kinds from Software Catalog.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListKindCatalogResponse&gt;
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
  public ApiResponse<ListKindCatalogResponse> listCatalogKindWithHttpInfo(
      ListCatalogKindOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterId = parameters.filterId;
    String filterName = parameters.filterName;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/kind";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.listCatalogKind",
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
        new GenericType<ListKindCatalogResponse>() {});
  }

  /**
   * Get a list of entity kinds.
   *
   * <p>See {@link #listCatalogKindWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListKindCatalogResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListKindCatalogResponse>> listCatalogKindWithHttpInfoAsync(
      ListCatalogKindOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterId = parameters.filterId;
    String filterName = parameters.filterName;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/kind";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.listCatalogKind",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListKindCatalogResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListKindCatalogResponse>() {});
  }

  /** Manage optional parameters to listCatalogRelation. */
  public static class ListCatalogRelationOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private RelationType filterType;
    private String filterFromRef;
    private String filterToRef;
    private RelationIncludeType include;
    private Boolean includeDiscovered;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Specific offset to use as the beginning of the returned page. (optional,
     *     default to 0)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of relations in the response. (optional, default to 100)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Filter relations by type. (optional)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters filterType(RelationType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set filterFromRef.
     *
     * @param filterFromRef Filter relations by the reference of the first entity in the relation.
     *     (optional)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters filterFromRef(String filterFromRef) {
      this.filterFromRef = filterFromRef;
      return this;
    }

    /**
     * Set filterToRef.
     *
     * @param filterToRef Filter relations by the reference of the second entity in the relation.
     *     (optional)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters filterToRef(String filterToRef) {
      this.filterToRef = filterToRef;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Include relationship data. (optional)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters include(RelationIncludeType include) {
      this.include = include;
      return this;
    }

    /**
     * Set includeDiscovered.
     *
     * @param includeDiscovered If true, includes relationships discovered by APM and USM.
     *     (optional, default to false)
     * @return ListCatalogRelationOptionalParameters
     */
    public ListCatalogRelationOptionalParameters includeDiscovered(Boolean includeDiscovered) {
      this.includeDiscovered = includeDiscovered;
      return this;
    }
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfo}.
   *
   * @return ListRelationCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListRelationCatalogResponse listCatalogRelation() throws ApiException {
    return listCatalogRelationWithHttpInfo(new ListCatalogRelationOptionalParameters()).getData();
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListRelationCatalogResponse&gt;
   */
  public CompletableFuture<ListRelationCatalogResponse> listCatalogRelationAsync() {
    return listCatalogRelationWithHttpInfoAsync(new ListCatalogRelationOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListRelationCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ListRelationCatalogResponse listCatalogRelation(
      ListCatalogRelationOptionalParameters parameters) throws ApiException {
    return listCatalogRelationWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListRelationCatalogResponse&gt;
   */
  public CompletableFuture<ListRelationCatalogResponse> listCatalogRelationAsync(
      ListCatalogRelationOptionalParameters parameters) {
    return listCatalogRelationWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfo}.
   *
   * @return PaginationIterable&lt;RelationResponse&gt;
   */
  public PaginationIterable<RelationResponse> listCatalogRelationWithPagination() {
    ListCatalogRelationOptionalParameters parameters = new ListCatalogRelationOptionalParameters();
    return listCatalogRelationWithPagination(parameters);
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfo}.
   *
   * @return ListRelationCatalogResponse
   */
  public PaginationIterable<RelationResponse> listCatalogRelationWithPagination(
      ListCatalogRelationOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageOffset";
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
            "listCatalogRelation",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Get a list of entity relations from Software Catalog.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListRelationCatalogResponse&gt;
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
  public ApiResponse<ListRelationCatalogResponse> listCatalogRelationWithHttpInfo(
      ListCatalogRelationOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    RelationType filterType = parameters.filterType;
    String filterFromRef = parameters.filterFromRef;
    String filterToRef = parameters.filterToRef;
    RelationIncludeType include = parameters.include;
    Boolean includeDiscovered = parameters.includeDiscovered;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/relation";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from_ref]", filterFromRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to_ref]", filterToRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "includeDiscovered", includeDiscovered));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.listCatalogRelation",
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
        new GenericType<ListRelationCatalogResponse>() {});
  }

  /**
   * Get a list of entity relations.
   *
   * <p>See {@link #listCatalogRelationWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListRelationCatalogResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListRelationCatalogResponse>>
      listCatalogRelationWithHttpInfoAsync(ListCatalogRelationOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    RelationType filterType = parameters.filterType;
    String filterFromRef = parameters.filterFromRef;
    String filterToRef = parameters.filterToRef;
    RelationIncludeType include = parameters.include;
    Boolean includeDiscovered = parameters.includeDiscovered;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/relation";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from_ref]", filterFromRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to_ref]", filterToRef));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "includeDiscovered", includeDiscovered));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.listCatalogRelation",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListRelationCatalogResponse>> result =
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
        new GenericType<ListRelationCatalogResponse>() {});
  }

  /**
   * Preview catalog entities.
   *
   * <p>See {@link #previewCatalogEntitiesWithHttpInfo}.
   *
   * @return EntityResponseArray
   * @throws ApiException if fails to make API call
   */
  public EntityResponseArray previewCatalogEntities() throws ApiException {
    return previewCatalogEntitiesWithHttpInfo().getData();
  }

  /**
   * Preview catalog entities.
   *
   * <p>See {@link #previewCatalogEntitiesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;EntityResponseArray&gt;
   */
  public CompletableFuture<EntityResponseArray> previewCatalogEntitiesAsync() {
    return previewCatalogEntitiesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * @return ApiResponse&lt;EntityResponseArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EntityResponseArray> previewCatalogEntitiesWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity/preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.previewCatalogEntities",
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
        new GenericType<EntityResponseArray>() {});
  }

  /**
   * Preview catalog entities.
   *
   * <p>See {@link #previewCatalogEntitiesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;EntityResponseArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EntityResponseArray>>
      previewCatalogEntitiesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity/preview";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.previewCatalogEntities",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EntityResponseArray>> result = new CompletableFuture<>();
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
        new GenericType<EntityResponseArray>() {});
  }

  /**
   * Patch an entity.
   *
   * <p>See {@link #updateCatalogEntityWithHttpInfo}.
   *
   * @param body Partial entity JSON. <code>apiVersion</code>, <code>kind</code>, <code>
   *     metadata.name</code>, and <code>metadata.namespace</code> identify the entity. If you omit
   *     <code>metadata.namespace</code>, it defaults to <code>default</code>. (required)
   * @return UpdateCatalogEntityResponse
   * @throws ApiException if fails to make API call
   */
  public UpdateCatalogEntityResponse updateCatalogEntity(UpdateCatalogEntityRequest body)
      throws ApiException {
    return updateCatalogEntityWithHttpInfo(body).getData();
  }

  /**
   * Patch an entity.
   *
   * <p>See {@link #updateCatalogEntityWithHttpInfoAsync}.
   *
   * @param body Partial entity JSON. <code>apiVersion</code>, <code>kind</code>, <code>
   *     metadata.name</code>, and <code>metadata.namespace</code> identify the entity. If you omit
   *     <code>metadata.namespace</code>, it defaults to <code>default</code>. (required)
   * @return CompletableFuture&lt;UpdateCatalogEntityResponse&gt;
   */
  public CompletableFuture<UpdateCatalogEntityResponse> updateCatalogEntityAsync(
      UpdateCatalogEntityRequest body) {
    return updateCatalogEntityWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Change only some fields of an existing entity in Software Catalog. The request body uses the
   * same entity format as <code>POST</code>, with only the fields to change. Use <code>POST</code>
   * to replace the whole entity.
   *
   * <p>This endpoint follows these rules:
   *
   * <ol>
   *   <li>Only the fields in the request change. A field that the entity does not have yet is
   *       added.
   *   <li>Objects merge key by key. Lists and single values are replaced as a whole.
   *   <li><code>metadata.tags: ["a"]</code> replaces the whole tag list. To add one tag, send the
   *       full list.
   *   <li>Each <code>extensions.&lt;name&gt;</code> is replaced as a whole. A patch to one
   *       extension does not change the others.
   *   <li><code>spec.interface.definition</code> is replaced as a whole.
   *   <li><code>null</code> removes a field. If a parent object becomes empty, it is removed too.
   *   <li><code>null</code> on <code>apiVersion</code>, <code>kind</code>, <code>metadata.name
   *       </code>, or <code>metadata.namespace</code> returns <code>400</code>.
   *   <li><code>null</code> does not remove a value that the entity inherits from its parent (
   *       <code>metadata.inheritFrom</code>). Software Catalog applies the parent value again. To
   *       change an inherited value, change the parent.
   *   <li>The server validates the merged entity with the same rules as <code>POST</code>. It does
   *       not validate the patch alone. If the merged entity is not valid, or <code>apiVersion
   *       </code> does not match the stored entity, the response is <code>400</code>.
   *   <li>This endpoint supports only v3 entities that have a stored raw document. Other entities
   *       return <code>400</code>.
   *   <li>This endpoint never creates an entity. If the entity does not exist, it returns <code>404
   *       </code>.
   *   <li>The write is asynchronous. The response is <code>202</code> and contains the merged
   *       entity, like <code>POST</code>.
   *   <li>The server does not check for concurrent changes, and the last write wins. If you send a
   *       patch before an earlier write to the same entity finishes, the patch can undo that write,
   *       even if it changes other fields.
   * </ol>
   *
   * @param body Partial entity JSON. <code>apiVersion</code>, <code>kind</code>, <code>
   *     metadata.name</code>, and <code>metadata.namespace</code> identify the entity. If you omit
   *     <code>metadata.namespace</code>, it defaults to <code>default</code>. (required)
   * @return ApiResponse&lt;UpdateCatalogEntityResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> ACCEPTED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpdateCatalogEntityResponse> updateCatalogEntityWithHttpInfo(
      UpdateCatalogEntityRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCatalogEntity");
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.updateCatalogEntity",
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
        new GenericType<UpdateCatalogEntityResponse>() {});
  }

  /**
   * Patch an entity.
   *
   * <p>See {@link #updateCatalogEntityWithHttpInfo}.
   *
   * @param body Partial entity JSON. <code>apiVersion</code>, <code>kind</code>, <code>
   *     metadata.name</code>, and <code>metadata.namespace</code> identify the entity. If you omit
   *     <code>metadata.namespace</code>, it defaults to <code>default</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpdateCatalogEntityResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpdateCatalogEntityResponse>>
      updateCatalogEntityWithHttpInfoAsync(UpdateCatalogEntityRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpdateCatalogEntityResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateCatalogEntity"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.updateCatalogEntity",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpdateCatalogEntityResponse>> result =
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
        new GenericType<UpdateCatalogEntityResponse>() {});
  }

  /**
   * Create or update entities.
   *
   * <p>See {@link #upsertCatalogEntityWithHttpInfo}.
   *
   * @param body Entity YAML or JSON. (required)
   * @return UpsertCatalogEntityResponse
   * @throws ApiException if fails to make API call
   */
  public UpsertCatalogEntityResponse upsertCatalogEntity(UpsertCatalogEntityRequest body)
      throws ApiException {
    return upsertCatalogEntityWithHttpInfo(body).getData();
  }

  /**
   * Create or update entities.
   *
   * <p>See {@link #upsertCatalogEntityWithHttpInfoAsync}.
   *
   * @param body Entity YAML or JSON. (required)
   * @return CompletableFuture&lt;UpsertCatalogEntityResponse&gt;
   */
  public CompletableFuture<UpsertCatalogEntityResponse> upsertCatalogEntityAsync(
      UpsertCatalogEntityRequest body) {
    return upsertCatalogEntityWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create or update entities in Software Catalog.
   *
   * @param body Entity YAML or JSON. (required)
   * @return ApiResponse&lt;UpsertCatalogEntityResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> ACCEPTED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpsertCatalogEntityResponse> upsertCatalogEntityWithHttpInfo(
      UpsertCatalogEntityRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling upsertCatalogEntity");
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.upsertCatalogEntity",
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
        new GenericType<UpsertCatalogEntityResponse>() {});
  }

  /**
   * Create or update entities.
   *
   * <p>See {@link #upsertCatalogEntityWithHttpInfo}.
   *
   * @param body Entity YAML or JSON. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpsertCatalogEntityResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpsertCatalogEntityResponse>>
      upsertCatalogEntityWithHttpInfoAsync(UpsertCatalogEntityRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpsertCatalogEntityResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling upsertCatalogEntity"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/entity";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.upsertCatalogEntity",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpsertCatalogEntityResponse>> result =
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
        new GenericType<UpsertCatalogEntityResponse>() {});
  }

  /**
   * Create or update kinds.
   *
   * <p>See {@link #upsertCatalogKindWithHttpInfo}.
   *
   * @param body Kind YAML or JSON. (required)
   * @return UpsertCatalogKindResponse
   * @throws ApiException if fails to make API call
   */
  public UpsertCatalogKindResponse upsertCatalogKind(UpsertCatalogKindRequest body)
      throws ApiException {
    return upsertCatalogKindWithHttpInfo(body).getData();
  }

  /**
   * Create or update kinds.
   *
   * <p>See {@link #upsertCatalogKindWithHttpInfoAsync}.
   *
   * @param body Kind YAML or JSON. (required)
   * @return CompletableFuture&lt;UpsertCatalogKindResponse&gt;
   */
  public CompletableFuture<UpsertCatalogKindResponse> upsertCatalogKindAsync(
      UpsertCatalogKindRequest body) {
    return upsertCatalogKindWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create or update kinds in Software Catalog.
   *
   * @param body Kind YAML or JSON. (required)
   * @return ApiResponse&lt;UpsertCatalogKindResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> ACCEPTED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpsertCatalogKindResponse> upsertCatalogKindWithHttpInfo(
      UpsertCatalogKindRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling upsertCatalogKind");
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/kind";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SoftwareCatalogApi.upsertCatalogKind",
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
        new GenericType<UpsertCatalogKindResponse>() {});
  }

  /**
   * Create or update kinds.
   *
   * <p>See {@link #upsertCatalogKindWithHttpInfo}.
   *
   * @param body Kind YAML or JSON. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpsertCatalogKindResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpsertCatalogKindResponse>>
      upsertCatalogKindWithHttpInfoAsync(UpsertCatalogKindRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpsertCatalogKindResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling upsertCatalogKind"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/catalog/kind";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SoftwareCatalogApi.upsertCatalogKind",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpsertCatalogKindResponse>> result = new CompletableFuture<>();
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
        new GenericType<UpsertCatalogKindResponse>() {});
  }
}
