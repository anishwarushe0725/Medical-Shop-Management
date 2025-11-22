// ============================
// Main JS for Medical Distributor
// ============================

// Set default dates on forms (Add Transaction, Today's Business)
window.addEventListener('DOMContentLoaded', (event) => {
    // Add Transaction form
    const txnDateInput = document.getElementById('txnDate');
    if(txnDateInput) {
        const today = new Date().toISOString().split('T')[0];
        if(!txnDateInput.value) txnDateInput.value = today;
    }

    // Today's Business form
    const bizDateInput = document.getElementById('bizDate');
    if(bizDateInput) {
        const today = new Date().toISOString().split('T')[0];
        if(!bizDateInput.value) bizDateInput.value = today;
    }

    // Total Business Month Picker
    const monthInput = document.querySelector('input[type="month"]');
    if(monthInput && !monthInput.value) {
        const today = new Date();
        const monthStr = today.getFullYear() + '-' + String(today.getMonth() + 1).padStart(2, '0');
        monthInput.value = monthStr;
    }
});

// Optional: Confirm deletion for distributors
function confirmDelete(message) {
    return confirm(message || 'Are you sure you want to delete this item?');
}

// Optional: Filter table by distributor type (if any dynamic JS filtering needed)
function filterTableByType(tableId, type) {
    const table = document.getElementById(tableId);
    if(!table) return;
    const rows = table.getElementsByTagName('tr');
    for(let i=1; i<rows.length; i++) { // skip header
        const rowType = rows[i].getAttribute('data-type');
        if(type === '' || rowType === type) {
            rows[i].style.display = '';
        } else {
            rows[i].style.display = 'none';
        }
    }
}

// Optional: Highlight total pending amount dynamically
function highlightTotal(totalId) {
    const totalElement = document.getElementById(totalId);
    if(totalElement) {
        totalElement.style.fontWeight = 'bold';
        totalElement.style.color = 'red';
    }
}
