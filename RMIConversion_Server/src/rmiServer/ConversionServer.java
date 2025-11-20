package rmiServer;

import rmiService.ConversionImpl;
import rmiService.IConversion;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry démarré.");

            IConversion conversion = new ConversionImpl();
            Naming.rebind("rmi://localhost/ConversionService", conversion);

            System.out.println("Service ConversionService publié.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
