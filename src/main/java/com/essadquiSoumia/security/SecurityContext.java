package com.essadquiSoumia.security;

public final class SecurityContext {
    private static final ThreadLocal<Utilisateur> COURANT = new ThreadLocal<>();
    private SecurityContext() { }

    public static void setUtilisateur(Utilisateur u) { COURANT.set(u); }
    public static Utilisateur getUtilisateur() { return COURANT.get(); }
    public static void clear() { COURANT.remove(); }
}
