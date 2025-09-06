package co.unicauca.microkernel.plugins.argentina;
import co.unicauca.microkernel.common.entities.Delivery;
import co.unicauca.microkernel.common.entities.Product;
import co.unicauca.microkernel.common.interfaces.IDeliveryPlugin;

public class ArgentinaDeliveryPlugin implements IDeliveryPlugin {

    @Override
    public double calculateCost(Delivery delivery) {
        Product product = delivery.getProduct();
        double weight = product.getWeight();
        double distance = delivery.getDistance();

        // costo base
        double cost = 2.0;

        // recargo por peso
        if (weight > 3) {
            cost += 2.0;
        }

        // recargo por distancia
        if (distance > 200) {
            cost += 5.0;
        }

        return cost;
    }
}
