
document.addEventListener("DOMContentLoaded", function () {
 
    // Gestion des onglets sur la page "Détails de l'employé"
    var tabLinks = document.querySelectorAll(".tab-link");
    if (tabLinks.length) {
        tabLinks.forEach(function (link) {
            link.addEventListener("click", function () {
                var cible = link.getAttribute("data-tab");
 
                document.querySelectorAll(".tab-link").forEach(function (l) {
                    l.classList.remove("active");
                });
                document.querySelectorAll(".tab-content").forEach(function (c) {
                    c.classList.remove("active");
                });
 
                link.classList.add("active");
                var contenu = document.getElementById("tab-" + cible);
                if (contenu) contenu.classList.add("active");
            });
        });
    }
 
    // Cocher/decocher toutes les lignes du tableau
    var checkAll = document.querySelector("thead input[type=checkbox]");
    if (checkAll) {
        checkAll.addEventListener("change", function () {
            document.querySelectorAll("tbody input[type=checkbox]").forEach(function (cb) {
                cb.checked = checkAll.checked;
            });
        });
    }
});
