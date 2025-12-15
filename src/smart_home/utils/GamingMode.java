package smart_home.utils;

public enum GamingMode {
    FPS("First Person Shooter",
        "Competitive gaming with fast-paced action",
        18, 40, "Red"),
   
    RPG("Role Playing Game",
        "Immersive storytelling and exploration",
        20, 60, "Blue"),
   
    RACING("Racing Game",
        "High-speed racing and competition",
        19, 70, "Orange"),
   
    STRATEGY("Strategy Game",
        "Tactical thinking and planning",
        21, 80, "Green"),
   
    HORROR("Horror Game",
        "Atmospheric suspense and scares",
        17, 30, "Purple"),
   
    TOURNAMENT("Tournament",
        "Competitive esports settings",
        18, 50, "Red Pulse"),
   
    STREAMING("Streaming",
        "Optimized for live streaming",
        20, 90, "Studio White"),
   
    CASUAL("Casual Gaming",
        "Relaxed gaming experience",
        22, 70, "Warm White");
   
    private final String displayName;
    private final String description;
    private final int optimalTemperature;
    private final int optimalBrightness;
    private final String lightColor;
   
    GamingMode(String displayName, String description,
               int optimalTemperature, int optimalBrightness, String lightColor) {
        this.displayName = displayName;
        this.description = description;
        this.optimalTemperature = optimalTemperature;
        this.optimalBrightness = optimalBrightness;
        this.lightColor = lightColor;
    }
   
    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
    public int getOptimalTemperature() { return optimalTemperature; }
    public int getOptimalBrightness() { return optimalBrightness; }
    public String getLightColor() { return lightColor; }
   
    public static GamingMode fromString(String mode) {
        for (GamingMode gm : GamingMode.values()) {
            if (gm.name().equalsIgnoreCase(mode)) {
                return gm;
            }
        }
        return CASUAL; // Default mode
    }
   
    public void displayModeDetails() {
        System.out.println("\n " + displayName + " Mode:");
        System.out.println("   Description: " + description);
        System.out.println("   Optimal Temperature: " + optimalTemperature + "°C");
        System.out.println("   Optimal Brightness: " + optimalBrightness + "%");
        System.out.println("   Light Color: " + lightColor);
    }
}

