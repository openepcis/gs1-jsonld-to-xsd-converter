package io.openepcis.webvocabulary.converter;

import org.junit.jupiter.api.Test;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XsdGenerationTest {

    File expectedRelationsFile = new File("src/main/resources/schema/JsonLdSchemaRelations.json"); // Define the expected file path
    File expectedXSDFile = new File("src/main/resources/schema/JsonLdSchemaXSD.xsd"); // Define the expected file path

    @Test
    void generateXsdFromInputStreamV_11() throws ParserConfigurationException, IOException, TransformerException {
        final InputStream inputStream = getClass().getResourceAsStream("/gs1Voc_v1_11.jsonld");
        WebVocabularyParser webVocabularyParser = new WebVocabularyParser();
        webVocabularyParser.parseJsonLdData(inputStream);

        assertTrue(expectedRelationsFile.exists(), "Expected file JsonLdSchemaRelations.json to exist"); // Assert that the file exists
        assertTrue(expectedXSDFile.exists(), "Expected file JsonLdSchemaXSD.xsd to exist"); // Assert that the file exists

        // Content must match the golden baseline
        final String goldenJson = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaRelations.v1_11.json"));
        final String actualJson = Files.readString(expectedRelationsFile.toPath());
        assertEquals(goldenJson, actualJson, "Generated JSON does not match the golden baseline"); // Assert that the content matches the golden baseline

        // Content must match the golden baseline
        final String goldenXsd = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaXSD.v1_11.xsd"));
        final String actualXsd = Files.readString(expectedXSDFile.toPath());
        assertEquals(goldenXsd, actualXsd, "Generated XSD does not match the golden baseline"); // Assert that the content matches the golden baseline´
    }

    @Test
    void generateXsdFromInputStreamV1_16() throws ParserConfigurationException, IOException, TransformerException {
        final InputStream inputStream = getClass().getResourceAsStream("/gs1Voc_v1_16.jsonld");
        WebVocabularyParser webVocabularyParser = new WebVocabularyParser();
        webVocabularyParser.parseJsonLdData(inputStream);

        assertTrue(expectedRelationsFile.exists(), "Expected file JsonLdSchemaRelations.v1_16.json to exist"); // Assert that the file exists
        assertTrue(expectedXSDFile.exists(), "Expected file JsonLdSchemaRelations.v1_16.json to exist"); // Assert that the file exists

        // Content must match the golden baseline
        final String goldenJson = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaRelations.v1_16.json"));
        final String actualJson = Files.readString(expectedRelationsFile.toPath());
        assertEquals(goldenJson, actualJson, "Generated JSON does not match the golden baseline"); // Assert that the content matches the golden baseline

        // Content must match the golden baseline
        final String goldenXsd = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaXSD.v1_16.xsd"));
        final String actualXsd = Files.readString(expectedXSDFile.toPath());
        assertEquals(goldenXsd, actualXsd, "Generated XSD does not match the golden baseline"); // Assert that the content matches the golden baseline´
    }

    @Test
    void generateXsdFromUrlV1_11() throws ParserConfigurationException, IOException, TransformerException {
        final String jsonLdURL = "https://raw.githubusercontent.com/gs1/WebVoc/refs/heads/master/v1.11/gs1Voc_v1_11.jsonld";
        WebVocabularyParser webVocabularyParser = new WebVocabularyParser();
        webVocabularyParser.parseJsonLdData(jsonLdURL);

        assertTrue(expectedRelationsFile.exists(), "Expected file JsonLdSchemaRelations.v1_11.json to exist"); // Assert that the file exists
        assertTrue(expectedXSDFile.exists(), "Expected file JsonLdSchemaRelations.v1_11.json to exist"); // Assert that the file exists

        // Content must match the golden baseline
        final String goldenJson = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaRelations.v1_11.json"));
        final String actualJson = Files.readString(expectedRelationsFile.toPath());
        assertEquals(goldenJson, actualJson, "Generated JSON does not match the golden baseline"); // Assert that the content matches the golden baseline

        // Content must match the golden baseline
        final String goldenXsd = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaXSD.v1_11.xsd"));
        final String actualXsd = Files.readString(expectedXSDFile.toPath());
        assertEquals(goldenXsd, actualXsd, "Generated XSD does not match the golden baseline"); // Assert that the content matches the golden baseline´

    }

    @Test
    void generateXsdFromUrlV1_16() throws ParserConfigurationException, IOException, TransformerException {
        final String jsonLdURL = "https://raw.githubusercontent.com/gs1/WebVoc/refs/heads/master/v1.16/gs1Voc.jsonld";
        WebVocabularyParser webVocabularyParser = new WebVocabularyParser();
        webVocabularyParser.parseJsonLdData(jsonLdURL);

        assertTrue(expectedRelationsFile.exists(), "Expected file JsonLdSchemaRelations.v1_11.json to exist"); // Assert that the file exists
        assertTrue(expectedXSDFile.exists(), "Expected file JsonLdSchemaRelations.v1_11.json to exist"); // Assert that the file exists

        // Content must match the golden baseline
        final String goldenJson = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaRelations.v1_16.json"));
        final String actualJson = Files.readString(expectedRelationsFile.toPath());
        assertEquals(goldenJson, actualJson, "Generated JSON does not match the golden baseline"); // Assert that the content matches the golden baseline

        // Content must match the golden baseline
        final String goldenXsd = Files.readString(Path.of("src/test/resources/golden/JsonLdSchemaXSD.v1_16.xsd"));
        final String actualXsd = Files.readString(expectedXSDFile.toPath());
        assertEquals(goldenXsd, actualXsd, "Generated XSD does not match the golden baseline"); // Assert that the content matches the golden baseline´

    }

    @Test
    void runMavenGenerateSources() throws IOException, InterruptedException {
        //Maven command to be executed
        final ProcessBuilder processBuilder = new ProcessBuilder("mvn", "generate-sources");
        processBuilder.directory(new File(System.getProperty("user.dir"))); // Set the working directory to the project root
        processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);  // Redirect the output and error streams to the console for debugging purposes
        processBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);

        final Process process = processBuilder.start(); //Start the Maven process
        final boolean completed = process.waitFor(5, TimeUnit.MINUTES); // Wait for the process to complete, with a timeout of 5 minutes
        final int exitCode = process.exitValue();  // Check if the process completed successfully
        final File generatedSourcesDir = new File("target/generated-sources"); // To check if directory is created

        assertTrue(completed && exitCode == 0, "Maven generate-sources command failed!");
        assertTrue(generatedSourcesDir.exists(), "Generated sources directory does not exist!"); // Verify that the generated sources directory exists

    }
}
