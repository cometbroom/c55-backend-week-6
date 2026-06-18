package net.hackyourfuture.backend.week6.postify.tracks;

import net.hackyourfuture.backend.week6.postify.TestContainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Profile;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for <code>TrackLyricsController</code>.
 * <p>
 * These are true integration tests:
 * - The full Spring context is loaded (@SpringBootTest).
 * - A real PostgreSQL database is used (via {@link TestContainersConfiguration}).
 * - Only the external Lyrics API client is mocked.
 * <p>
 * <code>@Import</code> brings in the {@link TestContainersConfiguration} which holds our
 * {@link org.testcontainers.postgresql.PostgreSQLContainer} bean.
 * <p>
 * <code>@Profile("default")</code> is an explicit way to declare that this test class works with the main application
 * properties: <code>src/main/resources/application.properties</code> that has the datasource configuration.
 **/
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestContainersConfiguration.class)
@Sql(scripts = "classpath:lyrics-test-data.sql")
@Profile("default")
class TrackLyricsControllerTest {

  @Autowired
  private MockMvc mockMvc;

  // Your thin LyricsClient to mock
  // @MockitoBean private LyricsClient lyricsClient;

  // No more repository mocking is needed.

  @Test
  void whenLyricsEndpointCalled_returnsTrackWithLyrics() throws Exception {
    // Mock the LyricsClient to return a track with the given ID
    // when(lyricsClient.getTrack(...

    mockMvc.perform(get("/tracks/{id}/lyrics", 41));
  }
}
