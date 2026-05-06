/**
 * ANALYZE.JS
 * Handles Image Preview, File Removal, and Analysis API Call
 */

const analyzeBaseUrl = 'http://127.0.0.1:5000';

const uploadArea = document.getElementById('uploadArea');
const imageInput = document.getElementById('imageInput');
const imagePreview = document.getElementById('imagePreview');
const uploadPlaceholder = document.getElementById('uploadPlaceholder');
const analyzeBtn = document.getElementById('analyzeBtn');
const analyzeForm = document.getElementById('analyzeForm');
const statusAlert = document.getElementById('statusAlert');
const removeBtn = document.getElementById('removeBtn');

function showAlert(message, type) {
    statusAlert.textContent = message;
    statusAlert.classList.remove('hidden', 'alert-success', 'alert-error');
    statusAlert.classList.add(`alert-${type}`);
}

// Open file selector when upload area is clicked
if (uploadArea) {
    uploadArea.addEventListener('click', () => {
        imageInput.click();
    });
}

// Show preview and show "Remove" button when file is selected
if (imageInput) {
    imageInput.addEventListener('change', function() {
        const file = this.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = function(e) {
                imagePreview.src = e.target.result;
                imagePreview.style.display = 'block';
                uploadPlaceholder.style.display = 'none';
                analyzeBtn.disabled = false;
                if(removeBtn) removeBtn.classList.remove('hidden');
            }
            reader.readAsDataURL(file);
        }
    });
}

// Handle remove button click safely
if (removeBtn) {
    removeBtn.addEventListener('click', (e) => {
        e.stopPropagation(); // Prevent the click from bubbling up to uploadArea optionally
        
        // Reset File Input securely
        imageInput.value = '';
        
        // Reset UI Components
        imagePreview.src = '';
        imagePreview.style.display = 'none';
        uploadPlaceholder.style.display = 'block';
        analyzeBtn.disabled = true;
        statusAlert.classList.add('hidden'); // Clear errors
        
        // Hide the remove button
        removeBtn.classList.add('hidden');
    });
}

// Handle form submit for AI Analysis
if (analyzeForm) {
    analyzeForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const file = imageInput.files[0];
        if (!file) {
            showAlert('Please select an image first', 'error');
            return;
        }

        const btnText = document.getElementById('btnText');
        const btnLoader = document.getElementById('btnLoader');

        // UI Loading State (prevents multi-clicking)
        btnText.classList.add('hidden');
        btnLoader.classList.remove('hidden');
        analyzeBtn.disabled = true;
        if(removeBtn) removeBtn.disabled = true; // Lock the remove button

        // Use FormData to compile REST Package
        const formData = new FormData();
        formData.append('image', file);

        try {
            const response = await fetch(`${analyzeBaseUrl}/analyze`, {
                method: 'POST',
                body: formData
            });

            const data = await response.json();

            if (response.ok) {
                showAlert('Analysis complete! Redirecting...', 'success');
                
                // Save results exclusively to transition correctly to result.html
                localStorage.setItem('shadeResult', data.shade);
                localStorage.setItem('shadeConfidence', data.confidence);
                
                // Navigate to results
                setTimeout(() => window.location.href = 'result.html', 800);
            } else {
                showAlert(data.message || 'Analysis failed', 'error');
                btnText.classList.remove('hidden');
                btnLoader.classList.add('hidden');
                analyzeBtn.disabled = false;
                if(removeBtn) removeBtn.disabled = false;
            }
        } catch (error) {
            showAlert('Cannot connect to AI Model server.', 'error');
            btnText.classList.remove('hidden');
            btnLoader.classList.add('hidden');
            analyzeBtn.disabled = false;
            if(removeBtn) removeBtn.disabled = false;
        }
    });
}
