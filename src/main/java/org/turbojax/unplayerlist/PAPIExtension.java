package org.turbojax.unplayerlist;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Stream;

public class PAPIExtension extends PlaceholderExpansion {
    @Override
    public @NotNull String getIdentifier() {
        return "unplayerlist";
    }

    @Override
    public @NotNull String getAuthor() {
        return "TurboJax07";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {
        StringBuilder builder = new StringBuilder();
        List<OfflinePlayer> players = Bukkit.getOnlinePlayers().stream().map(p -> (OfflinePlayer) p).toList();
        Stream.of(Bukkit.getOfflinePlayers()).filter(p -> !players.contains(p)).forEach(p -> {
            builder.append("- ");
            builder.append(p.getName());
            builder.append("\n");
        });

        return builder.toString();
    }
}
