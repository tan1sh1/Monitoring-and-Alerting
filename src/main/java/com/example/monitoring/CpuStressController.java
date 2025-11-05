package com.example.monitoring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.atomic.AtomicBoolean;

@RestController
@RequestMapping("/stress")
public class CpuStressController {

    // Controls whether the stress threads are running
    private static final AtomicBoolean STRESS_ACTIVE = new AtomicBoolean(false);

    @GetMapping("/start")
    public String startStress() {
        if (STRESS_ACTIVE.compareAndSet(false, true)) {
            // Start one stress thread per available CPU core
            int cores = Runtime.getRuntime().availableProcessors();
            for (int i = 0; i < cores; i++) {
                new Thread(() -> {
                    while (STRESS_ACTIVE.get()) {
                        // Perform CPU-heavy calculation (e.g., calculating square roots, tangents)
                        double result = Math.tan(Math.sqrt(Math.pow(Math.random(), 10)));
                        try {
                            // Small sleep to allow the OS scheduler to breathe
                            Thread.sleep(1);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }, "CPU-Stress-Thread-" + i).start();
            }
            return "✅ CPU Stress simulation started on " + cores + " cores. Check Grafana in 5 minutes!";
        } else {
            return "⚠️ CPU Stress simulation is already active.";
        }
    }

    @GetMapping("/stop")
    public String stopStress() {
        if (STRESS_ACTIVE.compareAndSet(true, false)) {
            return "🛑 CPU Stress simulation stopped. CPU usage will return to normal shortly.";
        } else {
            return "✅ CPU Stress simulation was not active.";
        }
    }
}