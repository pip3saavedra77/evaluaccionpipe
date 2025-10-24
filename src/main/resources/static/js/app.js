// Funciones para modales
function abrirModalUsuario() {
	document.getElementById('usuarioModal').style.display = 'block';
	document.getElementById('modalUsuarioTitle').textContent = 'Nuevo Usuario';
	document.getElementById('usuarioForm').reset();
	document.getElementById('usuarioId').value = '';
}

function cerrarModalUsuario() {
	document.getElementById('usuarioModal').style.display = 'none';
}

function editarUsuario(id) {
	// Aquí implementarías la lógica para cargar datos del usuario
	alert('Editar usuario ID: ' + id);
}

function eliminarUsuario(id) {
	if (confirm('¿Estás seguro de eliminar este usuario?')) {
		fetch('/api/usuarios/' + id, {
			method: 'DELETE'
		})
			.then(response => {
				if (response.ok) {
					location.reload();
				} else {
					alert('Error al eliminar usuario');
				}
			})
			.catch(error => {
				console.error('Error:', error);
				alert('Error al eliminar usuario');
			});
	}
}

// Cerrar modal al hacer click fuera
window.onclick = function(event) {
	const modal = document.getElementById('usuarioModal');
	if (event.target === modal) {
		cerrarModalUsuario();
	}
}