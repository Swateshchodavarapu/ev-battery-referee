package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/referee")
@CrossOrigin(origins = "http://localhost:3000")
public class RefereeController {
    
    private final List<Battery> batteries;
    
    public RefereeController() {
        // Initialize the three batteries
        batteries = Arrays.asList(
            new Battery("NMC", 250, 2000, 150.0, 7),
            new Battery("LFP", 160, 4000, 100.0, 10),
            new Battery("Lead Acid", 40, 500, 50.0, 5)
        );
    }
    
    @GetMapping("/compareOptions")
    public String compareOptions(@RequestParam String criteria) {
        Battery recommended;
        String reason;
        String tradeOff;
        
        switch (criteria.toLowerCase()) {
            case "range":
                recommended = getBestByEnergyDensity();
                reason = "Highest energy density (" + recommended.getEnergyDensity() + " Wh/kg)";
                tradeOff = getEnergyDensityTradeOff(recommended);
                break;
                
            case "life":
                recommended = getBestByCycleLife();
                reason = "Best lifespan (" + recommended.getCycleLife() + " cycles)";
                tradeOff = getCycleLifeTradeOff(recommended);
                break;
                
            case "budget":
                recommended = getBestByCost();
                reason = "Lowest cost ($" + recommended.getCostPerKwh() + " per kWh)";
                tradeOff = getCostTradeOff(recommended);
                break;
                
            default:
                return "Invalid criteria. Please use: Range, Life, or Budget";
        }
        
        return String.format("Recommendation: %s. Reason: %s. Trade-off: %s", 
                           recommended.getType(), reason, tradeOff);
    }
    
    private Battery getBestByEnergyDensity() {
        return batteries.stream()
                .max((b1, b2) -> Integer.compare(b1.getEnergyDensity(), b2.getEnergyDensity()))
                .orElse(batteries.get(0));
    }
    
    private Battery getBestByCycleLife() {
        return batteries.stream()
                .max((b1, b2) -> Integer.compare(b1.getCycleLife(), b2.getCycleLife()))
                .orElse(batteries.get(0));
    }
    
    private Battery getBestByCost() {
        return batteries.stream()
                .min((b1, b2) -> Double.compare(b1.getCostPerKwh(), b2.getCostPerKwh()))
                .orElse(batteries.get(0));
    }
    
    private String getEnergyDensityTradeOff(Battery recommended) {
        if (recommended.getType().equals("NMC")) {
            return "Higher cost and shorter lifespan than LFP";
        } else if (recommended.getType().equals("LFP")) {
            return "Lower energy density than NMC";
        } else {
            return "Much lower energy density and shorter lifespan";
        }
    }
    
    private String getCycleLifeTradeOff(Battery recommended) {
        if (recommended.getType().equals("LFP")) {
            return "Lower energy density than NMC";
        } else if (recommended.getType().equals("NMC")) {
            return "Higher cost and shorter lifespan than LFP";
        } else {
            return "Much lower energy density and higher cost per cycle";
        }
    }
    
    private String getCostTradeOff(Battery recommended) {
        if (recommended.getType().equals("Lead Acid")) {
            return "Much lower energy density and very short lifespan";
        } else if (recommended.getType().equals("LFP")) {
            return "Lower energy density than NMC";
        } else {
            return "Higher cost but better performance";
        }
    }
}