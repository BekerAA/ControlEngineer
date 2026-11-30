function openEditModal(button) {
    document.getElementById('editId').value = button.dataset.id;
    document.getElementById('editName').value = button.dataset.name;
    document.getElementById('editLastName').value = button.dataset.lastname;
    document.getElementById('editEmail').value = button.dataset.email;
    document.getElementById('editRole').value = button.dataset.role;

    document.getElementById('editModal').style.display = 'flex';
}

function closeEditModal() {
    document.getElementById('editModal').style.display = 'none';
}