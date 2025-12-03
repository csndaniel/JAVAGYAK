package hu.nje.f1beadando.config;

import hu.nje.f1beadando.model.*;
import hu.nje.f1beadando.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final PilotaRepository pilotaRepo;
    private final NagydijRepository nagydijRepo;
    private final EredmenyRepository eredmenyRepo;
    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;

    public DataLoader(PilotaRepository pilotaRepo,
                      NagydijRepository nagydijRepo,
                      EredmenyRepository eredmenyRepo,
                      AppUserRepository userRepo,
                      PasswordEncoder encoder) {
        this.pilotaRepo = pilotaRepo;
        this.nagydijRepo = nagydijRepo;
        this.eredmenyRepo = eredmenyRepo;
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Adatbetöltés indul...");
        try {
            loadPilota();
            loadNagydij();
            loadEredmeny();
        } catch (Exception e) {
            log.error("Hiba az adatbetöltés során", e);
        }
        initUsers();
        log.info("Adatbetöltés kész.");
    }

    private void loadPilota() {
        try {
            var resource = new ClassPathResource("data/pilota.txt");
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.M.d");
            try (var br = new BufferedReader(new InputStreamReader(
                    resource.getInputStream(), Charset.forName("Cp1250")))) {

                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    try {
                        String[] parts = line.split("\\t");
                        if (parts.length < 5) continue;
                        Pilota p = new Pilota();
                        p.setId(Long.parseLong(parts[0]));
                        p.setNev(parts[1]);
                        p.setNem(parts[2].charAt(0));
                        p.setSzuldat(LocalDate.parse(parts[3], fmt));
                        p.setNemzet(parts[4]);
                        pilotaRepo.save(p);
                    } catch (Exception ex) {
                        log.warn("Hibás sor a pilota.txt-ben: {}", line, ex);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Nem sikerült beolvasni a pilota.txt fájlt", e);
        }
    }

    private void loadNagydij() {
        try {
            var resource = new ClassPathResource("data/gp.txt");
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.MM.dd");
            try (var br = new BufferedReader(new InputStreamReader(
                    resource.getInputStream(), Charset.forName("Cp1250")))) {

                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    try {
                        String[] parts = line.split("\\t");
                        if (parts.length < 3) continue;
                        Nagydij gp = new Nagydij();
                        gp.setDatum(LocalDate.parse(parts[0], fmt));
                        gp.setNev(parts[1]);
                        gp.setHelyszin(parts[2]);
                        nagydijRepo.save(gp);
                    } catch (Exception ex) {
                        log.warn("Hibás sor a gp.txt-ben: {}", line, ex);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Nem sikerült beolvasni a gp.txt fájlt", e);
        }
    }

    private void loadEredmeny() {
        try {
            var resource = new ClassPathResource("data/eredmeny.txt");
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.MM.dd");
            try (var br = new BufferedReader(new InputStreamReader(
                    resource.getInputStream(), Charset.forName("Cp1250")))) {

                String line = br.readLine(); // header
                while ((line = br.readLine()) != null) {
                    try {
                        String[] parts = line.split("\\t");
                        if (parts.length < 7) continue;
                        Eredmeny e = new Eredmeny();
                        e.setDatum(LocalDate.parse(parts[0], fmt));

                        Long pilotaId = Long.parseLong(parts[1]);
                        pilotaRepo.findById(pilotaId).ifPresent(e::setPilota);

                        if (!parts[2].isBlank()) {
                            e.setHelyezes(Integer.parseInt(parts[2]));
                        }
                        e.setHiba(parts[3].isBlank() ? null : parts[3]);
                        e.setCsapat(parts[4]);
                        e.setTipus(parts[5]);
                        e.setMotor(parts[6]);

                        eredmenyRepo.save(e);
                    } catch (Exception ex) {
                        log.warn("Hibás sor az eredmeny.txt-ben: {}", line, ex);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Nem sikerült beolvasni az eredmeny.txt fájlt", e);
        }
    }

    private void initUsers() {
        if (userRepo.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin"));
            admin.setRole("ROLE_ADMIN");
            admin.setEnabled(true);
            userRepo.save(admin);
        }
        if (userRepo.findByUsername("user").isEmpty()) {
            AppUser user = new AppUser();
            user.setUsername("user");
            user.setPassword(encoder.encode("user"));
            user.setRole("ROLE_USER");
            user.setEnabled(true);
            userRepo.save(user);
        }
    }
}
