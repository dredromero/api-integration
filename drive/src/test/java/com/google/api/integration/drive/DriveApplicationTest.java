package com.google.api.integration.drive;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DriveApplicationTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	private String testFolderId;
	private String testFileId;

	@AfterAll
	void cleanup() throws Exception {
		// optionally delete folder/files via Drive API
	}

	// ---------- CREATE FOLDER ----------

	@Test
	@Order(1)
	void shouldCreateFolder() throws Exception {

		String response =
				mockMvc.perform(post("/drive/folder")
								.param("name", "integration-test-folder"))
						.andExpect(status().isOk())
						.andReturn()
						.getResponse()
						.getContentAsString();

		assertThat(response).isNotBlank();
		testFolderId = response;
	}

	// ---------- UPLOAD ----------

	@Test
	@Order(2)
	void shouldUploadFile() throws Exception {

		MockMultipartFile file = new MockMultipartFile(
				"file",
				"test.txt",
				MediaType.TEXT_PLAIN_VALUE,
				"integration test".getBytes()
		);

		String response =
				mockMvc.perform(multipart("/drive/upload")
								.file(file)
								.param("folderId", testFolderId))
						.andExpect(status().isOk())
						.andReturn()
						.getResponse()
						.getContentAsString();

		assertThat(response).isNotBlank();
		testFileId = response;
	}

	// ---------- LIST ----------

	@Test
	@Order(3)
	void shouldListFiles() throws Exception {

		String response =
				mockMvc.perform(get("/drive/list")
								.param("folderId", testFolderId))
						.andExpect(status().isOk())
						.andReturn()
						.getResponse()
						.getContentAsString();

		List<Map<String, Object>> files =
				objectMapper.readValue(response, new TypeReference<>() {});

		assertThat(files).isNotEmpty();
		assertThat(files.stream()
				.anyMatch(f -> f.get("id").equals(testFileId)))
				.isTrue();
	}

	// ---------- DOWNLOAD ----------

	@Test
	@Order(4)
	void shouldDownloadFile() throws Exception {

		byte[] content =
				mockMvc.perform(get("/drive/download/{id}", testFileId))
						.andExpect(status().isOk())
						.andExpect(header().exists("Content-Disposition"))
						.andReturn()
						.getResponse()
						.getContentAsByteArray();

		assertThat(new String(content)).contains("integration test");
	}
}

