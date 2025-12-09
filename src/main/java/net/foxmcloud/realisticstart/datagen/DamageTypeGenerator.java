package net.foxmcloud.realisticstart.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

import static net.foxmcloud.realisticstart.RealisticStartDamage.*;

/**
 * Created by brandon3055 on 13/01/2024
 */
public class DamageTypeGenerator extends DamageTypeTagsProvider {

    public DamageTypeGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        //tag(DamageTypeTags.BYPASSES_ARMOR).add(KNAPPING);
        //tag(DamageTypeTags.BYPASSES_COOLDOWN).add(KNAPPING);
        //tag(DamageTypeTags.BYPASSES_SHIELD).add(KNAPPING);
    }
}
