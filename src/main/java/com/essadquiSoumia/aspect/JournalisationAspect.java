package com.essadquiSoumia.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


@Aspect
public class JournalisationAspect {
    private static final List<String> JOURNAL = new CopyOnWriteArrayList<>();

    public static List<String> getJournal() { return JOURNAL; }
    public static void vider() { JOURNAL.clear(); }

    @Around("(execution(* com.essadquiSoumia.model..*.*(..)) || execution(* com.essadquiSoumia.strategy..*.*(..))"
          + " || execution(* com.essadquiSoumia.adapter..*.*(..)) || execution(* com.essadquiSoumia.decorator..*.*(..))"
          + " || execution(* com.essadquiSoumia.state..*.*(..)))"
          + " && !execution(* *.toString()) && !execution(* *.hashCode()) && !execution(* *.equals(..))")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        String nom = pjp.getSignature().getDeclaringType().getSimpleName() + "." + pjp.getSignature().getName();
        try {
            Object r = pjp.proceed();
            trace("[SUCCES]    " + nom);
            return r;
        } catch (Throwable t) {
            trace("[EXCEPTION] " + nom + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
            throw t;
        }
    }

    private static void trace(String s) {
        JOURNAL.add(s);
        System.out.println("[LOG] " + s);
    }
}
