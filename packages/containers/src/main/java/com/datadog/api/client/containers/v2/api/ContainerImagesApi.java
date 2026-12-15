package com.datadog.api.client.containers.v2.api;

import com.datadog.api.client.containers.v2.model.ContainerImageItem;
import com.datadog.api.client.containers.v2.model.ContainerImagesResponse;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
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
public class ContainerImagesApi {
  private ApiClient apiClient;

  public ContainerImagesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ContainerImagesApi(ApiClient apiClient) {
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

  /** Manage optional parameters to listContainerImages. */
  public static class ListContainerImagesOptionalParameters {
    private String filterTags;
    private String groupBy;
    private String sort;
    private Integer pageSize;
    private String pageCursor;

    /**
     * Set filterTags.
     *
     * @param filterTags Comma-separated <code>key:value</code> tags. An image must match every tag.
     *     Use keys such as <code>short_image</code>, <code>image_tag</code>, <code>image_registry
     *     </code>, and <code>image_repository</code>. Each tag starts with a letter and contains
     *     only letters, digits, <code>_</code>, <code>-</code>, <code>.</code>, <code>/</code>,
     *     <code>@</code>, and <code>:</code>. Values match exactly and are case-sensitive (<code>
     *     short_image:Redis</code> matches nothing if the image is <code>redis</code>). In a value,
     *     <code>*</code> matches any run of characters, including none. It can appear anywhere in
     *     the value and more than once, and it can't be escaped. For example, <code>
     *     short_image:redis*</code> matches <code>redis</code> and <code>redis-stack</code>, and
     *     <code>image_tag:v1.*</code> matches <code>v1.2.0</code>. These return <code>
     *     400 Bad Request</code>, with the reason in <code>errors[0].detail</code>: a <code>*
     *     </code> in a key or in a tag without <code>:</code> (<code>image_*:latest</code>, <code>
     *     *:latest</code>, <code>redis*</code>), a <code>?</code>, a leading <code>-</code>
     *     (negation), spaces (so <code>OR</code> and <code>IN (...)</code> can't be used), an empty
     *     value (<code>image_tag:</code>), and more than 1024 characters in total. A <code>*</code>
     *     in the value of the numeric and date keys <code>size</code>, <code>container_count</code>
     *     , <code>built_at</code>, <code>published_at</code>, and <code>vulnerability_scan_at
     *     </code> also returns 400, but its <code>detail</code> is only <code>Bad Request</code>.
     *     To match unrelated values of one key, make one request per value. (optional)
     * @return ListContainerImagesOptionalParameters
     */
    public ListContainerImagesOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set groupBy.
     *
     * @param groupBy Comma-separated list of up to three tag keys, such as <code>
     *     image_registry,image_tag</code>. Returns <code>container_image_group</code> objects with
     *     counts and tags. Grouped results ignore <code>sort</code> and do not support pagination.
     *     Images missing a grouping key are excluded. An image with multiple values for a grouping
     *     tag can appear in multiple groups. Grouped results may be incomplete. Compare counts only
     *     within the returned groups; they do not establish the most common tags or proportions
     *     across the inventory. For inventory-wide comparisons, omit <code>group_by</code>, keep
     *     the same filters, paginate all results, and deduplicate by returned image ID. For an
     *     inventory total, use <code>meta.pagination.total</code> from a query without grouping.
     *     (optional)
     * @return ListContainerImagesOptionalParameters
     */
    public ListContainerImagesOptionalParameters groupBy(String groupBy) {
      this.groupBy = groupBy;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Attribute to sort individual images by, such as <code>size</code> or <code>
     *     container_count</code>. Defaults to <code>image_name</code> in ascending order. Prefix
     *     the attribute with <code>-</code> for descending order, such as <code>-size</code>.
     *     Ignored when <code>group_by</code> is specified. (optional)
     * @return ListContainerImagesOptionalParameters
     */
    public ListContainerImagesOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of results returned. Grouped queries default to <code>100
     *     </code>, with a maximum of <code>1000</code> groups. Without grouping, queries default to
     *     <code>1000</code>, with a maximum of <code>10000</code> images. Minimum is <code>1</code>
     *     . (optional, default to 1000)
     * @return ListContainerImagesOptionalParameters
     */
    public ListContainerImagesOptionalParameters pageSize(Integer pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Opaque cursor from <code>meta.pagination.next_cursor</code> for individual
     *     images. Keep the same filters and sort order. Stop when absent or empty. Grouped queries
     *     do not support pagination. (optional)
     * @return ListContainerImagesOptionalParameters
     */
    public ListContainerImagesOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfo}.
   *
   * @return ContainerImagesResponse
   * @throws ApiException if fails to make API call
   */
  public ContainerImagesResponse listContainerImages() throws ApiException {
    return listContainerImagesWithHttpInfo(new ListContainerImagesOptionalParameters()).getData();
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ContainerImagesResponse&gt;
   */
  public CompletableFuture<ContainerImagesResponse> listContainerImagesAsync() {
    return listContainerImagesWithHttpInfoAsync(new ListContainerImagesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ContainerImagesResponse
   * @throws ApiException if fails to make API call
   */
  public ContainerImagesResponse listContainerImages(
      ListContainerImagesOptionalParameters parameters) throws ApiException {
    return listContainerImagesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ContainerImagesResponse&gt;
   */
  public CompletableFuture<ContainerImagesResponse> listContainerImagesAsync(
      ListContainerImagesOptionalParameters parameters) {
    return listContainerImagesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;ContainerImageItem&gt;
   */
  public PaginationIterable<ContainerImageItem> listContainerImagesWithPagination() {
    ListContainerImagesOptionalParameters parameters = new ListContainerImagesOptionalParameters();
    return listContainerImagesWithPagination(parameters);
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfo}.
   *
   * @return ContainerImagesResponse
   */
  public PaginationIterable<ContainerImageItem> listContainerImagesWithPagination(
      ListContainerImagesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPagination.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.pageSize == null) {
      limit = 1000;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listContainerImages",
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
   * Get all container images for your organization. This endpoint queries current inventory and
   * does not support time-range parameters.
   *
   * <p>Use <code>group_by</code> to return image groups with counts. Grouped results are limited by
   * <code>page[size]</code>, may be incomplete, and do not support pagination.
   *
   * <p><strong>Note</strong>: To enrich the data returned by this endpoint with security scans, see
   * the new <a
   * href="https://docs.datadoghq.com/api/latest/security-monitoring/#list-scanned-assets-metadata">api/v2/security/scanned-assets-metadata</a>
   * endpoint.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ContainerImagesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ContainerImagesResponse> listContainerImagesWithHttpInfo(
      ListContainerImagesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterTags = parameters.filterTags;
    String groupBy = parameters.groupBy;
    String sort = parameters.sort;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/container_images";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "group_by", groupBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "containers",
            com.datadog.api.client.containers.Version.VERSION,
            "v2.ContainerImagesApi.listContainerImages",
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
        new GenericType<ContainerImagesResponse>() {});
  }

  /**
   * Get all Container Images.
   *
   * <p>See {@link #listContainerImagesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ContainerImagesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ContainerImagesResponse>>
      listContainerImagesWithHttpInfoAsync(ListContainerImagesOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterTags = parameters.filterTags;
    String groupBy = parameters.groupBy;
    String sort = parameters.sort;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/container_images";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "group_by", groupBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "containers",
              com.datadog.api.client.containers.Version.VERSION,
              "v2.ContainerImagesApi.listContainerImages",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ContainerImagesResponse>> result = new CompletableFuture<>();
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
        new GenericType<ContainerImagesResponse>() {});
  }
}
