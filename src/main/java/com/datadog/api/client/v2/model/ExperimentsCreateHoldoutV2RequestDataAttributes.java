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
@JsonDeserialize(
    using =
        ExperimentsCreateHoldoutV2RequestDataAttributes
            .ExperimentsCreateHoldoutV2RequestDataAttributesDeserializer.class)
@JsonSerialize(
    using =
        ExperimentsCreateHoldoutV2RequestDataAttributes
            .ExperimentsCreateHoldoutV2RequestDataAttributesSerializer.class)
public class ExperimentsCreateHoldoutV2RequestDataAttributes extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(ExperimentsCreateHoldoutV2RequestDataAttributes.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ExperimentsCreateHoldoutV2RequestDataAttributesSerializer
      extends StdSerializer<ExperimentsCreateHoldoutV2RequestDataAttributes> {
    public ExperimentsCreateHoldoutV2RequestDataAttributesSerializer(
        Class<ExperimentsCreateHoldoutV2RequestDataAttributes> t) {
      super(t);
    }

    public ExperimentsCreateHoldoutV2RequestDataAttributesSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsCreateHoldoutV2RequestDataAttributes value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ExperimentsCreateHoldoutV2RequestDataAttributesDeserializer
      extends StdDeserializer<ExperimentsCreateHoldoutV2RequestDataAttributes> {
    public ExperimentsCreateHoldoutV2RequestDataAttributesDeserializer() {
      this(ExperimentsCreateHoldoutV2RequestDataAttributes.class);
    }

    public ExperimentsCreateHoldoutV2RequestDataAttributesDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ExperimentsCreateHoldoutV2RequestDataAttributes deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ExperimentsCreateManagedHoldoutV2RequestAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Integer.class)
            || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Long.class)
            || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Float.class)
            || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Double.class)
            || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Boolean.class)
            || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Integer.class)
                        || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Float.class)
                        || ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ExperimentsCreateManagedHoldoutV2RequestAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ExperimentsCreateManagedHoldoutV2RequestAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ExperimentsCreateManagedHoldoutV2RequestAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'ExperimentsCreateManagedHoldoutV2RequestAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'ExperimentsCreateManagedHoldoutV2RequestAttributes'",
            e);
      }

      // deserialize ExperimentsCreateExternalHoldoutV2RequestAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Integer.class)
            || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Long.class)
            || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Float.class)
            || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Double.class)
            || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Boolean.class)
            || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Integer.class)
                        || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Float.class)
                        || ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ExperimentsCreateExternalHoldoutV2RequestAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ExperimentsCreateExternalHoldoutV2RequestAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ExperimentsCreateExternalHoldoutV2RequestAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'ExperimentsCreateExternalHoldoutV2RequestAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ExperimentsCreateExternalHoldoutV2RequestAttributes'",
            e);
      }

      ExperimentsCreateHoldoutV2RequestDataAttributes ret =
          new ExperimentsCreateHoldoutV2RequestDataAttributes();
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
    public ExperimentsCreateHoldoutV2RequestDataAttributes getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "ExperimentsCreateHoldoutV2RequestDataAttributes cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ExperimentsCreateHoldoutV2RequestDataAttributes() {
    super("oneOf", Boolean.FALSE);
  }

  public ExperimentsCreateHoldoutV2RequestDataAttributes(
      ExperimentsCreateManagedHoldoutV2RequestAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ExperimentsCreateHoldoutV2RequestDataAttributes(
      ExperimentsCreateExternalHoldoutV2RequestAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ExperimentsCreateManagedHoldoutV2RequestAttributes",
        new GenericType<ExperimentsCreateManagedHoldoutV2RequestAttributes>() {});
    schemas.put(
        "ExperimentsCreateExternalHoldoutV2RequestAttributes",
        new GenericType<ExperimentsCreateExternalHoldoutV2RequestAttributes>() {});
    JSON.registerDescendants(
        ExperimentsCreateHoldoutV2RequestDataAttributes.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ExperimentsCreateHoldoutV2RequestDataAttributes.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ExperimentsCreateManagedHoldoutV2RequestAttributes,
   * ExperimentsCreateExternalHoldoutV2RequestAttributes
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ExperimentsCreateManagedHoldoutV2RequestAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ExperimentsCreateExternalHoldoutV2RequestAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ExperimentsCreateManagedHoldoutV2RequestAttributes,"
            + " ExperimentsCreateExternalHoldoutV2RequestAttributes");
  }

  /**
   * Get the actual instance, which can be the following:
   * ExperimentsCreateManagedHoldoutV2RequestAttributes,
   * ExperimentsCreateExternalHoldoutV2RequestAttributes
   *
   * @return The actual instance (ExperimentsCreateManagedHoldoutV2RequestAttributes,
   *     ExperimentsCreateExternalHoldoutV2RequestAttributes)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ExperimentsCreateManagedHoldoutV2RequestAttributes`. If the actual
   * instance is not `ExperimentsCreateManagedHoldoutV2RequestAttributes`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `ExperimentsCreateManagedHoldoutV2RequestAttributes`
   * @throws ClassCastException if the instance is not
   *     `ExperimentsCreateManagedHoldoutV2RequestAttributes`
   */
  public ExperimentsCreateManagedHoldoutV2RequestAttributes
      getExperimentsCreateManagedHoldoutV2RequestAttributes() throws ClassCastException {
    return (ExperimentsCreateManagedHoldoutV2RequestAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ExperimentsCreateExternalHoldoutV2RequestAttributes`. If the actual
   * instance is not `ExperimentsCreateExternalHoldoutV2RequestAttributes`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `ExperimentsCreateExternalHoldoutV2RequestAttributes`
   * @throws ClassCastException if the instance is not
   *     `ExperimentsCreateExternalHoldoutV2RequestAttributes`
   */
  public ExperimentsCreateExternalHoldoutV2RequestAttributes
      getExperimentsCreateExternalHoldoutV2RequestAttributes() throws ClassCastException {
    return (ExperimentsCreateExternalHoldoutV2RequestAttributes) super.getActualInstance();
  }
}
