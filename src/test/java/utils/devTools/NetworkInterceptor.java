package utils.devTools;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v154.emulation.Emulation;
import org.openqa.selenium.devtools.v154.fetch.Fetch;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import org.openqa.selenium.devtools.v154.fetch.model.HeaderEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NetworkInterceptor {
    private static final String TEAM_HOST = "https://gwqa.bice.cl";
    private String capturedCookie;
    private static final Logger logger = LoggerFactory.getLogger(NetworkInterceptor.class);
    private DevTools devTools;
    public void init(WebDriver driver) {
        if (!(driver instanceof ChromeDriver chromeDriver)) {
            return;
        }
        devTools = chromeDriver.getDevTools();
        devTools.createSession();
        devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
    }
    public void logBffCalls() {
        devTools.addListener(Fetch.requestPaused(), request -> {
            String url = request.getRequest().getUrl();
            if (url.contains("/bff-quiero-invertir/v1/clients/portfolios")) {
                logger.info(" Modificando BFF: {}",url);
                var headersMap = request.getRequest().getHeaders();
                headersMap.put("x-test", "automation");
                var headers = headersMap.entrySet()
                        .stream()
                        .map(e -> new org.openqa.selenium.devtools.v154.fetch.model.HeaderEntry(
                                e.getKey(),
                                e.getValue().toString()
                        ))
                        .toList();
                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.of(headers.toString()),
                        Optional.empty(),
                        Optional.empty()
                ));
            } else {
                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()
                ));
            }
        });
    }
    public void bffparams(String bff, Map<String, String> params) {
        devTools.addListener(Fetch.requestPaused(), request -> {
            String url = request.getRequest().getUrl();
            if (url.contains(bff)) {
                String newUrl = url;
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    newUrl = newUrl.replaceAll(
                            key + "=[^&]*",
                            key + "=" + value);
                }


                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.of(newUrl),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()
                ));
            } else {
                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()
                ));
            }
        });
    }
    public void injectTeamHeader(String team) {

        devTools.addListener(Fetch.requestPaused(), request -> {

            String url = request.getRequest().getUrl();

            if (url.contains(TEAM_HOST)) {


                var headersMap = request.getRequest().getHeaders();

                headersMap.put("team", team);

                var headers = headersMap.entrySet()

                        .stream()

                        .map(entry -> new HeaderEntry(

                                entry.getKey(),

                                entry.getValue().toString()

                        ))

                        .toList();

                devTools.send(Fetch.continueRequest(

                        request.getRequestId(),

                        Optional.empty(),

                        Optional.empty(),

                        Optional.empty(),

                        Optional.of(headers),

                        Optional.empty()

                ));

            } else {

                devTools.send(Fetch.continueRequest(

                        request.getRequestId(),

                        Optional.empty(),

                        Optional.empty(),

                        Optional.empty(),

                        Optional.empty(),

                        Optional.empty()

                ));

            }

        });

    }
    public void saveCapturedCookie(String filePath) {
        if (capturedCookie == null || capturedCookie.isBlank()) {
            throw new IllegalStateException(
                    "No existe una cookie capturada para guardar"
            );
        }
        try {
            Path path = Path.of(filePath);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, capturedCookie);
            logger.info("Cookie guardada en: {}", path.toAbsolutePath());
        } catch (IOException e) {
            throw new RuntimeException(
                    "Error guardando la cookie en: " + filePath,
                    e
            );
        }
    }
    public void waitAndSaveCapturedCookie(String filePath, Duration timeout) {
        long limit = System.currentTimeMillis() + timeout.toMillis();
        while (
                (capturedCookie == null || capturedCookie.isBlank())
                        && System.currentTimeMillis() < limit
        ) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(
                        "Se interrumpió la espera de la cookie",
                        e
                );
            }
        }
        saveCapturedCookie(filePath);
    }
    public void captureCookieFromHost(String expectedHost) {
        devTools.addListener(Fetch.requestPaused(), request -> {
            String url = request.getRequest().getUrl();
            try {
                URI uri = URI.create(url);
                String host = uri.getHost();
                if (host != null && host.endsWith(expectedHost)) {
                    var headers = request.getRequest().getHeaders();
                    Object cookie = headers.get("Cookie");
                    if (cookie == null) {
                        cookie = headers.get("cookie");
                    }
                    if (cookie != null) {
                        capturedCookie = cookie.toString();
                        logger.info(
                                "Cookie capturada desde host BICE: {}",
                                host
                        );
                    }
                }
            } finally {
                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()
                ));
            }
        });
    }
    public void setDeviceMetrics(int width, int height) {

        devTools.send(
                Emulation.setDeviceMetricsOverride(
                        width,
                        height,
                        3,
                        true,
                        Optional.empty(),
                        Optional.of(width),
                        Optional.of(height),
                        Optional.of(0),
                        Optional.of(0),
                        Optional.of(false),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()
                )
        );

        devTools.send(
                Emulation.setTouchEmulationEnabled(
                        true,
                        Optional.of(1)
                )
        );
    }

}