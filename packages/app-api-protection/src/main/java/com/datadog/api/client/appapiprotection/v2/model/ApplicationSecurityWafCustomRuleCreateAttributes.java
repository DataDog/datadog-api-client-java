/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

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

/** Create a new WAF custom rule. */
@JsonPropertyOrder({
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_ACTION,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_BLOCKING,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_CONDITIONS,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_ENABLED,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_EXPIRE_AT_SECONDS,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_NAME,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_OUTPUT,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_PATH_GLOB,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_POLICIES,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_SCOPE,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_TAGS,
  ApplicationSecurityWafCustomRuleCreateAttributes.JSON_PROPERTY_TRANSFORMERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityWafCustomRuleCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION = "action";
  private ApplicationSecurityWafCustomRuleAction action;

  public static final String JSON_PROPERTY_BLOCKING = "blocking";
  private Boolean blocking;

  public static final String JSON_PROPERTY_CONDITIONS = "conditions";
  private List<ApplicationSecurityWafCustomRuleCondition> conditions = new ArrayList<>();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_EXPIRE_AT_SECONDS = "expire_at_seconds";
  private Long expireAtSeconds;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_OUTPUT = "output";
  private ApplicationSecurityWafCustomRuleOutput output;

  public static final String JSON_PROPERTY_PATH_GLOB = "path_glob";
  private String pathGlob;

  public static final String JSON_PROPERTY_POLICIES = "policies";
  private List<ApplicationSecurityWafCustomRulePolicy> policies = null;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private List<ApplicationSecurityWafCustomRuleScope> scope = null;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private ApplicationSecurityWafCustomRuleTags tags;

  public static final String JSON_PROPERTY_TRANSFORMERS = "transformers";
  private List<ApplicationSecurityWafCustomRuleTransformer> transformers = null;

  public ApplicationSecurityWafCustomRuleCreateAttributes() {}

  @JsonCreator
  public ApplicationSecurityWafCustomRuleCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_BLOCKING) Boolean blocking,
      @JsonProperty(required = true, value = JSON_PROPERTY_CONDITIONS)
          List<ApplicationSecurityWafCustomRuleCondition> conditions,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS)
          ApplicationSecurityWafCustomRuleTags tags) {
    this.blocking = blocking;
    this.conditions = conditions;
    for (ApplicationSecurityWafCustomRuleCondition item : conditions) {
      this.unparsed |= item.unparsed;
    }
    this.enabled = enabled;
    this.name = name;
    this.tags = tags;
    this.unparsed |= tags.unparsed;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes action(
      ApplicationSecurityWafCustomRuleAction action) {
    this.action = action;
    this.unparsed |= action.unparsed;
    return this;
  }

  /**
   * The action to take when the WAF custom rule blocks a request. Cannot be combined with <code>
   * output</code>.
   *
   * @return action
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityWafCustomRuleAction getAction() {
    return action;
  }

  public void setAction(ApplicationSecurityWafCustomRuleAction action) {
    this.action = action;
    if (action != null) {
      this.unparsed |= action.unparsed;
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes blocking(Boolean blocking) {
    this.blocking = blocking;
    return this;
  }

  /**
   * Indicates whether the WAF custom rule will block the request. A <code>business_logic</code>
   * rule cannot be blocking.
   *
   * @return blocking
   */
  @JsonProperty(JSON_PROPERTY_BLOCKING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getBlocking() {
    return blocking;
  }

  public void setBlocking(Boolean blocking) {
    this.blocking = blocking;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes conditions(
      List<ApplicationSecurityWafCustomRuleCondition> conditions) {
    this.conditions = conditions;
    for (ApplicationSecurityWafCustomRuleCondition item : conditions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes addConditionsItem(
      ApplicationSecurityWafCustomRuleCondition conditionsItem) {
    this.conditions.add(conditionsItem);
    this.unparsed |= conditionsItem.unparsed;
    return this;
  }

  /**
   * Conditions for which the WAF Custom Rule will triggers, all conditions needs to match in order
   * for the WAF rule to trigger
   *
   * @return conditions
   */
  @JsonProperty(JSON_PROPERTY_CONDITIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ApplicationSecurityWafCustomRuleCondition> getConditions() {
    return conditions;
  }

  public void setConditions(List<ApplicationSecurityWafCustomRuleCondition> conditions) {
    this.conditions = conditions;
    if (conditions != null) {
      for (ApplicationSecurityWafCustomRuleCondition item : conditions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Indicates whether the WAF custom rule is enabled.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes expireAtSeconds(Long expireAtSeconds) {
    this.expireAtSeconds = expireAtSeconds;
    return this;
  }

  /**
   * The Unix timestamp, in seconds, at which the WAF custom rule expires.
   *
   * @return expireAtSeconds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPIRE_AT_SECONDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getExpireAtSeconds() {
    return expireAtSeconds;
  }

  public void setExpireAtSeconds(Long expireAtSeconds) {
    this.expireAtSeconds = expireAtSeconds;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the WAF custom rule. If another rule has the same name, the rule is renamed to
   * <code>&lt;name&gt; - N</code>, with <code>N</code> the first number that makes the name unique.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes output(
      ApplicationSecurityWafCustomRuleOutput output) {
    this.output = output;
    this.unparsed |= output.unparsed;
    return this;
  }

  /**
   * What the WAF custom rule produces when it matches, instead of an action. Cannot be combined
   * with <code>action</code>.
   *
   * @return output
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityWafCustomRuleOutput getOutput() {
    return output;
  }

  public void setOutput(ApplicationSecurityWafCustomRuleOutput output) {
    this.output = output;
    if (output != null) {
      this.unparsed |= output.unparsed;
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes pathGlob(String pathGlob) {
    this.pathGlob = pathGlob;
    return this;
  }

  /**
   * The path glob for the WAF custom rule.
   *
   * @return pathGlob
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PATH_GLOB)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPathGlob() {
    return pathGlob;
  }

  public void setPathGlob(String pathGlob) {
    this.pathGlob = pathGlob;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes policies(
      List<ApplicationSecurityWafCustomRulePolicy> policies) {
    this.policies = policies;
    if (policies != null) {
      for (ApplicationSecurityWafCustomRulePolicy item : policies) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes addPoliciesItem(
      ApplicationSecurityWafCustomRulePolicy policiesItem) {
    if (this.policies == null) {
      this.policies = new ArrayList<>();
    }
    this.policies.add(policiesItem);
    this.unparsed |= policiesItem.unparsed;
    return this;
  }

  /**
   * Per-policy settings of the WAF custom rule.
   *
   * @return policies
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICIES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ApplicationSecurityWafCustomRulePolicy> getPolicies() {
    return policies;
  }

  public void setPolicies(List<ApplicationSecurityWafCustomRulePolicy> policies) {
    this.policies = policies;
    if (policies != null) {
      for (ApplicationSecurityWafCustomRulePolicy item : policies) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes scope(
      List<ApplicationSecurityWafCustomRuleScope> scope) {
    this.scope = scope;
    if (scope != null) {
      for (ApplicationSecurityWafCustomRuleScope item : scope) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes addScopeItem(
      ApplicationSecurityWafCustomRuleScope scopeItem) {
    if (this.scope == null) {
      this.scope = new ArrayList<>();
    }
    this.scope.add(scopeItem);
    this.unparsed |= scopeItem.unparsed;
    return this;
  }

  /**
   * The scope of the WAF custom rule.
   *
   * @return scope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ApplicationSecurityWafCustomRuleScope> getScope() {
    return scope;
  }

  public void setScope(List<ApplicationSecurityWafCustomRuleScope> scope) {
    this.scope = scope;
    if (scope != null) {
      for (ApplicationSecurityWafCustomRuleScope item : scope) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes tags(
      ApplicationSecurityWafCustomRuleTags tags) {
    this.tags = tags;
    this.unparsed |= tags.unparsed;
    return this;
  }

  /**
   * Tags associated with the WAF Custom Rule. The concatenation of category and type will form the
   * security activity field associated with the traces.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ApplicationSecurityWafCustomRuleTags getTags() {
    return tags;
  }

  public void setTags(ApplicationSecurityWafCustomRuleTags tags) {
    this.tags = tags;
    if (tags != null) {
      this.unparsed |= tags.unparsed;
    }
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes transformers(
      List<ApplicationSecurityWafCustomRuleTransformer> transformers) {
    this.transformers = transformers;
    return this;
  }

  public ApplicationSecurityWafCustomRuleCreateAttributes addTransformersItem(
      ApplicationSecurityWafCustomRuleTransformer transformersItem) {
    if (this.transformers == null) {
      this.transformers = new ArrayList<>();
    }
    this.transformers.add(transformersItem);
    this.unparsed |= !transformersItem.isValid();
    return this;
  }

  /**
   * The transformers applied to the inputs before the conditions are evaluated. At most 10.
   *
   * @return transformers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TRANSFORMERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ApplicationSecurityWafCustomRuleTransformer> getTransformers() {
    return transformers;
  }

  public void setTransformers(List<ApplicationSecurityWafCustomRuleTransformer> transformers) {
    this.transformers = transformers;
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
   * @return ApplicationSecurityWafCustomRuleCreateAttributes
   */
  @JsonAnySetter
  public ApplicationSecurityWafCustomRuleCreateAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this ApplicationSecurityWafCustomRuleCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityWafCustomRuleCreateAttributes
        applicationSecurityWafCustomRuleCreateAttributes =
            (ApplicationSecurityWafCustomRuleCreateAttributes) o;
    return Objects.equals(this.action, applicationSecurityWafCustomRuleCreateAttributes.action)
        && Objects.equals(this.blocking, applicationSecurityWafCustomRuleCreateAttributes.blocking)
        && Objects.equals(
            this.conditions, applicationSecurityWafCustomRuleCreateAttributes.conditions)
        && Objects.equals(this.enabled, applicationSecurityWafCustomRuleCreateAttributes.enabled)
        && Objects.equals(
            this.expireAtSeconds, applicationSecurityWafCustomRuleCreateAttributes.expireAtSeconds)
        && Objects.equals(this.name, applicationSecurityWafCustomRuleCreateAttributes.name)
        && Objects.equals(this.output, applicationSecurityWafCustomRuleCreateAttributes.output)
        && Objects.equals(this.pathGlob, applicationSecurityWafCustomRuleCreateAttributes.pathGlob)
        && Objects.equals(this.policies, applicationSecurityWafCustomRuleCreateAttributes.policies)
        && Objects.equals(this.scope, applicationSecurityWafCustomRuleCreateAttributes.scope)
        && Objects.equals(this.tags, applicationSecurityWafCustomRuleCreateAttributes.tags)
        && Objects.equals(
            this.transformers, applicationSecurityWafCustomRuleCreateAttributes.transformers)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityWafCustomRuleCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        action,
        blocking,
        conditions,
        enabled,
        expireAtSeconds,
        name,
        output,
        pathGlob,
        policies,
        scope,
        tags,
        transformers,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityWafCustomRuleCreateAttributes {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    blocking: ").append(toIndentedString(blocking)).append("\n");
    sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    expireAtSeconds: ").append(toIndentedString(expireAtSeconds)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    output: ").append(toIndentedString(output)).append("\n");
    sb.append("    pathGlob: ").append(toIndentedString(pathGlob)).append("\n");
    sb.append("    policies: ").append(toIndentedString(policies)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    transformers: ").append(toIndentedString(transformers)).append("\n");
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
