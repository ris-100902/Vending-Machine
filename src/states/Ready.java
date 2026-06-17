package states;

import components.InventorySlot;
import components.Product;
import interfaces.VendingMachineState;
import main.VendingMachine;

public class Ready implements VendingMachineState{
    
    @Override
    public void insertProduct(VendingMachine machine, int slot, Product product, int quantity) {
        InventorySlot currSlot = VendingMachine.getInventory().get(slot);
        if (currSlot.isEmpty() || currSlot.getProduct().getProductCode() == product.getProductCode()) {
            currSlot.setQuantity(currSlot.getQuantity() + quantity);
            currSlot.setProduct(product);
        } else {
            throw new RuntimeException("Already different product placed in that slot");
        }
    }

    @Override
    public void selectProduct(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectProduct'");
    }

    @Override
    public void collectMoney(VendingMachine machine, int money) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collectMoney'");
    }

    @Override
    public void dispenseProduct(VendingMachine machine, String productCode) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseProduct'");
    }

    @Override
    public void dispenseChange(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseChange'");
    }

    @Override
    public void cancelTransaction(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelTransaction'");
    }

}