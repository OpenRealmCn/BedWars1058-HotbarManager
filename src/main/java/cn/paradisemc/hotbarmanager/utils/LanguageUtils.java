package cn.paradisemc.hotbarmanager.utils;

import com.andrei1058.bedwars.api.BedWars;
import com.andrei1058.bedwars.proxy.BedWarsProxy;
import com.andrei1058.bedwars.proxy.api.Language;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LanguageUtils {

   public static Map<String, YamlConfiguration> lang = new HashMap<>();

   public YamlConfiguration getPlayerLanguage(Player player) {
      if (this.isBedWarsProxyPresent()) {
         String iso = BedWarsProxy.getAPI().getLanguageUtil().getPlayerLanguage(player).getIso();
         return lang.get(iso);
      } else if (this.isBedWars1058Present()) {
         BedWars bedWars = Bukkit.getServicesManager().getRegistration(BedWars.class).getProvider();
         return bedWars.getPlayerLanguage(player).getYml();
      }
      return null;
   }

   public void addLanguagePaths() {
      try {
         if (this.isBedWarsProxyPresent()) {
            File langFolder = new File("plugins/BedWarsProxy/Languages");
            File[] files = langFolder.listFiles();

            if (files != null) {
               for (File file : files) {
                  YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
                  yaml.options().copyDefaults(true);
                  addDefaults(yaml);
                  yaml.save(file);
               }
            }

            for (Language language : BedWarsProxy.getAPI().getLanguageUtil().getLanguages()) {
               File msgFile = new File("plugins/BedWarsProxy/Languages/messages_" + language.getIso() + ".yml");
               if (msgFile.exists()) {
                  YamlConfiguration yaml = YamlConfiguration.loadConfiguration(msgFile);
                  lang.put(language.getIso(), yaml);
               }
            }

         } else if (this.isBedWars1058Present()) {
            for (com.andrei1058.bedwars.api.language.Language language : com.andrei1058.bedwars.api.language.Language.getLanguages()) {
               YamlConfiguration yaml = language.getYml();
               addDefaults(yaml);
               language.save();
            }
         }
      } catch (IOException e) {
         e.printStackTrace();
      }
   }

   private void addDefaults(YamlConfiguration yaml) {
      yaml.addDefault("addons.hotbar-manager.Manager-gui.inv-name", "Hotbar Manager");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.category-lore", new String[]{
              "&7Drag this to a hotbar slot below",
              "&7to favour that slot when",
              "&7purchasing an item in this",
              "&7category or on spawn.",
              " ",
              "&eClick to drag!"
      });
      yaml.addDefault("addons.hotbar-manager.Manager-gui.blocks-category-name", "&aBlocks");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.melee-category-name", "&aMelee");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.tools-category-name", "&aTools");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.ranged-category-name", "&aRanged");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.potions-category-name", "&aPotions");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.utility-category-name", "&aUtility");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.compass-category-name", "&aCOMPASS");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.compass-lore", new String[]{
              "&7Drag this to the slot your",
              "&7compass will be set on spawn.",
              " ",
              "&4If no slot has a compass , you",
              "&4will not be given one.",
              " ",
              "&eClick to drag!"
      });
      yaml.addDefault("addons.hotbar-manager.Manager-gui.back-button-name", "&a Go Back");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.back-button-lore", new String[]{
              "&7Click to go back",
              "&7to Quick Buy Shop."
      });
      yaml.addDefault("addons.hotbar-manager.Manager-gui.hotbar-reset-button-name", "&4Reset to Default");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.hotbar-reset-button-lore", new String[]{
              "&7Click to reset your",
              "&7hotbar to default."
      });
      yaml.addDefault("addons.hotbar-manager.Manager-gui.hotbar-present-items-lore", new String[]{
              "&7{category} &7items will prioritize ",
              "&7this slot!",
              "&7Current slot: &e {slot}",
              " ",
              "&eClick to remove from hotbar!"
      });
      yaml.addDefault("addons.hotbar-manager.hotbar-manager-opener-shop-name", "&aHotbar Manager");
      yaml.addDefault("addons.hotbar-manager.hotbar-manager-opener-shop-lore", new String[]{
              "&7Edit preferred slots for",
              "&7any item in the shop.",
              "&7 ",
              "&eClick to edit!"
      });
      yaml.addDefault("addons.hotbar-manager.successfully-added-item-to-hotbar-slot-message", "&eSuccessfully added item to your hotbar!");
      yaml.addDefault("addons.hotbar-manager.successfully-resetted-hotbar-message", "&eSuccessfully resetted your hotbar!");
      yaml.addDefault("addons.hotbar-manager.successfully-removed-item-from-hotbar-slot-message", "&eSuccessfully removed item from your hotbar!");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.separator.name", "&7↑ Categories");
      yaml.addDefault("addons.hotbar-manager.Manager-gui.separator.lore", new String[]{"&7↓ Hotbar"});
      yaml.addDefault("addons.hotbar-manager.Selection-gui.inv-name", "Select slot...");
   }

   public boolean isBedWars1058Present() {
      return Bukkit.getPluginManager().getPlugin("BedWars1058") != null;
   }

   public boolean isBedWarsProxyPresent() {
      return Bukkit.getPluginManager().getPlugin("BedWarsProxy") != null;
   }
}