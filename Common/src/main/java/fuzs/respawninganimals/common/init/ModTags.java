package fuzs.respawninganimals.common.init;

import fuzs.respawninganimals.common.RespawningAnimals;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> PERSISTENT_ANIMALS = register("persistent_animals");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, RespawningAnimals.id(name));
        }
    }
}
