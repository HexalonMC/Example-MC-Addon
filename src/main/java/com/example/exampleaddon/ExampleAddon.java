package com.example.exampleaddon;

import org.bukkit.plugin.java.JavaPlugin;

public final class ExampleAddon extends JavaPlugin
{
    @Override
    public void onEnable()
    {
        // Since we are only using the Minecraft helpers, we do not need to check if the Hexalon API is available.
        // This is because having Hexalon on the server is 100% optional if only using Minecraft-only packages.
        // So, with that said, we continue as normal.
    }

    @Override
    public void onDisable()
    {
        getSLF4JLogger().info("Goodbye!");
    }
}
