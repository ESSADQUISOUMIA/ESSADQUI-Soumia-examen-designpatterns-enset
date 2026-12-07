package com.essadquiSoumia.aspect;

import com.essadquiSoumia.security.AccesRefuseException;
import com.essadquiSoumia.security.Role;
import com.essadquiSoumia.security.SecurityContext;
import com.essadquiSoumia.security.Utilisateur;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.DeclarePrecedence;


@Aspect
@DeclarePrecedence("com.essadquiSoumia.aspect.ControleAccesAspect, com.essadquiSoumia.aspect.JournalisationAspect")
public class ControleAccesAspect {

    @Before("execution(public void com.essadquiSoumia.model.Expedition.expedier())"
          + " || execution(public void com.essadquiSoumia.model.Expedition.confirmerLivraison())")
    public void verifier(JoinPoint jp) {
        Utilisateur u = SecurityContext.getUtilisateur();
        if (u == null || u.role() != Role.AGENT) {
            throw new AccesRefuseException("Acces refuse a '" + jp.getSignature().getName()
                    + "' : role AGENT requis (utilisateur : " + (u == null ? "anonyme" : u.nom() + "/" + u.role()) + ")");
        }
    }
}
