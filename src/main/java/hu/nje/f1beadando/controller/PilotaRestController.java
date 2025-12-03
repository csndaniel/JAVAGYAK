package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.model.Pilota;
import hu.nje.f1beadando.repository.PilotaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pilotak")
public class PilotaRestController {

    private final PilotaRepository pilotaRepo;

    public PilotaRestController(PilotaRepository pilotaRepo) {
        this.pilotaRepo = pilotaRepo;
    }

    @GetMapping
    public List<Pilota> all() {
        return pilotaRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pilota> one(@PathVariable Long id) {
        return pilotaRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Pilota create(@RequestBody Pilota pilota) {
        return pilotaRepo.save(pilota);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pilota> update(@PathVariable Long id, @RequestBody Pilota newPilota) {
        return pilotaRepo.findById(id)
                .map(p -> {
                    p.setNev(newPilota.getNev());
                    p.setNem(newPilota.getNem());
                    p.setSzuldat(newPilota.getSzuldat());
                    p.setNemzet(newPilota.getNemzet());
                    return ResponseEntity.ok(pilotaRepo.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!pilotaRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pilotaRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
