function cargarEquipos(idCliente) {
    var select = document.getElementById('equipo');
    if (!select) {
        return;
    }
    if (!idCliente) {
        select.innerHTML = '<option value="">Seleccione primero un cliente</option>';
        return;
    }
    select.innerHTML = '<option value="">Cargando equipos...</option>';
    var url = (window.contexto || '') + '/equipo?type=porCliente&idCliente='
            + encodeURIComponent(idCliente);
    fetch(url)
        .then(function (respuesta) {
            if (!respuesta.ok) {
                throw new Error('HTTP ' + respuesta.status);
            }
            return respuesta.json();
        })
        .then(function (equipos) {
            if (!equipos.length) {
                select.innerHTML = '<option value="">El cliente no tiene equipos activos</option>';
                return;
            }
            var html = '<option value="">Seleccione un equipo</option>';
            equipos.forEach(function (equipo) {
                var texto = equipo.descripcion + (equipo.serie ? ' - ' + equipo.serie : '');
                html += '<option value="' + equipo.id + '">' + texto + '</option>';
            });
            select.innerHTML = html;
        })
        .catch(function () {
            select.innerHTML = '<option value="">No se pudieron cargar los equipos</option>';
        });
}
