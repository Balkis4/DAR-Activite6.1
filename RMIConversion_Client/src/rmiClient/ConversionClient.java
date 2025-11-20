package rmiClient;

import rmiService.IConversion;
import java.rmi.Naming;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // Cherche la référence de l’objet distant
            IConversion conversion = (IConversion) Naming.lookup("rmi://localhost/ConversionService");
            
            double montant = 500;
            double result = conversion.convertirMontant(montant);
            
            // Affiche le résultat
            System.out.println(montant + " EUR = " + result + " Dinar");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
