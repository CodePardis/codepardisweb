<<<<<<< HEAD
'use strict'

const form = document.querySelector('#contactForm')

form.addEventListener('submit', async function (event) {
  event.preventDefault()

  const data = {
    fullName: form.querySelector('[name="fullName"]')?.value?.trim() || '',
    email: form.querySelector('[name="email"]')?.value?.trim() || '',
    phoneNumber: form.querySelector('[name="phoneNumber"]')?.value?.trim() || '',
    plan: form.querySelector('[name="plan"]')?.value || null,
    service: form.querySelector('[name="service"]')?.value || null,
    description: form.querySelector('[name="description"]')?.value?.trim() || ''
  }

  try {
    const res = await fetch('/api/users/contactUs', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(data)
    })

    const result = await res.json()

    if (!result.success) {
      console.log('Message:', result.text)
      console.log('Errors:', result.errors)

      return
    }

    console.log('Success:', result.text)

  } catch (error) {
    console.error('Server/Network Error:', error)
  }
=======
'use strict'

let form = document.querySelector('#contactForm')

form.addEventListener('submit', async function (event) {
  event.preventDefault()

  let formData = new FormData(form)
  let data = Object.fromEntries(formData.entries())

  try {
    let res = await fetch('/api/users/contactUs', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(data)
    })

    if (!res.ok) {
        let err = await res.json().catch(() => ({}))
        throw new Error(err.message || `error: ${res.status}`)
    }

    let result = await res.json()
    console.log('Form submitted successfully:', result)
    return 
  } catch (error) {
    console.error('Error submitting form:', error)
  }
>>>>>>> 4c620c0 (Commit)
})