package com.miggo.shouldercheck;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ShoulderCheckMod.MOD_ID)
public class ShoulderCheckMod {
    public static final String MOD_ID = "shouldercheck";

    public ShoulderCheckMod() {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
            ShoulderCheckClient.init(FMLJavaModLoadingContext.get().getModEventBus())
        );
    }
}
