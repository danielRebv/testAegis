package config;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.net.URLClassLoader;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class ExecutionContextD11Test {
    @Test
    void configurationAndPublicationMatrix() throws Exception {
        for (String pipeline : new String[]{"NONE", "BUILD_BUILDID", "GITHUB_ACTIONS"}) {
            for (boolean official : new boolean[]{false, true}) {
                for (boolean bypass : new boolean[]{false, true}) {
                    ProcessBuilder builder = new ProcessBuilder(
                            Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                            "-Denv=qa", "-cp", childClasspath(),
                            getClass().getName(), "child",
                            Boolean.toString(!pipeline.equals("NONE")),
                            Boolean.toString(official), Boolean.toString(bypass));
                    builder.environment().remove("BUILD_BUILDID");
                    builder.environment().remove("GITHUB_ACTIONS");
                    builder.environment().remove("OFFICIAL_AZURE_RUN");
                    builder.environment().remove("JAVA_TOOL_OPTIONS");
                    builder.environment().remove("JDK_JAVA_OPTIONS");
                    builder.environment().remove("_JAVA_OPTIONS");
                    if (!pipeline.equals("NONE")) {
                        builder.environment().put(pipeline, "true");
                    }
                    builder.environment().put("OFFICIAL_AZURE_RUN", Boolean.toString(official));
                    Process child = builder.redirectErrorStream(true).start();
                    try {
                        assertTrue(child.waitFor(20, TimeUnit.SECONDS), "Child timed out");
                        String output = new String(child.getInputStream().readAllBytes(),
                                java.nio.charset.StandardCharsets.UTF_8);
                        assertEquals(0, child.exitValue(),
                                pipeline + "/official=" + official + "/bypass=" + bypass + "\n" + output);
                    } finally {
                        if (child.isAlive()) {
                            child.destroyForcibly();
                            assertTrue(child.waitFor(5, TimeUnit.SECONDS),
                                    "Child did not terminate after cancellation");
                        }
                    }
                }
            }
        }
    }

    private static String childClasspath() throws Exception {
        // Gradle's worker classpath can differ from java.class.path.
        var entries = new LinkedHashSet<String>();
        entries.add(System.getProperty("java.class.path"));
        for (ClassLoader loader = ExecutionContextD11Test.class.getClassLoader();
             loader != null; loader = loader.getParent()) {
            if (loader instanceof URLClassLoader urls) {
                for (var url : urls.getURLs()) {
                    if ("file".equals(url.getProtocol())) {
                        entries.add(Path.of(url.toURI()).toString());
                    }
                }
            }
        }
        return String.join(File.pathSeparator, entries);
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            new ExecutionContextD11Test().configurationAndPublicationMatrix();
            System.out.println("PASS: 48 configuration/publication combinations in 12 isolated JVMs");
            return;
        }
        boolean pipeline = Boolean.parseBoolean(args[1]);
        boolean official = Boolean.parseBoolean(args[2]);
        boolean bypass = Boolean.parseBoolean(args[3]);
        System.setProperty("azure.local.bypass", Boolean.toString(bypass));
        assertEquals(pipeline, ExecutionContext.isPipeline());
        check("local", null, false, pipeline, official, bypass);
        check("remote", null, true, pipeline, official, bypass);
        check("remote", "LOCAL", false, pipeline, official, bypass);
        check("local", "REMOTE", true, pipeline, official, bypass);
    }

    private static void check(String yamlMode, String jvmMode, boolean remote,
                              boolean pipeline, boolean official, boolean bypass) {
        // Simulate the loaded YAML value in memory; never edit resource files.
        EnvironmentConfig config = ConfigLoader.getConfig();
        ExecutionConfig.getExecution();
        String previousYaml = config.getExecution();
        String previousJvm = System.getProperty("execution");
        try {
            config.setExecution(yamlMode);
            if (jvmMode == null) {
                System.clearProperty("execution");
            } else {
                System.setProperty("execution", jvmMode);
            }
            assertEquals(remote, ExecutionContext.isRemote(),
                    "yaml=" + yamlMode + ", jvm=" + jvmMode);
            assertEquals(official && ((pipeline && remote) || bypass),
                    ExecutionContext.canPublishOfficialResult());
        } finally {
            config.setExecution(previousYaml);
            if (previousJvm == null) {
                System.clearProperty("execution");
            } else {
                System.setProperty("execution", previousJvm);
            }
        }
    }
}
