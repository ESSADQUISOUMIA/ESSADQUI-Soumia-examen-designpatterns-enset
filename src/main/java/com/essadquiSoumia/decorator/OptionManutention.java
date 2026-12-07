package com.essadquiSoumia.decorator;

public class OptionManutention extends OptionDecorator {
    public static final double SUPPLEMENT = 7.0;
    public OptionManutention(TronconComposant t) { super(t); }
    @Override public double calculerCout(double p) { return enveloppe.calculerCout(p) + SUPPLEMENT; }
    @Override public String getDescription() { return enveloppe.getDescription() + " + manutention speciale"; }
}
