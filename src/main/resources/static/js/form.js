
'use strict';

const form = document.querySelector('#contactForm');

if (form) {

  // تبدیل نام پلن‌ها به مقادیر مورد انتظار API
  const planMap = {
    'پایه': 'foundation',
    'حرفه ای': 'professional',
    'سازمانی': 'organizational'
  };

  // تبدیل خدمات به مقادیر مورد انتظار API
  const serviceMap = {
    'طراحی وبسایت وردپرس': 'wordpress',
    'طراحی وبسایت اختصاصی و کدنویسی شده': 'custom_coded',
    'نگهداری و پشتیبانی': 'support',
    'سایر': 'other'
  };

  form.addEventListener('submit', async function (event) {
    event.preventDefault();

    // دریافت اطلاعات فرم
    const fullName = form.querySelector('#name').value.trim();
    const email = form.querySelector('#email').value.trim();
    const phoneNumber = form.querySelector('#phone').value.trim();
    const budget = form.querySelector('#budget').value.trim();
    const service = form.querySelector('#service').value.trim();
    const description = form.querySelector('#message').value.trim();

    // اعتبارسنجی اطلاعات
    if (!fullName || !email || !description) {
      alert('لطفاً فیلدهای ضروری را تکمیل کنید.');
      return;
    }

    if (!form.querySelector('#email').checkValidity()) {
      alert('لطفاً یک ایمیل معتبر وارد کنید.');
      return;
    }

    if (!planMap[budget]) {
      alert('لطفاً پلن موردنظر را انتخاب کنید.');
      return;
    }

    if (!serviceMap[service]) {
      alert('لطفاً خدمت موردنظر را انتخاب کنید.');
      return;
    }

    // بررسی شماره تلفن در صورت وارد کردن
    const phonePattern = /^(09|9)[0-9۰-۹]{9}$|^\+989[0-9۰-۹]{9}$/;

    if (phoneNumber && !phonePattern.test(phoneNumber)) {
      alert('شماره تلفن وارد شده معتبر نیست.');
      return;
    }

    // ساخت اطلاعات مطابق ساختار API
    const data = {
      fullName: fullName,
      email: email,
      plan: planMap[budget],
      service: serviceMap[service],
      description: description
    };

    // تلفن اختیاری است؛ فقط در صورت ورود ارسال می‌شود
    if (phoneNumber) {
      data.phoneNumber = phoneNumber;
    }

    const submitButton = form.querySelector('button[type="submit"]');
    const buttonText = submitButton.querySelector('span');
    const originalText = buttonText.textContent;

    try {
      // غیرفعال کردن دکمه هنگام ارسال
      submitButton.disabled = true;
      buttonText.textContent = 'در حال ارسال...';

      const response = await fetch('/api/contacts', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        },
        body: JSON.stringify(data)
      });

      // دریافت پاسخ سرور
      const responseText = await response.text();

      let result = {};

      try {
        result = responseText ? JSON.parse(responseText) : {};
      } catch {
        throw new Error('پاسخ سرور قابل خواندن نیست.');
      }

      // بررسی خطای سرور
      if (!response.ok || result.success === false) {
        const errorMessage =
          result.text ||
          result.message ||
          (result.errors ? JSON.stringify(result.errors) : null) ||
          `خطای سرور: ${response.status}`;

        throw new Error(errorMessage);
      }

      // موفقیت در ثبت درخواست
      alert(result.text || 'درخواست شما با موفقیت ثبت شد.');

      form.reset();

      console.log('Form submitted successfully:', result);

    } catch (error) {

      console.error('Error submitting form:', error);

      alert(
        error.message ||
        'در ثبت درخواست مشکلی پیش آمد. لطفاً دوباره تلاش کنید.'
      );

    } finally {

      // فعال کردن مجدد دکمه
      submitButton.disabled = false;
      buttonText.textContent = originalText;

    }
  });
}
