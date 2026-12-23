
package com.spring.rest.util;

import java.lang.reflect.Field;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ModelMapperUtil {

	public static <Req, Model> Model mapCreateRequestToModel(Req requestObj, Class<Model> modelClass) {

		try {
			Model model = modelClass.getDeclaredConstructor().newInstance();

			// Copy fields where names match
			for (Field reqField : requestObj.getClass().getDeclaredFields()) {

				reqField.setAccessible(true);
				Object value = reqField.get(requestObj);

				try {
					Field modelField = modelClass.getDeclaredField(reqField.getName());
					modelField.setAccessible(true);

					// Only overwrite if request value is not null
					if (value != null) {

						// Convert String date to Date when required
						value = convertValue(value, modelField.getType());

						modelField.set(model, value);
					}

				} catch (NoSuchFieldException ignore) {
					// Ignore fields not present in model
				}
			}

			// Solr-required fields

			// Set ID
			try {
				Field idField = modelClass.getDeclaredField("iD");
				idField.setAccessible(true);
				idField.set(model, Utility.getUniqueId());

			} catch (NoSuchFieldException e) {
				// If some model does not have ID, ignore
			}

			// Timestamp fields
			Instant now = Instant.now();

			try {
				Field created = modelClass.getDeclaredField("createdAt");
				created.setAccessible(true);
				created.set(model, convertValue(now, created.getType()));

			} catch (NoSuchFieldException ignore) {
			}

			try {
				Field updated = modelClass.getDeclaredField("updatedAt");
				updated.setAccessible(true);
				updated.set(model, convertValue(now, updated.getType()));

			} catch (NoSuchFieldException ignore) {
			}

			return model;

		} catch (Exception e) {
			throw new RuntimeException("Failed to map request to model", e);
		}
	}

	/**
	 * Converts values to the target field type.
	 */
	private static Object convertValue(Object value, Class<?> targetType) {

		if (value == null) {
			return null;
		}

		// Already matching type
		if (targetType.isInstance(value)) {
			return value;
		}

		// String to Date
		if (targetType == Date.class && value instanceof String) {

			String dateValue = ((String) value).trim();

			try {
				return Date.from(Instant.parse(dateValue));

			} catch (Exception e) {
				try {
					return Date.from(LocalDateTime.parse(dateValue).atZone(ZoneId.systemDefault()).toInstant());

				} catch (Exception ex) {
					throw new IllegalArgumentException("Invalid date format: " + dateValue, ex);
				}
			}
		}

		// Instant to Date
		if (targetType == Date.class && value instanceof Instant) {
			return Date.from((Instant) value);
		}

		// Date to String
		if (targetType == String.class && value instanceof Instant) {
			return DateTimeFormatter.ISO_INSTANT.format((Instant) value);
		}

		// Instant to String
		if (targetType == String.class && value instanceof Date) {
			return DateTimeFormatter.ISO_INSTANT.format(((Date) value).toInstant());
		}

		return value;
	}
}
