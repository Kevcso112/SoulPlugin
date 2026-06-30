package me.palegarden;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.UUID;

public class Main extends JavaPlugin implements Listener {

    @Override
        public void onEnable() {
                Bukkit.getPluginManager().registerEvents(this, this);
                        getLogger().info("SoulPlugin elindult!");
                            }

                                // 💀 játékos halál → lélek item
                                    @EventHandler
                                        public void onDeath(PlayerDeathEvent e) {
                                                Player victim = e.getEntity();
                                                        Player killer = victim.getKiller();

                                                                if (killer == null) return;

                                                                        ItemStack soul = new ItemStack(Material.AMETHYST_SHARD);
                                                                                ItemMeta meta = soul.getItemMeta();

                                                                                        meta.setDisplayName("§5Lélek");
                                                                                                meta.setLore(List.of(victim.getUniqueId().toString()));

                                                                                                        soul.setItemMeta(meta);

                                                                                                                victim.getWorld().dropItemNaturally(victim.getLocation(), soul);
                                                                                                                    }

                                                                                                                        // 🧿 jobb klikk → visszahozás
                                                                                                                            @EventHandler
                                                                                                                                public void onUse(PlayerInteractEvent e) {

                                                                                                                                        if (e.getItem() == null) return;

                                                                                                                                                if (e.getAction() != Action.RIGHT_CLICK_AIR &&
                                                                                                                                                            e.getAction() != Action.RIGHT_CLICK_BLOCK) return;

                                                                                                                                                                    ItemStack item = e.getItem();

                                                                                                                                                                            if (item.getType() != Material.AMETHYST_SHARD) return;
                                                                                                                                                                                    if (!item.hasItemMeta()) return;

                                                                                                                                                                                            ItemMeta meta = item.getItemMeta();
                                                                                                                                                                                                    if (meta.getLore() == null || meta.getLore().isEmpty()) return;

                                                                                                                                                                                                            try {
                                                                                                                                                                                                                        UUID uuid = UUID.fromString(meta.getLore().get(0));
                                                                                                                                                                                                                                    Player target = Bukkit.getPlayer(uuid);

                                                                                                                                                                                                                                                if (target == null) {
                                                                                                                                                                                                                                                                e.getPlayer().sendMessage("§cA játékos nincs online!");
                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                        Location loc;

                                                                                                                                                                                                                                                                                                                    if (e.getClickedBlock() != null) {
                                                                                                                                                                                                                                                                                                                                    loc = e.getClickedBlock().getLocation().add(0.5, 1, 0.5);
                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                loc = e.getPlayer().getLocation();
                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                        target.teleport(loc);
                                                                                                                                                                                                                                                                                                                                                                                                    target.sendMessage("§aVisszahoztak a Lélekből!");

                                                                                                                                                                                                                                                                                                                                                                                                                item.setAmount(item.getAmount() - 1);
                                                                                                                                                                                                                                                                                                                                                                                                                            e.setCancelled(true);

                                                                                                                                                                                                                                                                                                                                                                                                                                    } catch (Exception ex) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                e.getPlayer().sendMessage("§cHibás lélek item!");
                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                            }