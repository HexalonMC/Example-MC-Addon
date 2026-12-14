package com.example.exampleaddon;

import me.gamingto12.api.minecraft.command.CommandLoader;
import me.gamingto12.api.minecraft.listener.ListenerLoader;
import org.bukkit.plugin.java.JavaPlugin;

public final class ExampleAddon extends JavaPlugin
{
    @Override
    public void onEnable()
    {
        // Since we are only using the Minecraft helpers, we do not need to check if the Hexalon API is available.
        // This is because having Hexalon on the server is 100% optional if only using Minecraft-only packages.
        // So, with that said, we continue as normal.
        new CommandLoader(this, "com.example.exampleaddon.cmd").registerOn();
        getSLF4JLogger().info("Loaded commands");

        new ListenerLoader(this, "com.example.exampleaddon.listener").loadListeners();
        getSLF4JLogger().info("Loaded listeners");
    }

    @Override
    public void onDisable()
    {
        new ListenerLoader(this, "com.example.exampleaddon.listener").unloadListeners();
        getSLF4JLogger().info("Goodbye!");
    }
}
