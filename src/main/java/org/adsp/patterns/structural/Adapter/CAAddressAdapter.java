package org.adsp.patterns.structural.Adapter;

public class CAAddressAdapter extends AddressValidator {
    private CAAddress objCAAddress;

    public CAAddressAdapter(CAAddress address) {
        objCAAddress = address;
    }

    @Override
    public boolean isValidAddress(String inp_address, String inp_zip, String inp_state) {
        return objCAAddress.isValidCanadianAddr(inp_address, inp_zip, inp_state);
    }
}
