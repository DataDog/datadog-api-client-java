/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Identity-provider attributes associated with the entity. Every field is optional and only present
 * when the underlying identity source provides it. Array-valued fields can hold multiple values
 * when several identity sources map to the same entity.
 */
@JsonPropertyOrder({
  SecurityEntityIdentityAttributes.JSON_PROPERTY_ACCOUNT_STATUS,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_ACCOUNT_STATUS_DETAIL,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_CREATION_TIME,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_DEPARTMENT,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_IDENTITY_SOURCE,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_JOB_TITLE,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_LAST_PASSWORD_CHANGE,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_LAST_SEEN,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_MFA_ENFORCED,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_MFA_ENROLLED,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_OFFICE_LOCATION,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_PRINCIPAL_ID,
  SecurityEntityIdentityAttributes.JSON_PROPERTY_USER_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityEntityIdentityAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNT_STATUS = "accountStatus";
  private List<String> accountStatus = null;

  public static final String JSON_PROPERTY_ACCOUNT_STATUS_DETAIL = "accountStatusDetail";
  private List<String> accountStatusDetail = null;

  public static final String JSON_PROPERTY_CREATION_TIME = "creationTime";
  private List<Long> creationTime = null;

  public static final String JSON_PROPERTY_DEPARTMENT = "department";
  private List<String> department = null;

  public static final String JSON_PROPERTY_IDENTITY_SOURCE = "identitySource";
  private List<String> identitySource = null;

  public static final String JSON_PROPERTY_JOB_TITLE = "jobTitle";
  private List<String> jobTitle = null;

  public static final String JSON_PROPERTY_LAST_PASSWORD_CHANGE = "lastPasswordChange";
  private List<Long> lastPasswordChange = null;

  public static final String JSON_PROPERTY_LAST_SEEN = "lastSeen";
  private List<Long> lastSeen = null;

  public static final String JSON_PROPERTY_MFA_ENFORCED = "mfaEnforced";
  private List<String> mfaEnforced = null;

  public static final String JSON_PROPERTY_MFA_ENROLLED = "mfaEnrolled";
  private List<String> mfaEnrolled = null;

  public static final String JSON_PROPERTY_OFFICE_LOCATION = "officeLocation";
  private List<String> officeLocation = null;

  public static final String JSON_PROPERTY_PRINCIPAL_ID = "principalId";
  private String principalId;

  public static final String JSON_PROPERTY_USER_TYPE = "userType";
  private List<String> userType = null;

  public SecurityEntityIdentityAttributes accountStatus(List<String> accountStatus) {
    this.accountStatus = accountStatus;
    return this;
  }

  public SecurityEntityIdentityAttributes addAccountStatusItem(String accountStatusItem) {
    if (this.accountStatus == null) {
      this.accountStatus = new ArrayList<>();
    }
    this.accountStatus.add(accountStatusItem);
    return this;
  }

  /**
   * Account statuses reported by identity providers.
   *
   * @return accountStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACCOUNT_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getAccountStatus() {
    return accountStatus;
  }

  public void setAccountStatus(List<String> accountStatus) {
    this.accountStatus = accountStatus;
  }

  public SecurityEntityIdentityAttributes accountStatusDetail(List<String> accountStatusDetail) {
    this.accountStatusDetail = accountStatusDetail;
    return this;
  }

  public SecurityEntityIdentityAttributes addAccountStatusDetailItem(
      String accountStatusDetailItem) {
    if (this.accountStatusDetail == null) {
      this.accountStatusDetail = new ArrayList<>();
    }
    this.accountStatusDetail.add(accountStatusDetailItem);
    return this;
  }

  /**
   * Account status details reported by identity providers.
   *
   * @return accountStatusDetail
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACCOUNT_STATUS_DETAIL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getAccountStatusDetail() {
    return accountStatusDetail;
  }

  public void setAccountStatusDetail(List<String> accountStatusDetail) {
    this.accountStatusDetail = accountStatusDetail;
  }

  public SecurityEntityIdentityAttributes creationTime(List<Long> creationTime) {
    this.creationTime = creationTime;
    return this;
  }

  public SecurityEntityIdentityAttributes addCreationTimeItem(Long creationTimeItem) {
    if (this.creationTime == null) {
      this.creationTime = new ArrayList<>();
    }
    this.creationTime.add(creationTimeItem);
    return this;
  }

  /**
   * Timestamps at which the identity was created, one per identity source.
   *
   * @return creationTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATION_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getCreationTime() {
    return creationTime;
  }

  public void setCreationTime(List<Long> creationTime) {
    this.creationTime = creationTime;
  }

  public SecurityEntityIdentityAttributes department(List<String> department) {
    this.department = department;
    return this;
  }

  public SecurityEntityIdentityAttributes addDepartmentItem(String departmentItem) {
    if (this.department == null) {
      this.department = new ArrayList<>();
    }
    this.department.add(departmentItem);
    return this;
  }

  /**
   * Departments reported by identity providers.
   *
   * @return department
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPARTMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getDepartment() {
    return department;
  }

  public void setDepartment(List<String> department) {
    this.department = department;
  }

  public SecurityEntityIdentityAttributes identitySource(List<String> identitySource) {
    this.identitySource = identitySource;
    return this;
  }

  public SecurityEntityIdentityAttributes addIdentitySourceItem(String identitySourceItem) {
    if (this.identitySource == null) {
      this.identitySource = new ArrayList<>();
    }
    this.identitySource.add(identitySourceItem);
    return this;
  }

  /**
   * Identity providers that surfaced this entity.
   *
   * @return identitySource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IDENTITY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getIdentitySource() {
    return identitySource;
  }

  public void setIdentitySource(List<String> identitySource) {
    this.identitySource = identitySource;
  }

  public SecurityEntityIdentityAttributes jobTitle(List<String> jobTitle) {
    this.jobTitle = jobTitle;
    return this;
  }

  public SecurityEntityIdentityAttributes addJobTitleItem(String jobTitleItem) {
    if (this.jobTitle == null) {
      this.jobTitle = new ArrayList<>();
    }
    this.jobTitle.add(jobTitleItem);
    return this;
  }

  /**
   * Job titles reported by identity providers.
   *
   * @return jobTitle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_JOB_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getJobTitle() {
    return jobTitle;
  }

  public void setJobTitle(List<String> jobTitle) {
    this.jobTitle = jobTitle;
  }

  public SecurityEntityIdentityAttributes lastPasswordChange(List<Long> lastPasswordChange) {
    this.lastPasswordChange = lastPasswordChange;
    return this;
  }

  public SecurityEntityIdentityAttributes addLastPasswordChangeItem(Long lastPasswordChangeItem) {
    if (this.lastPasswordChange == null) {
      this.lastPasswordChange = new ArrayList<>();
    }
    this.lastPasswordChange.add(lastPasswordChangeItem);
    return this;
  }

  /**
   * Timestamps of the last password change, one per identity source.
   *
   * @return lastPasswordChange
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_PASSWORD_CHANGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getLastPasswordChange() {
    return lastPasswordChange;
  }

  public void setLastPasswordChange(List<Long> lastPasswordChange) {
    this.lastPasswordChange = lastPasswordChange;
  }

  public SecurityEntityIdentityAttributes lastSeen(List<Long> lastSeen) {
    this.lastSeen = lastSeen;
    return this;
  }

  public SecurityEntityIdentityAttributes addLastSeenItem(Long lastSeenItem) {
    if (this.lastSeen == null) {
      this.lastSeen = new ArrayList<>();
    }
    this.lastSeen.add(lastSeenItem);
    return this;
  }

  /**
   * Timestamps at which the identity was last seen, one per identity source.
   *
   * @return lastSeen
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_SEEN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getLastSeen() {
    return lastSeen;
  }

  public void setLastSeen(List<Long> lastSeen) {
    this.lastSeen = lastSeen;
  }

  public SecurityEntityIdentityAttributes mfaEnforced(List<String> mfaEnforced) {
    this.mfaEnforced = mfaEnforced;
    return this;
  }

  public SecurityEntityIdentityAttributes addMfaEnforcedItem(String mfaEnforcedItem) {
    if (this.mfaEnforced == null) {
      this.mfaEnforced = new ArrayList<>();
    }
    this.mfaEnforced.add(mfaEnforcedItem);
    return this;
  }

  /**
   * MFA enforcement flags reported by identity providers.
   *
   * @return mfaEnforced
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MFA_ENFORCED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMfaEnforced() {
    return mfaEnforced;
  }

  public void setMfaEnforced(List<String> mfaEnforced) {
    this.mfaEnforced = mfaEnforced;
  }

  public SecurityEntityIdentityAttributes mfaEnrolled(List<String> mfaEnrolled) {
    this.mfaEnrolled = mfaEnrolled;
    return this;
  }

  public SecurityEntityIdentityAttributes addMfaEnrolledItem(String mfaEnrolledItem) {
    if (this.mfaEnrolled == null) {
      this.mfaEnrolled = new ArrayList<>();
    }
    this.mfaEnrolled.add(mfaEnrolledItem);
    return this;
  }

  /**
   * MFA enrollment flags reported by identity providers.
   *
   * @return mfaEnrolled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MFA_ENROLLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMfaEnrolled() {
    return mfaEnrolled;
  }

  public void setMfaEnrolled(List<String> mfaEnrolled) {
    this.mfaEnrolled = mfaEnrolled;
  }

  public SecurityEntityIdentityAttributes officeLocation(List<String> officeLocation) {
    this.officeLocation = officeLocation;
    return this;
  }

  public SecurityEntityIdentityAttributes addOfficeLocationItem(String officeLocationItem) {
    if (this.officeLocation == null) {
      this.officeLocation = new ArrayList<>();
    }
    this.officeLocation.add(officeLocationItem);
    return this;
  }

  /**
   * Office locations reported by identity providers.
   *
   * @return officeLocation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OFFICE_LOCATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getOfficeLocation() {
    return officeLocation;
  }

  public void setOfficeLocation(List<String> officeLocation) {
    this.officeLocation = officeLocation;
  }

  public SecurityEntityIdentityAttributes principalId(String principalId) {
    this.principalId = principalId;
    return this;
  }

  /**
   * Principal identifier used by the identity provider.
   *
   * @return principalId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRINCIPAL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPrincipalId() {
    return principalId;
  }

  public void setPrincipalId(String principalId) {
    this.principalId = principalId;
  }

  public SecurityEntityIdentityAttributes userType(List<String> userType) {
    this.userType = userType;
    return this;
  }

  public SecurityEntityIdentityAttributes addUserTypeItem(String userTypeItem) {
    if (this.userType == null) {
      this.userType = new ArrayList<>();
    }
    this.userType.add(userTypeItem);
    return this;
  }

  /**
   * User types reported by identity providers.
   *
   * @return userType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USER_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getUserType() {
    return userType;
  }

  public void setUserType(List<String> userType) {
    this.userType = userType;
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
   * @return SecurityEntityIdentityAttributes
   */
  @JsonAnySetter
  public SecurityEntityIdentityAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityEntityIdentityAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityEntityIdentityAttributes securityEntityIdentityAttributes =
        (SecurityEntityIdentityAttributes) o;
    return Objects.equals(this.accountStatus, securityEntityIdentityAttributes.accountStatus)
        && Objects.equals(
            this.accountStatusDetail, securityEntityIdentityAttributes.accountStatusDetail)
        && Objects.equals(this.creationTime, securityEntityIdentityAttributes.creationTime)
        && Objects.equals(this.department, securityEntityIdentityAttributes.department)
        && Objects.equals(this.identitySource, securityEntityIdentityAttributes.identitySource)
        && Objects.equals(this.jobTitle, securityEntityIdentityAttributes.jobTitle)
        && Objects.equals(
            this.lastPasswordChange, securityEntityIdentityAttributes.lastPasswordChange)
        && Objects.equals(this.lastSeen, securityEntityIdentityAttributes.lastSeen)
        && Objects.equals(this.mfaEnforced, securityEntityIdentityAttributes.mfaEnforced)
        && Objects.equals(this.mfaEnrolled, securityEntityIdentityAttributes.mfaEnrolled)
        && Objects.equals(this.officeLocation, securityEntityIdentityAttributes.officeLocation)
        && Objects.equals(this.principalId, securityEntityIdentityAttributes.principalId)
        && Objects.equals(this.userType, securityEntityIdentityAttributes.userType)
        && Objects.equals(
            this.additionalProperties, securityEntityIdentityAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        accountStatus,
        accountStatusDetail,
        creationTime,
        department,
        identitySource,
        jobTitle,
        lastPasswordChange,
        lastSeen,
        mfaEnforced,
        mfaEnrolled,
        officeLocation,
        principalId,
        userType,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityEntityIdentityAttributes {\n");
    sb.append("    accountStatus: ").append(toIndentedString(accountStatus)).append("\n");
    sb.append("    accountStatusDetail: ")
        .append(toIndentedString(accountStatusDetail))
        .append("\n");
    sb.append("    creationTime: ").append(toIndentedString(creationTime)).append("\n");
    sb.append("    department: ").append(toIndentedString(department)).append("\n");
    sb.append("    identitySource: ").append(toIndentedString(identitySource)).append("\n");
    sb.append("    jobTitle: ").append(toIndentedString(jobTitle)).append("\n");
    sb.append("    lastPasswordChange: ").append(toIndentedString(lastPasswordChange)).append("\n");
    sb.append("    lastSeen: ").append(toIndentedString(lastSeen)).append("\n");
    sb.append("    mfaEnforced: ").append(toIndentedString(mfaEnforced)).append("\n");
    sb.append("    mfaEnrolled: ").append(toIndentedString(mfaEnrolled)).append("\n");
    sb.append("    officeLocation: ").append(toIndentedString(officeLocation)).append("\n");
    sb.append("    principalId: ").append(toIndentedString(principalId)).append("\n");
    sb.append("    userType: ").append(toIndentedString(userType)).append("\n");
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
