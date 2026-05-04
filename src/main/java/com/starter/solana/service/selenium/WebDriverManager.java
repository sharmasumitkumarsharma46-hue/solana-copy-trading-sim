package com.starter.solana.service.selenium;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Slf4j
public class WebDriverManager {
    private static final String CHROME_DRIVER_WINDOWS = "chromedriver-win64/chromedriver.exe";
    private static final String CHROME_DRIVER_LINUX = "chromedriver-linux64/chromedriver";
    private static final File chromedriverFile;
    private static final String os;

    static {
        os = System.getProperty("os.name").toLowerCase();
        String chromedriverPath = getChromedriverPath();
        chromedriverFile = extractDriver(chromedriverPath);
        System.setProperty("webdriver.chrome.driver", chromedriverFile.getAbsolutePath());
    }

    public static WebDriver createWebDriver(boolean isHeadless) {
        ChromeOptions options = createChromeOptions(isHeadless);
        return new ChromeDriver(options);
    }

    private static String getChromedriverPath() {
        if (os.contains("win")) {
            log.info("Windows operating system detected");
            return CHROME_DRIVER_WINDOWS;
        } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
            log.info("Linux operating system detected");
            return CHROME_DRIVER_LINUX;
        } else {
            String errorMessage = "Unsupported operating system: " + os;
            log.error(errorMessage);
            throw new IllegalStateException(errorMessage);
        }
    }

    private static File extractDriver(String resourcePath) {
        try {
            Path tempDir = createTempDirectory();
            File driverFile = createDriverFile(tempDir, resourcePath);
            copyDriverToFileSystem(resourcePath, driverFile);
            setExecutablePermissionsForLinux(resourcePath, driverFile);
            return driverFile;
        } catch (Exception e) {
            String errorMessage = "Failed to extract chromedriver from resources";
            log.error(errorMessage, e);
            throw new IllegalStateException(errorMessage, e);
        }
    }

    private static Path createTempDirectory() throws Exception {
        Path tempDir = Files.createTempDirectory("chromedriver");
        tempDir.toFile().deleteOnExit();
        return tempDir;
    }

    private static File createDriverFile(Path tempDir, String resourcePath) {
        File driverFile = tempDir.resolve(resourcePath.contains("exe") ? "chromedriver.exe" : "chromedriver").toFile();
        driverFile.deleteOnExit();
        return driverFile;
    }

    private static void copyDriverToFileSystem(String resourcePath, File driverFile) throws Exception {
        try (InputStream is = WebDriverManager.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalStateException("Cannot find chromedriver in resources: " + resourcePath);
            }
            Files.copy(is, driverFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void setExecutablePermissionsForLinux(String resourcePath, File driverFile) {
        if (!resourcePath.contains("exe")) {
            boolean success = driverFile.setExecutable(true);
            if (!success) {
                log.warn("Failed to set executable permissions for {}", driverFile.getAbsolutePath());
            }
        }
    }

    private static ChromeOptions createChromeOptions(boolean isHeadless) {
        ChromeOptions options = new ChromeOptions();
        setProxyCapability(options);
        addChromeArguments(options, isHeadless);
        return options;
    }

    private static void setProxyCapability(ChromeOptions options) {
        String proxyAddress = ProxyManager.takeRandomProxy();
        Proxy proxy = new Proxy();
        proxy.setHttpProxy(proxyAddress);
        options.setCapability("proxy", proxy);
    }

    private static void addChromeArguments(ChromeOptions options, boolean isHeadless) {
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-blink-features=AutomationControlled");

        if (isHeadless) {
            options.addArguments("--headless=new");
        }

        String userAgent = getUserAgent();
        options.addArguments(userAgent);
    }

    private static String getUserAgent() {
        if (WebDriverManager.os.contains("win"))
            return "--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/93.0.4577.82 Safari/537.36";
        else
            return "--user-agent=Mozilla/5.0 (X11; Linux x86_64; Ubuntu) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    }
}