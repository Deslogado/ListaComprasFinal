document.addEventListener("DOMContentLoaded", function () {

    // Validação dos formulários
    const formularios = document.querySelectorAll("form");

    formularios.forEach(function (formulario) {

        formulario.addEventListener("submit", function (event) {

            const campos = formulario.querySelectorAll(
                "input[required]"
            );

            for (const campo of campos) {
                if (campo.value.trim() === "") {
                    event.preventDefault();
                    alert("Preencha todos os campos obrigatórios!");
                    campo.focus();
                    return;
                }
            }

            // Verifica se a quantidade é válida
            const quantidade = formulario.querySelector(
                'input[name="quantidade"]'
            );

            if (quantidade) {
                const valor = Number(quantidade.value);

                if (!Number.isInteger(valor) || valor < 1) {
                    event.preventDefault();
                    alert("Informe uma quantidade válida.");
                    quantidade.focus();
                }
            }

        });

    });

});