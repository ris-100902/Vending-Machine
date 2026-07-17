package states;

import components.InventorySlot;
import components.Product;
import interfaces.VendingMachineState;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import main.VendingMachine;

public class CollectMoney implements VendingMachineState{
    private InventorySlot slot;

    public CollectMoney(InventorySlot slot) {
        this.slot = slot;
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
        int money = 0;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            money += Integer.parseInt(br.readLine().trim());
        } catch (Exception e) {
            IO.println("Invalid Money");
        }
        vendingMachine.setState(new Dispense(this.slot, money));
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispense'");
    }

    @Override
    public void cancelTransaction(VendingMachine vendingMachine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelTransaction'");
    }

}