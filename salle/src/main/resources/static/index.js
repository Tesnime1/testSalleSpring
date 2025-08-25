// $(document).ready(function() {
//     $('#typeSalle').select2({
//       placeholder: "Choisissez un type de salle",
//       ajax: {
//         url: 'http://localhost:8080/api/salles/types',
//         processResults: function (data) {
//           return {
//             results: data.map(type => ({ id: type, text: type }))
//           };
//         }
//       }
//     });
//   });



// document.getElementById("signupForm").addEventListener("submit", async function(event) {
//     event.preventDefault();

//     const user = {
//         username: document.getElementById("username").value,
//         name: document.getElementById("name").value,
//         email: document.getElementById("email").value,
//         role: document.getElementById("role").value,  // ex: "Client" ou "ADMIN"
//         password: document.getElementById("password").value
//     };

//     try {
//         const response = await fetch("http://localhost:8080/register", {
//             method: "POST",
//             headers: { "Content-Type": "application/json" },
//             body: JSON.stringify(user)
//         });

//         if (response.ok) {
//             // ✅ Inscription réussie → rediriger vers login
//             window.location.href = "/loginpage";  
//         } else {
//             // ❌ Erreur backend → afficher un message
//             const errorText = await response.text();
//             alert("Erreur lors de l'inscription: " + errorText);
//         }
//     } catch (error) {
//         console.error("Erreur réseau :", error);
//         alert("Impossible de contacter le serveur.");
//     }
// });

    // if (response.ok) {
    //     alert("Inscription réussie !");
    //     window.location.href = "login.html";
    // } else {
    //     const error = await response.text();
    //     alert("Erreur : " + error);
    // }


        //    const form = document.getElementById("signupForm");
        // const password = document.getElementById("password");
        // const confirmPassword = document.getElementById("confirmPassword");
        // const errorMessage = document.getElementById("errorMessage");

        // form.addEventListener("submit", function(event) {
        //     if (password.value !== confirmPassword.value) {
        //         event.preventDefault(); // bloque l’envoi du formulaire
        //         errorMessage.textContent = "⚠️ Les mots de passe ne correspondent pas !";
        //     }
        // });
