package utils.azure;

import config.ExecutionContext;

public final class AzureOfficialRunLifecycle {
    private AzureOfficialRunLifecycle() {
    }

    public static void finish(Runnable flushReport) throws Exception {
        boolean official = false;
        Throwable failure = null;
        try {
            official = ExecutionContext.canPublishOfficialResult();
            if (official) {
                AzureResultPublisher.publish();
            }
        } catch (Exception | Error e) {
            failure = e;
        } finally {
            try {
                flushReport.run();
            } catch (RuntimeException | Error e) {
                if (failure == null) {
                    failure = e;
                } else if (failure != e) {
                    failure.addSuppressed(e);
                }
            }
        }
        if (failure instanceof Exception e) {
            throw e;
        }
        if (failure instanceof Error e) {
            throw e;
        }
        if (official) {
            AzureUploader.main(new String[0]);
        }
    }
}
