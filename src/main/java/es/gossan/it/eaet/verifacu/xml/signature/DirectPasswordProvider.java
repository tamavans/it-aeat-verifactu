package es.gossan.it.eaet.verifacu.xml.signature;

import java.security.cert.X509Certificate;

import xades4j.providers.impl.KeyStoreKeyingDataProvider.KeyEntryPasswordProvider;
import xades4j.providers.impl.KeyStoreKeyingDataProvider.KeyStorePasswordProvider;

class DirectPasswordProvider implements KeyStorePasswordProvider, KeyEntryPasswordProvider {
    private char[] password;

    public DirectPasswordProvider(String password) {
        this.password = password.toCharArray();
    }

    @Override
    public char[] getPassword() {
        return password;
    }

    @Override
    public char[] getPassword(String alias, X509Certificate certificate) {
        return password;
    }
}
