package id.ac.cwe.portfolio.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import id.ac.cwe.portfolio.model.ContactMessage;
import id.ac.cwe.portfolio.model.Education;
import id.ac.cwe.portfolio.model.Profile;
import id.ac.cwe.portfolio.model.Project;
import id.ac.cwe.portfolio.model.Skill;

@Service
public class PortfolioService {
    private final AtomicLong projectIdSeq = new AtomicLong(3);
    private final AtomicLong messageIdSeq = new AtomicLong(0);

    private final Profile profile = new Profile(
            "Nursheila Majid",
            "202515041",
            "Teknologi Rekayasa Perangkat Lunak",
            "/images/profile.jpg",
            "Mahasiswa TRPL yang fokus pada pengembangan aplikasi web, basis data, dan perancangan antarmuka.",
            "nursheilamajid5@gmail.com",
            "https://github.com/Sheilamajid"
    );

    private final List<Education> educations = List.of(
            new Education(1L, "Politeknik Kelapa Sawit Citra Widya Edukasi", "D4 Teknologi Rekayasa Perangkat Lunak", "2025 - Sekarang"),
            new Education(2L, "MAS PROYEK DEPAG SERBALAWAN", "IPS", "2021-2024")
    );

    private final List<Skill> skills = List.of(
            new Skill(1L, "Java & Spring Boot", "Menengah"),
            new Skill(2L, "SQL & MySQL / MariaDB", "Menengah"),
            new Skill(3L, "HTML, CSS & JavaScript", "Menengah"),
            new Skill(4L, "UI/UX & Figma", "Menengah"),
            new Skill(5L, "Git & HTTPie / REST API", "Dasar - Menengah")
    );

    private final List<Project> projects = new ArrayList<>(List.of(
            new Project(1L, "SIRUANG", "Sistem informasi peminjaman ruangan kampus berbasis web dengan alur persetujuan.", "Java, Spring Boot, MySQL"),
            new Project(2L, "Sawit Lestari Edu", "Purwarupa antarmuka edukasi dan pemantauan perkebunan kelapa sawit.", "Figma, HTML, CSS"),
            new Project(3L, "Sistem Inventaris Barang", "Aplikasi pengelolaan data barang dan transaksi dengan validasi terstruktur.", "Java, JDBC, SQL")
    ));

    private final List<ContactMessage> messages = new ArrayList<>();

    public Profile getProfile() {
        return profile;
    }

    public List<Education> getEducations() {
        return educations;
    }

    public List<Skill> getSkills() {
        return List.copyOf(skills);
    }

    public List<Project> getAllProjects() {
        return List.copyOf(projects);
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Project createProject(Project input) {
        Project saved = new Project(
                projectIdSeq.incrementAndGet(),
                input.getJudul(),
                input.getDeskripsi(),
                input.getTeknologi()
        );
        projects.add(saved);
        return saved;
    }

    public Optional<Project> updateProject(Long id, Project input) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                Project updated = new Project(id, input.getJudul(), input.getDeskripsi(), input.getTeknologi());
                projects.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveMessage(ContactMessage input) {
        ContactMessage saved = new ContactMessage(
                messageIdSeq.incrementAndGet(),
                input.getNama(),
                input.getEmail(),
                input.getPesan(),
                Instant.now()
        );
        messages.add(saved);
        return saved;
}
}
