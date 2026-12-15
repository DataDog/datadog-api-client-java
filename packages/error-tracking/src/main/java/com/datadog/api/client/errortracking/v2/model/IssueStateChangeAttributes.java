/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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
@JsonDeserialize(using = IssueStateChangeAttributes.IssueStateChangeAttributesDeserializer.class)
@JsonSerialize(using = IssueStateChangeAttributes.IssueStateChangeAttributesSerializer.class)
public class IssueStateChangeAttributes extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(IssueStateChangeAttributes.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class IssueStateChangeAttributesSerializer
      extends StdSerializer<IssueStateChangeAttributes> {
    public IssueStateChangeAttributesSerializer(Class<IssueStateChangeAttributes> t) {
      super(t);
    }

    public IssueStateChangeAttributesSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueStateChangeAttributes value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class IssueStateChangeAttributesDeserializer
      extends StdDeserializer<IssueStateChangeAttributes> {
    public IssueStateChangeAttributesDeserializer() {
      this(IssueStateChangeAttributes.class);
    }

    public IssueStateChangeAttributesDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public IssueStateChangeAttributes deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize IssueStateChangeByUnknownAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByUnknownAttributes.class.equals(Integer.class)
            || IssueStateChangeByUnknownAttributes.class.equals(Long.class)
            || IssueStateChangeByUnknownAttributes.class.equals(Float.class)
            || IssueStateChangeByUnknownAttributes.class.equals(Double.class)
            || IssueStateChangeByUnknownAttributes.class.equals(Boolean.class)
            || IssueStateChangeByUnknownAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByUnknownAttributes.class.equals(Integer.class)
                        || IssueStateChangeByUnknownAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByUnknownAttributes.class.equals(Float.class)
                        || IssueStateChangeByUnknownAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByUnknownAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByUnknownAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueStateChangeByUnknownAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByUnknownAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueStateChangeByUnknownAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByUnknownAttributes'",
            e);
      }

      // deserialize IssueStateChangeByUserAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByUserAttributes.class.equals(Integer.class)
            || IssueStateChangeByUserAttributes.class.equals(Long.class)
            || IssueStateChangeByUserAttributes.class.equals(Float.class)
            || IssueStateChangeByUserAttributes.class.equals(Double.class)
            || IssueStateChangeByUserAttributes.class.equals(Boolean.class)
            || IssueStateChangeByUserAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByUserAttributes.class.equals(Integer.class)
                        || IssueStateChangeByUserAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByUserAttributes.class.equals(Float.class)
                        || IssueStateChangeByUserAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByUserAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByUserAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(IssueStateChangeByUserAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByUserAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueStateChangeByUserAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'IssueStateChangeByUserAttributes'", e);
      }

      // deserialize IssueStateChangeByPublicApiAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByPublicApiAttributes.class.equals(Integer.class)
            || IssueStateChangeByPublicApiAttributes.class.equals(Long.class)
            || IssueStateChangeByPublicApiAttributes.class.equals(Float.class)
            || IssueStateChangeByPublicApiAttributes.class.equals(Double.class)
            || IssueStateChangeByPublicApiAttributes.class.equals(Boolean.class)
            || IssueStateChangeByPublicApiAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByPublicApiAttributes.class.equals(Integer.class)
                        || IssueStateChangeByPublicApiAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByPublicApiAttributes.class.equals(Float.class)
                        || IssueStateChangeByPublicApiAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByPublicApiAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByPublicApiAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(IssueStateChangeByPublicApiAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByPublicApiAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueStateChangeByPublicApiAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByPublicApiAttributes'",
            e);
      }

      // deserialize IssueStateChangeByBitsErrorTrackingAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Integer.class)
            || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Long.class)
            || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Float.class)
            || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Double.class)
            || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Boolean.class)
            || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Integer.class)
                        || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Float.class)
                        || IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByBitsErrorTrackingAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByBitsErrorTrackingAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByBitsErrorTrackingAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByBitsErrorTrackingAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByBitsErrorTrackingAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByBitsErrorTrackingAttributes'",
            e);
      }

      // deserialize IssueStateChangeByAssignmentAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByAssignmentAttributes.class.equals(Integer.class)
            || IssueStateChangeByAssignmentAttributes.class.equals(Long.class)
            || IssueStateChangeByAssignmentAttributes.class.equals(Float.class)
            || IssueStateChangeByAssignmentAttributes.class.equals(Double.class)
            || IssueStateChangeByAssignmentAttributes.class.equals(Boolean.class)
            || IssueStateChangeByAssignmentAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByAssignmentAttributes.class.equals(Integer.class)
                        || IssueStateChangeByAssignmentAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByAssignmentAttributes.class.equals(Float.class)
                        || IssueStateChangeByAssignmentAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByAssignmentAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByAssignmentAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByAssignmentAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByAssignmentAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'IssueStateChangeByAssignmentAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByAssignmentAttributes'",
            e);
      }

      // deserialize IssueStateChangeByCaseCreationAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByCaseCreationAttributes.class.equals(Integer.class)
            || IssueStateChangeByCaseCreationAttributes.class.equals(Long.class)
            || IssueStateChangeByCaseCreationAttributes.class.equals(Float.class)
            || IssueStateChangeByCaseCreationAttributes.class.equals(Double.class)
            || IssueStateChangeByCaseCreationAttributes.class.equals(Boolean.class)
            || IssueStateChangeByCaseCreationAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByCaseCreationAttributes.class.equals(Integer.class)
                        || IssueStateChangeByCaseCreationAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByCaseCreationAttributes.class.equals(Float.class)
                        || IssueStateChangeByCaseCreationAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByCaseCreationAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByCaseCreationAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByCaseCreationAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByCaseCreationAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'IssueStateChangeByCaseCreationAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByCaseCreationAttributes'",
            e);
      }

      // deserialize IssueStateChangeByCaseSyncAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByCaseSyncAttributes.class.equals(Integer.class)
            || IssueStateChangeByCaseSyncAttributes.class.equals(Long.class)
            || IssueStateChangeByCaseSyncAttributes.class.equals(Float.class)
            || IssueStateChangeByCaseSyncAttributes.class.equals(Double.class)
            || IssueStateChangeByCaseSyncAttributes.class.equals(Boolean.class)
            || IssueStateChangeByCaseSyncAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByCaseSyncAttributes.class.equals(Integer.class)
                        || IssueStateChangeByCaseSyncAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByCaseSyncAttributes.class.equals(Float.class)
                        || IssueStateChangeByCaseSyncAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByCaseSyncAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByCaseSyncAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(IssueStateChangeByCaseSyncAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByCaseSyncAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'IssueStateChangeByCaseSyncAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByCaseSyncAttributes'",
            e);
      }

      // deserialize IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                Integer.class)
            || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                Long.class)
            || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                Float.class)
            || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                Double.class)
            || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                Boolean.class)
            || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                            Integer.class)
                        || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class
                            .equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                            Float.class)
                        || IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class
                            .equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(
                      IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes'",
            e);
      }

      // deserialize IssueStateChangeByAutoResolveNaiveAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Integer.class)
            || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Long.class)
            || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Float.class)
            || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Double.class)
            || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Boolean.class)
            || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Integer.class)
                        || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Float.class)
                        || IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByAutoResolveNaiveAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByAutoResolveNaiveAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByAutoResolveNaiveAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByAutoResolveNaiveAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByAutoResolveNaiveAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByAutoResolveNaiveAttributes'",
            e);
      }

      // deserialize IssueStateChangeByAutoResolveVersionAwareAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Integer.class)
            || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Long.class)
            || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Float.class)
            || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Double.class)
            || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Boolean.class)
            || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Integer.class)
                        || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Float.class)
                        || IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByAutoResolveVersionAwareAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByAutoResolveVersionAwareAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByAutoResolveVersionAwareAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByAutoResolveVersionAwareAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'IssueStateChangeByAutoResolveVersionAwareAttributes'",
            e);
      }

      // deserialize IssueStateChangeByRegressionNaiveAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByRegressionNaiveAttributes.class.equals(Integer.class)
            || IssueStateChangeByRegressionNaiveAttributes.class.equals(Long.class)
            || IssueStateChangeByRegressionNaiveAttributes.class.equals(Float.class)
            || IssueStateChangeByRegressionNaiveAttributes.class.equals(Double.class)
            || IssueStateChangeByRegressionNaiveAttributes.class.equals(Boolean.class)
            || IssueStateChangeByRegressionNaiveAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByRegressionNaiveAttributes.class.equals(Integer.class)
                        || IssueStateChangeByRegressionNaiveAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByRegressionNaiveAttributes.class.equals(Float.class)
                        || IssueStateChangeByRegressionNaiveAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByRegressionNaiveAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByRegressionNaiveAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByRegressionNaiveAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByRegressionNaiveAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByRegressionNaiveAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByRegressionNaiveAttributes'",
            e);
      }

      // deserialize IssueStateChangeByRegressionVersionAwareAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Integer.class)
            || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Long.class)
            || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Float.class)
            || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Double.class)
            || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Boolean.class)
            || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Integer.class)
                        || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Float.class)
                        || IssueStateChangeByRegressionVersionAwareAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByRegressionVersionAwareAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByRegressionVersionAwareAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByRegressionVersionAwareAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByRegressionVersionAwareAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByRegressionVersionAwareAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByRegressionVersionAwareAttributes'",
            e);
      }

      // deserialize IssueStateChangeByIssueWatchAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByIssueWatchAttributes.class.equals(Integer.class)
            || IssueStateChangeByIssueWatchAttributes.class.equals(Long.class)
            || IssueStateChangeByIssueWatchAttributes.class.equals(Float.class)
            || IssueStateChangeByIssueWatchAttributes.class.equals(Double.class)
            || IssueStateChangeByIssueWatchAttributes.class.equals(Boolean.class)
            || IssueStateChangeByIssueWatchAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByIssueWatchAttributes.class.equals(Integer.class)
                        || IssueStateChangeByIssueWatchAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByIssueWatchAttributes.class.equals(Float.class)
                        || IssueStateChangeByIssueWatchAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByIssueWatchAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByIssueWatchAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByIssueWatchAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByIssueWatchAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'IssueStateChangeByIssueWatchAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByIssueWatchAttributes'",
            e);
      }

      // deserialize IssueStateChangeByPullRequestLinkAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (IssueStateChangeByPullRequestLinkAttributes.class.equals(Integer.class)
            || IssueStateChangeByPullRequestLinkAttributes.class.equals(Long.class)
            || IssueStateChangeByPullRequestLinkAttributes.class.equals(Float.class)
            || IssueStateChangeByPullRequestLinkAttributes.class.equals(Double.class)
            || IssueStateChangeByPullRequestLinkAttributes.class.equals(Boolean.class)
            || IssueStateChangeByPullRequestLinkAttributes.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((IssueStateChangeByPullRequestLinkAttributes.class.equals(Integer.class)
                        || IssueStateChangeByPullRequestLinkAttributes.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((IssueStateChangeByPullRequestLinkAttributes.class.equals(Float.class)
                        || IssueStateChangeByPullRequestLinkAttributes.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (IssueStateChangeByPullRequestLinkAttributes.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (IssueStateChangeByPullRequestLinkAttributes.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(IssueStateChangeByPullRequestLinkAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((IssueStateChangeByPullRequestLinkAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'IssueStateChangeByPullRequestLinkAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'IssueStateChangeByPullRequestLinkAttributes'",
            e);
      }

      IssueStateChangeAttributes ret = new IssueStateChangeAttributes();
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
    public IssueStateChangeAttributes getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "IssueStateChangeAttributes cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public IssueStateChangeAttributes() {
    super("oneOf", Boolean.FALSE);
  }

  public IssueStateChangeAttributes(IssueStateChangeByUnknownAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByUserAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByPublicApiAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByBitsErrorTrackingAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByAssignmentAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByCaseCreationAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByCaseSyncAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(
      IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByAutoResolveNaiveAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByAutoResolveVersionAwareAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByRegressionNaiveAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByRegressionVersionAwareAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByIssueWatchAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public IssueStateChangeAttributes(IssueStateChangeByPullRequestLinkAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "IssueStateChangeByUnknownAttributes",
        new GenericType<IssueStateChangeByUnknownAttributes>() {});
    schemas.put(
        "IssueStateChangeByUserAttributes", new GenericType<IssueStateChangeByUserAttributes>() {});
    schemas.put(
        "IssueStateChangeByPublicApiAttributes",
        new GenericType<IssueStateChangeByPublicApiAttributes>() {});
    schemas.put(
        "IssueStateChangeByBitsErrorTrackingAttributes",
        new GenericType<IssueStateChangeByBitsErrorTrackingAttributes>() {});
    schemas.put(
        "IssueStateChangeByAssignmentAttributes",
        new GenericType<IssueStateChangeByAssignmentAttributes>() {});
    schemas.put(
        "IssueStateChangeByCaseCreationAttributes",
        new GenericType<IssueStateChangeByCaseCreationAttributes>() {});
    schemas.put(
        "IssueStateChangeByCaseSyncAttributes",
        new GenericType<IssueStateChangeByCaseSyncAttributes>() {});
    schemas.put(
        "IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes",
        new GenericType<IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes>() {});
    schemas.put(
        "IssueStateChangeByAutoResolveNaiveAttributes",
        new GenericType<IssueStateChangeByAutoResolveNaiveAttributes>() {});
    schemas.put(
        "IssueStateChangeByAutoResolveVersionAwareAttributes",
        new GenericType<IssueStateChangeByAutoResolveVersionAwareAttributes>() {});
    schemas.put(
        "IssueStateChangeByRegressionNaiveAttributes",
        new GenericType<IssueStateChangeByRegressionNaiveAttributes>() {});
    schemas.put(
        "IssueStateChangeByRegressionVersionAwareAttributes",
        new GenericType<IssueStateChangeByRegressionVersionAwareAttributes>() {});
    schemas.put(
        "IssueStateChangeByIssueWatchAttributes",
        new GenericType<IssueStateChangeByIssueWatchAttributes>() {});
    schemas.put(
        "IssueStateChangeByPullRequestLinkAttributes",
        new GenericType<IssueStateChangeByPullRequestLinkAttributes>() {});
    JSON.registerDescendants(
        IssueStateChangeAttributes.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return IssueStateChangeAttributes.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: IssueStateChangeByUnknownAttributes,
   * IssueStateChangeByUserAttributes, IssueStateChangeByPublicApiAttributes,
   * IssueStateChangeByBitsErrorTrackingAttributes, IssueStateChangeByAssignmentAttributes,
   * IssueStateChangeByCaseCreationAttributes, IssueStateChangeByCaseSyncAttributes,
   * IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes,
   * IssueStateChangeByAutoResolveNaiveAttributes,
   * IssueStateChangeByAutoResolveVersionAwareAttributes,
   * IssueStateChangeByRegressionNaiveAttributes,
   * IssueStateChangeByRegressionVersionAwareAttributes, IssueStateChangeByIssueWatchAttributes,
   * IssueStateChangeByPullRequestLinkAttributes
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        IssueStateChangeByUnknownAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByUserAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByPublicApiAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByBitsErrorTrackingAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByAssignmentAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByCaseCreationAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByCaseSyncAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByAutoResolveNaiveAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByAutoResolveVersionAwareAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByRegressionNaiveAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByRegressionVersionAwareAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByIssueWatchAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        IssueStateChangeByPullRequestLinkAttributes.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be IssueStateChangeByUnknownAttributes,"
            + " IssueStateChangeByUserAttributes, IssueStateChangeByPublicApiAttributes,"
            + " IssueStateChangeByBitsErrorTrackingAttributes,"
            + " IssueStateChangeByAssignmentAttributes, IssueStateChangeByCaseCreationAttributes,"
            + " IssueStateChangeByCaseSyncAttributes,"
            + " IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes,"
            + " IssueStateChangeByAutoResolveNaiveAttributes,"
            + " IssueStateChangeByAutoResolveVersionAwareAttributes,"
            + " IssueStateChangeByRegressionNaiveAttributes,"
            + " IssueStateChangeByRegressionVersionAwareAttributes,"
            + " IssueStateChangeByIssueWatchAttributes,"
            + " IssueStateChangeByPullRequestLinkAttributes");
  }

  /**
   * Get the actual instance, which can be the following: IssueStateChangeByUnknownAttributes,
   * IssueStateChangeByUserAttributes, IssueStateChangeByPublicApiAttributes,
   * IssueStateChangeByBitsErrorTrackingAttributes, IssueStateChangeByAssignmentAttributes,
   * IssueStateChangeByCaseCreationAttributes, IssueStateChangeByCaseSyncAttributes,
   * IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes,
   * IssueStateChangeByAutoResolveNaiveAttributes,
   * IssueStateChangeByAutoResolveVersionAwareAttributes,
   * IssueStateChangeByRegressionNaiveAttributes,
   * IssueStateChangeByRegressionVersionAwareAttributes, IssueStateChangeByIssueWatchAttributes,
   * IssueStateChangeByPullRequestLinkAttributes
   *
   * @return The actual instance (IssueStateChangeByUnknownAttributes,
   *     IssueStateChangeByUserAttributes, IssueStateChangeByPublicApiAttributes,
   *     IssueStateChangeByBitsErrorTrackingAttributes, IssueStateChangeByAssignmentAttributes,
   *     IssueStateChangeByCaseCreationAttributes, IssueStateChangeByCaseSyncAttributes,
   *     IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes,
   *     IssueStateChangeByAutoResolveNaiveAttributes,
   *     IssueStateChangeByAutoResolveVersionAwareAttributes,
   *     IssueStateChangeByRegressionNaiveAttributes,
   *     IssueStateChangeByRegressionVersionAwareAttributes, IssueStateChangeByIssueWatchAttributes,
   *     IssueStateChangeByPullRequestLinkAttributes)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByUnknownAttributes`. If the actual instance is not
   * `IssueStateChangeByUnknownAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByUnknownAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByUnknownAttributes`
   */
  public IssueStateChangeByUnknownAttributes getIssueStateChangeByUnknownAttributes()
      throws ClassCastException {
    return (IssueStateChangeByUnknownAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByUserAttributes`. If the actual instance is not
   * `IssueStateChangeByUserAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByUserAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByUserAttributes`
   */
  public IssueStateChangeByUserAttributes getIssueStateChangeByUserAttributes()
      throws ClassCastException {
    return (IssueStateChangeByUserAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByPublicApiAttributes`. If the actual instance is
   * not `IssueStateChangeByPublicApiAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByPublicApiAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByPublicApiAttributes`
   */
  public IssueStateChangeByPublicApiAttributes getIssueStateChangeByPublicApiAttributes()
      throws ClassCastException {
    return (IssueStateChangeByPublicApiAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByBitsErrorTrackingAttributes`. If the actual
   * instance is not `IssueStateChangeByBitsErrorTrackingAttributes`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `IssueStateChangeByBitsErrorTrackingAttributes`
   * @throws ClassCastException if the instance is not
   *     `IssueStateChangeByBitsErrorTrackingAttributes`
   */
  public IssueStateChangeByBitsErrorTrackingAttributes
      getIssueStateChangeByBitsErrorTrackingAttributes() throws ClassCastException {
    return (IssueStateChangeByBitsErrorTrackingAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByAssignmentAttributes`. If the actual instance is
   * not `IssueStateChangeByAssignmentAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByAssignmentAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByAssignmentAttributes`
   */
  public IssueStateChangeByAssignmentAttributes getIssueStateChangeByAssignmentAttributes()
      throws ClassCastException {
    return (IssueStateChangeByAssignmentAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByCaseCreationAttributes`. If the actual instance
   * is not `IssueStateChangeByCaseCreationAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByCaseCreationAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByCaseCreationAttributes`
   */
  public IssueStateChangeByCaseCreationAttributes getIssueStateChangeByCaseCreationAttributes()
      throws ClassCastException {
    return (IssueStateChangeByCaseCreationAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByCaseSyncAttributes`. If the actual instance is
   * not `IssueStateChangeByCaseSyncAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByCaseSyncAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByCaseSyncAttributes`
   */
  public IssueStateChangeByCaseSyncAttributes getIssueStateChangeByCaseSyncAttributes()
      throws ClassCastException {
    return (IssueStateChangeByCaseSyncAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes`.
   * If the actual instance is not
   * `IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of
   *     `IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes`
   * @throws ClassCastException if the instance is not
   *     `IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes`
   */
  public IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes
      getIssueStateChangeByAutoResolveUndetectedRecommendationsAttributes()
          throws ClassCastException {
    return (IssueStateChangeByAutoResolveUndetectedRecommendationsAttributes)
        super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByAutoResolveNaiveAttributes`. If the actual
   * instance is not `IssueStateChangeByAutoResolveNaiveAttributes`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `IssueStateChangeByAutoResolveNaiveAttributes`
   * @throws ClassCastException if the instance is not
   *     `IssueStateChangeByAutoResolveNaiveAttributes`
   */
  public IssueStateChangeByAutoResolveNaiveAttributes
      getIssueStateChangeByAutoResolveNaiveAttributes() throws ClassCastException {
    return (IssueStateChangeByAutoResolveNaiveAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByAutoResolveVersionAwareAttributes`. If the actual
   * instance is not `IssueStateChangeByAutoResolveVersionAwareAttributes`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByAutoResolveVersionAwareAttributes`
   * @throws ClassCastException if the instance is not
   *     `IssueStateChangeByAutoResolveVersionAwareAttributes`
   */
  public IssueStateChangeByAutoResolveVersionAwareAttributes
      getIssueStateChangeByAutoResolveVersionAwareAttributes() throws ClassCastException {
    return (IssueStateChangeByAutoResolveVersionAwareAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByRegressionNaiveAttributes`. If the actual
   * instance is not `IssueStateChangeByRegressionNaiveAttributes`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `IssueStateChangeByRegressionNaiveAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByRegressionNaiveAttributes`
   */
  public IssueStateChangeByRegressionNaiveAttributes
      getIssueStateChangeByRegressionNaiveAttributes() throws ClassCastException {
    return (IssueStateChangeByRegressionNaiveAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByRegressionVersionAwareAttributes`. If the actual
   * instance is not `IssueStateChangeByRegressionVersionAwareAttributes`, the ClassCastException
   * will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByRegressionVersionAwareAttributes`
   * @throws ClassCastException if the instance is not
   *     `IssueStateChangeByRegressionVersionAwareAttributes`
   */
  public IssueStateChangeByRegressionVersionAwareAttributes
      getIssueStateChangeByRegressionVersionAwareAttributes() throws ClassCastException {
    return (IssueStateChangeByRegressionVersionAwareAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByIssueWatchAttributes`. If the actual instance is
   * not `IssueStateChangeByIssueWatchAttributes`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `IssueStateChangeByIssueWatchAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByIssueWatchAttributes`
   */
  public IssueStateChangeByIssueWatchAttributes getIssueStateChangeByIssueWatchAttributes()
      throws ClassCastException {
    return (IssueStateChangeByIssueWatchAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `IssueStateChangeByPullRequestLinkAttributes`. If the actual
   * instance is not `IssueStateChangeByPullRequestLinkAttributes`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `IssueStateChangeByPullRequestLinkAttributes`
   * @throws ClassCastException if the instance is not `IssueStateChangeByPullRequestLinkAttributes`
   */
  public IssueStateChangeByPullRequestLinkAttributes
      getIssueStateChangeByPullRequestLinkAttributes() throws ClassCastException {
    return (IssueStateChangeByPullRequestLinkAttributes) super.getActualInstance();
  }
}
