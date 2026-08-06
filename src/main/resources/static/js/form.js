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
})