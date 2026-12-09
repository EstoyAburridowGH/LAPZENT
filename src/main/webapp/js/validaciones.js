document.addEventListener('click', function (evento) {
    var elemento = evento.target.closest('[data-confirm]');
    if (elemento && !window.confirm(elemento.getAttribute('data-confirm'))) {
        evento.preventDefault();
    }
});

document.addEventListener('DOMContentLoaded', function () {
    document.querySelectorAll('form[data-validar]').forEach(function (formulario) {
        formulario.addEventListener('submit', function (evento) {
            var valido = true;
            formulario.querySelectorAll('[required]').forEach(function (campo) {
                if (!campo.value || !campo.value.trim()) {
                    valido = false;
                    campo.classList.add('campo-error');
                } else {
                    campo.classList.remove('campo-error');
                }
            });
            if (!valido) {
                evento.preventDefault();
                window.alert('Complete los campos obligatorios.');
            }
        });
    });
});
