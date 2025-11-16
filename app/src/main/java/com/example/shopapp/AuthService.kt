package com.example.shopapp

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class AuthService {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Enregistrement avec email / mot de passe
    fun register(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, task.exception?.localizedMessage)
                }
            }
    }

    // Connexion avec email / mot de passe
    fun login(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, task.exception?.localizedMessage)
                }
            }
    }

    // Déconnexion
    fun logout() {
        auth.signOut()
    }

    // Utilisateur actuel
    fun getCurrentUser(): FirebaseUser? = auth.currentUser
}
