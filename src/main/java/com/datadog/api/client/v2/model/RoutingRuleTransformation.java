/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.datadog.api.client.AbstractOpenApiSchema;
import com.datadog.api.client.JSON;
import com.datadog.api.client.UnparsedObject;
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
@JsonDeserialize(using = RoutingRuleTransformation.RoutingRuleTransformationDeserializer.class)
@JsonSerialize(using = RoutingRuleTransformation.RoutingRuleTransformationSerializer.class)
public class RoutingRuleTransformation extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(RoutingRuleTransformation.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class RoutingRuleTransformationSerializer
      extends StdSerializer<RoutingRuleTransformation> {
    public RoutingRuleTransformationSerializer(Class<RoutingRuleTransformation> t) {
      super(t);
    }

    public RoutingRuleTransformationSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RoutingRuleTransformation value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class RoutingRuleTransformationDeserializer
      extends StdDeserializer<RoutingRuleTransformation> {
    public RoutingRuleTransformationDeserializer() {
      this(RoutingRuleTransformation.class);
    }

    public RoutingRuleTransformationDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public RoutingRuleTransformation deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize RoutingRuleAddTagsTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRuleAddTagsTransformation.class.equals(Integer.class)
            || RoutingRuleAddTagsTransformation.class.equals(Long.class)
            || RoutingRuleAddTagsTransformation.class.equals(Float.class)
            || RoutingRuleAddTagsTransformation.class.equals(Double.class)
            || RoutingRuleAddTagsTransformation.class.equals(Boolean.class)
            || RoutingRuleAddTagsTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRuleAddTagsTransformation.class.equals(Integer.class)
                        || RoutingRuleAddTagsTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRuleAddTagsTransformation.class.equals(Float.class)
                        || RoutingRuleAddTagsTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRuleAddTagsTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRuleAddTagsTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRuleAddTagsTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRuleAddTagsTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRuleAddTagsTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'RoutingRuleAddTagsTransformation'", e);
      }

      // deserialize RoutingRuleLowercaseTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRuleLowercaseTransformation.class.equals(Integer.class)
            || RoutingRuleLowercaseTransformation.class.equals(Long.class)
            || RoutingRuleLowercaseTransformation.class.equals(Float.class)
            || RoutingRuleLowercaseTransformation.class.equals(Double.class)
            || RoutingRuleLowercaseTransformation.class.equals(Boolean.class)
            || RoutingRuleLowercaseTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRuleLowercaseTransformation.class.equals(Integer.class)
                        || RoutingRuleLowercaseTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRuleLowercaseTransformation.class.equals(Float.class)
                        || RoutingRuleLowercaseTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRuleLowercaseTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRuleLowercaseTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRuleLowercaseTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRuleLowercaseTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRuleLowercaseTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'RoutingRuleLowercaseTransformation'",
            e);
      }

      // deserialize RoutingRuleUppercaseTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRuleUppercaseTransformation.class.equals(Integer.class)
            || RoutingRuleUppercaseTransformation.class.equals(Long.class)
            || RoutingRuleUppercaseTransformation.class.equals(Float.class)
            || RoutingRuleUppercaseTransformation.class.equals(Double.class)
            || RoutingRuleUppercaseTransformation.class.equals(Boolean.class)
            || RoutingRuleUppercaseTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRuleUppercaseTransformation.class.equals(Integer.class)
                        || RoutingRuleUppercaseTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRuleUppercaseTransformation.class.equals(Float.class)
                        || RoutingRuleUppercaseTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRuleUppercaseTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRuleUppercaseTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRuleUppercaseTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRuleUppercaseTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRuleUppercaseTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'RoutingRuleUppercaseTransformation'",
            e);
      }

      // deserialize RoutingRulePrependTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRulePrependTransformation.class.equals(Integer.class)
            || RoutingRulePrependTransformation.class.equals(Long.class)
            || RoutingRulePrependTransformation.class.equals(Float.class)
            || RoutingRulePrependTransformation.class.equals(Double.class)
            || RoutingRulePrependTransformation.class.equals(Boolean.class)
            || RoutingRulePrependTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRulePrependTransformation.class.equals(Integer.class)
                        || RoutingRulePrependTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRulePrependTransformation.class.equals(Float.class)
                        || RoutingRulePrependTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRulePrependTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRulePrependTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRulePrependTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRulePrependTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRulePrependTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'RoutingRulePrependTransformation'", e);
      }

      // deserialize RoutingRuleReplaceTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRuleReplaceTransformation.class.equals(Integer.class)
            || RoutingRuleReplaceTransformation.class.equals(Long.class)
            || RoutingRuleReplaceTransformation.class.equals(Float.class)
            || RoutingRuleReplaceTransformation.class.equals(Double.class)
            || RoutingRuleReplaceTransformation.class.equals(Boolean.class)
            || RoutingRuleReplaceTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRuleReplaceTransformation.class.equals(Integer.class)
                        || RoutingRuleReplaceTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRuleReplaceTransformation.class.equals(Float.class)
                        || RoutingRuleReplaceTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRuleReplaceTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRuleReplaceTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRuleReplaceTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRuleReplaceTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRuleReplaceTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'RoutingRuleReplaceTransformation'", e);
      }

      // deserialize RoutingRuleAppendTransformation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RoutingRuleAppendTransformation.class.equals(Integer.class)
            || RoutingRuleAppendTransformation.class.equals(Long.class)
            || RoutingRuleAppendTransformation.class.equals(Float.class)
            || RoutingRuleAppendTransformation.class.equals(Double.class)
            || RoutingRuleAppendTransformation.class.equals(Boolean.class)
            || RoutingRuleAppendTransformation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RoutingRuleAppendTransformation.class.equals(Integer.class)
                        || RoutingRuleAppendTransformation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RoutingRuleAppendTransformation.class.equals(Float.class)
                        || RoutingRuleAppendTransformation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RoutingRuleAppendTransformation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RoutingRuleAppendTransformation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RoutingRuleAppendTransformation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RoutingRuleAppendTransformation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RoutingRuleAppendTransformation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'RoutingRuleAppendTransformation'", e);
      }

      RoutingRuleTransformation ret = new RoutingRuleTransformation();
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
    public RoutingRuleTransformation getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "RoutingRuleTransformation cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public RoutingRuleTransformation() {
    super("oneOf", Boolean.FALSE);
  }

  public RoutingRuleTransformation(RoutingRuleAddTagsTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RoutingRuleTransformation(RoutingRuleLowercaseTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RoutingRuleTransformation(RoutingRuleUppercaseTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RoutingRuleTransformation(RoutingRulePrependTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RoutingRuleTransformation(RoutingRuleReplaceTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RoutingRuleTransformation(RoutingRuleAppendTransformation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "RoutingRuleAddTagsTransformation", new GenericType<RoutingRuleAddTagsTransformation>() {});
    schemas.put(
        "RoutingRuleLowercaseTransformation",
        new GenericType<RoutingRuleLowercaseTransformation>() {});
    schemas.put(
        "RoutingRuleUppercaseTransformation",
        new GenericType<RoutingRuleUppercaseTransformation>() {});
    schemas.put(
        "RoutingRulePrependTransformation", new GenericType<RoutingRulePrependTransformation>() {});
    schemas.put(
        "RoutingRuleReplaceTransformation", new GenericType<RoutingRuleReplaceTransformation>() {});
    schemas.put(
        "RoutingRuleAppendTransformation", new GenericType<RoutingRuleAppendTransformation>() {});
    JSON.registerDescendants(RoutingRuleTransformation.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return RoutingRuleTransformation.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: RoutingRuleAddTagsTransformation,
   * RoutingRuleLowercaseTransformation, RoutingRuleUppercaseTransformation,
   * RoutingRulePrependTransformation, RoutingRuleReplaceTransformation,
   * RoutingRuleAppendTransformation
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        RoutingRuleAddTagsTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RoutingRuleLowercaseTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RoutingRuleUppercaseTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RoutingRulePrependTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RoutingRuleReplaceTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RoutingRuleAppendTransformation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be RoutingRuleAddTagsTransformation,"
            + " RoutingRuleLowercaseTransformation, RoutingRuleUppercaseTransformation,"
            + " RoutingRulePrependTransformation, RoutingRuleReplaceTransformation,"
            + " RoutingRuleAppendTransformation");
  }

  /**
   * Get the actual instance, which can be the following: RoutingRuleAddTagsTransformation,
   * RoutingRuleLowercaseTransformation, RoutingRuleUppercaseTransformation,
   * RoutingRulePrependTransformation, RoutingRuleReplaceTransformation,
   * RoutingRuleAppendTransformation
   *
   * @return The actual instance (RoutingRuleAddTagsTransformation,
   *     RoutingRuleLowercaseTransformation, RoutingRuleUppercaseTransformation,
   *     RoutingRulePrependTransformation, RoutingRuleReplaceTransformation,
   *     RoutingRuleAppendTransformation)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRuleAddTagsTransformation`. If the actual instance is not
   * `RoutingRuleAddTagsTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRuleAddTagsTransformation`
   * @throws ClassCastException if the instance is not `RoutingRuleAddTagsTransformation`
   */
  public RoutingRuleAddTagsTransformation getRoutingRuleAddTagsTransformation()
      throws ClassCastException {
    return (RoutingRuleAddTagsTransformation) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRuleLowercaseTransformation`. If the actual instance is not
   * `RoutingRuleLowercaseTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRuleLowercaseTransformation`
   * @throws ClassCastException if the instance is not `RoutingRuleLowercaseTransformation`
   */
  public RoutingRuleLowercaseTransformation getRoutingRuleLowercaseTransformation()
      throws ClassCastException {
    return (RoutingRuleLowercaseTransformation) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRuleUppercaseTransformation`. If the actual instance is not
   * `RoutingRuleUppercaseTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRuleUppercaseTransformation`
   * @throws ClassCastException if the instance is not `RoutingRuleUppercaseTransformation`
   */
  public RoutingRuleUppercaseTransformation getRoutingRuleUppercaseTransformation()
      throws ClassCastException {
    return (RoutingRuleUppercaseTransformation) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRulePrependTransformation`. If the actual instance is not
   * `RoutingRulePrependTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRulePrependTransformation`
   * @throws ClassCastException if the instance is not `RoutingRulePrependTransformation`
   */
  public RoutingRulePrependTransformation getRoutingRulePrependTransformation()
      throws ClassCastException {
    return (RoutingRulePrependTransformation) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRuleReplaceTransformation`. If the actual instance is not
   * `RoutingRuleReplaceTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRuleReplaceTransformation`
   * @throws ClassCastException if the instance is not `RoutingRuleReplaceTransformation`
   */
  public RoutingRuleReplaceTransformation getRoutingRuleReplaceTransformation()
      throws ClassCastException {
    return (RoutingRuleReplaceTransformation) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RoutingRuleAppendTransformation`. If the actual instance is not
   * `RoutingRuleAppendTransformation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RoutingRuleAppendTransformation`
   * @throws ClassCastException if the instance is not `RoutingRuleAppendTransformation`
   */
  public RoutingRuleAppendTransformation getRoutingRuleAppendTransformation()
      throws ClassCastException {
    return (RoutingRuleAppendTransformation) super.getActualInstance();
  }
}
