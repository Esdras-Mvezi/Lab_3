package pt.ulusofona.cd.brand.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.ulusofona.cd.brand.exception.SupplierNotFoundException;
import pt.ulusofona.cd.brand.mapper.SupplierMapper;
import pt.ulusofona.cd.brand.model.Supplier;
import pt.ulusofona.cd.brand.model.dto.SupplierRequest;
import pt.ulusofona.cd.brand.repository.SupplierRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository repo;

    public Supplier createSupplier(SupplierRequest request) {
        // Validar Tax ID único
        if (repo.existsByTaxIdIgnoreCase(request.getTaxId())) {
            throw new IllegalArgumentException("Tax ID já existe. Deve ser único.");
        }

        // Validar Email único
        if (repo.existsByEmailIgnoreCase(request.getEmail())) {
            throw new IllegalArgumentException("Email já existe. Deve ser único.");
        }

        Supplier supplier = SupplierMapper.toEntity(request);

        supplier.setId(UUID.randomUUID());
        supplier.setCreatedAt(Instant.now());
        supplier.setUpdatedAt(Instant.now());

        return repo.save(supplier);
    }

    public Supplier getSupplierById(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new SupplierNotFoundException(id));
    }

    public List<Supplier> getAllSuppliers() {
        return repo.findAll();
    }

    public List<Supplier> getActiveSuppliers() {
        return repo.findByActiveTrue();
    }

    public Supplier updateSupplier(UUID id, SupplierRequest request) {
        Supplier existing = getSupplierById(id);

        existing.setCompanyName(request.getCompanyName().trim());

        // Verificar se Tax ID mudou e se o novo já existe
        if (!existing.getTaxId().equalsIgnoreCase(request.getTaxId())
                && repo.existsByTaxIdIgnoreCase(request.getTaxId())) {
            throw new IllegalArgumentException("Tax ID já existe. Deve ser único.");
        }

        // Verificar se Email mudou e se o novo já existe
        if (!existing.getEmail().equalsIgnoreCase(request.getEmail())
                && repo.existsByEmailIgnoreCase(request.getEmail())) {
            throw new IllegalArgumentException("Email já existe. Deve ser único.");
        }

        existing.setEmail(request.getEmail().trim().toLowerCase());
        existing.setPhone(request.getPhone().trim());
        existing.setAddress(request.getAddress().trim());
        existing.setCountry(request.getCountry().trim());
        existing.setTaxId(request.getTaxId().trim().toUpperCase());
        existing.setWebsite(request.getWebsite() != null ? request.getWebsite().trim() : null);
        existing.setContactPerson(request.getContactPerson() != null ? request.getContactPerson().trim() : null);
        existing.setActive(request.getActive() != null ? request.getActive() : true);

        existing.setUpdatedAt(Instant.now());

        return repo.save(existing);
    }

    public void deleteSupplier(UUID id) {
        if (!repo.findById(id).isPresent()) {
            throw new SupplierNotFoundException(id);
        }
        repo.deleteById(id);
    }

    public Supplier deactivateSupplier(UUID id) {
        Supplier existing = getSupplierById(id);
        existing.setActive(false);
        existing.setUpdatedAt(Instant.now());
        return repo.save(existing);
    }

    public Supplier activateSupplier(UUID id) {
        Supplier existing = getSupplierById(id);
        existing.setActive(true);
        existing.setUpdatedAt(Instant.now());
        return repo.save(existing);
    }
}
