
'use strict';

document.addEventListener('DOMContentLoaded', () => {

    const form = document.querySelector('[data-register-form]');

    if (!form) return;

    const password = document.querySelector('#password');
    const repassword = document.querySelector('#repassword');
    const feedback = document.querySelector('[data-password-feedback]');

    const requiredTextFields = [
        document.querySelector('#firstName'),
        document.querySelector('#lastName'),
        document.querySelector('#phoneNumber')
    ].filter(Boolean);

    document.querySelectorAll('[data-password-toggle]').forEach(button => {

        const wrapper = button.closest('.register-input-wrapper');
        const input = wrapper?.querySelector('input');

        const eyeOpen = button.querySelector('[data-eye-open]');
        const eyeClosed = button.querySelector('[data-eye-closed]');

        if (!input) return;

        button.addEventListener('click', () => {

            const isHidden = input.type === 'password';

            input.type = isHidden ? 'text' : 'password';

            if (eyeOpen) eyeOpen.hidden = isHidden;
            if (eyeClosed) eyeClosed.hidden = !isHidden;

            button.setAttribute('aria-pressed', String(isHidden));

            button.setAttribute(
                'aria-label',
                isHidden ? 'مخفی کردن رمز عبور' : 'نمایش رمز عبور'
            );

        });

    });

    function validateTextFields() {

        requiredTextFields.forEach(input => {

            const isOnlyWhitespace =
                input.value.length > 0 && input.value.trim().length === 0;

            input.setCustomValidity(
                isOnlyWhitespace ? 'این فیلد نمی‌تواند فقط شامل فاصله باشد.' : ''
            );

        });

    }

    function validatePasswords() {

        if (!password || !repassword) return true;

        password.setCustomValidity('');
        repassword.setCustomValidity('');

        feedback?.classList.remove('is-match', 'is-error');

        if (password.value && password.value.length < 8) {

            password.setCustomValidity('رمز عبور باید حداقل ۸ کاراکتر باشد.');

            if (feedback) {
                feedback.textContent = 'رمز عبور باید حداقل ۸ کاراکتر باشد.';
                feedback.classList.add('is-error');
            }

            return false;
        }

        if (!repassword.value) {
            if (feedback) feedback.textContent = '';
            return true;
        }

        if (password.value !== repassword.value) {

            repassword.setCustomValidity('رمزهای عبور یکسان نیستند.');

            if (feedback) {
                feedback.textContent = 'رمزهای عبور با یکدیگر مطابقت ندارند.';
                feedback.classList.add('is-error');
            }

            return false;
        }

        if (feedback) {
            feedback.textContent = 'رمزهای عبور مطابقت دارند.';
            feedback.classList.add('is-match');
        }

        return true;
    }

    requiredTextFields.forEach(input => {
        input.addEventListener('input', validateTextFields);
    });

    password?.addEventListener('input', validatePasswords);
    repassword?.addEventListener('input', validatePasswords);

    form.addEventListener('submit', event => {

        validateTextFields();
        validatePasswords();

        if (!form.checkValidity()) {
            event.preventDefault();
            form.reportValidity();
            return;
        }

        requiredTextFields.forEach(input => {
            input.value = input.value.trim();
        });

        const email = document.querySelector('#email');
        const phone = document.querySelector('#phoneNumber');

        if (email) email.value = email.value.trim();
        if (phone) phone.value = phone.value.trim();

    });

});
