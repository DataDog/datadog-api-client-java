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
@JsonDeserialize(using = HeatmapBackendRequest.HeatmapBackendRequestDeserializer.class)
@JsonSerialize(using = HeatmapBackendRequest.HeatmapBackendRequestSerializer.class)
public class HeatmapBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(HeatmapBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class HeatmapBackendRequestSerializer extends StdSerializer<HeatmapBackendRequest> {
    public HeatmapBackendRequestSerializer(Class<HeatmapBackendRequest> t) {
      super(t);
    }

    public HeatmapBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HeatmapBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class HeatmapBackendRequestDeserializer
      extends StdDeserializer<HeatmapBackendRequest> {
    public HeatmapBackendRequestDeserializer() {
      this(HeatmapBackendRequest.class);
    }

    public HeatmapBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public HeatmapBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize StyledMetricRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledMetricRequest.class.equals(Integer.class)
            || StyledMetricRequest.class.equals(Long.class)
            || StyledMetricRequest.class.equals(Float.class)
            || StyledMetricRequest.class.equals(Double.class)
            || StyledMetricRequest.class.equals(Boolean.class)
            || StyledMetricRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledMetricRequest.class.equals(Integer.class)
                        || StyledMetricRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledMetricRequest.class.equals(Float.class)
                        || StyledMetricRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledMetricRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledMetricRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledMetricRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledMetricRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledMetricRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledMetricRequest'", e);
      }

      // deserialize HeatmapBackendRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (HeatmapBackendRequestFormula.class.equals(Integer.class)
            || HeatmapBackendRequestFormula.class.equals(Long.class)
            || HeatmapBackendRequestFormula.class.equals(Float.class)
            || HeatmapBackendRequestFormula.class.equals(Double.class)
            || HeatmapBackendRequestFormula.class.equals(Boolean.class)
            || HeatmapBackendRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((HeatmapBackendRequestFormula.class.equals(Integer.class)
                        || HeatmapBackendRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((HeatmapBackendRequestFormula.class.equals(Float.class)
                        || HeatmapBackendRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (HeatmapBackendRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (HeatmapBackendRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(HeatmapBackendRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((HeatmapBackendRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'HeatmapBackendRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'HeatmapBackendRequestFormula'", e);
      }

      // deserialize StyledProcessRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledProcessRequest.class.equals(Integer.class)
            || StyledProcessRequest.class.equals(Long.class)
            || StyledProcessRequest.class.equals(Float.class)
            || StyledProcessRequest.class.equals(Double.class)
            || StyledProcessRequest.class.equals(Boolean.class)
            || StyledProcessRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledProcessRequest.class.equals(Integer.class)
                        || StyledProcessRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledProcessRequest.class.equals(Float.class)
                        || StyledProcessRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledProcessRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledProcessRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledProcessRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledProcessRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledProcessRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledProcessRequest'", e);
      }

      // deserialize StyledMetricsHistogramRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (StyledMetricsHistogramRequest.class.equals(Integer.class)
            || StyledMetricsHistogramRequest.class.equals(Long.class)
            || StyledMetricsHistogramRequest.class.equals(Float.class)
            || StyledMetricsHistogramRequest.class.equals(Double.class)
            || StyledMetricsHistogramRequest.class.equals(Boolean.class)
            || StyledMetricsHistogramRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((StyledMetricsHistogramRequest.class.equals(Integer.class)
                        || StyledMetricsHistogramRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((StyledMetricsHistogramRequest.class.equals(Float.class)
                        || StyledMetricsHistogramRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (StyledMetricsHistogramRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (StyledMetricsHistogramRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(StyledMetricsHistogramRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((StyledMetricsHistogramRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'StyledMetricsHistogramRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'StyledMetricsHistogramRequest'", e);
      }

      HeatmapBackendRequest ret = new HeatmapBackendRequest();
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
    public HeatmapBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "HeatmapBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public HeatmapBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public HeatmapBackendRequest(StyledMetricRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public HeatmapBackendRequest(HeatmapBackendRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public HeatmapBackendRequest(StyledProcessRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public HeatmapBackendRequest(StyledMetricsHistogramRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("StyledMetricRequest", new GenericType<StyledMetricRequest>() {});
    schemas.put("HeatmapBackendRequestFormula", new GenericType<HeatmapBackendRequestFormula>() {});
    schemas.put("StyledProcessRequest", new GenericType<StyledProcessRequest>() {});
    schemas.put(
        "StyledMetricsHistogramRequest", new GenericType<StyledMetricsHistogramRequest>() {});
    JSON.registerDescendants(HeatmapBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return HeatmapBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: StyledMetricRequest, HeatmapBackendRequestFormula,
   * StyledProcessRequest, StyledMetricsHistogramRequest
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(StyledMetricRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(HeatmapBackendRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(StyledProcessRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(StyledMetricsHistogramRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be StyledMetricRequest, HeatmapBackendRequestFormula,"
            + " StyledProcessRequest, StyledMetricsHistogramRequest");
  }

  /**
   * Get the actual instance, which can be the following: StyledMetricRequest,
   * HeatmapBackendRequestFormula, StyledProcessRequest, StyledMetricsHistogramRequest
   *
   * @return The actual instance (StyledMetricRequest, HeatmapBackendRequestFormula,
   *     StyledProcessRequest, StyledMetricsHistogramRequest)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledMetricRequest`. If the actual instance is not
   * `StyledMetricRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledMetricRequest`
   * @throws ClassCastException if the instance is not `StyledMetricRequest`
   */
  public StyledMetricRequest getStyledMetricRequest() throws ClassCastException {
    return (StyledMetricRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `HeatmapBackendRequestFormula`. If the actual instance is not
   * `HeatmapBackendRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `HeatmapBackendRequestFormula`
   * @throws ClassCastException if the instance is not `HeatmapBackendRequestFormula`
   */
  public HeatmapBackendRequestFormula getHeatmapBackendRequestFormula() throws ClassCastException {
    return (HeatmapBackendRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledProcessRequest`. If the actual instance is not
   * `StyledProcessRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledProcessRequest`
   * @throws ClassCastException if the instance is not `StyledProcessRequest`
   */
  public StyledProcessRequest getStyledProcessRequest() throws ClassCastException {
    return (StyledProcessRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `StyledMetricsHistogramRequest`. If the actual instance is not
   * `StyledMetricsHistogramRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `StyledMetricsHistogramRequest`
   * @throws ClassCastException if the instance is not `StyledMetricsHistogramRequest`
   */
  public StyledMetricsHistogramRequest getStyledMetricsHistogramRequest()
      throws ClassCastException {
    return (StyledMetricsHistogramRequest) super.getActualInstance();
  }
}
