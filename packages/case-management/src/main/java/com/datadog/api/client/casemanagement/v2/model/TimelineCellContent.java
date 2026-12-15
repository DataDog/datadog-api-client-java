/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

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
@JsonDeserialize(using = TimelineCellContent.TimelineCellContentDeserializer.class)
@JsonSerialize(using = TimelineCellContent.TimelineCellContentSerializer.class)
public class TimelineCellContent extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(TimelineCellContent.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class TimelineCellContentSerializer extends StdSerializer<TimelineCellContent> {
    public TimelineCellContentSerializer(Class<TimelineCellContent> t) {
      super(t);
    }

    public TimelineCellContentSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TimelineCellContent value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class TimelineCellContentDeserializer extends StdDeserializer<TimelineCellContent> {
    public TimelineCellContentDeserializer() {
      this(TimelineCellContent.class);
    }

    public TimelineCellContentDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public TimelineCellContent deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize TimelineCellContentComment
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TimelineCellContentComment.class.equals(Integer.class)
            || TimelineCellContentComment.class.equals(Long.class)
            || TimelineCellContentComment.class.equals(Float.class)
            || TimelineCellContentComment.class.equals(Double.class)
            || TimelineCellContentComment.class.equals(Boolean.class)
            || TimelineCellContentComment.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TimelineCellContentComment.class.equals(Integer.class)
                        || TimelineCellContentComment.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TimelineCellContentComment.class.equals(Float.class)
                        || TimelineCellContentComment.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TimelineCellContentComment.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TimelineCellContentComment.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TimelineCellContentComment.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TimelineCellContentComment) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TimelineCellContentComment'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TimelineCellContentComment'", e);
      }

      // deserialize TimelineCellContentCaseCreated
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TimelineCellContentCaseCreated.class.equals(Integer.class)
            || TimelineCellContentCaseCreated.class.equals(Long.class)
            || TimelineCellContentCaseCreated.class.equals(Float.class)
            || TimelineCellContentCaseCreated.class.equals(Double.class)
            || TimelineCellContentCaseCreated.class.equals(Boolean.class)
            || TimelineCellContentCaseCreated.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TimelineCellContentCaseCreated.class.equals(Integer.class)
                        || TimelineCellContentCaseCreated.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TimelineCellContentCaseCreated.class.equals(Float.class)
                        || TimelineCellContentCaseCreated.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TimelineCellContentCaseCreated.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TimelineCellContentCaseCreated.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TimelineCellContentCaseCreated.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TimelineCellContentCaseCreated) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TimelineCellContentCaseCreated'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'TimelineCellContentCaseCreated'", e);
      }

      // deserialize TimelineCellContentLifecycle
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TimelineCellContentLifecycle.class.equals(Integer.class)
            || TimelineCellContentLifecycle.class.equals(Long.class)
            || TimelineCellContentLifecycle.class.equals(Float.class)
            || TimelineCellContentLifecycle.class.equals(Double.class)
            || TimelineCellContentLifecycle.class.equals(Boolean.class)
            || TimelineCellContentLifecycle.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TimelineCellContentLifecycle.class.equals(Integer.class)
                        || TimelineCellContentLifecycle.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TimelineCellContentLifecycle.class.equals(Float.class)
                        || TimelineCellContentLifecycle.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TimelineCellContentLifecycle.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TimelineCellContentLifecycle.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TimelineCellContentLifecycle.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TimelineCellContentLifecycle) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TimelineCellContentLifecycle'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TimelineCellContentLifecycle'", e);
      }

      // deserialize TimelineCellContentAttributeUpdate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TimelineCellContentAttributeUpdate.class.equals(Integer.class)
            || TimelineCellContentAttributeUpdate.class.equals(Long.class)
            || TimelineCellContentAttributeUpdate.class.equals(Float.class)
            || TimelineCellContentAttributeUpdate.class.equals(Double.class)
            || TimelineCellContentAttributeUpdate.class.equals(Boolean.class)
            || TimelineCellContentAttributeUpdate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TimelineCellContentAttributeUpdate.class.equals(Integer.class)
                        || TimelineCellContentAttributeUpdate.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TimelineCellContentAttributeUpdate.class.equals(Float.class)
                        || TimelineCellContentAttributeUpdate.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TimelineCellContentAttributeUpdate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TimelineCellContentAttributeUpdate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TimelineCellContentAttributeUpdate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TimelineCellContentAttributeUpdate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TimelineCellContentAttributeUpdate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'TimelineCellContentAttributeUpdate'",
            e);
      }

      // deserialize TimelineCellContentCustomAttributeUpdate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TimelineCellContentCustomAttributeUpdate.class.equals(Integer.class)
            || TimelineCellContentCustomAttributeUpdate.class.equals(Long.class)
            || TimelineCellContentCustomAttributeUpdate.class.equals(Float.class)
            || TimelineCellContentCustomAttributeUpdate.class.equals(Double.class)
            || TimelineCellContentCustomAttributeUpdate.class.equals(Boolean.class)
            || TimelineCellContentCustomAttributeUpdate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TimelineCellContentCustomAttributeUpdate.class.equals(Integer.class)
                        || TimelineCellContentCustomAttributeUpdate.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TimelineCellContentCustomAttributeUpdate.class.equals(Float.class)
                        || TimelineCellContentCustomAttributeUpdate.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TimelineCellContentCustomAttributeUpdate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TimelineCellContentCustomAttributeUpdate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(TimelineCellContentCustomAttributeUpdate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TimelineCellContentCustomAttributeUpdate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'TimelineCellContentCustomAttributeUpdate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'TimelineCellContentCustomAttributeUpdate'",
            e);
      }

      TimelineCellContent ret = new TimelineCellContent();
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
    public TimelineCellContent getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "TimelineCellContent cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public TimelineCellContent() {
    super("oneOf", Boolean.FALSE);
  }

  public TimelineCellContent(TimelineCellContentComment o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TimelineCellContent(TimelineCellContentCaseCreated o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TimelineCellContent(TimelineCellContentLifecycle o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TimelineCellContent(TimelineCellContentAttributeUpdate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TimelineCellContent(TimelineCellContentCustomAttributeUpdate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("TimelineCellContentComment", new GenericType<TimelineCellContentComment>() {});
    schemas.put(
        "TimelineCellContentCaseCreated", new GenericType<TimelineCellContentCaseCreated>() {});
    schemas.put("TimelineCellContentLifecycle", new GenericType<TimelineCellContentLifecycle>() {});
    schemas.put(
        "TimelineCellContentAttributeUpdate",
        new GenericType<TimelineCellContentAttributeUpdate>() {});
    schemas.put(
        "TimelineCellContentCustomAttributeUpdate",
        new GenericType<TimelineCellContentCustomAttributeUpdate>() {});
    JSON.registerDescendants(TimelineCellContent.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return TimelineCellContent.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: TimelineCellContentComment, TimelineCellContentCaseCreated,
   * TimelineCellContentLifecycle, TimelineCellContentAttributeUpdate,
   * TimelineCellContentCustomAttributeUpdate
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(TimelineCellContentComment.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        TimelineCellContentCaseCreated.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TimelineCellContentLifecycle.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        TimelineCellContentAttributeUpdate.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        TimelineCellContentCustomAttributeUpdate.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be TimelineCellContentComment, TimelineCellContentCaseCreated,"
            + " TimelineCellContentLifecycle, TimelineCellContentAttributeUpdate,"
            + " TimelineCellContentCustomAttributeUpdate");
  }

  /**
   * Get the actual instance, which can be the following: TimelineCellContentComment,
   * TimelineCellContentCaseCreated, TimelineCellContentLifecycle,
   * TimelineCellContentAttributeUpdate, TimelineCellContentCustomAttributeUpdate
   *
   * @return The actual instance (TimelineCellContentComment, TimelineCellContentCaseCreated,
   *     TimelineCellContentLifecycle, TimelineCellContentAttributeUpdate,
   *     TimelineCellContentCustomAttributeUpdate)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `TimelineCellContentComment`. If the actual instance is not
   * `TimelineCellContentComment`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TimelineCellContentComment`
   * @throws ClassCastException if the instance is not `TimelineCellContentComment`
   */
  public TimelineCellContentComment getTimelineCellContentComment() throws ClassCastException {
    return (TimelineCellContentComment) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TimelineCellContentCaseCreated`. If the actual instance is not
   * `TimelineCellContentCaseCreated`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TimelineCellContentCaseCreated`
   * @throws ClassCastException if the instance is not `TimelineCellContentCaseCreated`
   */
  public TimelineCellContentCaseCreated getTimelineCellContentCaseCreated()
      throws ClassCastException {
    return (TimelineCellContentCaseCreated) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TimelineCellContentLifecycle`. If the actual instance is not
   * `TimelineCellContentLifecycle`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TimelineCellContentLifecycle`
   * @throws ClassCastException if the instance is not `TimelineCellContentLifecycle`
   */
  public TimelineCellContentLifecycle getTimelineCellContentLifecycle() throws ClassCastException {
    return (TimelineCellContentLifecycle) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TimelineCellContentAttributeUpdate`. If the actual instance is not
   * `TimelineCellContentAttributeUpdate`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TimelineCellContentAttributeUpdate`
   * @throws ClassCastException if the instance is not `TimelineCellContentAttributeUpdate`
   */
  public TimelineCellContentAttributeUpdate getTimelineCellContentAttributeUpdate()
      throws ClassCastException {
    return (TimelineCellContentAttributeUpdate) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TimelineCellContentCustomAttributeUpdate`. If the actual instance
   * is not `TimelineCellContentCustomAttributeUpdate`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TimelineCellContentCustomAttributeUpdate`
   * @throws ClassCastException if the instance is not `TimelineCellContentCustomAttributeUpdate`
   */
  public TimelineCellContentCustomAttributeUpdate getTimelineCellContentCustomAttributeUpdate()
      throws ClassCastException {
    return (TimelineCellContentCustomAttributeUpdate) super.getActualInstance();
  }
}
