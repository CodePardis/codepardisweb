
'use strict';

document.addEventListener('DOMContentLoaded', () => {
    const form = document.querySelector('[data-register-form]');

    if (!form) return;

    const firstNameInput = form.querySelector('#firstName');
    const lastNameInput = form.querySelector('#lastName');
    const emailInput = form.querySelector('#email');
    const phoneInput = form.querySelector('#phoneNumber');
    const passwordInput = form.querySelector('#password');
    const repeatPasswordInput = form.querySelector('#repassword');
    const submitButton = form.querySelector('button[type="submit"]');

    function showMessage(message, type = 'error') {
        let messageElement = form.querySelector('[data-register-api-message]');

        if (!messageElement) {
            messageElement = document.createElement('div');
            messageElement.setAttribute('data-register-api-message', '');
            messageElement.setAttribute('role', 'alert');
            form.insertBefore(messageElement, form.firstChild);
        }

        messageElement.className = type === 'success'
            ? 'register-message register-message--success'
            : 'register-message register-message--error';

        messageElement.textContent = message;
    }

    function getErrorMessage(result) {
        if (result.text) return result.text;
        if (result.message) return result.message;

        if (result.errors && typeof result.errors === 'object') {
            return Object.values(result.errors)
                .flat()
                .join('، ');
        }

        return 'ثبت‌نام انجام نشد. اطلاعات واردشده را بررسی کنید.';
    }

    form.addEventListener('submit', async (event) => {
        event.preventDefault();

        if (!form.checkValidity()) {
            form.reportValidity();
            return;
        }

        if (passwordInput.value !== repeatPasswordInput.value) {
            showMessage('رمز عبور و تکرار آن یکسان نیستند.');
            repeatPasswordInput.focus();
            return;
        }

        const originalButtonText = submitButton.textContent;

        try {
            submitButton.disabled = true;
            submitButton.textContent = 'در حال ثبت‌نام...';

            const response = await fetch('/api/auth/register', {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                },
                body: JSON.stringify({
                    firstName: firstNameInput.value.trim(),
                    lastName: lastNameInput.value.trim(),
                    email: emailInput.value.trim(),
                    phoneNumber: phoneInput.value.trim(),
                    password: passwordInput.value
                })
            });

            const result = await response.json().catch(() => ({}));

            if (!response.ok || result.success === true) {
                throw new Error(getErrorMessage(result));
            }

            showMessage(
                result.text || 'حساب کاربری با موفقیت ایجاد شد. در حال انتقال به صفحه ورود...',
                'success'
            );

            form.reset();

            setTimeout(() => {
                window.location.href = '/login';
            }, 1200);

        } catch (error) {
            console.error('Register error:', error);
            showMessage(
                error.message || 'ارتباط با سرور برقرار نشد. دوباره تلاش کنید.'
            );
        } finally {
            submitButton.disabled = false;
            submitButton.textContent = originalButtonText;
        }
    });
});
