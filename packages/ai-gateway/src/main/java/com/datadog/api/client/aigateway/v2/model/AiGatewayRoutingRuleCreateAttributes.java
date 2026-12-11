/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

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
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes used to create an AI Gateway routing rule. */
@JsonPropertyOrder({
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_DESCRIPTION,
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_DISPLAY_NAME,
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_FALLBACK_STATUS_CODES,
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_INITIAL_BINDINGS,
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_SLUG,
  AiGatewayRoutingRuleCreateAttributes.JSON_PROPERTY_TIERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AiGatewayRoutingRuleCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private JsonNullable<String> description = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DISPLAY_NAME = "display_name";
  private JsonNullable<String> displayName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_FALLBACK_STATUS_CODES = "fallback_status_codes";
  private List<AiGatewayRoutingRuleFallbackStatusCode> fallbackStatusCodes = null;

  public static final String JSON_PROPERTY_INITIAL_BINDINGS = "initial_bindings";
  private List<AiGatewayProviderInitialBinding> initialBindings = null;

  public static final String JSON_PROPERTY_SLUG = "slug";
  private String slug;

  public static final String JSON_PROPERTY_TIERS = "tiers";
  private List<AiGatewayRoutingRuleTierRequest> tiers = new ArrayList<>();

  public AiGatewayRoutingRuleCreateAttributes() {}

  @JsonCreator
  public AiGatewayRoutingRuleCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_SLUG) String slug,
      @JsonProperty(required = true, value = JSON_PROPERTY_TIERS)
          List<AiGatewayRoutingRuleTierRequest> tiers) {
    this.slug = slug;
    this.tiers = tiers;
    for (AiGatewayRoutingRuleTierRequest item : tiers) {
      this.unparsed |= item.unparsed;
    }
  }

  public AiGatewayRoutingRuleCreateAttributes description(String description) {
    this.description = JsonNullable.<String>of(description);
    return this;
  }

  /**
   * Optional description of what the routing rule is for. Up to 500 characters. Line breaks are
   * allowed. Leading and trailing spaces are trimmed, and a blank value is the same as none.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDescription() {
    return description.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDescription_JsonNullable() {
    return description;
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  public void setDescription_JsonNullable(JsonNullable<String> description) {
    this.description = description;
  }

  public void setDescription(String description) {
    this.description = JsonNullable.<String>of(description);
  }

  public AiGatewayRoutingRuleCreateAttributes displayName(String displayName) {
    this.displayName = JsonNullable.<String>of(displayName);
    return this;
  }

  /**
   * Optional human-readable name shown in place of the slug. Up to 100 characters on one line. Need
   * not be unique. Leading and trailing spaces are trimmed, and a blank value is the same as none.
   *
   * @return displayName
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDisplayName() {
    return displayName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDisplayName_JsonNullable() {
    return displayName;
  }

  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  public void setDisplayName_JsonNullable(JsonNullable<String> displayName) {
    this.displayName = displayName;
  }

  public void setDisplayName(String displayName) {
    this.displayName = JsonNullable.<String>of(displayName);
  }

  public AiGatewayRoutingRuleCreateAttributes fallbackStatusCodes(
      List<AiGatewayRoutingRuleFallbackStatusCode> fallbackStatusCodes) {
    this.fallbackStatusCodes = fallbackStatusCodes;
    return this;
  }

  public AiGatewayRoutingRuleCreateAttributes addFallbackStatusCodesItem(
      AiGatewayRoutingRuleFallbackStatusCode fallbackStatusCodesItem) {
    if (this.fallbackStatusCodes == null) {
      this.fallbackStatusCodes = new ArrayList<>();
    }
    this.fallbackStatusCodes.add(fallbackStatusCodesItem);
    this.unparsed |= !fallbackStatusCodesItem.isValid();
    return this;
  }

  /**
   * Provider statuses on which a request moves on to the rule's next target, as it does for 429 and
   * 5xx. Omit it or send an empty array to keep the default behavior, where these statuses are
   * returned to the caller. A request that every target rejects returns the last target's response.
   *
   * @return fallbackStatusCodes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FALLBACK_STATUS_CODES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AiGatewayRoutingRuleFallbackStatusCode> getFallbackStatusCodes() {
    return fallbackStatusCodes;
  }

  public void setFallbackStatusCodes(
      List<AiGatewayRoutingRuleFallbackStatusCode> fallbackStatusCodes) {
    this.fallbackStatusCodes = fallbackStatusCodes;
  }

  public AiGatewayRoutingRuleCreateAttributes initialBindings(
      List<AiGatewayProviderInitialBinding> initialBindings) {
    this.initialBindings = initialBindings;
    if (initialBindings != null) {
      for (AiGatewayProviderInitialBinding item : initialBindings) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public AiGatewayRoutingRuleCreateAttributes addInitialBindingsItem(
      AiGatewayProviderInitialBinding initialBindingsItem) {
    if (this.initialBindings == null) {
      this.initialBindings = new ArrayList<>();
    }
    this.initialBindings.add(initialBindingsItem);
    this.unparsed |= initialBindingsItem.unparsed;
    return this;
  }

  /**
   * Reserved for initial View and Edit permissions. Supplying this attribute returns HTTP 400 and
   * doesn't create the route. Create the route, then set its permissions through the restriction
   * policy API.
   *
   * @return initialBindings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INITIAL_BINDINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AiGatewayProviderInitialBinding> getInitialBindings() {
    return initialBindings;
  }

  public void setInitialBindings(List<AiGatewayProviderInitialBinding> initialBindings) {
    this.initialBindings = initialBindings;
    if (initialBindings != null) {
      for (AiGatewayProviderInitialBinding item : initialBindings) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public AiGatewayRoutingRuleCreateAttributes slug(String slug) {
    this.slug = slug;
    return this;
  }

  /**
   * Organization-unique resource slug.
   *
   * @return slug
   */
  @JsonProperty(JSON_PROPERTY_SLUG)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSlug() {
    return slug;
  }

  public void setSlug(String slug) {
    this.slug = slug;
  }

  public AiGatewayRoutingRuleCreateAttributes tiers(List<AiGatewayRoutingRuleTierRequest> tiers) {
    this.tiers = tiers;
    for (AiGatewayRoutingRuleTierRequest item : tiers) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public AiGatewayRoutingRuleCreateAttributes addTiersItem(
      AiGatewayRoutingRuleTierRequest tiersItem) {
    this.tiers.add(tiersItem);
    this.unparsed |= tiersItem.unparsed;
    return this;
  }

  /**
   * Gettiers
   *
   * @return tiers
   */
  @JsonProperty(JSON_PROPERTY_TIERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AiGatewayRoutingRuleTierRequest> getTiers() {
    return tiers;
  }

  public void setTiers(List<AiGatewayRoutingRuleTierRequest> tiers) {
    this.tiers = tiers;
    if (tiers != null) {
      for (AiGatewayRoutingRuleTierRequest item : tiers) {
        this.unparsed |= item.unparsed;
      }
    }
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
   * @return AiGatewayRoutingRuleCreateAttributes
   */
  @JsonAnySetter
  public AiGatewayRoutingRuleCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AiGatewayRoutingRuleCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiGatewayRoutingRuleCreateAttributes aiGatewayRoutingRuleCreateAttributes =
        (AiGatewayRoutingRuleCreateAttributes) o;
    return Objects.equals(this.description, aiGatewayRoutingRuleCreateAttributes.description)
        && Objects.equals(this.displayName, aiGatewayRoutingRuleCreateAttributes.displayName)
        && Objects.equals(
            this.fallbackStatusCodes, aiGatewayRoutingRuleCreateAttributes.fallbackStatusCodes)
        && Objects.equals(
            this.initialBindings, aiGatewayRoutingRuleCreateAttributes.initialBindings)
        && Objects.equals(this.slug, aiGatewayRoutingRuleCreateAttributes.slug)
        && Objects.equals(this.tiers, aiGatewayRoutingRuleCreateAttributes.tiers)
        && Objects.equals(
            this.additionalProperties, aiGatewayRoutingRuleCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description,
        displayName,
        fallbackStatusCodes,
        initialBindings,
        slug,
        tiers,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiGatewayRoutingRuleCreateAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    fallbackStatusCodes: ")
        .append(toIndentedString(fallbackStatusCodes))
        .append("\n");
    sb.append("    initialBindings: ").append(toIndentedString(initialBindings)).append("\n");
    sb.append("    slug: ").append(toIndentedString(slug)).append("\n");
    sb.append("    tiers: ").append(toIndentedString(tiers)).append("\n");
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
