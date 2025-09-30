package pt.ulusofona.cd.brand.model;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import pt.ulusofona.cd.brand.repository.Identifiable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class Product implements Identifiable {
    private UUID id;

    @NotBlank(message = "Nome não pode estar vazio")
    @Size(min = 3, max = 120, message = "Nome deve ter entre 3 e 120 caracteres")
    private String name;

    private String description;

    @NotBlank(message = "SKU não pode estar vazio")
    private String sku;

    @NotNull(message = "Preço não pode ser nulo")
    @DecimalMin(value = "0.0", inclusive = true, message = "Preço deve ser maior ou igual a 0")
    private BigDecimal price;

    @Min(value = 0, message = "Estoque não pode ser negativo")
    private int stock;

    private String currency = "EUR";

    private Instant createdAt;
    private Instant updatedAt;
}
