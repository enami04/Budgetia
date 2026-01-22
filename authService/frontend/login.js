import { initializeApp } from "firebase/app";
import { getAuth, signInWithEmailAndPassword } from "firebase/auth";

const firebaseConfig = {
  apiKey: "AIzaSyB3VrKwHVWgGl7uXcyZLsjshRzjdSbVnTQ",
  authDomain: "BudgetiaAuth.firebaseapp.com",
  projectId: "budgetiaauth",
};

const app = initializeApp(firebaseConfig);
const auth = getAuth(app);

signInWithEmailAndPassword(auth, "chaymae@example.com", "password123")
  .then((userCredential) => {
    userCredential.user.getIdToken().then((idToken) => {
      console.log("Ton idToken Firebase :", idToken);
    });
  })
  .catch((error) => {
    console.error(error);
  });
