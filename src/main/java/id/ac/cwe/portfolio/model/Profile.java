package id.ac.cwe.portfolio.model;

public record Profile(
        String nama,
        String nim,
        String programStudi,
        String foto,
        String deskripsiSingkat,
        String email,
        String githubUrl
        ) {
}