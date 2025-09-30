package pt.ulusofona.cd.brand.repository;

import org.springframework.stereotype.Repository;
import pt.ulusofona.cd.brand.model.Supplier;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class SupplierRepository extends InMemoryRepository<Supplier> {

    public Optional<Supplier> findByTaxIdIgnoreCase(String taxId) {
        return findAll().stream()
                .filter(s -> s.getTaxId().equalsIgnoreCase(taxId))
                .findFirst();
    }

    public boolean existsByTaxIdIgnoreCase(String taxId) {
        return findByTaxIdIgnoreCase(taxId).isPresent();
    }

    public Optional<Supplier> findByEmailIgnoreCase(String email) {
        return findAll().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public boolean existsByEmailIgnoreCase(String email) {
        return findByEmailIgnoreCase(email).isPresent();
    }

    public List<Supplier> findByActiveTrue() {
        return findAll().stream()
                .filter(Supplier::isActive)
                .collect(Collectors.toList());
    }
}
