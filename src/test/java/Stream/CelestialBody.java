package Stream;

import java.math.BigDecimal;
import java.math.BigInteger;
import lombok.Getter;

public class CelestialBody {

  @Getter
  private final String bodyDesignation;
  @Getter
  private final double bodyDensity;
  @Getter
  private final BigDecimal bodyVolume;
  private BigInteger bodyMass;

  public CelestialBody(String bodyDesignation, double bodyDensity, BigDecimal bodyVolume) {

    if (bodyDesignation == null || bodyDesignation.trim().isEmpty()) {
      throw new IllegalArgumentException("Название небесного тела не может быть null или пустым");
    }

    if (bodyDensity <= 0) {
      throw new IllegalArgumentException("Плотность должна быть положительным числом");
    }

    if (bodyVolume == null || bodyVolume.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Объём должен быть положительным числом и не null");
    }

    this.bodyDesignation = bodyDesignation;
    this.bodyDensity = bodyDensity;
    this.bodyVolume = bodyVolume;
  }

  public BigInteger getBodyMass() {
    if (bodyMass == null) {
      BigDecimal densityInKgPerKm3 = BigDecimal.valueOf(bodyDensity)
          .multiply(new BigDecimal("1E12"));
      BigDecimal massBigDecimal = densityInKgPerKm3.multiply(bodyVolume);
      bodyMass = massBigDecimal.toBigInteger();
    }
    return bodyMass;
  }

}
