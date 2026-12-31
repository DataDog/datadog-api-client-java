/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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
@JsonDeserialize(using = EmbeddedAppWidgetDefinition.EmbeddedAppWidgetDefinitionDeserializer.class)
@JsonSerialize(using = EmbeddedAppWidgetDefinition.EmbeddedAppWidgetDefinitionSerializer.class)
public class EmbeddedAppWidgetDefinition extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(EmbeddedAppWidgetDefinition.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class EmbeddedAppWidgetDefinitionSerializer
      extends StdSerializer<EmbeddedAppWidgetDefinition> {
    public EmbeddedAppWidgetDefinitionSerializer(Class<EmbeddedAppWidgetDefinition> t) {
      super(t);
    }

    public EmbeddedAppWidgetDefinitionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EmbeddedAppWidgetDefinition value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class EmbeddedAppWidgetDefinitionDeserializer
      extends StdDeserializer<EmbeddedAppWidgetDefinition> {
    public EmbeddedAppWidgetDefinitionDeserializer() {
      this(EmbeddedAppWidgetDefinition.class);
    }

    public EmbeddedAppWidgetDefinitionDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public EmbeddedAppWidgetDefinition deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize EmbeddedAppWidgetDefinitionAppId
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EmbeddedAppWidgetDefinitionAppId.class.equals(Integer.class)
            || EmbeddedAppWidgetDefinitionAppId.class.equals(Long.class)
            || EmbeddedAppWidgetDefinitionAppId.class.equals(Float.class)
            || EmbeddedAppWidgetDefinitionAppId.class.equals(Double.class)
            || EmbeddedAppWidgetDefinitionAppId.class.equals(Boolean.class)
            || EmbeddedAppWidgetDefinitionAppId.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EmbeddedAppWidgetDefinitionAppId.class.equals(Integer.class)
                        || EmbeddedAppWidgetDefinitionAppId.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EmbeddedAppWidgetDefinitionAppId.class.equals(Float.class)
                        || EmbeddedAppWidgetDefinitionAppId.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EmbeddedAppWidgetDefinitionAppId.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EmbeddedAppWidgetDefinitionAppId.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(EmbeddedAppWidgetDefinitionAppId.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EmbeddedAppWidgetDefinitionAppId) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EmbeddedAppWidgetDefinitionAppId'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'EmbeddedAppWidgetDefinitionAppId'", e);
      }

      // deserialize EmbeddedAppWidgetDefinitionTemplateId
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (EmbeddedAppWidgetDefinitionTemplateId.class.equals(Integer.class)
            || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Long.class)
            || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Float.class)
            || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Double.class)
            || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Boolean.class)
            || EmbeddedAppWidgetDefinitionTemplateId.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((EmbeddedAppWidgetDefinitionTemplateId.class.equals(Integer.class)
                        || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((EmbeddedAppWidgetDefinitionTemplateId.class.equals(Float.class)
                        || EmbeddedAppWidgetDefinitionTemplateId.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (EmbeddedAppWidgetDefinitionTemplateId.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (EmbeddedAppWidgetDefinitionTemplateId.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(EmbeddedAppWidgetDefinitionTemplateId.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((EmbeddedAppWidgetDefinitionTemplateId) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'EmbeddedAppWidgetDefinitionTemplateId'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'EmbeddedAppWidgetDefinitionTemplateId'",
            e);
      }

      EmbeddedAppWidgetDefinition ret = new EmbeddedAppWidgetDefinition();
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
    public EmbeddedAppWidgetDefinition getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "EmbeddedAppWidgetDefinition cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public EmbeddedAppWidgetDefinition() {
    super("oneOf", Boolean.FALSE);
  }

  public EmbeddedAppWidgetDefinition(EmbeddedAppWidgetDefinitionAppId o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public EmbeddedAppWidgetDefinition(EmbeddedAppWidgetDefinitionTemplateId o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "EmbeddedAppWidgetDefinitionAppId", new GenericType<EmbeddedAppWidgetDefinitionAppId>() {});
    schemas.put(
        "EmbeddedAppWidgetDefinitionTemplateId",
        new GenericType<EmbeddedAppWidgetDefinitionTemplateId>() {});
    JSON.registerDescendants(
        EmbeddedAppWidgetDefinition.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return EmbeddedAppWidgetDefinition.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: EmbeddedAppWidgetDefinitionAppId,
   * EmbeddedAppWidgetDefinitionTemplateId
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        EmbeddedAppWidgetDefinitionAppId.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        EmbeddedAppWidgetDefinitionTemplateId.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be EmbeddedAppWidgetDefinitionAppId,"
            + " EmbeddedAppWidgetDefinitionTemplateId");
  }

  /**
   * Get the actual instance, which can be the following: EmbeddedAppWidgetDefinitionAppId,
   * EmbeddedAppWidgetDefinitionTemplateId
   *
   * @return The actual instance (EmbeddedAppWidgetDefinitionAppId,
   *     EmbeddedAppWidgetDefinitionTemplateId)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `EmbeddedAppWidgetDefinitionAppId`. If the actual instance is not
   * `EmbeddedAppWidgetDefinitionAppId`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EmbeddedAppWidgetDefinitionAppId`
   * @throws ClassCastException if the instance is not `EmbeddedAppWidgetDefinitionAppId`
   */
  public EmbeddedAppWidgetDefinitionAppId getEmbeddedAppWidgetDefinitionAppId()
      throws ClassCastException {
    return (EmbeddedAppWidgetDefinitionAppId) super.getActualInstance();
  }

  /**
   * Get the actual instance of `EmbeddedAppWidgetDefinitionTemplateId`. If the actual instance is
   * not `EmbeddedAppWidgetDefinitionTemplateId`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `EmbeddedAppWidgetDefinitionTemplateId`
   * @throws ClassCastException if the instance is not `EmbeddedAppWidgetDefinitionTemplateId`
   */
  public EmbeddedAppWidgetDefinitionTemplateId getEmbeddedAppWidgetDefinitionTemplateId()
      throws ClassCastException {
    return (EmbeddedAppWidgetDefinitionTemplateId) super.getActualInstance();
  }
}
