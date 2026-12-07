package com.essadquiSoumia.decorator;

public class OptionSuivi extends OptionDecorator {
    public static final double SUPPLEMENT = 3.0;
    public OptionSuivi(TronconComposant t) { super(t); }
    @Override public double calculerCout(double p) { return enveloppe.calculerCout(p) + SUPPLEMENT; }
    @Override public String getDescription() { return enveloppe.getDescription() + " + suivi renforce"; }
}
