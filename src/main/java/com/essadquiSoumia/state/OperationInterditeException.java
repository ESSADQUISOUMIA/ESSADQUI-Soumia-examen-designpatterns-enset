package com.essadquiSoumia.state;

public class OperationInterditeException extends IllegalStateException {
    public OperationInterditeException(String operation, String etat) {
        super("Operation '" + operation + "' interdite dans l'etat " + etat);
    }
}
