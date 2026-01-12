package me.zexal.dd_recipes.client;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.util.Identifier;

import java.util.List;

public class CustomRecipe extends BasicEmiRecipe {

    public CustomRecipe(Identifier id, List<EmiIngredient> inputs, List<EmiStack> outputs) {

        super(DD_EmiPlugin.SKYBLOCK_CATEGORY, id, 110, 54);
        this.inputs.addAll(inputs);
        this.outputs.addAll(outputs);
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {

        for (int i = 0; i < 9; i++) {
            int x = (i % 3) * 18;
            int y = (i / 3) * 18;

            if (i < inputs.size()) {
                widgets.addSlot(inputs.get(i), x, y);
            } else {
                widgets.addSlot(EmiStack.EMPTY, x, y);
            }
        }

        widgets.addTexture(EmiTexture.EMPTY_ARROW, 60, 18);

        // Slot di output
        if (!outputs.isEmpty()) {
            widgets.addSlot(outputs.get(0), 90, 18).recipeContext(this);
        }
    }
}