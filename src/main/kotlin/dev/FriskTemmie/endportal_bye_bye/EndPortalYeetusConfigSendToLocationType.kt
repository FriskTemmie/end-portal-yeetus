package dev.FriskTemmie.endportal_bye_bye

import net.minecraft.resources.ResourceLocation

enum class EndPortalYeetusConfigSendToLocationType (val path: String) {
    DoesNothing("doesnothing"),
    TeleportsToSpawn("teleportstospawn"),
    TeleportsToHome("teleportstohome");
    val title get() = ResourceLocation.fromNamespaceAndPath("endportalyeetus", "config.$path.name")
    val description get() = ResourceLocation.fromNamespaceAndPath("endportalyeetus", "config.$path.description")
}