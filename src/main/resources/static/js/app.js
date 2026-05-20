// SisGeCom – app.js

// Modal de confirmação de exclusão
function confirmarExclusao(btn) {
    const url = btn.getAttribute('data-url');
    const nome = btn.getAttribute('data-nome');

    document.getElementById('nomeItemExcluir').textContent = nome;
    document.getElementById('btnConfirmarExclusao').setAttribute('href', url);

    const modal = new bootstrap.Modal(document.getElementById('modalExclusao'));
    modal.show();
}

// Auto-fechar alertas após 4 segundos
document.addEventListener('DOMContentLoaded', function () {
    const alertas = document.querySelectorAll('.alert.alert-success, .alert.alert-danger');
    alertas.forEach(function (alerta) {
        setTimeout(function () {
            const bsAlert = new bootstrap.Alert(alerta);
            bsAlert.close();
        }, 4000);
    });
});
