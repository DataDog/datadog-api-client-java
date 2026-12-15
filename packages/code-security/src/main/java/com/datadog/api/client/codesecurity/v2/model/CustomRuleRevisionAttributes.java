/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of a custom rule revision, including code, metadata, and test cases. */
@JsonPropertyOrder({
  CustomRuleRevisionAttributes.JSON_PROPERTY_ARGUMENTS,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CATEGORY,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CHECKSUM,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CODE,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CREATED_AT,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CREATED_BY,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CREATION_MESSAGE,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CVE,
  CustomRuleRevisionAttributes.JSON_PROPERTY_CWE,
  CustomRuleRevisionAttributes.JSON_PROPERTY_DESCRIPTION,
  CustomRuleRevisionAttributes.JSON_PROPERTY_DOCUMENTATION_URL,
  CustomRuleRevisionAttributes.JSON_PROPERTY_IS_PUBLISHED,
  CustomRuleRevisionAttributes.JSON_PROPERTY_IS_TESTING,
  CustomRuleRevisionAttributes.JSON_PROPERTY_LANGUAGE,
  CustomRuleRevisionAttributes.JSON_PROPERTY_SEVERITY,
  CustomRuleRevisionAttributes.JSON_PROPERTY_SHORT_DESCRIPTION,
  CustomRuleRevisionAttributes.JSON_PROPERTY_SHOULD_USE_AI_FIX,
  CustomRuleRevisionAttributes.JSON_PROPERTY_TAGS,
  CustomRuleRevisionAttributes.JSON_PROPERTY_TESTS,
  CustomRuleRevisionAttributes.JSON_PROPERTY_TREE_SITTER_QUERY,
  CustomRuleRevisionAttributes.JSON_PROPERTY_VERSION_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CustomRuleRevisionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ARGUMENTS = "arguments";
  private List<Argument> arguments = new ArrayList<>();

  public static final String JSON_PROPERTY_CATEGORY = "category";
  private CustomRuleRevisionAttributesCategory category;

  public static final String JSON_PROPERTY_CHECKSUM = "checksum";
  private String checksum;

  public static final String JSON_PROPERTY_CODE = "code";
  private String code;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_CREATION_MESSAGE = "creation_message";
  private String creationMessage;

  public static final String JSON_PROPERTY_CVE = "cve";
  private JsonNullable<String> cve = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CWE = "cwe";
  private JsonNullable<String> cwe = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_DOCUMENTATION_URL = "documentation_url";
  private JsonNullable<String> documentationUrl = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_IS_PUBLISHED = "is_published";
  private Boolean isPublished;

  public static final String JSON_PROPERTY_IS_TESTING = "is_testing";
  private Boolean isTesting;

  public static final String JSON_PROPERTY_LANGUAGE = "language";
  private Language language;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private CustomRuleRevisionAttributesSeverity severity;

  public static final String JSON_PROPERTY_SHORT_DESCRIPTION = "short_description";
  private String shortDescription;

  public static final String JSON_PROPERTY_SHOULD_USE_AI_FIX = "should_use_ai_fix";
  private Boolean shouldUseAiFix;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_TESTS = "tests";
  private List<CustomRuleRevisionTest> tests = new ArrayList<>();

  public static final String JSON_PROPERTY_TREE_SITTER_QUERY = "tree_sitter_query";
  private String treeSitterQuery;

  public static final String JSON_PROPERTY_VERSION_ID = "version_id";
  private Long versionId;

  public CustomRuleRevisionAttributes() {}

  @JsonCreator
  public CustomRuleRevisionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ARGUMENTS) List<Argument> arguments,
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          CustomRuleRevisionAttributesCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_CHECKSUM) String checksum,
      @JsonProperty(required = true, value = JSON_PROPERTY_CODE) String code,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATION_MESSAGE) String creationMessage,
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_PUBLISHED) Boolean isPublished,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_TESTING) Boolean isTesting,
      @JsonProperty(required = true, value = JSON_PROPERTY_LANGUAGE) Language language,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITY)
          CustomRuleRevisionAttributesSeverity severity,
      @JsonProperty(required = true, value = JSON_PROPERTY_SHORT_DESCRIPTION)
          String shortDescription,
      @JsonProperty(required = true, value = JSON_PROPERTY_SHOULD_USE_AI_FIX)
          Boolean shouldUseAiFix,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_TESTS)
          List<CustomRuleRevisionTest> tests,
      @JsonProperty(required = true, value = JSON_PROPERTY_TREE_SITTER_QUERY)
          String treeSitterQuery,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION_ID) Long versionId) {
    this.arguments = arguments;
    if (arguments != null) {
      for (Argument item : arguments) {
        this.unparsed |= item.unparsed;
      }
    }
    this.category = category;
    this.unparsed |= !category.isValid();
    this.checksum = checksum;
    this.code = code;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.creationMessage = creationMessage;
    this.description = description;
    this.isPublished = isPublished;
    this.isTesting = isTesting;
    this.language = language;
    this.unparsed |= !language.isValid();
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    this.shortDescription = shortDescription;
    this.shouldUseAiFix = shouldUseAiFix;
    this.tags = tags;
    if (tags != null) {}
    this.tests = tests;
    if (tests != null) {
      for (CustomRuleRevisionTest item : tests) {
        this.unparsed |= item.unparsed;
      }
    }
    this.treeSitterQuery = treeSitterQuery;
    this.versionId = versionId;
  }

  public CustomRuleRevisionAttributes arguments(List<Argument> arguments) {
    this.arguments = arguments;
    for (Argument item : arguments) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CustomRuleRevisionAttributes addArgumentsItem(Argument argumentsItem) {
    this.arguments.add(argumentsItem);
    this.unparsed |= argumentsItem.unparsed;
    return this;
  }

  /**
   * Rule arguments
   *
   * @return arguments
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ARGUMENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<Argument> getArguments() {
    return arguments;
  }

  public void setArguments(List<Argument> arguments) {
    this.arguments = arguments;
    if (arguments != null) {
      for (Argument item : arguments) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CustomRuleRevisionAttributes category(CustomRuleRevisionAttributesCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * Rule category
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CustomRuleRevisionAttributesCategory getCategory() {
    return category;
  }

  public void setCategory(CustomRuleRevisionAttributesCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public CustomRuleRevisionAttributes checksum(String checksum) {
    this.checksum = checksum;
    return this;
  }

  /**
   * Code checksum
   *
   * @return checksum
   */
  @JsonProperty(JSON_PROPERTY_CHECKSUM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getChecksum() {
    return checksum;
  }

  public void setChecksum(String checksum) {
    this.checksum = checksum;
  }

  public CustomRuleRevisionAttributes code(String code) {
    this.code = code;
    return this;
  }

  /**
   * Rule code
   *
   * @return code
   */
  @JsonProperty(JSON_PROPERTY_CODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public CustomRuleRevisionAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation timestamp
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public CustomRuleRevisionAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * Creator identifier
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public CustomRuleRevisionAttributes creationMessage(String creationMessage) {
    this.creationMessage = creationMessage;
    return this;
  }

  /**
   * Revision creation message
   *
   * @return creationMessage
   */
  @JsonProperty(JSON_PROPERTY_CREATION_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreationMessage() {
    return creationMessage;
  }

  public void setCreationMessage(String creationMessage) {
    this.creationMessage = creationMessage;
  }

  public CustomRuleRevisionAttributes cve(String cve) {
    this.cve = JsonNullable.<String>of(cve);
    return this;
  }

  /**
   * Associated CVE
   *
   * @return cve
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCve() {
    return cve.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCve_JsonNullable() {
    return cve;
  }

  @JsonProperty(JSON_PROPERTY_CVE)
  public void setCve_JsonNullable(JsonNullable<String> cve) {
    this.cve = cve;
  }

  public void setCve(String cve) {
    this.cve = JsonNullable.<String>of(cve);
  }

  public CustomRuleRevisionAttributes cwe(String cwe) {
    this.cwe = JsonNullable.<String>of(cwe);
    return this;
  }

  /**
   * Associated CWE
   *
   * @return cwe
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCwe() {
    return cwe.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CWE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCwe_JsonNullable() {
    return cwe;
  }

  @JsonProperty(JSON_PROPERTY_CWE)
  public void setCwe_JsonNullable(JsonNullable<String> cwe) {
    this.cwe = cwe;
  }

  public void setCwe(String cwe) {
    this.cwe = JsonNullable.<String>of(cwe);
  }

  public CustomRuleRevisionAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Full description
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public CustomRuleRevisionAttributes documentationUrl(String documentationUrl) {
    this.documentationUrl = JsonNullable.<String>of(documentationUrl);
    return this;
  }

  /**
   * Documentation URL
   *
   * @return documentationUrl
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDocumentationUrl() {
    return documentationUrl.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DOCUMENTATION_URL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDocumentationUrl_JsonNullable() {
    return documentationUrl;
  }

  @JsonProperty(JSON_PROPERTY_DOCUMENTATION_URL)
  public void setDocumentationUrl_JsonNullable(JsonNullable<String> documentationUrl) {
    this.documentationUrl = documentationUrl;
  }

  public void setDocumentationUrl(String documentationUrl) {
    this.documentationUrl = JsonNullable.<String>of(documentationUrl);
  }

  public CustomRuleRevisionAttributes isPublished(Boolean isPublished) {
    this.isPublished = isPublished;
    return this;
  }

  /**
   * Whether the revision is published
   *
   * @return isPublished
   */
  @JsonProperty(JSON_PROPERTY_IS_PUBLISHED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsPublished() {
    return isPublished;
  }

  public void setIsPublished(Boolean isPublished) {
    this.isPublished = isPublished;
  }

  public CustomRuleRevisionAttributes isTesting(Boolean isTesting) {
    this.isTesting = isTesting;
    return this;
  }

  /**
   * Whether this is a testing revision
   *
   * @return isTesting
   */
  @JsonProperty(JSON_PROPERTY_IS_TESTING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsTesting() {
    return isTesting;
  }

  public void setIsTesting(Boolean isTesting) {
    this.isTesting = isTesting;
  }

  public CustomRuleRevisionAttributes language(Language language) {
    this.language = language;
    this.unparsed |= !language.isValid();
    return this;
  }

  /**
   * Programming language
   *
   * @return language
   */
  @JsonProperty(JSON_PROPERTY_LANGUAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Language getLanguage() {
    return language;
  }

  public void setLanguage(Language language) {
    if (!language.isValid()) {
      this.unparsed = true;
    }
    this.language = language;
  }

  public CustomRuleRevisionAttributes severity(CustomRuleRevisionAttributesSeverity severity) {
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    return this;
  }

  /**
   * Rule severity
   *
   * @return severity
   */
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CustomRuleRevisionAttributesSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(CustomRuleRevisionAttributesSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
  }

  public CustomRuleRevisionAttributes shortDescription(String shortDescription) {
    this.shortDescription = shortDescription;
    return this;
  }

  /**
   * Short description
   *
   * @return shortDescription
   */
  @JsonProperty(JSON_PROPERTY_SHORT_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getShortDescription() {
    return shortDescription;
  }

  public void setShortDescription(String shortDescription) {
    this.shortDescription = shortDescription;
  }

  public CustomRuleRevisionAttributes shouldUseAiFix(Boolean shouldUseAiFix) {
    this.shouldUseAiFix = shouldUseAiFix;
    return this;
  }

  /**
   * Whether to use AI for fixes
   *
   * @return shouldUseAiFix
   */
  @JsonProperty(JSON_PROPERTY_SHOULD_USE_AI_FIX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getShouldUseAiFix() {
    return shouldUseAiFix;
  }

  public void setShouldUseAiFix(Boolean shouldUseAiFix) {
    this.shouldUseAiFix = shouldUseAiFix;
  }

  public CustomRuleRevisionAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public CustomRuleRevisionAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Rule tags
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public CustomRuleRevisionAttributes tests(List<CustomRuleRevisionTest> tests) {
    this.tests = tests;
    for (CustomRuleRevisionTest item : tests) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CustomRuleRevisionAttributes addTestsItem(CustomRuleRevisionTest testsItem) {
    this.tests.add(testsItem);
    this.unparsed |= testsItem.unparsed;
    return this;
  }

  /**
   * Rule tests
   *
   * @return tests
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TESTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CustomRuleRevisionTest> getTests() {
    return tests;
  }

  public void setTests(List<CustomRuleRevisionTest> tests) {
    this.tests = tests;
    if (tests != null) {
      for (CustomRuleRevisionTest item : tests) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CustomRuleRevisionAttributes treeSitterQuery(String treeSitterQuery) {
    this.treeSitterQuery = treeSitterQuery;
    return this;
  }

  /**
   * Tree-sitter query
   *
   * @return treeSitterQuery
   */
  @JsonProperty(JSON_PROPERTY_TREE_SITTER_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTreeSitterQuery() {
    return treeSitterQuery;
  }

  public void setTreeSitterQuery(String treeSitterQuery) {
    this.treeSitterQuery = treeSitterQuery;
  }

  public CustomRuleRevisionAttributes versionId(Long versionId) {
    this.versionId = versionId;
    return this;
  }

  /**
   * Monotonically increasing version number of the revision.
   *
   * @return versionId
   */
  @JsonProperty(JSON_PROPERTY_VERSION_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getVersionId() {
    return versionId;
  }

  public void setVersionId(Long versionId) {
    this.versionId = versionId;
  }

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value. If the property
   * does not already exist, create it otherwise replace it.
   *
   * @param key The arbitrary key to set
   * @param value The associated value
   * @return CustomRuleRevisionAttributes
   */
  @JsonAnySetter
  public CustomRuleRevisionAttributes putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
      this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return The additional properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key The arbitrary key to get
   * @return The specific additional property for the given key
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
      return null;
    }
    return this.additionalProperties.get(key);
  }

  /** Return true if this CustomRuleRevisionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CustomRuleRevisionAttributes customRuleRevisionAttributes = (CustomRuleRevisionAttributes) o;
    return Objects.equals(this.arguments, customRuleRevisionAttributes.arguments)
        && Objects.equals(this.category, customRuleRevisionAttributes.category)
        && Objects.equals(this.checksum, customRuleRevisionAttributes.checksum)
        && Objects.equals(this.code, customRuleRevisionAttributes.code)
        && Objects.equals(this.createdAt, customRuleRevisionAttributes.createdAt)
        && Objects.equals(this.createdBy, customRuleRevisionAttributes.createdBy)
        && Objects.equals(this.creationMessage, customRuleRevisionAttributes.creationMessage)
        && Objects.equals(this.cve, customRuleRevisionAttributes.cve)
        && Objects.equals(this.cwe, customRuleRevisionAttributes.cwe)
        && Objects.equals(this.description, customRuleRevisionAttributes.description)
        && Objects.equals(this.documentationUrl, customRuleRevisionAttributes.documentationUrl)
        && Objects.equals(this.isPublished, customRuleRevisionAttributes.isPublished)
        && Objects.equals(this.isTesting, customRuleRevisionAttributes.isTesting)
        && Objects.equals(this.language, customRuleRevisionAttributes.language)
        && Objects.equals(this.severity, customRuleRevisionAttributes.severity)
        && Objects.equals(this.shortDescription, customRuleRevisionAttributes.shortDescription)
        && Objects.equals(this.shouldUseAiFix, customRuleRevisionAttributes.shouldUseAiFix)
        && Objects.equals(this.tags, customRuleRevisionAttributes.tags)
        && Objects.equals(this.tests, customRuleRevisionAttributes.tests)
        && Objects.equals(this.treeSitterQuery, customRuleRevisionAttributes.treeSitterQuery)
        && Objects.equals(this.versionId, customRuleRevisionAttributes.versionId)
        && Objects.equals(
            this.additionalProperties, customRuleRevisionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        arguments,
        category,
        checksum,
        code,
        createdAt,
        createdBy,
        creationMessage,
        cve,
        cwe,
        description,
        documentationUrl,
        isPublished,
        isTesting,
        language,
        severity,
        shortDescription,
        shouldUseAiFix,
        tags,
        tests,
        treeSitterQuery,
        versionId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CustomRuleRevisionAttributes {\n");
    sb.append("    arguments: ").append(toIndentedString(arguments)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    checksum: ").append(toIndentedString(checksum)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    creationMessage: ").append(toIndentedString(creationMessage)).append("\n");
    sb.append("    cve: ").append(toIndentedString(cve)).append("\n");
    sb.append("    cwe: ").append(toIndentedString(cwe)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    documentationUrl: ").append(toIndentedString(documentationUrl)).append("\n");
    sb.append("    isPublished: ").append(toIndentedString(isPublished)).append("\n");
    sb.append("    isTesting: ").append(toIndentedString(isTesting)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
    sb.append("    shortDescription: ").append(toIndentedString(shortDescription)).append("\n");
    sb.append("    shouldUseAiFix: ").append(toIndentedString(shouldUseAiFix)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    tests: ").append(toIndentedString(tests)).append("\n");
    sb.append("    treeSitterQuery: ").append(toIndentedString(treeSitterQuery)).append("\n");
    sb.append("    versionId: ").append(toIndentedString(versionId)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
        .append("\n");
    sb.append('}');
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
