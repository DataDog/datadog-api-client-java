/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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
@JsonDeserialize(
    using = FindingNotificationRuleRouting.FindingNotificationRuleRoutingDeserializer.class)
@JsonSerialize(
    using = FindingNotificationRuleRouting.FindingNotificationRuleRoutingSerializer.class)
public class FindingNotificationRuleRouting extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(FindingNotificationRuleRouting.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class FindingNotificationRuleRoutingSerializer
      extends StdSerializer<FindingNotificationRuleRouting> {
    public FindingNotificationRuleRoutingSerializer(Class<FindingNotificationRuleRouting> t) {
      super(t);
    }

    public FindingNotificationRuleRoutingSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationRuleRouting value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class FindingNotificationRuleRoutingDeserializer
      extends StdDeserializer<FindingNotificationRuleRouting> {
    public FindingNotificationRuleRoutingDeserializer() {
      this(FindingNotificationRuleRouting.class);
    }

    public FindingNotificationRuleRoutingDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public FindingNotificationRuleRouting deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize FindingNotificationRuleManualRouting
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (FindingNotificationRuleManualRouting.class.equals(Integer.class)
            || FindingNotificationRuleManualRouting.class.equals(Long.class)
            || FindingNotificationRuleManualRouting.class.equals(Float.class)
            || FindingNotificationRuleManualRouting.class.equals(Double.class)
            || FindingNotificationRuleManualRouting.class.equals(Boolean.class)
            || FindingNotificationRuleManualRouting.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((FindingNotificationRuleManualRouting.class.equals(Integer.class)
                        || FindingNotificationRuleManualRouting.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((FindingNotificationRuleManualRouting.class.equals(Float.class)
                        || FindingNotificationRuleManualRouting.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (FindingNotificationRuleManualRouting.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (FindingNotificationRuleManualRouting.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(FindingNotificationRuleManualRouting.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((FindingNotificationRuleManualRouting) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'FindingNotificationRuleManualRouting'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'FindingNotificationRuleManualRouting'",
            e);
      }

      // deserialize FindingNotificationRuleDynamicRouting
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (FindingNotificationRuleDynamicRouting.class.equals(Integer.class)
            || FindingNotificationRuleDynamicRouting.class.equals(Long.class)
            || FindingNotificationRuleDynamicRouting.class.equals(Float.class)
            || FindingNotificationRuleDynamicRouting.class.equals(Double.class)
            || FindingNotificationRuleDynamicRouting.class.equals(Boolean.class)
            || FindingNotificationRuleDynamicRouting.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((FindingNotificationRuleDynamicRouting.class.equals(Integer.class)
                        || FindingNotificationRuleDynamicRouting.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((FindingNotificationRuleDynamicRouting.class.equals(Float.class)
                        || FindingNotificationRuleDynamicRouting.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (FindingNotificationRuleDynamicRouting.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (FindingNotificationRuleDynamicRouting.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(FindingNotificationRuleDynamicRouting.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((FindingNotificationRuleDynamicRouting) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'FindingNotificationRuleDynamicRouting'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'FindingNotificationRuleDynamicRouting'",
            e);
      }

      FindingNotificationRuleRouting ret = new FindingNotificationRuleRouting();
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
    public FindingNotificationRuleRouting getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "FindingNotificationRuleRouting cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public FindingNotificationRuleRouting() {
    super("oneOf", Boolean.FALSE);
  }

  public FindingNotificationRuleRouting(FindingNotificationRuleManualRouting o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public FindingNotificationRuleRouting(FindingNotificationRuleDynamicRouting o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "FindingNotificationRuleManualRouting",
        new GenericType<FindingNotificationRuleManualRouting>() {});
    schemas.put(
        "FindingNotificationRuleDynamicRouting",
        new GenericType<FindingNotificationRuleDynamicRouting>() {});
    JSON.registerDescendants(
        FindingNotificationRuleRouting.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return FindingNotificationRuleRouting.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: FindingNotificationRuleManualRouting,
   * FindingNotificationRuleDynamicRouting
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        FindingNotificationRuleManualRouting.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        FindingNotificationRuleDynamicRouting.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be FindingNotificationRuleManualRouting,"
            + " FindingNotificationRuleDynamicRouting");
  }

  /**
   * Get the actual instance, which can be the following: FindingNotificationRuleManualRouting,
   * FindingNotificationRuleDynamicRouting
   *
   * @return The actual instance (FindingNotificationRuleManualRouting,
   *     FindingNotificationRuleDynamicRouting)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `FindingNotificationRuleManualRouting`. If the actual instance is
   * not `FindingNotificationRuleManualRouting`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `FindingNotificationRuleManualRouting`
   * @throws ClassCastException if the instance is not `FindingNotificationRuleManualRouting`
   */
  public FindingNotificationRuleManualRouting getFindingNotificationRuleManualRouting()
      throws ClassCastException {
    return (FindingNotificationRuleManualRouting) super.getActualInstance();
  }

  /**
   * Get the actual instance of `FindingNotificationRuleDynamicRouting`. If the actual instance is
   * not `FindingNotificationRuleDynamicRouting`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `FindingNotificationRuleDynamicRouting`
   * @throws ClassCastException if the instance is not `FindingNotificationRuleDynamicRouting`
   */
  public FindingNotificationRuleDynamicRouting getFindingNotificationRuleDynamicRouting()
      throws ClassCastException {
    return (FindingNotificationRuleDynamicRouting) super.getActualInstance();
  }
}
