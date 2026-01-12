package me.zexal.dd_recipes.client;

import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class DD_EmiPlugin implements EmiPlugin {

    public static final EmiRecipeCategory SKYBLOCK_CATEGORY = new EmiRecipeCategory(
            Identifier.of("skyblock_recipes", "skyblock"),
            new EmiTexture(Identifier.of("emi", "textures/gui/widgets.png"), 240, 240, 16, 16)
    );

    @Override
    public void register(EmiRegistry registry) {

        List<EmiStack> allowedOutputs = new ArrayList<>();

        registry.addCategory(SKYBLOCK_CATEGORY);
        registry.addWorkstation(SKYBLOCK_CATEGORY, EmiStack.of(Items.CRAFTING_TABLE));

        DD_RecipeLoader.load(registry, allowedOutputs);

        for (EmiStack stack : allowedOutputs) {
            registry.addEmiStack(stack);
        }

        registry.removeRecipes(recipe -> {
            Identifier id = recipe.getId();
            return id == null || !id.getNamespace().equals("skyblock_recipes");
        });

        registry.removeEmiStacks(stack -> {
            Identifier id = stack.getId();

            if (id == null || !id.getNamespace().equals("minecraft")) {
                return false;
            }

            boolean hasCustomModel = stack.getItemStack().getComponents().contains(DataComponentTypes.CUSTOM_MODEL_DATA);
            boolean hasProfile = stack.getItemStack().getComponents().contains(DataComponentTypes.PROFILE);
            boolean hasCustomName = stack.getItemStack().getComponents().contains(DataComponentTypes.CUSTOM_NAME);

            if (hasCustomModel || hasProfile || hasCustomName) {
                return false;
            }

            return true;
        });
    }
}