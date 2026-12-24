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
@JsonDeserialize(
    using = ScatterplotBackendTableRequest.ScatterplotBackendTableRequestDeserializer.class)
@JsonSerialize(
    using = ScatterplotBackendTableRequest.ScatterplotBackendTableRequestSerializer.class)
public class ScatterplotBackendTableRequest extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(ScatterplotBackendTableRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ScatterplotBackendTableRequestSerializer
      extends StdSerializer<ScatterplotBackendTableRequest> {
    public ScatterplotBackendTableRequestSerializer(Class<ScatterplotBackendTableRequest> t) {
      super(t);
    }

    public ScatterplotBackendTableRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ScatterplotBackendTableRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ScatterplotBackendTableRequestDeserializer
      extends StdDeserializer<ScatterplotBackendTableRequest> {
    public ScatterplotBackendTableRequestDeserializer() {
      this(ScatterplotBackendTableRequest.class);
    }

    public ScatterplotBackendTableRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ScatterplotBackendTableRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize MetricRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (MetricRequest.class.equals(Integer.class)
            || MetricRequest.class.equals(Long.class)
            || MetricRequest.class.equals(Float.class)
            || MetricRequest.class.equals(Double.class)
            || MetricRequest.class.equals(Boolean.class)
            || MetricRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((MetricRequest.class.equals(Integer.class)
                        || MetricRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((MetricRequest.class.equals(Float.class)
                        || MetricRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (MetricRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (MetricRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(MetricRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((MetricRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'MetricRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'MetricRequest'", e);
      }

      // deserialize ScatterplotBackendTableRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScatterplotBackendTableRequestFormula.class.equals(Integer.class)
            || ScatterplotBackendTableRequestFormula.class.equals(Long.class)
            || ScatterplotBackendTableRequestFormula.class.equals(Float.class)
            || ScatterplotBackendTableRequestFormula.class.equals(Double.class)
            || ScatterplotBackendTableRequestFormula.class.equals(Boolean.class)
            || ScatterplotBackendTableRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScatterplotBackendTableRequestFormula.class.equals(Integer.class)
                        || ScatterplotBackendTableRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScatterplotBackendTableRequestFormula.class.equals(Float.class)
                        || ScatterplotBackendTableRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScatterplotBackendTableRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScatterplotBackendTableRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(ScatterplotBackendTableRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScatterplotBackendTableRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScatterplotBackendTableRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'ScatterplotBackendTableRequestFormula'",
            e);
      }

      // deserialize ScatterplotBackendTableRequestDataProjection
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScatterplotBackendTableRequestDataProjection.class.equals(Integer.class)
            || ScatterplotBackendTableRequestDataProjection.class.equals(Long.class)
            || ScatterplotBackendTableRequestDataProjection.class.equals(Float.class)
            || ScatterplotBackendTableRequestDataProjection.class.equals(Double.class)
            || ScatterplotBackendTableRequestDataProjection.class.equals(Boolean.class)
            || ScatterplotBackendTableRequestDataProjection.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScatterplotBackendTableRequestDataProjection.class.equals(Integer.class)
                        || ScatterplotBackendTableRequestDataProjection.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScatterplotBackendTableRequestDataProjection.class.equals(Float.class)
                        || ScatterplotBackendTableRequestDataProjection.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScatterplotBackendTableRequestDataProjection.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScatterplotBackendTableRequestDataProjection.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(ScatterplotBackendTableRequestDataProjection.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScatterplotBackendTableRequestDataProjection) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'ScatterplotBackendTableRequestDataProjection'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'ScatterplotBackendTableRequestDataProjection'",
            e);
      }

      ScatterplotBackendTableRequest ret = new ScatterplotBackendTableRequest();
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
    public ScatterplotBackendTableRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "ScatterplotBackendTableRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ScatterplotBackendTableRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public ScatterplotBackendTableRequest(MetricRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ScatterplotBackendTableRequest(ScatterplotBackendTableRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ScatterplotBackendTableRequest(ScatterplotBackendTableRequestDataProjection o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("MetricRequest", new GenericType<MetricRequest>() {});
    schemas.put(
        "ScatterplotBackendTableRequestFormula",
        new GenericType<ScatterplotBackendTableRequestFormula>() {});
    schemas.put(
        "ScatterplotBackendTableRequestDataProjection",
        new GenericType<ScatterplotBackendTableRequestDataProjection>() {});
    JSON.registerDescendants(
        ScatterplotBackendTableRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ScatterplotBackendTableRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: MetricRequest, ScatterplotBackendTableRequestFormula,
   * ScatterplotBackendTableRequestDataProjection
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(MetricRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ScatterplotBackendTableRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        ScatterplotBackendTableRequestDataProjection.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be MetricRequest, ScatterplotBackendTableRequestFormula,"
            + " ScatterplotBackendTableRequestDataProjection");
  }

  /**
   * Get the actual instance, which can be the following: MetricRequest,
   * ScatterplotBackendTableRequestFormula, ScatterplotBackendTableRequestDataProjection
   *
   * @return The actual instance (MetricRequest, ScatterplotBackendTableRequestFormula,
   *     ScatterplotBackendTableRequestDataProjection)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `MetricRequest`. If the actual instance is not `MetricRequest`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `MetricRequest`
   * @throws ClassCastException if the instance is not `MetricRequest`
   */
  public MetricRequest getMetricRequest() throws ClassCastException {
    return (MetricRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScatterplotBackendTableRequestFormula`. If the actual instance is
   * not `ScatterplotBackendTableRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ScatterplotBackendTableRequestFormula`
   * @throws ClassCastException if the instance is not `ScatterplotBackendTableRequestFormula`
   */
  public ScatterplotBackendTableRequestFormula getScatterplotBackendTableRequestFormula()
      throws ClassCastException {
    return (ScatterplotBackendTableRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScatterplotBackendTableRequestDataProjection`. If the actual
   * instance is not `ScatterplotBackendTableRequestDataProjection`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `ScatterplotBackendTableRequestDataProjection`
   * @throws ClassCastException if the instance is not
   *     `ScatterplotBackendTableRequestDataProjection`
   */
  public ScatterplotBackendTableRequestDataProjection
      getScatterplotBackendTableRequestDataProjection() throws ClassCastException {
    return (ScatterplotBackendTableRequestDataProjection) super.getActualInstance();
  }
}
