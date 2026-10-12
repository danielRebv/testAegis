package driver;

public enum DeviceProfile {

    DESKTOP(0, 0, 1.0, false),
    IPHONE_14(390, 844, 3.0, true),
    IPHONE_SE(375, 667, 2.0, true),
    IPAD(820, 1180, 2.0, true),
    ANDROID_PHONE_COMPACT(360, 800, 3.0, true),
    ANDROID_PHONE_LARGE(412, 915, 2.625, true),
    ANDROID_TABLET(800, 1280, 2.0, true);

    private final int width;
    private final int height;
    private final double pixelRatio;
    private final boolean mobile;

    DeviceProfile(
            int width,
            int height,
            double pixelRatio,
            boolean mobile
    ) {
        this.width = width;
        this.height = height;
        this.pixelRatio = pixelRatio;
        this.mobile = mobile;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double getPixelRatio() {
        return pixelRatio;
    }

    public boolean isMobile() {
        return mobile;
    }
}
