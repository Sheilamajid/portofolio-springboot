package id.ac.cwe.portfolio.model;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;


public class ContactMessage {
    private Long id;

    @NotBlank(message = "Nama wajib diisi")
    private String nama;

    @NotBlank(message = "Email wajib diisi")
    @Email(message = "Format email tidak valid")
    private String email;

    @NotBlank(message = "Pesan wajib diisi")
    private String pesan;

    private Instant dikirimPada;

    public ContactMessage() {
    }

    public ContactMessage(Long id, String nama, String email, String pesan, Instant dikirimPada) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.pesan = pesan;
        this.dikirimPada = dikirimPada;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public Instant getDikirimPada() {
        return dikirimPada;
    }

    public void setDikirimPada(Instant dikirimPada) {
        this.dikirimPada = dikirimPada;
}
}
