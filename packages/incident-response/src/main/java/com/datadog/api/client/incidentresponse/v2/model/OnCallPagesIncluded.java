/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.incidentresponse.v2.model;

import com.datadog.api.client.core.AbstractOpenApiSchema;
import com.datadog.api.client.core.JSON;
import com.datadog.api.client.core.UnparsedObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import jakarta.ws.rs.core.GenericType;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
@JsonDeserialize(using = OnCallPagesIncluded.OnCallPagesIncludedDeserializer.class)
@JsonSerialize(using = OnCallPagesIncluded.OnCallPagesIncludedSerializer.class)
public class OnCallPagesIncluded extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(OnCallPagesIncluded.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class OnCallPagesIncludedSerializer extends StdSerializer<OnCallPagesIncluded> {
    public OnCallPagesIncludedSerializer(Class<OnCallPagesIncluded> t) {
      super(t);
    }

    public OnCallPagesIncludedSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OnCallPagesIncluded value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class OnCallPagesIncludedDeserializer extends StdDeserializer<OnCallPagesIncluded> {
    public OnCallPagesIncludedDeserializer() {
      this(OnCallPagesIncluded.class);
    }

    public OnCallPagesIncludedDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public OnCallPagesIncluded deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ScheduleUser
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScheduleUser.class.equals(Integer.class)
            || ScheduleUser.class.equals(Long.class)
            || ScheduleUser.class.equals(Float.class)
            || ScheduleUser.class.equals(Double.class)
            || ScheduleUser.class.equals(Boolean.class)
            || ScheduleUser.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScheduleUser.class.equals(Integer.class) || ScheduleUser.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScheduleUser.class.equals(Float.class) || ScheduleUser.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScheduleUser.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScheduleUser.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ScheduleUser.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScheduleUser) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScheduleUser'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ScheduleUser'", e);
      }

      // deserialize TeamReference
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TeamReference.class.equals(Integer.class)
            || TeamReference.class.equals(Long.class)
            || TeamReference.class.equals(Float.class)
            || TeamReference.class.equals(Double.class)
            || TeamReference.class.equals(Boolean.class)
            || TeamReference.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TeamReference.class.equals(Integer.class)
                        || TeamReference.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TeamReference.class.equals(Float.class)
                        || TeamReference.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TeamReference.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TeamReference.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TeamReference.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TeamReference) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TeamReference'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TeamReference'", e);
      }

      // deserialize OnCallPageScheduledAction
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (OnCallPageScheduledAction.class.equals(Integer.class)
            || OnCallPageScheduledAction.class.equals(Long.class)
            || OnCallPageScheduledAction.class.equals(Float.class)
            || OnCallPageScheduledAction.class.equals(Double.class)
            || OnCallPageScheduledAction.class.equals(Boolean.class)
            || OnCallPageScheduledAction.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((OnCallPageScheduledAction.class.equals(Integer.class)
                        || OnCallPageScheduledAction.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((OnCallPageScheduledAction.class.equals(Float.class)
                        || OnCallPageScheduledAction.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (OnCallPageScheduledAction.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (OnCallPageScheduledAction.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(OnCallPageScheduledAction.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((OnCallPageScheduledAction) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'OnCallPageScheduledAction'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'OnCallPageScheduledAction'", e);
      }

      // deserialize OnCallPageLink
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (OnCallPageLink.class.equals(Integer.class)
            || OnCallPageLink.class.equals(Long.class)
            || OnCallPageLink.class.equals(Float.class)
            || OnCallPageLink.class.equals(Double.class)
            || OnCallPageLink.class.equals(Boolean.class)
            || OnCallPageLink.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((OnCallPageLink.class.equals(Integer.class)
                        || OnCallPageLink.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((OnCallPageLink.class.equals(Float.class)
                        || OnCallPageLink.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (OnCallPageLink.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (OnCallPageLink.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(OnCallPageLink.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((OnCallPageLink) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'OnCallPageLink'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'OnCallPageLink'", e);
      }

      OnCallPagesIncluded ret = new OnCallPagesIncluded();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else {
        Map<String, Object> res =
            new ObjectMapper()
                .readValue(
                    tree.traverse(jp.getCodec()).readValueAsTree().toString(),
                    new TypeReference<Map<String, Object>>() {});
        ret.setActualInstance(new UnparsedObject(res));
      }
      return ret;
    }

    /** Handle deserialization of the 'null' value. */
    @Override
    public OnCallPagesIncluded getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "OnCallPagesIncluded cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public OnCallPagesIncluded() {
    super("oneOf", Boolean.FALSE);
  }

  public OnCallPagesIncluded(ScheduleUser o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OnCallPagesIncluded(TeamReference o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OnCallPagesIncluded(OnCallPageScheduledAction o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OnCallPagesIncluded(OnCallPageLink o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("ScheduleUser", new GenericType<ScheduleUser>() {});
    schemas.put("TeamReference", new GenericType<TeamReference>() {});
    schemas.put("OnCallPageScheduledAction", new GenericType<OnCallPageScheduledAction>() {});
    schemas.put("OnCallPageLink", new GenericType<OnCallPageLink>() {});
    JSON.registerDescendants(OnCallPagesIncluded.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return OnCallPagesIncluded.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ScheduleUser, TeamReference, OnCallPageScheduledAction,
   * OnCallPageLink
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ScheduleUser.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TeamReference.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(OnCallPageScheduledAction.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(OnCallPageLink.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ScheduleUser, TeamReference, OnCallPageScheduledAction,"
            + " OnCallPageLink");
  }

  /**
   * Get the actual instance, which can be the following: ScheduleUser, TeamReference,
   * OnCallPageScheduledAction, OnCallPageLink
   *
   * @return The actual instance (ScheduleUser, TeamReference, OnCallPageScheduledAction,
   *     OnCallPageLink)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScheduleUser`. If the actual instance is not `ScheduleUser`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `ScheduleUser`
   * @throws ClassCastException if the instance is not `ScheduleUser`
   */
  public ScheduleUser getScheduleUser() throws ClassCastException {
    return (ScheduleUser) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TeamReference`. If the actual instance is not `TeamReference`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `TeamReference`
   * @throws ClassCastException if the instance is not `TeamReference`
   */
  public TeamReference getTeamReference() throws ClassCastException {
    return (TeamReference) super.getActualInstance();
  }

  /**
   * Get the actual instance of `OnCallPageScheduledAction`. If the actual instance is not
   * `OnCallPageScheduledAction`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `OnCallPageScheduledAction`
   * @throws ClassCastException if the instance is not `OnCallPageScheduledAction`
   */
  public OnCallPageScheduledAction getOnCallPageScheduledAction() throws ClassCastException {
    return (OnCallPageScheduledAction) super.getActualInstance();
  }

  /**
   * Get the actual instance of `OnCallPageLink`. If the actual instance is not `OnCallPageLink`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `OnCallPageLink`
   * @throws ClassCastException if the instance is not `OnCallPageLink`
   */
  public OnCallPageLink getOnCallPageLink() throws ClassCastException {
    return (OnCallPageLink) super.getActualInstance();
  }
}
