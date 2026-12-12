package net.lemon.tpap.datagen;

import net.lemon.tpap.TPAP;
import net.lemon.tpap.registry.ModItems;
import net.lemon.tpap.util.AddItemModifier;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(PackOutput output) {
        super(output, TPAP.MODID);
    }

    @Override
    protected void start() {
        add("blueprint_from_jungle_temple", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/jungle_temple")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_desert_temple", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/desert_pyramid")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_ancient_city", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ancient_city")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_buried_treasure", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/buried_treasure")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_desert_village", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/desert_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_mineshaft", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/mineshaft")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_ocean_monument", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ocean_monument")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_ocean_ruin", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ocean_ruin")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_plains_village", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/plains_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_savanna_village", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/savanna_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_snowy_village", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/snowy_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_taiga_village", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/taiga_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_nether_fortress", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/nether_fortress")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_bastion_remnant", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/taiga_village")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_ruined_portal", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ruined_portal")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_end_city", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/end_city")).build() }, ModItems.BLUEPRINT.get(), true));
        add("blueprint_from_end_ship", new AddItemModifier(new LootItemCondition[]{
                new LootTableIdCondition.Builder(new ResourceLocation("chests/end_ship")).build() }, ModItems.BLUEPRINT.get(), true));
    }





}
