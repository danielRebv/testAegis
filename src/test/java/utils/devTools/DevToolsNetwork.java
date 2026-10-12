package utils.devTools;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v154.network.Network;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Optional;


public class DevToolsNetwork {

    private static final Logger logger = LoggerFactory.getLogger(DevToolsNetwork.class);
    private DevTools devTools;
    public void init(WebDriver driver) {
        if (!(driver instanceof ChromeDriver chromeDriver)) {
            return;
        }
        devTools = chromeDriver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty(),
                Optional.empty()));

    }
    public void logRequests() {
        devTools.addListener(Network.requestWillBeSent(), request -> {
            logger.info("➡ {}", request.getRequest().getUrl());
        });
    }

}
