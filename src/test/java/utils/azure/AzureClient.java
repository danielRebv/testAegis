package utils.azure;
import okhttp3.*;
import org.json.JSONObject;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.util.Base64;

public class AzureClient {

    private static final OkHttpClient client = getUnsafeClient();
    private static final String ORG = System.getenv("AZURE_ORG");
    private static final String PROJECT = System.getenv("AZURE_PROJECT");
    private static final String PAT = System.getenv("PAT");
    private static final String BASE_URL =
            "https://dev.azure.com/" + ORG + "/";

    public static String getProject() {
        return PROJECT;
    }

    private static String getAuthHeader() {
        String username = "pat"; // puede ir vacío
        String password = PAT;
        String auth = username + ":" + password;
        String encoded = Base64.getEncoder().encodeToString(auth.getBytes());

        return "Basic " + encoded;
    }

    public static Response patchJson(String endpoint, String body) throws IOException {

        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .patch(RequestBody.create(
                        body,
                        MediaType.parse("application/json-patch+json")
                ))
                .addHeader("Authorization", getAuthHeader())
                .build();

        return client.newCall(request).execute();
    }

    private static OkHttpClient getUnsafeClient() {
        try {
            final TrustManager[] trustAllCerts = new TrustManager[]{
                    new X509TrustManager() {
                        public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) {}
                        public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) {}
                        public java.security.cert.X509Certificate[] getAcceptedIssuers() { return new java.security.cert.X509Certificate[]{}; }
                    }
            };

            final SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

            return new OkHttpClient.Builder()
                    .sslSocketFactory(sslContext.getSocketFactory(), (X509TrustManager) trustAllCerts[0])
                    .hostnameVerifier((hostname, session) -> true)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static Response post(String endpoint, RequestBody body) throws IOException {

        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .post(body)
                .addHeader("Authorization", getAuthHeader())
                .addHeader("Content-Type", "application/json")
                .build();

        return client.newCall(request).execute();
    }

    public static Response patch(String endpoint, String body) throws IOException {

        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .patch(RequestBody.create(
                        body,
                        MediaType.parse("application/json-patch+json")
                ))
                .addHeader("Authorization", getAuthHeader())
                .addHeader("Content-Type", "application/json-patch+json")
                .build();

        return client.newCall(request).execute();
    }

    public static Response get(String endpoint) throws IOException {

        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .get()
                .addHeader("Authorization", getAuthHeader())
                .addHeader("Content-Type", "application/json")
                .build();

        return client.newCall(request).execute();
    }

    public static String getValidatedBody(Response response) throws IOException {

        String responseBody = response.body().string();

        String contentType = response.header("Content-Type", "");

        if (!response.isSuccessful()) {
            throw new RuntimeException(
                    "Azure DevOps respondió con error HTTP: "
                            + response.code()
                            + " Body: " + responseBody
            );
        }

        if (contentType.contains("text/html")
                || responseBody.trim().startsWith("<")) {

            throw new RuntimeException(
                    "Azure DevOps devolvió HTML en vez de JSON. " +
                            "Probablemente no estás conectado a VPN/red corporativa."
            );
        }

        return responseBody;
    }

    public static Response patchJsonBody(String endpoint, String body) throws IOException {
        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .patch(RequestBody.create(
                        body,
                        MediaType.parse("application/json")
                ))
                .addHeader("Authorization", getAuthHeader())
                .addHeader("Content-Type", "application/json")
                .build();

        return client.newCall(request).execute();
    }

    private static String currentUserId;
    public static String getCurrentUserId() throws IOException {
        if (currentUserId != null) {
            return currentUserId;
        }
        try (Response response = getProfileMe()) {
            String body = getValidatedBody(response);
            JSONObject json = new JSONObject(body);
            currentUserId = json.getString("id");
            return currentUserId;
        }
    }
    private static Response getProfileMe() throws IOException {
        Request request = new Request.Builder()
                .url("https://vssps.dev.azure.com/" + ORG + "/_apis/profile/profiles/me?api-version=7.1")
                .get()
                .addHeader("Authorization", getAuthHeader())
                .addHeader("Content-Type", "application/json")
                .build();
        return client.newCall(request).execute();
    }

    public static Response patch(
            String endpoint,
            String body,
            String contentType
    ) throws IOException {

        MediaType mediaType = MediaType.parse(contentType);

        Request request = new Request.Builder()
                .url(BASE_URL + endpoint)
                .patch(RequestBody.create(body, mediaType))
                .addHeader("Authorization", getAuthHeader())
                .build();

        return client.newCall(request).execute();
    }
}
