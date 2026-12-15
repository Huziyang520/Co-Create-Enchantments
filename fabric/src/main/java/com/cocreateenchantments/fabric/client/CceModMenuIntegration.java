// Mod Menu 集成：在模组列表上提供配置入口。

package com.cocreateenchantments.fabric.client;

import com.cocreateenchantments.CoCreateEnchantments;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;

@Environment(EnvType.CLIENT)
public final class CceModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parent -> FabricLoader.getInstance().getModContainer(CoCreateEnchantments.MOD_ID)
				.map(container -> new ConfigurationScreen(container, parent)).orElse(null);
	}
}
