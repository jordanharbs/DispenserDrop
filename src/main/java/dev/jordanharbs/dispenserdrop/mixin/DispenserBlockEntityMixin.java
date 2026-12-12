package dev.jordanharbs.dispenserdrop.mixin;

import dev.jordanharbs.dispenserdrop.DispenserDrop;
import dev.jordanharbs.dispenserdrop.DispenserDropLogic;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(DispenserBlockEntity.class)
public abstract class DispenserBlockEntityMixin {
    @Inject(method = "getRandomSlot", at = @At("RETURN"), cancellable = true)
    private void dispenserdrop$applyRigChance(RandomSource random, CallbackInfoReturnable<Integer> cir) {
        int chance = DispenserDrop.getRigChance();
        if (chance <= 0) return;

        DispenserBlockEntity dispenser = (DispenserBlockEntity) (Object) this;
        if (!DispenserDropLogic.isLeftDispenser(dispenser)) return;

        List<Integer> preferred = new ArrayList<>();
        List<Integer> normal = new ArrayList<>();
        for (int slot = 0; slot < dispenser.getContainerSize(); slot++) {
            if (dispenser.getItem(slot).isEmpty()) continue;
            if (slot >= 6) preferred.add(slot);
            else normal.add(slot);
        }
        if (preferred.isEmpty()) return;
        boolean pickPreferred = normal.isEmpty() || random.nextInt(100) < chance;
        List<Integer> pool = pickPreferred ? preferred : normal;
        cir.setReturnValue(pool.get(random.nextInt(pool.size())));
    }
}
