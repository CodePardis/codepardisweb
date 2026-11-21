
'use strict';

document.addEventListener('DOMContentLoaded', () => {

    const form = document.querySelector('[data-login-form]');

    if (!form) return;

    const emailInput = form.querySelector('#email');
    const passwordInput = form.querySelector('#password');
    const submitButton = form.querySelector('button[type="submit"]');

    form.addEventListener('submit', async (event) => {

        event.preventDefault();

        const identifier = emailInput.value.trim();
        const password = passwordInput.value;

        if (!form.checkValidity()) {
            form.reportValidity();
            return;
        }

        const originalText = submitButton.textContent;

        try {

            submitButton.disabled = true;
            submitButton.textContent = 'در حال ورود...';

            const response = await fetch('/api/auth/login', {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                },
                body: JSON.stringify({
                    identifier,
                    password
                })
            });

            const result = await response.json().catch(() => ({}));

            if (!response.ok || result.success === false) {
                throw new Error(
                    result.text ||
                    result.message ||
                    'ایمیل یا رمز عبور صحیح نیست.'
                );
            }

            // انتقال به صفحه اصلی پس از ورود موفق
            window.location.href = '/';

        } catch (error) {

            console.error('Login error:', error);

            let errorElement = document.querySelector('[data-login-api-error]');

            if (!errorElement) {
                errorElement = document.createElement('div');
                errorElement.className = 'auth-message auth-message--error';
                errorElement.setAttribute('data-login-api-error', '');
                errorElement.setAttribute('role', 'alert');

                form.parentNode.insertBefore(errorElement, form);
            }

            errorElement.textContent =
                error.message || 'خطا در برقراری ارتباط با سرور.';

        } finally {

            submitButton.disabled = false;
            submitButton.textContent = originalText;

        }

    });

});
