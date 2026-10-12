package utils.execution;

import com.fasterxml.jackson.databind.JsonNode;

import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.Credentials;

import okhttp3.OkHttpClient;

import okhttp3.Request;

import okhttp3.Response;

import java.io.IOException;

import java.util.Optional;

public final class LambdaTestBuildService {

    private static final String BUILDS_ENDPOINT =

            "https://api.lambdatest.com/automation/api/v1/builds"

                    + "?limit=20"

                    + "&publicurl=true"

                    + "&sort=desc.create_timestamp";

    private static final OkHttpClient CLIENT =
            new OkHttpClient.Builder()
                    .connectTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
                    .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
                    .writeTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
                    .retryOnConnectionFailure(true)
                    .build();

    private static final ObjectMapper MAPPER =

            new ObjectMapper();

    private LambdaTestBuildService() {

    }

    public static Optional<String> findBuildUrlByName(

            String expectedBuildName

    ) {





        String username =

                System.getenv("LT_USERNAME");

        String accessKey =

                System.getenv("LT_ACCESS_KEY");

        boolean usernameAvailable =

                username != null && !username.isBlank();

        boolean accessKeyAvailable =

                accessKey != null && !accessKey.isBlank();



        if (!usernameAvailable || !accessKeyAvailable) {



            return Optional.empty();

        }

        Request request = new Request.Builder()

                .url(BUILDS_ENDPOINT)

                .header(

                        "Authorization",

                        Credentials.basic(username, accessKey)

                )

                .header("Accept", "application/json")

                .get()

                .build();



        try (Response response =

                     CLIENT.newCall(request).execute()) {

            String responseBody =

                    response.body() != null

                            ? response.body().string()

                            : "";






            if (!response.isSuccessful()) {



                return Optional.empty();

            }

            if (responseBody.isBlank()) {



                return Optional.empty();

            }

            JsonNode root =

                    MAPPER.readTree(responseBody);



            JsonNode builds =

                    findBuildArray(root);

            if (builds == null || !builds.isArray()) {


                return Optional.empty();

            }



            for (JsonNode build : builds) {

                String currentBuildName =

                        getFirstTextValue(

                                build,

                                "name",

                                "build_name",

                                "buildName"

                        );

                String buildId =

                        getFirstTextValue(

                                build,

                                "build_id",

                                "buildId",

                                "id"

                        );





                if (currentBuildName == null) {

                    continue;

                }

                if (!expectedBuildName.equals(currentBuildName)) {

                    continue;

                }



                String buildUrl =

                        getFirstTextValue(

                                build,

                                "dashboard_url",

                                "dashboardUrl",

                                "public_url",

                                "publicUrl",

                                "build_url",

                                "buildUrl",

                                "url"

                        );

                if (buildUrl != null
                        && !buildUrl.isBlank()) {



                    return Optional.of(buildUrl);

                }

                if (buildId != null
                        && !buildId.isBlank()) {

                    String generatedUrl =

                            "https://automation.lambdatest.com/build"

                                    + "?build="

                                    + buildId;



                    return Optional.of(generatedUrl);

                }



            }



        } catch (IOException exception) {

            System.out.println(

                    "❌ Error HTTP consultando LambdaTest: "

                            + exception.getMessage()

            );

            exception.printStackTrace();

        } catch (Exception exception) {

            System.out.println(

                    "❌ Error procesando la respuesta de LambdaTest: "

                            + exception.getMessage()

            );

            exception.printStackTrace();

        }



        return Optional.empty();

    }

    private static JsonNode findBuildArray(

            JsonNode root

    ) {

        if (root == null) {

            return null;

        }

        if (root.isArray()) {

            return root;

        }

        JsonNode data =

                root.get("data");

        if (data != null) {

            if (data.isArray()) {

                return data;

            }

            if (data.isObject()) {

                JsonNode dataBuilds =

                        data.get("builds");

                if (dataBuilds != null
                        && dataBuilds.isArray()) {

                    return dataBuilds;

                }

            }

        }

        String[] possibleFields = {

                "builds",

                "results",

                "result"

        };

        for (String field : possibleFields) {

            JsonNode node =

                    root.get(field);

            if (node != null && node.isArray()) {

                return node;

            }

        }

        return null;

    }

    private static String getFirstTextValue(

            JsonNode node,

            String... possibleFields

    ) {

        for (String field : possibleFields) {

            JsonNode value =

                    node.get(field);

            if (value == null || value.isNull()) {

                continue;

            }

            String text =

                    value.asText();

            if (!text.isBlank()) {

                return text;

            }

        }

        return null;

    }

}
