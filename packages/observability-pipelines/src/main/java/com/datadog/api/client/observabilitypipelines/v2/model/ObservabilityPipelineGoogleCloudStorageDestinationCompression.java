/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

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
    using =
        ObservabilityPipelineGoogleCloudStorageDestinationCompression
            .ObservabilityPipelineGoogleCloudStorageDestinationCompressionDeserializer.class)
@JsonSerialize(
    using =
        ObservabilityPipelineGoogleCloudStorageDestinationCompression
            .ObservabilityPipelineGoogleCloudStorageDestinationCompressionSerializer.class)
public class ObservabilityPipelineGoogleCloudStorageDestinationCompression
    extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(
          ObservabilityPipelineGoogleCloudStorageDestinationCompression.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ObservabilityPipelineGoogleCloudStorageDestinationCompressionSerializer
      extends StdSerializer<ObservabilityPipelineGoogleCloudStorageDestinationCompression> {
    public ObservabilityPipelineGoogleCloudStorageDestinationCompressionSerializer(
        Class<ObservabilityPipelineGoogleCloudStorageDestinationCompression> t) {
      super(t);
    }

    public ObservabilityPipelineGoogleCloudStorageDestinationCompressionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineGoogleCloudStorageDestinationCompression value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ObservabilityPipelineGoogleCloudStorageDestinationCompressionDeserializer
      extends StdDeserializer<ObservabilityPipelineGoogleCloudStorageDestinationCompression> {
    public ObservabilityPipelineGoogleCloudStorageDestinationCompressionDeserializer() {
      this(ObservabilityPipelineGoogleCloudStorageDestinationCompression.class);
    }

    public ObservabilityPipelineGoogleCloudStorageDestinationCompressionDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ObservabilityPipelineGoogleCloudStorageDestinationCompression deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                Integer.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                Long.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                Float.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                Double.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                Boolean.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                            Integer.class)
                        || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class
                            .equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                            Float.class)
                        || ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class
                            .equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(
                      ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd'",
            e);
      }

      // deserialize ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                Integer.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                Long.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                Float.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                Double.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                Boolean.class)
            || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                            Integer.class)
                        || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class
                            .equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                            Float.class)
                        || ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class
                            .equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(
                      ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip'",
            e);
      }

      ObservabilityPipelineGoogleCloudStorageDestinationCompression ret =
          new ObservabilityPipelineGoogleCloudStorageDestinationCompression();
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
    public ObservabilityPipelineGoogleCloudStorageDestinationCompression getNullValue(
        DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(),
          "ObservabilityPipelineGoogleCloudStorageDestinationCompression cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ObservabilityPipelineGoogleCloudStorageDestinationCompression() {
    super("oneOf", Boolean.FALSE);
  }

  public ObservabilityPipelineGoogleCloudStorageDestinationCompression(
      ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ObservabilityPipelineGoogleCloudStorageDestinationCompression(
      ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd",
        new GenericType<ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd>() {});
    schemas.put(
        "ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip",
        new GenericType<ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip>() {});
    JSON.registerDescendants(
        ObservabilityPipelineGoogleCloudStorageDestinationCompression.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ObservabilityPipelineGoogleCloudStorageDestinationCompression.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas:
   * ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd,
   * ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip.class,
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
        "Invalid instance type. Must be"
            + " ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd,"
            + " ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip");
  }

  /**
   * Get the actual instance, which can be the following:
   * ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd,
   * ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip
   *
   * @return The actual instance (ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd,
   *     ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd`.
   * If the actual instance is not
   * `ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of
   *     `ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd`
   */
  public ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd
      getObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd()
          throws ClassCastException {
    return (ObservabilityPipelineGoogleCloudStorageDestinationCompressionZstd)
        super.getActualInstance();
  }

  /**
   * Get the actual instance of `ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip`.
   * If the actual instance is not
   * `ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of
   *     `ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip`
   * @throws ClassCastException if the instance is not
   *     `ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip`
   */
  public ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip
      getObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip()
          throws ClassCastException {
    return (ObservabilityPipelineGoogleCloudStorageDestinationCompressionGzip)
        super.getActualInstance();
  }
}
