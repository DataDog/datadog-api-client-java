/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.statuspages.v2.model;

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

/** The supported attributes for creating a status page. */
@JsonPropertyOrder({
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_COMPANY_LOGO,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_COMPONENTS,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_DOMAIN_PREFIX,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_EMAIL_HEADER_IMAGE,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_EMAIL_NOTIFICATIONS_ENABLED,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_FAVICON,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_MS_TEAMS_SUBSCRIPTIONS_ENABLED,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_NAME,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_RSS_FEED_ENABLED,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_SLACK_APP_ICON,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_SLACK_SUBSCRIPTIONS_ENABLED,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_SUBSCRIPTIONS_ENABLED,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_TYPE,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_VISUALIZATION_LAYOUT,
  CreateStatusPageRequestDataAttributes.JSON_PROPERTY_VISUALIZATION_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CreateStatusPageRequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPANY_LOGO = "company_logo";
  private String companyLogo;

  public static final String JSON_PROPERTY_COMPONENTS = "components";
  private List<CreateStatusPageRequestDataAttributesComponentsItems> components = null;

  public static final String JSON_PROPERTY_DOMAIN_PREFIX = "domain_prefix";
  private String domainPrefix;

  public static final String JSON_PROPERTY_EMAIL_HEADER_IMAGE = "email_header_image";
  private String emailHeaderImage;

  public static final String JSON_PROPERTY_EMAIL_NOTIFICATIONS_ENABLED =
      "email_notifications_enabled";
  private Boolean emailNotificationsEnabled;

  public static final String JSON_PROPERTY_FAVICON = "favicon";
  private String favicon;

  public static final String JSON_PROPERTY_MS_TEAMS_SUBSCRIPTIONS_ENABLED =
      "ms_teams_subscriptions_enabled";
  private Boolean msTeamsSubscriptionsEnabled;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_RSS_FEED_ENABLED = "rss_feed_enabled";
  private Boolean rssFeedEnabled;

  public static final String JSON_PROPERTY_SLACK_APP_ICON = "slack_app_icon";
  private String slackAppIcon;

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

  public CreateStatusPageRequestDataAttributes() {}

  @JsonCreator
  public CreateStatusPageRequestDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_DOMAIN_PREFIX) String domainPrefix,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          CreateStatusPageRequestDataAttributesType type,
      @JsonProperty(required = true, value = JSON_PROPERTY_VISUALIZATION_TYPE)
          CreateStatusPageRequestDataAttributesVisualizationType visualizationType) {
    this.domainPrefix = domainPrefix;
    this.name = name;
    this.type = type;
    this.unparsed |= !type.isValid();
    this.visualizationType = visualizationType;
    this.unparsed |= !visualizationType.isValid();
  }

  public CreateStatusPageRequestDataAttributes companyLogo(String companyLogo) {
    this.companyLogo = companyLogo;
    return this;
  }

  /**
   * The base64-encoded image data displayed on the status page.
   *
   * @return companyLogo
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPANY_LOGO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCompanyLogo() {
    return companyLogo;
  }

  public void setCompanyLogo(String companyLogo) {
    this.companyLogo = companyLogo;
  }

  public CreateStatusPageRequestDataAttributes components(
      List<CreateStatusPageRequestDataAttributesComponentsItems> components) {
    this.components = components;
    if (components != null) {
      for (CreateStatusPageRequestDataAttributesComponentsItems item : components) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public CreateStatusPageRequestDataAttributes addComponentsItem(
      CreateStatusPageRequestDataAttributesComponentsItems componentsItem) {
    if (this.components == null) {
      this.components = new ArrayList<>();
    }
    this.components.add(componentsItem);
    this.unparsed |= componentsItem.unparsed;
    return this;
  }

  /**
   * The components displayed on the status page.
   *
   * @return components
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPONENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CreateStatusPageRequestDataAttributesComponentsItems> getComponents() {
    return components;
  }

  public void setComponents(List<CreateStatusPageRequestDataAttributesComponentsItems> components) {
    this.components = components;
    if (components != null) {
      for (CreateStatusPageRequestDataAttributesComponentsItems item : components) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CreateStatusPageRequestDataAttributes domainPrefix(String domainPrefix) {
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
  @JsonProperty(JSON_PROPERTY_DOMAIN_PREFIX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDomainPrefix() {
    return domainPrefix;
  }

  public void setDomainPrefix(String domainPrefix) {
    this.domainPrefix = domainPrefix;
  }

  public CreateStatusPageRequestDataAttributes emailHeaderImage(String emailHeaderImage) {
    this.emailHeaderImage = emailHeaderImage;
    return this;
  }

  /**
   * Base64-encoded image data included in email notifications sent to status page subscribers.
   *
   * @return emailHeaderImage
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EMAIL_HEADER_IMAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEmailHeaderImage() {
    return emailHeaderImage;
  }

  public void setEmailHeaderImage(String emailHeaderImage) {
    this.emailHeaderImage = emailHeaderImage;
  }

  public CreateStatusPageRequestDataAttributes emailNotificationsEnabled(
      Boolean emailNotificationsEnabled) {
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

  public CreateStatusPageRequestDataAttributes favicon(String favicon) {
    this.favicon = favicon;
    return this;
  }

  /**
   * Base64-encoded image data displayed in the browser tab.
   *
   * @return favicon
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FAVICON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFavicon() {
    return favicon;
  }

  public void setFavicon(String favicon) {
    this.favicon = favicon;
  }

  public CreateStatusPageRequestDataAttributes msTeamsSubscriptionsEnabled(
      Boolean msTeamsSubscriptionsEnabled) {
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

  public CreateStatusPageRequestDataAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the status page.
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

  public CreateStatusPageRequestDataAttributes rssFeedEnabled(Boolean rssFeedEnabled) {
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

  public CreateStatusPageRequestDataAttributes slackAppIcon(String slackAppIcon) {
    this.slackAppIcon = slackAppIcon;
    return this;
  }

  /**
   * The base64-encoded image data used as the Slack app icon.
   *
   * @return slackAppIcon
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SLACK_APP_ICON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSlackAppIcon() {
    return slackAppIcon;
  }

  public void setSlackAppIcon(String slackAppIcon) {
    this.slackAppIcon = slackAppIcon;
  }

  public CreateStatusPageRequestDataAttributes slackSubscriptionsEnabled(
      Boolean slackSubscriptionsEnabled) {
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

  public CreateStatusPageRequestDataAttributes subscriptionsEnabled(Boolean subscriptionsEnabled) {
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

  public CreateStatusPageRequestDataAttributes type(
      CreateStatusPageRequestDataAttributesType type) {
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
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CreateStatusPageRequestDataAttributesType getType() {
    return type;
  }

  public void setType(CreateStatusPageRequestDataAttributesType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public CreateStatusPageRequestDataAttributes visualizationLayout(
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

  public CreateStatusPageRequestDataAttributes visualizationType(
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
  @JsonProperty(JSON_PROPERTY_VISUALIZATION_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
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
   * @return CreateStatusPageRequestDataAttributes
   */
  @JsonAnySetter
  public CreateStatusPageRequestDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CreateStatusPageRequestDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateStatusPageRequestDataAttributes createStatusPageRequestDataAttributes =
        (CreateStatusPageRequestDataAttributes) o;
    return Objects.equals(this.companyLogo, createStatusPageRequestDataAttributes.companyLogo)
        && Objects.equals(this.components, createStatusPageRequestDataAttributes.components)
        && Objects.equals(this.domainPrefix, createStatusPageRequestDataAttributes.domainPrefix)
        && Objects.equals(
            this.emailHeaderImage, createStatusPageRequestDataAttributes.emailHeaderImage)
        && Objects.equals(
            this.emailNotificationsEnabled,
            createStatusPageRequestDataAttributes.emailNotificationsEnabled)
        && Objects.equals(this.favicon, createStatusPageRequestDataAttributes.favicon)
        && Objects.equals(
            this.msTeamsSubscriptionsEnabled,
            createStatusPageRequestDataAttributes.msTeamsSubscriptionsEnabled)
        && Objects.equals(this.name, createStatusPageRequestDataAttributes.name)
        && Objects.equals(this.rssFeedEnabled, createStatusPageRequestDataAttributes.rssFeedEnabled)
        && Objects.equals(this.slackAppIcon, createStatusPageRequestDataAttributes.slackAppIcon)
        && Objects.equals(
            this.slackSubscriptionsEnabled,
            createStatusPageRequestDataAttributes.slackSubscriptionsEnabled)
        && Objects.equals(
            this.subscriptionsEnabled, createStatusPageRequestDataAttributes.subscriptionsEnabled)
        && Objects.equals(this.type, createStatusPageRequestDataAttributes.type)
        && Objects.equals(
            this.visualizationLayout, createStatusPageRequestDataAttributes.visualizationLayout)
        && Objects.equals(
            this.visualizationType, createStatusPageRequestDataAttributes.visualizationType)
        && Objects.equals(
            this.additionalProperties, createStatusPageRequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        companyLogo,
        components,
        domainPrefix,
        emailHeaderImage,
        emailNotificationsEnabled,
        favicon,
        msTeamsSubscriptionsEnabled,
        name,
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
    sb.append("class CreateStatusPageRequestDataAttributes {\n");
    sb.append("    companyLogo: ").append(toIndentedString(companyLogo)).append("\n");
    sb.append("    components: ").append(toIndentedString(components)).append("\n");
    sb.append("    domainPrefix: ").append(toIndentedString(domainPrefix)).append("\n");
    sb.append("    emailHeaderImage: ").append(toIndentedString(emailHeaderImage)).append("\n");
    sb.append("    emailNotificationsEnabled: ")
        .append(toIndentedString(emailNotificationsEnabled))
        .append("\n");
    sb.append("    favicon: ").append(toIndentedString(favicon)).append("\n");
    sb.append("    msTeamsSubscriptionsEnabled: ")
        .append(toIndentedString(msTeamsSubscriptionsEnabled))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
