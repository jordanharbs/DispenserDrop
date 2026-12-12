package dev.jordanharbs.dispenserdrop.mixin;

import dev.jordanharbs.dispenserdrop.DispenserDrop;
import dev.jordanharbs.dispenserdrop.DispenserDropLogic;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DispenserBlockEntity.class)
public abstract class DispenserBlockEntityMixin {
    @Inject(method = "getRandomSlot", at = @At("HEAD"), cancellable = true)
    private void dispenserdrop$weightPreferredSlots(
            RandomSource random,
            CallbackInfoReturnable<Integer> cir) {
        if (!DispenserDrop.isRigModeEnabled()) {
            return;
        }

        DispenserBlockEntity dispenser = (DispenserBlockEntity) (Object) this;
        if (!DispenserDropLogic.isLeftDispenser(dispenser)) {
            return;
        }

        // Inventory slots 7, 8 and 9 are indexes 6, 7 and 8.
        // Each preferred slot receives five times the weight of a normal slot.
        int totalWeight = 0;
        for (int slot = 0; slot < dispenser.getContainerSize(); slot++) {
            if (!dispenser.getItem(slot).isEmpty()) {
                totalWeight += slot >= 6 ? 5 : 1;
            }
        }

        if (totalWeight == 0) {
            cir.setReturnValue(-1);
            return;
        }

        int choice = random.nextInt(totalWeight);
        for (int slot = 0; slot < dispenser.getContainerSize(); slot++) {
            if (dispenser.getItem(slot).isEmpty()) {
                continue;
            }

            choice -= slot >= 6 ? 5 : 1;
            if (choice < 0) {
                cir.setReturnValue(slot);
                return;
            }
        }

        cir.setReturnValue(-1);
    }
}
