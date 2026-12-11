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
        ObservabilityPipelineClientIdentity.ObservabilityPipelineClientIdentityDeserializer.class)
@JsonSerialize(
    using = ObservabilityPipelineClientIdentity.ObservabilityPipelineClientIdentitySerializer.class)
public class ObservabilityPipelineClientIdentity extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(ObservabilityPipelineClientIdentity.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ObservabilityPipelineClientIdentitySerializer
      extends StdSerializer<ObservabilityPipelineClientIdentity> {
    public ObservabilityPipelineClientIdentitySerializer(
        Class<ObservabilityPipelineClientIdentity> t) {
      super(t);
    }

    public ObservabilityPipelineClientIdentitySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineClientIdentity value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ObservabilityPipelineClientIdentityDeserializer
      extends StdDeserializer<ObservabilityPipelineClientIdentity> {
    public ObservabilityPipelineClientIdentityDeserializer() {
      this(ObservabilityPipelineClientIdentity.class);
    }

    public ObservabilityPipelineClientIdentityDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ObservabilityPipelineClientIdentity deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ObservabilityPipelineClientIdentityWithAllowlistFile
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Integer.class)
            || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Long.class)
            || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Float.class)
            || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Double.class)
            || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Boolean.class)
            || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Integer.class)
                        || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Float.class)
                        || ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineClientIdentityWithAllowlistFile.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ObservabilityPipelineClientIdentityWithAllowlistFile.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineClientIdentityWithAllowlistFile) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'ObservabilityPipelineClientIdentityWithAllowlistFile'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineClientIdentityWithAllowlistFile'",
            e);
      }

      // deserialize ObservabilityPipelineClientIdentityWithInlineAllowlist
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Integer.class)
            || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Long.class)
            || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Float.class)
            || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Double.class)
            || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Boolean.class)
            || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Integer.class)
                        || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Float.class)
                        || ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineClientIdentityWithInlineAllowlist.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ObservabilityPipelineClientIdentityWithInlineAllowlist.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineClientIdentityWithInlineAllowlist) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'ObservabilityPipelineClientIdentityWithInlineAllowlist'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineClientIdentityWithInlineAllowlist'",
            e);
      }

      ObservabilityPipelineClientIdentity ret = new ObservabilityPipelineClientIdentity();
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
    public ObservabilityPipelineClientIdentity getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "ObservabilityPipelineClientIdentity cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ObservabilityPipelineClientIdentity() {
    super("oneOf", Boolean.FALSE);
  }

  public ObservabilityPipelineClientIdentity(
      ObservabilityPipelineClientIdentityWithAllowlistFile o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ObservabilityPipelineClientIdentity(
      ObservabilityPipelineClientIdentityWithInlineAllowlist o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ObservabilityPipelineClientIdentityWithAllowlistFile",
        new GenericType<ObservabilityPipelineClientIdentityWithAllowlistFile>() {});
    schemas.put(
        "ObservabilityPipelineClientIdentityWithInlineAllowlist",
        new GenericType<ObservabilityPipelineClientIdentityWithInlineAllowlist>() {});
    JSON.registerDescendants(
        ObservabilityPipelineClientIdentity.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ObservabilityPipelineClientIdentity.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ObservabilityPipelineClientIdentityWithAllowlistFile,
   * ObservabilityPipelineClientIdentityWithInlineAllowlist
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ObservabilityPipelineClientIdentityWithAllowlistFile.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ObservabilityPipelineClientIdentityWithInlineAllowlist.class,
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
        "Invalid instance type. Must be ObservabilityPipelineClientIdentityWithAllowlistFile,"
            + " ObservabilityPipelineClientIdentityWithInlineAllowlist");
  }

  /**
   * Get the actual instance, which can be the following:
   * ObservabilityPipelineClientIdentityWithAllowlistFile,
   * ObservabilityPipelineClientIdentityWithInlineAllowlist
   *
   * @return The actual instance (ObservabilityPipelineClientIdentityWithAllowlistFile,
   *     ObservabilityPipelineClientIdentityWithInlineAllowlist)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineClientIdentityWithAllowlistFile`. If the
   * actual instance is not `ObservabilityPipelineClientIdentityWithAllowlistFile`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `ObservabilityPipelineClientIdentityWithAllowlistFile`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineClientIdentityWithAllowlistFile`
   */
  public ObservabilityPipelineClientIdentityWithAllowlistFile
      getObservabilityPipelineClientIdentityWithAllowlistFile() throws ClassCastException {
    return (ObservabilityPipelineClientIdentityWithAllowlistFile) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineClientIdentityWithInlineAllowlist`. If the
   * actual instance is not `ObservabilityPipelineClientIdentityWithInlineAllowlist`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `ObservabilityPipelineClientIdentityWithInlineAllowlist`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineClientIdentityWithInlineAllowlist`
   */
  public ObservabilityPipelineClientIdentityWithInlineAllowlist
      getObservabilityPipelineClientIdentityWithInlineAllowlist() throws ClassCastException {
    return (ObservabilityPipelineClientIdentityWithInlineAllowlist) super.getActualInstance();
  }
}
