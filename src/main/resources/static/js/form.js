'use strict'

let form = document.querySelector('#contactForm')
form.addEventListener('submit', async function (event) {
  event.preventDefault()
  let formData = new FormData(form)
  let data = Object.fromEntries(formData.entries())

  try {
      let res = await fetch('http://localhost:8080/api/contact', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(data)
    })

    if (!res.ok) {
        throw new Error(`HTTP error! status: ${res.status}`)
    }

    let result = await res.json()
    console.log('Form submitted successfully:', result)
  } catch (error) {
    console.error('Error submitting form:', error)
  }
})