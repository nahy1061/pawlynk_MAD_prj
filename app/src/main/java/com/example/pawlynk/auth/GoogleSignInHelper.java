package com.example.pawlynk.auth;

import android.app.Activity;
import android.widget.Toast;

import com.example.pawlynk.R;

/**
 * Seam for Google sign-in. Today it only shows a toast; when a backend exists,
 * flip ENABLED to true and implement signIn() with Google Sign-In / Credential
 * Manager + server-side ID-token verification, then continue to Home with the
 * user's role (same extras as LoginActivity: email, role).
 */
public final class GoogleSignInHelper {

    /** Flip to true once the backend + Google client ID are configured. */
    public static final boolean ENABLED = false;

    private GoogleSignInHelper() {
    }

    public static void signIn(Activity activity) {
        if (ENABLED) {
            // TODO(backend): launch Google Sign-In, verify ID token server-side,
            // fetch or create the user, then open HomeActivity with email + role.
            Toast.makeText(activity, R.string.google_not_available, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(activity, R.string.google_not_available, Toast.LENGTH_SHORT).show();
        }
    }
}
