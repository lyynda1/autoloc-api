package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.function.BiConsumer;

/** Common CRUD endpoints inherited by each entity controller. */
public abstract class AbstractCrudController<T> {

    private final JpaRepository<T, Long> repository;
    private final BiConsumer<T, Long> idSetter;

    protected AbstractCrudController(JpaRepository<T, Long> repository, BiConsumer<T, Long> idSetter) {
        this.repository = repository;
        this.idSetter = idSetter;
    }

    @GetMapping
    @Operation(summary = "Lister toutes les ressources")
    public List<T> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une ressource par son identifiant")
    public ResponseEntity<T> findById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Créer une ressource")
    public ResponseEntity<T> create(@Valid @RequestBody T entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une ressource")
    public ResponseEntity<T> update(@PathVariable Long id, @Valid @RequestBody T entity) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        idSetter.accept(entity, id);
        return ResponseEntity.ok(repository.save(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une ressource")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
