
package edu.auw.wallet;

import java.io.Serializable;

public abstract class WalletActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    public abstract void displayInfo();
}
