 .component(DataComponentTypes.LORE, new LoreComponent(List.of(
                    Text.literal(""),
                    Text.literal("Set Bonus:").formatted(Formatting.GOLD, Formatting.BOLD),
                    Text.literal("  ▪ Wearer: ").formatted(Formatting.GRAY)
                        .append(Text.literal("Strength I").formatted(Formatting.RED)),
                    Text.literal("  ▪ Nearby Players: ").formatted(Formatting.GRAY)
                        .append(Text.literal("Weakness I").formatted(Formatting.DARK_GRAY)),
                    Text.literal(""),
                    Text.literal("\"Forged in the fires of Mount Doom,").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
                    Text.literal("this armor drains the strength").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC),
                    Text.literal("of those who dare stand near.\"").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC)
                )))