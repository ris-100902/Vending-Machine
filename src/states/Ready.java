package states;

import components.InventorySlot;
import components.Product;
import interfaces.VendingMachineState;
import java.io.BufferedReader;
import java.io.InputStreamReader;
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
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        IO.println("Input your chosen slot");
        try {
            InventorySlot chosenSlot = VendingMachine.getInventory().get(Integer.valueOf(br.readLine().trim()));
            if (chosenSlot.isEmpty()) {
                throw new Exception("Slot empty");
            }
            machine.setState(new CollectMoney(chosenSlot));
        }  catch (Exception e) {
            IO.println("Excpetion : " + e.getMessage());
        }
    }

    @Override
    public void collectMoney(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collectMoney'");
    }

    @Override
    public void dispense(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispenseProduct'");
    }

    @Override
    public void cancelTransaction(VendingMachine machine) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelTransaction'");
    }

}