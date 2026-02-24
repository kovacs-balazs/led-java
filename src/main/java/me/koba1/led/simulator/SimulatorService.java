package me.koba1.led.simulator;

import me.koba1.led.model.colors.KobaOutputColor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class SimulatorService {

    private final WebClient webClient;

    public SimulatorService(WebClient webClient) {
        this.webClient = webClient;
    }

    public void sendColors(KobaOutputColor colors) {

        webClient.post()
                .uri("http://localhost:8001/colors")
                .bodyValue(colors.getIntegerColors())
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(e -> Mono.empty())
                .subscribe();
    }

    public void sendData(String colors) {
        webClient.post()
                .uri("http://localhost:8001/colors")
                .bodyValue(colors)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(e -> Mono.empty())
                .subscribe();

    }
}
