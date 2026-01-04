package com.automation.utils;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Device Configuration utility class
 * Manages device emulation configurations for responsive testing
 */
public class DeviceConfig {
    private static final Logger logger = LogManager.getLogger(DeviceConfig.class);
    private static final Map<String, DeviceInfo> deviceMap = new HashMap<>();

    static {
        initializeDeviceMap();
    }

    /**
     * Initialize device map with predefined devices
     */
    private static void initializeDeviceMap() {
        // Mobile Devices
        deviceMap.put("iPhone 14", new DeviceInfo("iPhone 14", "mobile", 390, 844));
        deviceMap.put("iPhone 14 Pro", new DeviceInfo("iPhone 14 Pro", "mobile", 393, 852));
        deviceMap.put("iPhone 13", new DeviceInfo("iPhone 13", "mobile", 390, 844));
        deviceMap.put("iPhone 12", new DeviceInfo("iPhone 12", "mobile", 390, 844));
        deviceMap.put("Pixel 7", new DeviceInfo("Pixel 7", "mobile", 412, 915));
        deviceMap.put("Pixel 5", new DeviceInfo("Pixel 5", "mobile", 393, 851));
        deviceMap.put("Samsung Galaxy S21", new DeviceInfo("Galaxy S21", "mobile", 360, 800));

        // Tablet Devices
        deviceMap.put("iPad Pro", new DeviceInfo("iPad Pro", "tablet", 1024, 1366));
        deviceMap.put("iPad Air", new DeviceInfo("iPad Air", "tablet", 820, 1180));
        deviceMap.put("iPad Mini", new DeviceInfo("iPad Mini", "tablet", 768, 1024));

        // Desktop
        deviceMap.put("desktop", new DeviceInfo("Desktop", "desktop", 1920, 1080));
        deviceMap.put("laptop", new DeviceInfo("Laptop", "desktop", 1366, 768));
        deviceMap.put("desktop-large", new DeviceInfo("Desktop Large", "desktop", 2560, 1440));
    }

    /**
     * Get device info
     *
     * @param deviceName Device name
     * @return DeviceInfo or null if not found
     */
    public static DeviceInfo getDeviceInfo(String deviceName) {
        return deviceMap.get(deviceName);
    }

    /**
     * Check if device is mobile
     *
     * @param deviceName Device name
     * @return true if mobile, false otherwise
     */
    public static boolean isMobile(String deviceName) {
        DeviceInfo info = getDeviceInfo(deviceName);
        return info != null && "mobile".equalsIgnoreCase(info.getType());
    }

    /**
     * Check if device is tablet
     *
     * @param deviceName Device name
     * @return true if tablet, false otherwise
     */
    public static boolean isTablet(String deviceName) {
        DeviceInfo info = getDeviceInfo(deviceName);
        return info != null && "tablet".equalsIgnoreCase(info.getType());
    }

    /**
     * Get all available device names
     *
     * @return Array of device names
     */
    public static String[] getAvailableDevices() {
        return deviceMap.keySet().toArray(new String[0]);
    }

    /**
     * Device Info inner class
     */
    public static class DeviceInfo {
        private final String name;
        private final String type;
        private final int width;
        private final int height;

        public DeviceInfo(String name, String type, int width, int height) {
            this.name = name;
            this.type = type;
            this.width = width;
            this.height = height;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }
}

