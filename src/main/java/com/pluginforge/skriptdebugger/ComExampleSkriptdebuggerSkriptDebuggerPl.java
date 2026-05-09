package com.pluginforge.skriptdebugger;

import org.bukkit.plugin.java.JavaPlugin;

public final class ComExampleSkriptdebuggerSkriptDebuggerPl extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("SkriptDebugger v1.0 enabled.");
        getCommand("skreload").setExecutor(new SkreloadCommand());
        getCommand("skenable").setExecutor(new SkenableCommand());
        getCommand("skdisable").setExecutor(new SkdisableCommand());
        getCommand("skunload").setExecutor(new SkunloadCommand());
        getCommand("sklist").setExecutor(new SklistCommand());
        getCommand("skinfo").setExecutor(new SkinfoCommand());
        getCommand("skreloadall").setExecutor(new SkreloadallCommand());
        getCommand("skenableall").setExecutor(new SkenableallCommand());
        getCommand("skdisableall").setExecutor(new SkdisableallCommand());
        getCommand("skunloadall").setExecutor(new SkunloadallCommand());

    }

    @Override
    public void onDisable() {
        getLogger().info("SkriptDebugger disabled.");
    }
}
