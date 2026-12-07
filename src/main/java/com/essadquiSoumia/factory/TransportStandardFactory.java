
package com.essadquiSoumia.factory;

import com.essadquiSoumia.strategy.PolitiqueTarifaire;
import com.essadquiSoumia.strategy.TarifStandard;

public class TransportStandardFactory extends TransportFactory {

    @Override
    protected PolitiqueTarifaire creerPolitiqueTarifaire() {
        return new TarifStandard();
    }
}
