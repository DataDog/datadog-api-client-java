/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.statuspages.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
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

/** The attributes of a status page. */
@JsonPropertyOrder({
  StatusPageDataAttributes.JSON_PROPERTY_COMPANY_LOGO,
  StatusPageDataAttributes.JSON_PROPERTY_COMPONENTS,
  StatusPageDataAttributes.JSON_PROPERTY_CREATED_AT,
  StatusPageDataAttributes.JSON_PROPERTY_CUSTOM_DOMAIN,
  StatusPageDataAttributes.JSON_PROPERTY_CUSTOM_DOMAIN_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_DOMAIN_PREFIX,
  StatusPageDataAttributes.JSON_PROPERTY_EMAIL_HEADER_IMAGE,
  StatusPageDataAttributes.JSON_PROPERTY_EMAIL_NOTIFICATIONS_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_FAVICON,
  StatusPageDataAttributes.JSON_PROPERTY_MODIFIED_AT,
  StatusPageDataAttributes.JSON_PROPERTY_MS_TEAMS_SUBSCRIPTIONS_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_NAME,
  StatusPageDataAttributes.JSON_PROPERTY_PAGE_URL,
  StatusPageDataAttributes.JSON_PROPERTY_RSS_FEED_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_SLACK_APP_ICON,
  StatusPageDataAttributes.JSON_PROPERTY_SLACK_SUBSCRIPTIONS_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_SUBSCRIPTIONS_ENABLED,
  StatusPageDataAttributes.JSON_PROPERTY_TYPE,
  StatusPageDataAttributes.JSON_PROPERTY_VISUALIZATION_LAYOUT,
  StatusPageDataAttributes.JSON_PROPERTY_VISUALIZATION_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class StatusPageDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPANY_LOGO = "company_logo";
  private JsonNullable<String> companyLogo = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_COMPONENTS = "components";
  private List<StatusPageDataAttributesComponentsItems> components = null;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CUSTOM_DOMAIN = "custom_domain";
  private JsonNullable<String> customDomain = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CUSTOM_DOMAIN_ENABLED = "custom_domain_enabled";
  private Boolean customDomainEnabled;

  public static final String JSON_PROPERTY_DOMAIN_PREFIX = "domain_prefix";
  private String domainPrefix;

  public static final String JSON_PROPERTY_EMAIL_HEADER_IMAGE = "email_header_image";
  private JsonNullable<String> emailHeaderImage = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_EMAIL_NOTIFICATIONS_ENABLED =
      "email_notifications_enabled";
  private Boolean emailNotificationsEnabled;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_FAVICON = "favicon";
  private JsonNullable<String> favicon = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_MS_TEAMS_SUBSCRIPTIONS_ENABLED =
      "ms_teams_subscriptions_enabled";
  private Boolean msTeamsSubscriptionsEnabled;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PAGE_URL = "page_url";
  private String pageUrl;

  public static final String JSON_PROPERTY_RSS_FEED_ENABLED = "rss_feed_enabled";
  private Boolean rssFeedEnabled;

  public static final String JSON_PROPERTY_SLACK_APP_ICON = "slack_app_icon";
  private JsonNullable<String> slackAppIcon = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_SLACK_SUBSCRIPTIONS_ENABLED =
      "slack_subscriptions_enabled";
  private Boolean slackSubscriptionsEnabled;

  public static final String JSON_PROPERTY_SUBSCRIPTIONS_ENABLED = "subscriptions_enabled";
  private Boolean subscriptionsEnabled;

  public static final String JSON_PROPERTY_TYPE = "type";
  private CreateStatusPageRequestDataAttributesType type;

  public static final String JSON_PROPERTY_VISUALIZATION_LAYOUT = "visualization_layout";
  private CreateStatusPageRequestDataAttributesVisualizationLayout visualizationLayout;

  public static final String JSON_PROPERTY_VISUALIZATION_TYPE = "visualization_type";
  private CreateStatusPageRequestDataAttributesVisualizationType visualizationType;

  public StatusPageDataAttributes companyLogo(String companyLogo) {
    this.companyLogo = JsonNullable.<String>of(companyLogo);
    return this;
  }

  /**
   * Base64-encoded image data displayed on the status page.
   *
   * @return companyLogo
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCompanyLogo() {
    return companyLogo.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COMPANY_LOGO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCompanyLogo_JsonNullable() {
    return companyLogo;
  }

  @JsonProperty(JSON_PROPERTY_COMPANY_LOGO)
  public void setCompanyLogo_JsonNullable(JsonNullable<String> companyLogo) {
    this.companyLogo = companyLogo;
  }

  public void setCompanyLogo(String companyLogo) {
    this.companyLogo = JsonNullable.<String>of(companyLogo);
  }

  public StatusPageDataAttributes components(
      List<StatusPageDataAttributesComponentsItems> components) {
    this.components = components;
    if (components != null) {
      for (StatusPageDataAttributesComponentsItems item : components) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public StatusPageDataAttributes addComponentsItem(
      StatusPageDataAttributesComponentsItems componentsItem) {
    if (this.components == null) {
      this.components = new ArrayList<>();
    }
    this.components.add(componentsItem);
    this.unparsed |= componentsItem.unparsed;
    return this;
  }

  /**
   * Components displayed on the status page.
   *
   * @return components
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPONENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<StatusPageDataAttributesComponentsItems> getComponents() {
    return components;
  }

  public void setComponents(List<StatusPageDataAttributesComponentsItems> components) {
    this.components = components;
    if (components != null) {
      for (StatusPageDataAttributesComponentsItems item : components) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public StatusPageDataAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Timestamp of when the status page was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public StatusPageDataAttributes customDomain(String customDomain) {
    this.customDomain = JsonNullable.<String>of(customDomain);
    return this;
  }

  /**
   * If configured, the url that the status page is accessible at.
   *
   * @return customDomain
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCustomDomain() {
    return customDomain.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CUSTOM_DOMAIN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCustomDomain_JsonNullable() {
    return customDomain;
  }

  @JsonProperty(JSON_PROPERTY_CUSTOM_DOMAIN)
  public void setCustomDomain_JsonNullable(JsonNullable<String> customDomain) {
    this.customDomain = customDomain;
  }

  public void setCustomDomain(String customDomain) {
    this.customDomain = JsonNullable.<String>of(customDomain);
  }

  public StatusPageDataAttributes customDomainEnabled(Boolean customDomainEnabled) {
    this.customDomainEnabled = customDomainEnabled;
    return this;
  }

  /**
   * Whether the custom domain is configured.
   *
   * @return customDomainEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM_DOMAIN_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCustomDomainEnabled() {
    return customDomainEnabled;
  }

  public void setCustomDomainEnabled(Boolean customDomainEnabled) {
    this.customDomainEnabled = customDomainEnabled;
  }

  public StatusPageDataAttributes domainPrefix(String domainPrefix) {
    this.domainPrefix = domainPrefix;
    return this;
  }

  /**
   * The subdomain of the status page URL. Public pages use <code>
   * https://{domain_prefix}.statuspage.datadoghq.com</code>, while private pages use <code>
   * https://{domain_prefix}.private.statuspage.datadoghq.com</code>. Globally unique across Datadog
   * Status Pages.
   *
   * @return domainPrefix
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DOMAIN_PREFIX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDomainPrefix() {
    return domainPrefix;
  }

  public void setDomainPrefix(String domainPrefix) {
    this.domainPrefix = domainPrefix;
  }

  public StatusPageDataAttributes emailHeaderImage(String emailHeaderImage) {
    this.emailHeaderImage = JsonNullable.<String>of(emailHeaderImage);
    return this;
  }

  /**
   * Base64-encoded image data included in email notifications sent to status page subscribers.
   *
   * @return emailHeaderImage
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getEmailHeaderImage() {
    return emailHeaderImage.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EMAIL_HEADER_IMAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getEmailHeaderImage_JsonNullable() {
    return emailHeaderImage;
  }

  @JsonProperty(JSON_PROPERTY_EMAIL_HEADER_IMAGE)
  public void setEmailHeaderImage_JsonNullable(JsonNullable<String> emailHeaderImage) {
    this.emailHeaderImage = emailHeaderImage;
  }

  public void setEmailHeaderImage(String emailHeaderImage) {
    this.emailHeaderImage = JsonNullable.<String>of(emailHeaderImage);
  }

  public StatusPageDataAttributes emailNotificationsEnabled(Boolean emailNotificationsEnabled) {
    this.emailNotificationsEnabled = emailNotificationsEnabled;
    return this;
  }

  /**
   * Whether email notifications are enabled for the status page. Must be enabled when <code>
   * subscriptions_enabled</code> is <code>true</code>.
   *
   * @return emailNotificationsEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EMAIL_NOTIFICATIONS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEmailNotificationsEnabled() {
    return emailNotificationsEnabled;
  }

  public void setEmailNotificationsEnabled(Boolean emailNotificationsEnabled) {
    this.emailNotificationsEnabled = emailNotificationsEnabled;
  }

  public StatusPageDataAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the status page is enabled.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public StatusPageDataAttributes favicon(String favicon) {
    this.favicon = JsonNullable.<String>of(favicon);
    return this;
  }

  /**
   * Base64-encoded image data displayed in the browser tab.
   *
   * @return favicon
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getFavicon() {
    return favicon.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FAVICON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getFavicon_JsonNullable() {
    return favicon;
  }

  @JsonProperty(JSON_PROPERTY_FAVICON)
  public void setFavicon_JsonNullable(JsonNullable<String> favicon) {
    this.favicon = favicon;
  }

  public void setFavicon(String favicon) {
    this.favicon = JsonNullable.<String>of(favicon);
  }

  public StatusPageDataAttributes modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * Timestamp of when the status page was last modified.
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public StatusPageDataAttributes msTeamsSubscriptionsEnabled(Boolean msTeamsSubscriptionsEnabled) {
    this.msTeamsSubscriptionsEnabled = msTeamsSubscriptionsEnabled;
    return this;
  }

  /**
   * Whether Microsoft Teams subscriptions are enabled for the status page.
   *
   * @return msTeamsSubscriptionsEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MS_TEAMS_SUBSCRIPTIONS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getMsTeamsSubscriptionsEnabled() {
    return msTeamsSubscriptionsEnabled;
  }

  public void setMsTeamsSubscriptionsEnabled(Boolean msTeamsSubscriptionsEnabled) {
    this.msTeamsSubscriptionsEnabled = msTeamsSubscriptionsEnabled;
  }

  public StatusPageDataAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the status page.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public StatusPageDataAttributes pageUrl(String pageUrl) {
    this.pageUrl = pageUrl;
    return this;
  }

  /**
   * The url that the status page is accessible at.
   *
   * @return pageUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PAGE_URL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPageUrl() {
    return pageUrl;
  }

  public void setPageUrl(String pageUrl) {
    this.pageUrl = pageUrl;
  }

  public StatusPageDataAttributes rssFeedEnabled(Boolean rssFeedEnabled) {
    this.rssFeedEnabled = rssFeedEnabled;
    return this;
  }

  /**
   * Whether the RSS feed is enabled for the status page.
   *
   * @return rssFeedEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RSS_FEED_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getRssFeedEnabled() {
    return rssFeedEnabled;
  }

  public void setRssFeedEnabled(Boolean rssFeedEnabled) {
    this.rssFeedEnabled = rssFeedEnabled;
  }

  public StatusPageDataAttributes slackAppIcon(String slackAppIcon) {
    this.slackAppIcon = JsonNullable.<String>of(slackAppIcon);
    return this;
  }

  /**
   * The Slack app icon URL for the status page.
   *
   * @return slackAppIcon
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getSlackAppIcon() {
    return slackAppIcon.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SLACK_APP_ICON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getSlackAppIcon_JsonNullable() {
    return slackAppIcon;
  }

  @JsonProperty(JSON_PROPERTY_SLACK_APP_ICON)
  public void setSlackAppIcon_JsonNullable(JsonNullable<String> slackAppIcon) {
    this.slackAppIcon = slackAppIcon;
  }

  public void setSlackAppIcon(String slackAppIcon) {
    this.slackAppIcon = JsonNullable.<String>of(slackAppIcon);
  }

  public StatusPageDataAttributes slackSubscriptionsEnabled(Boolean slackSubscriptionsEnabled) {
    this.slackSubscriptionsEnabled = slackSubscriptionsEnabled;
    return this;
  }

  /**
   * Whether Slack subscriptions are enabled for the status page.
   *
   * @return slackSubscriptionsEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SLACK_SUBSCRIPTIONS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSlackSubscriptionsEnabled() {
    return slackSubscriptionsEnabled;
  }

  public void setSlackSubscriptionsEnabled(Boolean slackSubscriptionsEnabled) {
    this.slackSubscriptionsEnabled = slackSubscriptionsEnabled;
  }

  public StatusPageDataAttributes subscriptionsEnabled(Boolean subscriptionsEnabled) {
    this.subscriptionsEnabled = subscriptionsEnabled;
    return this;
  }

  /**
   * Whether users can subscribe to the status page.
   *
   * @return subscriptionsEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUBSCRIPTIONS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSubscriptionsEnabled() {
    return subscriptionsEnabled;
  }

  public void setSubscriptionsEnabled(Boolean subscriptionsEnabled) {
    this.subscriptionsEnabled = subscriptionsEnabled;
  }

  public StatusPageDataAttributes type(CreateStatusPageRequestDataAttributesType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type of the status page controlling how the status page is accessed. Public pages are
   * accessible to anyone, internal pages are accessible to authenticated users in the Datadog
   * organization, and private pages are accessible only to users matching an allow email access
   * policy and no deny email access policy.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CreateStatusPageRequestDataAttributesType getType() {
    return type;
  }

  public void setType(CreateStatusPageRequestDataAttributesType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public StatusPageDataAttributes visualizationLayout(
      CreateStatusPageRequestDataAttributesVisualizationLayout visualizationLayout) {
    this.visualizationLayout = visualizationLayout;
    this.unparsed |= !visualizationLayout.isValid();
    return this;
  }

  /**
   * The layout of components on the status page. Defaults to <code>list</code>. <code>grid</code>
   * requires <code>visualization_type</code> to be <code>component_name_only</code>; changing
   * <code>visualization_type</code> to any other value resets the layout to <code>list</code>.
   *
   * @return visualizationLayout
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VISUALIZATION_LAYOUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CreateStatusPageRequestDataAttributesVisualizationLayout getVisualizationLayout() {
    return visualizationLayout;
  }

  public void setVisualizationLayout(
      CreateStatusPageRequestDataAttributesVisualizationLayout visualizationLayout) {
    if (!visualizationLayout.isValid()) {
      this.unparsed = true;
    }
    this.visualizationLayout = visualizationLayout;
  }

  public StatusPageDataAttributes visualizationType(
      CreateStatusPageRequestDataAttributesVisualizationType visualizationType) {
    this.visualizationType = visualizationType;
    this.unparsed |= !visualizationType.isValid();
    return this;
  }

  /**
   * The visualization type of the status page.
   *
   * @return visualizationType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VISUALIZATION_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CreateStatusPageRequestDataAttributesVisualizationType getVisualizationType() {
    return visualizationType;
  }

  public void setVisualizationType(
      CreateStatusPageRequestDataAttributesVisualizationType visualizationType) {
    if (!visualizationType.isValid()) {
      this.unparsed = true;
    }
    this.visualizationType = visualizationType;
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
   * @return StatusPageDataAttributes
   */
  @JsonAnySetter
  public StatusPageDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this StatusPageDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    StatusPageDataAttributes statusPageDataAttributes = (StatusPageDataAttributes) o;
    return Objects.equals(this.companyLogo, statusPageDataAttributes.companyLogo)
        && Objects.equals(this.components, statusPageDataAttributes.components)
        && Objects.equals(this.createdAt, statusPageDataAttributes.createdAt)
        && Objects.equals(this.customDomain, statusPageDataAttributes.customDomain)
        && Objects.equals(this.customDomainEnabled, statusPageDataAttributes.customDomainEnabled)
        && Objects.equals(this.domainPrefix, statusPageDataAttributes.domainPrefix)
        && Objects.equals(this.emailHeaderImage, statusPageDataAttributes.emailHeaderImage)
        && Objects.equals(
            this.emailNotificationsEnabled, statusPageDataAttributes.emailNotificationsEnabled)
        && Objects.equals(this.enabled, statusPageDataAttributes.enabled)
        && Objects.equals(this.favicon, statusPageDataAttributes.favicon)
        && Objects.equals(this.modifiedAt, statusPageDataAttributes.modifiedAt)
        && Objects.equals(
            this.msTeamsSubscriptionsEnabled, statusPageDataAttributes.msTeamsSubscriptionsEnabled)
        && Objects.equals(this.name, statusPageDataAttributes.name)
        && Objects.equals(this.pageUrl, statusPageDataAttributes.pageUrl)
        && Objects.equals(this.rssFeedEnabled, statusPageDataAttributes.rssFeedEnabled)
        && Objects.equals(this.slackAppIcon, statusPageDataAttributes.slackAppIcon)
        && Objects.equals(
            this.slackSubscriptionsEnabled, statusPageDataAttributes.slackSubscriptionsEnabled)
        && Objects.equals(this.subscriptionsEnabled, statusPageDataAttributes.subscriptionsEnabled)
        && Objects.equals(this.type, statusPageDataAttributes.type)
        && Objects.equals(this.visualizationLayout, statusPageDataAttributes.visualizationLayout)
        && Objects.equals(this.visualizationType, statusPageDataAttributes.visualizationType)
        && Objects.equals(this.additionalProperties, statusPageDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        companyLogo,
        components,
        createdAt,
        customDomain,
        customDomainEnabled,
        domainPrefix,
        emailHeaderImage,
        emailNotificationsEnabled,
        enabled,
        favicon,
        modifiedAt,
        msTeamsSubscriptionsEnabled,
        name,
        pageUrl,
        rssFeedEnabled,
        slackAppIcon,
        slackSubscriptionsEnabled,
        subscriptionsEnabled,
        type,
        visualizationLayout,
        visualizationType,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class StatusPageDataAttributes {\n");
    sb.append("    companyLogo: ").append(toIndentedString(companyLogo)).append("\n");
    sb.append("    components: ").append(toIndentedString(components)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    customDomain: ").append(toIndentedString(customDomain)).append("\n");
    sb.append("    customDomainEnabled: ")
        .append(toIndentedString(customDomainEnabled))
        .append("\n");
    sb.append("    domainPrefix: ").append(toIndentedString(domainPrefix)).append("\n");
    sb.append("    emailHeaderImage: ").append(toIndentedString(emailHeaderImage)).append("\n");
    sb.append("    emailNotificationsEnabled: ")
        .append(toIndentedString(emailNotificationsEnabled))
        .append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    favicon: ").append(toIndentedString(favicon)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    msTeamsSubscriptionsEnabled: ")
        .append(toIndentedString(msTeamsSubscriptionsEnabled))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    pageUrl: ").append(toIndentedString(pageUrl)).append("\n");
    sb.append("    rssFeedEnabled: ").append(toIndentedString(rssFeedEnabled)).append("\n");
    sb.append("    slackAppIcon: ").append(toIndentedString(slackAppIcon)).append("\n");
    sb.append("    slackSubscriptionsEnabled: ")
        .append(toIndentedString(slackSubscriptionsEnabled))
        .append("\n");
    sb.append("    subscriptionsEnabled: ")
        .append(toIndentedString(subscriptionsEnabled))
        .append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    visualizationLayout: ")
        .append(toIndentedString(visualizationLayout))
        .append("\n");
    sb.append("    visualizationType: ").append(toIndentedString(visualizationType)).append("\n");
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
