package config;
public class ExecutionContext {
    private ExecutionContext() {
    }
    public static boolean isRemote() {
        return "REMOTE".equalsIgnoreCase(ExecutionConfig.getExecution());
    }
    public static boolean isPipeline() {
        return System.getenv("BUILD_BUILDID") != null
                || System.getenv("GITHUB_ACTIONS") != null;
    }
    public static boolean isAzureLocalBypassEnabled() {
        return Boolean.parseBoolean(
                System.getProperty("azure.local.bypass", "false")
        );
    }
    public static boolean canPublishOfficialResult() {
        String official = System.getenv("OFFICIAL_AZURE_RUN");
        return (isPipeline() && isRemote()
                || isAzureLocalBypassEnabled())
                && "true".equalsIgnoreCase(official);
    }
}
