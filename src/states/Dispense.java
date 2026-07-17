package states;

import components.Product;
import interfaces.VendingMachineState;
import main.VendingMachine;

public class Dispense implements VendingMachineState{
    private int moneyInMachine = 0;
    public Dispense(int money) {
        this.moneyInMachine += money;
    }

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
    public void collectMoney(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collectMoney'");
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseProduct'");
    }

    @Override
    public void cancelTransaction(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelTransaction'");
    }
}