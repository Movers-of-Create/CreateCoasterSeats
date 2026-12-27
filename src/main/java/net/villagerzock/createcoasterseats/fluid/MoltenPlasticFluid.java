package net.villagerzock.createcoasterseats.fluid;

import com.simibubi.create.content.fluids.VirtualFluid;
import net.minecraft.world.item.Item;
import net.villagerzock.createcoasterseats.registry.ModItems;

public class MoltenPlasticFluid extends VirtualFluid {
    public MoltenPlasticFluid(Properties properties, boolean source) {
        super(properties, source);
    }

    @Override
    public Item getBucket() {
        return ModItems.MOLTEN_PLASTIC_BUCKET.get();
    }
}
