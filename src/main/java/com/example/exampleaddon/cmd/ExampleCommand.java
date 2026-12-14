package com.example.exampleaddon.cmd;

import com.example.exampleaddon.ExampleAddon;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.gamingto12.api.minecraft.command.HexalonCommand;
import me.gamingto12.api.minecraft.command.annotation.CommandParameters;

// We must provide the CommandParameters annotation, or else the plugin will throw an error to the console.
@CommandParameters(name = "test", description = "Test command")
public class ExampleCommand extends HexalonCommand<ExampleAddon>
{
    @Override
    public void build(LiteralArgumentBuilder<CommandSourceStack> root)
    {
        // Normally, Brigadier commands only require one `executes` in the logic, but the Hexalon API uses another one.
        //  to do permission checks and all sorts of other stuff. Make sure to include the second one!
        root.executes(executes(ctx ->
        {
            // Everything after this point behaves just like everything else. The hard part is the setup.
            // After this point, making your command is fairly easy.

            // For the sake of being an "example" addon, I'll keep the logic simple.
            msg(sender(ctx), """
                              <gold>Hexalon Minecraft Example Addon
                              <gold>Check out Hexalon @ https://github.com/HexalonMC/Hexalon
                              """);
        }));
    }
}
