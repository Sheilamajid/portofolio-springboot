document.addEventListener("DOMContentLoaded", () => {
    // 1. Dark / Light Theme Toggle
    const root = document.documentElement;
    const themeToggle = document.getElementById("themeToggle");
    const themeIcon = themeToggle.querySelector(".theme-icon");

    const savedTheme = localStorage.getItem("portfolio-theme") || "light";
    root.setAttribute("data-theme", savedTheme);
    themeIcon.textContent = savedTheme === "dark" ? "☀" : "☾";

    themeToggle.addEventListener("click", () => {
        const next = root.getAttribute("data-theme") === "dark" ? "light" : "dark";
        root.setAttribute("data-theme", next);
        localStorage.setItem("portfolio-theme", next);
        themeIcon.textContent = next === "dark" ? "☀" : "☾";
    });

    // 2. Mobile Menu Toggle
    const menuToggle = document.getElementById("menuToggle");
    const navLinks = document.getElementById("navLinks");
    menuToggle.addEventListener("click", () => navLinks.classList.toggle("open"));
    navLinks.querySelectorAll("a").forEach(a =>
        a.addEventListener("click", () => navLinks.classList.remove("open"))
    );

    // 3. Navbar Scroll Shadow
    const navbar = document.getElementById("navbar");
    window.addEventListener("scroll", () => {
        navbar.classList.toggle("scrolled", window.scrollY > 12);
    });

    // 4. Scroll Reveal + Animated Skill Bars
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (!entry.isIntersecting) return;
            entry.target.classList.add("visible");
            entry.target.querySelectorAll(".progress-fill").forEach(bar => {
                bar.style.width = bar.dataset.width + "%";
            });
            observer.unobserve(entry.target);
        });
    }, { threshold: 0.15 });

    document.querySelectorAll(".reveal").forEach(el => observer.observe(el));

    // 5. Filter Proyek
    const filterButtons = document.querySelectorAll(".filter-btn");
    const projectCards = document.querySelectorAll(".project-card");

    filterButtons.forEach(btn => {
        btn.addEventListener("click", () => {
            filterButtons.forEach(b => b.classList.remove("active"));
            btn.classList.add("active");
            const filter = btn.dataset.filter;

            projectCards.forEach(card => {
                const match = filter === "all" || card.dataset.category === filter;
                card.style.display = match ? "flex" : "none";
            });
        });
    });

    // 6. Modal Detail Proyek (Fetch Live dari GET /api/projects/{id})
    const modal = document.getElementById("projectModal");
    const modalClose = document.getElementById("modalClose");
    const modalCloseBtn = document.getElementById("modalCloseBtn");

    const closeModal = () => {
        modal.classList.remove("open");
        modal.setAttribute("aria-hidden", "true");
    };

    modalClose.addEventListener("click", closeModal);
    modalCloseBtn.addEventListener("click", closeModal);
    modal.addEventListener("click", (e) => {
        if (e.target === modal) closeModal();
    });

    document.querySelectorAll(".detail-btn").forEach(btn => {
        btn.addEventListener("click", async () => {
            const id = btn.dataset.id;
            try {
                const res = await fetch(`/api/projects/${id}`);
                if (!res.ok) throw new Error("Proyek tidak ditemukan");
                const p = await res.json();

                document.getElementById("modalCategory").textContent = p.kategori || "Web App";
                document.getElementById("modalTitle").textContent = p.judul;
                document.getElementById("modalDesc").textContent = p.deskripsi;
                document.getElementById("modalEndpointUrl").textContent = `GET /api/projects/${p.id}`;

                const techWrap = document.getElementById("modalTech");
                techWrap.innerHTML = "";
                p.teknologi.split(",").forEach(t => {
                    const span = document.createElement("span");
                    span.className = "tag";
                    span.textContent = t.trim();
                    techWrap.appendChild(span);
                });

                const repoLink = document.getElementById("modalRepoLink");
                if (p.repoUrl) {
                    repoLink.href = p.repoUrl;
                    repoLink.style.display = "inline-flex";
                } else {
                    repoLink.style.display = "none";
                }

                modal.classList.add("open");
                modal.setAttribute("aria-hidden", "false");
            } catch (err) {
                alert(err.message);
            }
        });
    });

    // 7. Submit Formulir Kontak ke POST /api/contact
    const contactForm = document.getElementById("contactForm");
    const submitBtn = document.getElementById("submitBtn");
    const formStatus = document.getElementById("formStatus");

    const clearErrors = () => {
        ["nama", "email", "pesan"].forEach(f => {
            document.getElementById(`error-${f}`).textContent = "";
        });
        formStatus.textContent = "";
        formStatus.className = "form-status";
    };

    contactForm.addEventListener("submit", async (e) => {
        e.preventDefault();
        clearErrors();

        const payload = {
            nama: document.getElementById("nama").value.trim(),
            email: document.getElementById("email").value.trim(),
            pesan: document.getElementById("pesan").value.trim()
        };

        submitBtn.disabled = true;
        submitBtn.textContent = "Mengirim...";

        try {
            const res = await fetch("/api/contact", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(payload)
            });
            const data = await res.json();

            if (res.status === 201) {
                formStatus.textContent = data.message || "Pesan berhasil dikirim!";
                formStatus.classList.add("success");
                contactForm.reset();
            } else if (res.status === 400 && data.detail) {
                Object.entries(data.detail).forEach(([field, msg]) => {
                    const el = document.getElementById(`error-${field}`);
                    if (el) el.textContent = msg;
                });
                formStatus.textContent = "Periksa kembali isian formulir.";
                formStatus.classList.add("error");
            } else {
                formStatus.textContent = "Terjadi kesalahan saat mengirim pesan.";
                formStatus.classList.add("error");
            }
        } catch {
            formStatus.textContent = "Gagal terhubung ke server.";
            formStatus.classList.add("error");
        } finally {
            submitBtn.disabled = false;
            submitBtn.textContent = "Kirim Pesan";
        }
    });
});