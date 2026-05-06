package dealership.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Deal {
    private final String dealId;
    private final String carId;
    private final String customerId;
    private final LocalDateTime createdAt;

    public Deal( String carId, String customerId){
        this.dealId = UUID.randomUUID().toString();
        this.carId=carId;
        this.customerId=customerId;
        this.createdAt= LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCarId() {
        return carId;
    }

    public String getDealId() {
        return dealId;
    }
    @Override
    public String toString() {
        return "Deal{" +
                "dealId='" + dealId + '\'' +
                ", carId='" + carId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }


}
