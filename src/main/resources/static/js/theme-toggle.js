(function () {
    const root = document.documentElement;
    const btn = document.getElementById("theme-toggle");
    const label = document.getElementById("theme-toggle-label");

    if (!btn || !label) return;

    const apply = (mode) => {
        if (mode === "light") {
            root.classList.add("light");
            label.textContent = "Light";
        } else {
            root.classList.remove("light");
            label.textContent = "Dark";
        }
        localStorage.setItem("theme", mode);
    };

    const stored = localStorage.getItem("theme");
    apply(stored === "light" ? "light" : "dark");

    btn.addEventListener("click", () => {
        const current = localStorage.getItem("theme") === "light" ? "light" : "dark";
        apply(current === "light" ? "dark" : "light");
    });
})();
