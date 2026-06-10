function confirmLogout(event, url) {
    event.preventDefault();
    Swal.fire({
        title: 'Konfirmasi Logout',
        text: 'Yakin ingin keluar dari sistem?',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#0891b2',
        cancelButtonColor: 'rgba(239, 68, 68, 0.5)',
        confirmButtonText: 'Ya, Logout',
        cancelButtonText: 'Batal',
        background: 'rgba(15, 23, 42, 0.9)',
        color: '#f8fafc',
        backdrop: 'rgba(0,0,0,0.6)'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = url;
        }
    });
}

function confirmDelete(event, url) {
    event.preventDefault();
    Swal.fire({
        title: 'Konfirmasi Hapus',
        text: 'Data barang ini akan dihapus permanen!',
        icon: 'error',
        showCancelButton: true,
        confirmButtonColor: '#ef4444',
        cancelButtonColor: 'rgba(255, 255, 255, 0.1)',
        confirmButtonText: 'Ya, Hapus',
        cancelButtonText: 'Batal',
        background: 'rgba(15, 23, 42, 0.9)',
        color: '#f8fafc',
        backdrop: 'rgba(0,0,0,0.6)'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = url;
        }
    });
}
