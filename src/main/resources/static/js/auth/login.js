
'use strict';

document.addEventListener('DOMContentLoaded', () => {

    const toggleButton = document.querySelector('[data-password-toggle]');
    const passwordInput = document.querySelector('#password');
    const emailInput = document.querySelector('#email');
    const form = document.querySelector('[data-login-form]');

    const errorMessage = document.querySelector('[data-login-error]');

    if (toggleButton && passwordInput) {

        const eyeOpen = toggleButton.querySelector('[data-eye-open]');
        const eyeClosed = toggleButton.querySelector('[data-eye-closed]');

        toggleButton.addEventListener('click', () => {

            const isHidden = passwordInput.type === 'password';

            passwordInput.type = isHidden ? 'text' : 'password';

            if (eyeOpen) eyeOpen.hidden = isHidden;
            if (eyeClosed) eyeClosed.hidden = !isHidden;

            toggleButton.setAttribute('aria-pressed', String(isHidden));

            toggleButton.setAttribute(
                'aria-label',
                isHidden ? 'مخفی کردن رمز عبور' : 'نمایش رمز عبور'
            );

        });

    }

    const currentUrl = new URL(window.location.href);

    let urlChanged = false;

    ['error', 'logout'].forEach(param => {
        if (currentUrl.searchParams.has(param)) {
            currentUrl.searchParams.delete(param);
            urlChanged = true;
        }
    });

    if (urlChanged) {
        window.history.replaceState(
            null,
            document.title,
            currentUrl.pathname + currentUrl.search + currentUrl.hash
        );
    }

    if (errorMessage) {

        [emailInput, passwordInput].forEach(input => {

            input?.addEventListener('input', () => {
                errorMessage.remove();
            });

        });

    }

    if (form) {

        form.addEventListener('submit', event => {

            if (!form.checkValidity()) {
                event.preventDefault();
                form.reportValidity();
            }

        });

    }

});
