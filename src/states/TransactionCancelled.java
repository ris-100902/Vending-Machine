package states;

import components.Product;
import interfaces.VendingMachineState;
import main.VendingMachine;

public class TransactionCancelled implements VendingMachineState{

    @Override
    public void insertProduct(VendingMachine vendingMachine, int slot, Product product, int quantity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insertProduct'");
    }

    @Override
    public void selectProduct(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectProduct'");
    }

    @Override
    public void collectMoney(VendingMachine vendingMachine, int money) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collectMoney'");
    }

    @Override
    public void dispenseProduct(VendingMachine vendingMachine, String productCode) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseProduct'");
    }

    @Override
    public void dispenseChange(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseChange'");
    }

    @Override
    public void cancelTransaction(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelTransaction'");
    }
}