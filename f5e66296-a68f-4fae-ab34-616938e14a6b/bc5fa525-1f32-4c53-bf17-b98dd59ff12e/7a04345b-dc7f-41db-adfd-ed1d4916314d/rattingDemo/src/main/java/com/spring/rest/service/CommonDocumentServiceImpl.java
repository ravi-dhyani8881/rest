package com.spring.rest.service;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrInputDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.spring.rest.solr.SolrConnection;
import com.spring.rest.util.ResponseMessage;
import com.spring.rest.util.Utility;
import com.fasterxml.jackson.core.type.TypeReference;

@Component
public class CommonDocumentServiceImpl implements CommonDocumentService {

	private static final ObjectMapper SOLR_OBJECT_MAPPER = createSolrObjectMapper();

	@Autowired
	SolrConnection solrConnection;

	private static ObjectMapper createSolrObjectMapper() {
		ObjectMapper mapper = new ObjectMapper();
		mapper.registerModule(new JavaTimeModule());
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		return mapper;
	}

	public String addDocument(Map<String, Object> payload, String url) {
		String ID = Utility.getUniqueId();
		SolrInputDocument document = new SolrInputDocument();
		document.addField("ID", ID);
		try {
			solrConnection.addDocument(url, this.createDoc2(payload, document));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ID;
	}

	public String updateDocument(Map<String, Object> payload, String url) {
		SolrInputDocument document = new SolrInputDocument();
		solrConnection.updateDocument(url, this.createDoc2(payload, document));
		return "sucess";
	}

	public QueryResponse advanceSearchDocument(Map<String, String[]> searchCriteria, String url) {
		return solrConnection.advanceSerach(url, searchCriteria);
	}

	public QueryResponse SearchByQuery(String query, String url) {
		return solrConnection.serachDocument(url, query);
	}

	public ResponseMessage addDocumentWithError(Map<String, Object> payload, String url) {
		String ID = Utility.getUniqueId();
		SolrInputDocument document = new SolrInputDocument();
		document.addField("ID", ID);
		solrConnection.addDocument(url, this.createDoc2(payload, document));
		return null;
	}

	public <T> T advanceSearchDocumentByTemplate(Map<String, String[]> searchCriteria, String url) {
		return solrConnection.advanceSerachByTemplate(url, searchCriteria);
	}

	public <T> T addDocumentByTemplate(Map<String, Object> payload, String url) {
		return (T) solrConnection.addDocumentByTemplate(url, this.createDoc(payload));
	}

	public <T> T updateDocumentByTemplate(Map<String, Object> payload, String url) {
		return (T) solrConnection.updateDocumentByTemplate(url, this.createDoc(payload));
	}

	public <T> T deleteDocumentByTemplate(String query, String url) {
		return (T) solrConnection.deleteByTemplate(url, query);
	}

	public <T> T advanceQueryByTemplate(String query, String url) {
		return (T) solrConnection.serachQueryByTemplate(url, query);
	}

	public SolrInputDocument createDoc(Object payload) {

		SolrInputDocument document = new SolrInputDocument();

		if (payload == null) {
			return document;
		}

		try {
			Map<String, Object> map;

			if (payload instanceof Map<?, ?> rawMap) {

				map = rawMap.entrySet().stream().filter(entry -> entry.getKey() != null).collect(Collectors.toMap(
						entry -> String.valueOf(entry.getKey()), Map.Entry::getValue, (first, second) -> second));

			} else {

				map = SOLR_OBJECT_MAPPER.convertValue(payload, new TypeReference<Map<String, Object>>() {
				});
			}

			map.forEach((k, v) -> {
				if (v != null) {
					document.addField(k, normalizeSolrValue(v));
				}
			});

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to convert payload to SolrInputDocument", e);
		}

		return document;
	}

	public SolrInputDocument createDoc(Map<String, Object> payload) {
		return createDoc2(payload, new SolrInputDocument());
	}

	public SolrInputDocument createDoc2(Map<String, Object> payload, SolrInputDocument document) {
		if (payload == null) {
			return document;
		}
		payload.forEach((k, v) -> {
			if (k != null && v != null) {
				document.addField(k, normalizeSolrValue(v));
			}
		});
		return document;
	}

	private Object normalizeSolrValue(Object value) {

		if (value == null) {
			return null;
		}

		if (value instanceof Date) {
			return DateTimeFormatter.ISO_INSTANT.format(((Date) value).toInstant());
		}

		if (value instanceof Instant) {
			return DateTimeFormatter.ISO_INSTANT.format((Instant) value);
		}

		if (value instanceof OffsetDateTime) {
			return DateTimeFormatter.ISO_INSTANT.format(((OffsetDateTime) value).toInstant());
		}

		if (value instanceof ZonedDateTime) {
			return DateTimeFormatter.ISO_INSTANT.format(((ZonedDateTime) value).toInstant());
		}

		// Handle timestamp values already converted to String
		if (value instanceof String) {
			String dateValue = ((String) value).trim();

			if (dateValue.matches("\\d{4}-\\d{2}-\\d{2}T.*")) {
				try {
					return DateTimeFormatter.ISO_INSTANT.format(OffsetDateTime.parse(dateValue).toInstant());
				} catch (Exception ignored) {
					// Not a valid offset date; leave unchanged
				}
			}
		}
		return value;
	}

	@Override
	public <T> T advanceSearchDocumentAndExceptionByTemplate(Map<String, String[]> searchCriteria, String url,
			SolrQuery solrQuery) {
		return (T) solrConnection.advanceSerachAndExceptionByTemplate(url, searchCriteria, solrQuery);
	}

	@Override
	public <T> T addDocumentAndExceptionByTemplate(Object payload, String url) {
		return (T) solrConnection.addDocumentAndExceptionByTemplate(url, this.createDoc(payload));
	}

	@Override
	public <T> T updateDocumentAndExceptionByTemplate(Object payload, String url) {
		return (T) solrConnection.updateDocumentAndExceptionByTemplate(url, this.createDoc(payload));
	}

	@Override
	public <T> T deleteDocumentAndExceptionByTemplate(String query, String url) {
		return (T) solrConnection.deleteByAndExceptionTemplate(url, query);
	}

	@Override
	public <T> T advanceQueryAndExceptionByTemplate(String query, String url) {
		return solrConnection.serachQueryAndExceptionByTemplate(url, query);
	}
}
