/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of an entity risk score. */
@JsonPropertyOrder({
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ACCOUNT_IDS,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_BASE_RISK_SCORE,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_CHILD_ENTITY_COUNT,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_CONFIG_RISKS,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_METADATA,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_NAME,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_PROVIDERS,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_ROLES,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_SUB_TYPES,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_TYPE,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_ENTITY_TYPES,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_FIRST_DETECTED,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_IDENTITY_ATTRIBUTES,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_LAST_ACTIVITY_TITLE,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_LAST_DETECTED,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_RESOLVED_ENTITY_ID,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_RESOLVED_ENTITY_NAME,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_RESOURCE_I_DS,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_RISK_SCORE,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_RISK_SCORE_EVOLUTION,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_SEVERITY,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_SIGNALS_DETECTED,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_TOP_CONTRIBUTOR_NAMES,
  SecurityEntityRiskScoreAttributes.JSON_PROPERTY_TOP_CONTRIBUTOR_SCORES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityEntityRiskScoreAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNT_IDS = "accountIds";
  private List<String> accountIds = new ArrayList<>();

  public static final String JSON_PROPERTY_BASE_RISK_SCORE = "baseRiskScore";
  private Double baseRiskScore;

  public static final String JSON_PROPERTY_CHILD_ENTITY_COUNT = "childEntityCount";
  private Long childEntityCount;

  public static final String JSON_PROPERTY_CONFIG_RISKS = "configRisks";
  private SecurityEntityConfigRisks configRisks;

  public static final String JSON_PROPERTY_ENTITY_METADATA = "entityMetadata";
  private SecurityEntityMetadata entityMetadata;

  public static final String JSON_PROPERTY_ENTITY_NAME = "entityName";
  private String entityName;

  public static final String JSON_PROPERTY_ENTITY_PROVIDERS = "entityProviders";
  private List<String> entityProviders = new ArrayList<>();

  public static final String JSON_PROPERTY_ENTITY_ROLES = "entityRoles";
  private List<String> entityRoles = null;

  public static final String JSON_PROPERTY_ENTITY_SUB_TYPES = "entitySubTypes";
  private List<String> entitySubTypes = new ArrayList<>();

  public static final String JSON_PROPERTY_ENTITY_TYPE = "entityType";
  private String entityType;

  public static final String JSON_PROPERTY_ENTITY_TYPES = "entityTypes";
  private List<String> entityTypes = null;

  public static final String JSON_PROPERTY_FIRST_DETECTED = "firstDetected";
  private Long firstDetected;

  public static final String JSON_PROPERTY_IDENTITY_ATTRIBUTES = "identityAttributes";
  private SecurityEntityIdentityAttributes identityAttributes;

  public static final String JSON_PROPERTY_LAST_ACTIVITY_TITLE = "lastActivityTitle";
  private String lastActivityTitle;

  public static final String JSON_PROPERTY_LAST_DETECTED = "lastDetected";
  private Long lastDetected;

  public static final String JSON_PROPERTY_RESOLVED_ENTITY_ID = "resolvedEntityID";
  private String resolvedEntityId;

  public static final String JSON_PROPERTY_RESOLVED_ENTITY_NAME = "resolvedEntityName";
  private String resolvedEntityName;

  public static final String JSON_PROPERTY_RESOURCE_I_DS = "resourceIDs";
  private List<String> resourceIDs = null;

  public static final String JSON_PROPERTY_RISK_SCORE = "riskScore";
  private Double riskScore;

  public static final String JSON_PROPERTY_RISK_SCORE_EVOLUTION = "riskScoreEvolution";
  private Double riskScoreEvolution;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private SecurityEntityRiskScoreAttributesSeverity severity;

  public static final String JSON_PROPERTY_SIGNALS_DETECTED = "signalsDetected";
  private Long signalsDetected;

  public static final String JSON_PROPERTY_TOP_CONTRIBUTOR_NAMES = "topContributorNames";
  private List<String> topContributorNames = null;

  public static final String JSON_PROPERTY_TOP_CONTRIBUTOR_SCORES = "topContributorScores";
  private List<Double> topContributorScores = null;

  public SecurityEntityRiskScoreAttributes() {}

  @JsonCreator
  public SecurityEntityRiskScoreAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACCOUNT_IDS) List<String> accountIds,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONFIG_RISKS)
          SecurityEntityConfigRisks configRisks,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTITY_METADATA)
          SecurityEntityMetadata entityMetadata,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTITY_PROVIDERS)
          List<String> entityProviders,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENTITY_SUB_TYPES)
          List<String> entitySubTypes,
      @JsonProperty(required = true, value = JSON_PROPERTY_FIRST_DETECTED) Long firstDetected,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_ACTIVITY_TITLE)
          String lastActivityTitle,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_DETECTED) Long lastDetected,
      @JsonProperty(required = true, value = JSON_PROPERTY_RISK_SCORE) Double riskScore,
      @JsonProperty(required = true, value = JSON_PROPERTY_RISK_SCORE_EVOLUTION)
          Double riskScoreEvolution,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITY)
          SecurityEntityRiskScoreAttributesSeverity severity,
      @JsonProperty(required = true, value = JSON_PROPERTY_SIGNALS_DETECTED) Long signalsDetected) {
    this.accountIds = accountIds;
    this.configRisks = configRisks;
    this.unparsed |= configRisks.unparsed;
    this.entityMetadata = entityMetadata;
    this.unparsed |= entityMetadata.unparsed;
    this.entityProviders = entityProviders;
    this.entitySubTypes = entitySubTypes;
    this.firstDetected = firstDetected;
    this.lastActivityTitle = lastActivityTitle;
    this.lastDetected = lastDetected;
    this.riskScore = riskScore;
    this.riskScoreEvolution = riskScoreEvolution;
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    this.signalsDetected = signalsDetected;
  }

  public SecurityEntityRiskScoreAttributes accountIds(List<String> accountIds) {
    this.accountIds = accountIds;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addAccountIdsItem(String accountIdsItem) {
    this.accountIds.add(accountIdsItem);
    return this;
  }

  /**
   * Cloud account IDs associated with the entity.
   *
   * @return accountIds
   */
  @JsonProperty(JSON_PROPERTY_ACCOUNT_IDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getAccountIds() {
    return accountIds;
  }

  public void setAccountIds(List<String> accountIds) {
    this.accountIds = accountIds;
  }

  public SecurityEntityRiskScoreAttributes baseRiskScore(Double baseRiskScore) {
    this.baseRiskScore = baseRiskScore;
    return this;
  }

  /**
   * Pre-modifier risk score, before any entity-level multipliers are applied.
   *
   * @return baseRiskScore
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BASE_RISK_SCORE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getBaseRiskScore() {
    return baseRiskScore;
  }

  public void setBaseRiskScore(Double baseRiskScore) {
    this.baseRiskScore = baseRiskScore;
  }

  public SecurityEntityRiskScoreAttributes childEntityCount(Long childEntityCount) {
    this.childEntityCount = childEntityCount;
    return this;
  }

  /**
   * Number of raw entities collapsed under this resolved identity. Absent on unresolved rows.
   *
   * @return childEntityCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CHILD_ENTITY_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getChildEntityCount() {
    return childEntityCount;
  }

  public void setChildEntityCount(Long childEntityCount) {
    this.childEntityCount = childEntityCount;
  }

  public SecurityEntityRiskScoreAttributes configRisks(SecurityEntityConfigRisks configRisks) {
    this.configRisks = configRisks;
    this.unparsed |= configRisks.unparsed;
    return this;
  }

  /**
   * Configuration risks associated with the entity
   *
   * @return configRisks
   */
  @JsonProperty(JSON_PROPERTY_CONFIG_RISKS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityEntityConfigRisks getConfigRisks() {
    return configRisks;
  }

  public void setConfigRisks(SecurityEntityConfigRisks configRisks) {
    this.configRisks = configRisks;
    if (configRisks != null) {
      this.unparsed |= configRisks.unparsed;
    }
  }

  public SecurityEntityRiskScoreAttributes entityMetadata(SecurityEntityMetadata entityMetadata) {
    this.entityMetadata = entityMetadata;
    this.unparsed |= entityMetadata.unparsed;
    return this;
  }

  /**
   * Metadata about the entity from cloud providers
   *
   * @return entityMetadata
   */
  @JsonProperty(JSON_PROPERTY_ENTITY_METADATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityEntityMetadata getEntityMetadata() {
    return entityMetadata;
  }

  public void setEntityMetadata(SecurityEntityMetadata entityMetadata) {
    this.entityMetadata = entityMetadata;
    if (entityMetadata != null) {
      this.unparsed |= entityMetadata.unparsed;
    }
  }

  public SecurityEntityRiskScoreAttributes entityName(String entityName) {
    this.entityName = entityName;
    return this;
  }

  /**
   * Human-readable name of the entity.
   *
   * @return entityName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEntityName() {
    return entityName;
  }

  public void setEntityName(String entityName) {
    this.entityName = entityName;
  }

  public SecurityEntityRiskScoreAttributes entityProviders(List<String> entityProviders) {
    this.entityProviders = entityProviders;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addEntityProvidersItem(String entityProvidersItem) {
    this.entityProviders.add(entityProvidersItem);
    return this;
  }

  /**
   * Cloud providers associated with the entity.
   *
   * @return entityProviders
   */
  @JsonProperty(JSON_PROPERTY_ENTITY_PROVIDERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getEntityProviders() {
    return entityProviders;
  }

  public void setEntityProviders(List<String> entityProviders) {
    this.entityProviders = entityProviders;
  }

  public SecurityEntityRiskScoreAttributes entityRoles(List<String> entityRoles) {
    this.entityRoles = entityRoles;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addEntityRolesItem(String entityRolesItem) {
    if (this.entityRoles == null) {
      this.entityRoles = new ArrayList<>();
    }
    this.entityRoles.add(entityRolesItem);
    return this;
  }

  /**
   * Roles associated with the entity.
   *
   * @return entityRoles
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITY_ROLES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getEntityRoles() {
    return entityRoles;
  }

  public void setEntityRoles(List<String> entityRoles) {
    this.entityRoles = entityRoles;
  }

  public SecurityEntityRiskScoreAttributes entitySubTypes(List<String> entitySubTypes) {
    this.entitySubTypes = entitySubTypes;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addEntitySubTypesItem(String entitySubTypesItem) {
    this.entitySubTypes.add(entitySubTypesItem);
    return this;
  }

  /**
   * Sub-types associated with the entity.
   *
   * @return entitySubTypes
   */
  @JsonProperty(JSON_PROPERTY_ENTITY_SUB_TYPES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getEntitySubTypes() {
    return entitySubTypes;
  }

  public void setEntitySubTypes(List<String> entitySubTypes) {
    this.entitySubTypes = entitySubTypes;
  }

  public SecurityEntityRiskScoreAttributes entityType(String entityType) {
    this.entityType = entityType;
    return this;
  }

  /**
   * Type of the entity (for example, aws_iam_user, aws_ec2_instance).
   *
   * @return entityType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEntityType() {
    return entityType;
  }

  public void setEntityType(String entityType) {
    this.entityType = entityType;
  }

  public SecurityEntityRiskScoreAttributes entityTypes(List<String> entityTypes) {
    this.entityTypes = entityTypes;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addEntityTypesItem(String entityTypesItem) {
    if (this.entityTypes == null) {
      this.entityTypes = new ArrayList<>();
    }
    this.entityTypes.add(entityTypesItem);
    return this;
  }

  /**
   * All types associated with the entity.
   *
   * @return entityTypes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTITY_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getEntityTypes() {
    return entityTypes;
  }

  public void setEntityTypes(List<String> entityTypes) {
    this.entityTypes = entityTypes;
  }

  public SecurityEntityRiskScoreAttributes firstDetected(Long firstDetected) {
    this.firstDetected = firstDetected;
    return this;
  }

  /**
   * Timestamp when the entity was first detected (Unix milliseconds).
   *
   * @return firstDetected
   */
  @JsonProperty(JSON_PROPERTY_FIRST_DETECTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getFirstDetected() {
    return firstDetected;
  }

  public void setFirstDetected(Long firstDetected) {
    this.firstDetected = firstDetected;
  }

  public SecurityEntityRiskScoreAttributes identityAttributes(
      SecurityEntityIdentityAttributes identityAttributes) {
    this.identityAttributes = identityAttributes;
    this.unparsed |= identityAttributes.unparsed;
    return this;
  }

  /**
   * Identity-provider attributes associated with the entity. Every field is optional and only
   * present when the underlying identity source provides it. Array-valued fields can hold multiple
   * values when several identity sources map to the same entity.
   *
   * @return identityAttributes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IDENTITY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityEntityIdentityAttributes getIdentityAttributes() {
    return identityAttributes;
  }

  public void setIdentityAttributes(SecurityEntityIdentityAttributes identityAttributes) {
    this.identityAttributes = identityAttributes;
    if (identityAttributes != null) {
      this.unparsed |= identityAttributes.unparsed;
    }
  }

  public SecurityEntityRiskScoreAttributes lastActivityTitle(String lastActivityTitle) {
    this.lastActivityTitle = lastActivityTitle;
    return this;
  }

  /**
   * Title of the most recent signal detected for this entity.
   *
   * @return lastActivityTitle
   */
  @JsonProperty(JSON_PROPERTY_LAST_ACTIVITY_TITLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLastActivityTitle() {
    return lastActivityTitle;
  }

  public void setLastActivityTitle(String lastActivityTitle) {
    this.lastActivityTitle = lastActivityTitle;
  }

  public SecurityEntityRiskScoreAttributes lastDetected(Long lastDetected) {
    this.lastDetected = lastDetected;
    return this;
  }

  /**
   * Timestamp when the entity was last detected (Unix milliseconds).
   *
   * @return lastDetected
   */
  @JsonProperty(JSON_PROPERTY_LAST_DETECTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLastDetected() {
    return lastDetected;
  }

  public void setLastDetected(Long lastDetected) {
    this.lastDetected = lastDetected;
  }

  public SecurityEntityRiskScoreAttributes resolvedEntityId(String resolvedEntityId) {
    this.resolvedEntityId = resolvedEntityId;
    return this;
  }

  /**
   * Grouping key for entities resolved against an identity provider. Set to the resolved identity
   * (for example, an email address) for grouped rows, and absent for unresolved entities.
   *
   * @return resolvedEntityId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOLVED_ENTITY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResolvedEntityId() {
    return resolvedEntityId;
  }

  public void setResolvedEntityId(String resolvedEntityId) {
    this.resolvedEntityId = resolvedEntityId;
  }

  public SecurityEntityRiskScoreAttributes resolvedEntityName(String resolvedEntityName) {
    this.resolvedEntityName = resolvedEntityName;
    return this;
  }

  /**
   * Human-readable name of the resolved identity, when the row represents a group of entities
   * collapsed under a single identity.
   *
   * @return resolvedEntityName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOLVED_ENTITY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResolvedEntityName() {
    return resolvedEntityName;
  }

  public void setResolvedEntityName(String resolvedEntityName) {
    this.resolvedEntityName = resolvedEntityName;
  }

  public SecurityEntityRiskScoreAttributes resourceIDs(List<String> resourceIDs) {
    this.resourceIDs = resourceIDs;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addResourceIDsItem(String resourceIDsItem) {
    if (this.resourceIDs == null) {
      this.resourceIDs = new ArrayList<>();
    }
    this.resourceIDs.add(resourceIDsItem);
    return this;
  }

  /**
   * Identifiers of the cloud resources tied to the entity, collected from its security signals and
   * from its misconfiguration and identity-risk findings. Omitted when the entity has no linked
   * resources.
   *
   * @return resourceIDs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_I_DS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getResourceIDs() {
    return resourceIDs;
  }

  public void setResourceIDs(List<String> resourceIDs) {
    this.resourceIDs = resourceIDs;
  }

  public SecurityEntityRiskScoreAttributes riskScore(Double riskScore) {
    this.riskScore = riskScore;
    return this;
  }

  /**
   * Current risk score for the entity.
   *
   * @return riskScore
   */
  @JsonProperty(JSON_PROPERTY_RISK_SCORE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRiskScore() {
    return riskScore;
  }

  public void setRiskScore(Double riskScore) {
    this.riskScore = riskScore;
  }

  public SecurityEntityRiskScoreAttributes riskScoreEvolution(Double riskScoreEvolution) {
    this.riskScoreEvolution = riskScoreEvolution;
    return this;
  }

  /**
   * Change in risk score compared to previous period.
   *
   * @return riskScoreEvolution
   */
  @JsonProperty(JSON_PROPERTY_RISK_SCORE_EVOLUTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRiskScoreEvolution() {
    return riskScoreEvolution;
  }

  public void setRiskScoreEvolution(Double riskScoreEvolution) {
    this.riskScoreEvolution = riskScoreEvolution;
  }

  public SecurityEntityRiskScoreAttributes severity(
      SecurityEntityRiskScoreAttributesSeverity severity) {
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    return this;
  }

  /**
   * Severity level based on risk score
   *
   * @return severity
   */
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityEntityRiskScoreAttributesSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(SecurityEntityRiskScoreAttributesSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
  }

  public SecurityEntityRiskScoreAttributes signalsDetected(Long signalsDetected) {
    this.signalsDetected = signalsDetected;
    return this;
  }

  /**
   * Number of risk-contributing security signals detected for this entity.
   *
   * @return signalsDetected
   */
  @JsonProperty(JSON_PROPERTY_SIGNALS_DETECTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSignalsDetected() {
    return signalsDetected;
  }

  public void setSignalsDetected(Long signalsDetected) {
    this.signalsDetected = signalsDetected;
  }

  public SecurityEntityRiskScoreAttributes topContributorNames(List<String> topContributorNames) {
    this.topContributorNames = topContributorNames;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addTopContributorNamesItem(
      String topContributorNamesItem) {
    if (this.topContributorNames == null) {
      this.topContributorNames = new ArrayList<>();
    }
    this.topContributorNames.add(topContributorNamesItem);
    return this;
  }

  /**
   * Names of the top contributing entities, ordered by contribution. Populated only in grouped-mode
   * responses.
   *
   * @return topContributorNames
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOP_CONTRIBUTOR_NAMES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTopContributorNames() {
    return topContributorNames;
  }

  public void setTopContributorNames(List<String> topContributorNames) {
    this.topContributorNames = topContributorNames;
  }

  public SecurityEntityRiskScoreAttributes topContributorScores(List<Double> topContributorScores) {
    this.topContributorScores = topContributorScores;
    return this;
  }

  public SecurityEntityRiskScoreAttributes addTopContributorScoresItem(
      Double topContributorScoresItem) {
    if (this.topContributorScores == null) {
      this.topContributorScores = new ArrayList<>();
    }
    this.topContributorScores.add(topContributorScoresItem);
    return this;
  }

  /**
   * Risk scores of the top contributing entities, aligned by index with the top contributor names.
   * Populated only in grouped-mode responses.
   *
   * @return topContributorScores
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOP_CONTRIBUTOR_SCORES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Double> getTopContributorScores() {
    return topContributorScores;
  }

  public void setTopContributorScores(List<Double> topContributorScores) {
    this.topContributorScores = topContributorScores;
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
   * @return SecurityEntityRiskScoreAttributes
   */
  @JsonAnySetter
  public SecurityEntityRiskScoreAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityEntityRiskScoreAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityEntityRiskScoreAttributes securityEntityRiskScoreAttributes =
        (SecurityEntityRiskScoreAttributes) o;
    return Objects.equals(this.accountIds, securityEntityRiskScoreAttributes.accountIds)
        && Objects.equals(this.baseRiskScore, securityEntityRiskScoreAttributes.baseRiskScore)
        && Objects.equals(this.childEntityCount, securityEntityRiskScoreAttributes.childEntityCount)
        && Objects.equals(this.configRisks, securityEntityRiskScoreAttributes.configRisks)
        && Objects.equals(this.entityMetadata, securityEntityRiskScoreAttributes.entityMetadata)
        && Objects.equals(this.entityName, securityEntityRiskScoreAttributes.entityName)
        && Objects.equals(this.entityProviders, securityEntityRiskScoreAttributes.entityProviders)
        && Objects.equals(this.entityRoles, securityEntityRiskScoreAttributes.entityRoles)
        && Objects.equals(this.entitySubTypes, securityEntityRiskScoreAttributes.entitySubTypes)
        && Objects.equals(this.entityType, securityEntityRiskScoreAttributes.entityType)
        && Objects.equals(this.entityTypes, securityEntityRiskScoreAttributes.entityTypes)
        && Objects.equals(this.firstDetected, securityEntityRiskScoreAttributes.firstDetected)
        && Objects.equals(
            this.identityAttributes, securityEntityRiskScoreAttributes.identityAttributes)
        && Objects.equals(
            this.lastActivityTitle, securityEntityRiskScoreAttributes.lastActivityTitle)
        && Objects.equals(this.lastDetected, securityEntityRiskScoreAttributes.lastDetected)
        && Objects.equals(this.resolvedEntityId, securityEntityRiskScoreAttributes.resolvedEntityId)
        && Objects.equals(
            this.resolvedEntityName, securityEntityRiskScoreAttributes.resolvedEntityName)
        && Objects.equals(this.resourceIDs, securityEntityRiskScoreAttributes.resourceIDs)
        && Objects.equals(this.riskScore, securityEntityRiskScoreAttributes.riskScore)
        && Objects.equals(
            this.riskScoreEvolution, securityEntityRiskScoreAttributes.riskScoreEvolution)
        && Objects.equals(this.severity, securityEntityRiskScoreAttributes.severity)
        && Objects.equals(this.signalsDetected, securityEntityRiskScoreAttributes.signalsDetected)
        && Objects.equals(
            this.topContributorNames, securityEntityRiskScoreAttributes.topContributorNames)
        && Objects.equals(
            this.topContributorScores, securityEntityRiskScoreAttributes.topContributorScores)
        && Objects.equals(
            this.additionalProperties, securityEntityRiskScoreAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        accountIds,
        baseRiskScore,
        childEntityCount,
        configRisks,
        entityMetadata,
        entityName,
        entityProviders,
        entityRoles,
        entitySubTypes,
        entityType,
        entityTypes,
        firstDetected,
        identityAttributes,
        lastActivityTitle,
        lastDetected,
        resolvedEntityId,
        resolvedEntityName,
        resourceIDs,
        riskScore,
        riskScoreEvolution,
        severity,
        signalsDetected,
        topContributorNames,
        topContributorScores,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityEntityRiskScoreAttributes {\n");
    sb.append("    accountIds: ").append(toIndentedString(accountIds)).append("\n");
    sb.append("    baseRiskScore: ").append(toIndentedString(baseRiskScore)).append("\n");
    sb.append("    childEntityCount: ").append(toIndentedString(childEntityCount)).append("\n");
    sb.append("    configRisks: ").append(toIndentedString(configRisks)).append("\n");
    sb.append("    entityMetadata: ").append(toIndentedString(entityMetadata)).append("\n");
    sb.append("    entityName: ").append(toIndentedString(entityName)).append("\n");
    sb.append("    entityProviders: ").append(toIndentedString(entityProviders)).append("\n");
    sb.append("    entityRoles: ").append(toIndentedString(entityRoles)).append("\n");
    sb.append("    entitySubTypes: ").append(toIndentedString(entitySubTypes)).append("\n");
    sb.append("    entityType: ").append(toIndentedString(entityType)).append("\n");
    sb.append("    entityTypes: ").append(toIndentedString(entityTypes)).append("\n");
    sb.append("    firstDetected: ").append(toIndentedString(firstDetected)).append("\n");
    sb.append("    identityAttributes: ").append(toIndentedString(identityAttributes)).append("\n");
    sb.append("    lastActivityTitle: ").append(toIndentedString(lastActivityTitle)).append("\n");
    sb.append("    lastDetected: ").append(toIndentedString(lastDetected)).append("\n");
    sb.append("    resolvedEntityId: ").append(toIndentedString(resolvedEntityId)).append("\n");
    sb.append("    resolvedEntityName: ").append(toIndentedString(resolvedEntityName)).append("\n");
    sb.append("    resourceIDs: ").append(toIndentedString(resourceIDs)).append("\n");
    sb.append("    riskScore: ").append(toIndentedString(riskScore)).append("\n");
    sb.append("    riskScoreEvolution: ").append(toIndentedString(riskScoreEvolution)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
    sb.append("    signalsDetected: ").append(toIndentedString(signalsDetected)).append("\n");
    sb.append("    topContributorNames: ")
        .append(toIndentedString(topContributorNames))
        .append("\n");
    sb.append("    topContributorScores: ")
        .append(toIndentedString(topContributorScores))
        .append("\n");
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
