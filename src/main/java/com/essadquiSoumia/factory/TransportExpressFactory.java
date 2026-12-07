
package com.essadquiSoumia.factory;

import com.essadquiSoumia.strategy.PolitiqueTarifaire;
import com.essadquiSoumia.strategy.TarifExpress;

public class TransportExpressFactory extends TransportFactory {

    @Override
    protected PolitiqueTarifaire creerPolitiqueTarifaire() {
        return new TarifExpress();
    }
}
