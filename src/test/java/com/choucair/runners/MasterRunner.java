package com.choucair.runners;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        CrearUsuarioDemoWebShopRunner.class,
        CrearCompraUsuarioDemoWebShopRunner.class
})
public class MasterRunner {
}
