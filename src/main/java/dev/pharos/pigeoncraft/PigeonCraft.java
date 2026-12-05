package dev.pharos.pigeoncraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class PigeonCraft implements ModInitializer {
    public static final String MOD_ID = "pigeoncraft";
    public static final Identifier PIGEON_ID = Identifier.fromNamespaceAndPath(MOD_ID, "pigeon");
    private static final Identifier PIGEON_EGG_ID = Identifier.fromNamespaceAndPath(MOD_ID, "pigeon_spawn_egg");

    public static final EntityType<PigeonEntity> PIGEON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            PIGEON_ID,
            EntityType.Builder.of(PigeonEntity::new, MobCategory.CREATURE)
                    .sized(0.45F, 0.55F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, PIGEON_ID))
    );

    public static final Item PIGEON_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            PIGEON_EGG_ID,
            new SpawnEggItem(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, PIGEON_EGG_ID))
                    .spawnEgg(PIGEON))
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(PIGEON, Animal.createAnimalAttributes().build());
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(PIGEON_SPAWN_EGG));
    }
}
