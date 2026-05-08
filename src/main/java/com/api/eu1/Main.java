package com.api.eu1;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }

    @ApplicationScoped

    public static class App implements QuarkusApplication {
        @Inject
        private ProcesarTransaccion pt;

        @Override
        public int run(String... args) throws Exception {

            Transaccion t1 = new Transaccion("0001", 6000.0);
            this.pt.ejecutar(t1);

             Transaccion t2 = new Transaccion("0002", 60000.0);
            this.pt.ejecutar(t2);


            return 0;
        }

    }
}
