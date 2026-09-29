'use strict'

const form = document.querySelector('#contactForm')

if (form) {
  form.addEventListener('submit', async function (event) {
    event.preventDefault()

    const formData = new FormData(form)
    const data = Object.fromEntries(formData.entries())

    try {
      const res = await fetch('/api/users/contactUs', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(data)
      })

      if (!res.ok) {
        const err = await res.json().catch(() => ({}))
        throw new Error(err.message || `Error: ${res.status}`)
      }

      const result = await res.json()
      console.log('Form submitted successfully:', result)

    } catch (error) {
      console.error('Error submitting form:', error)
    }
  })
}