package com.serilum.omegamute.fabric.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.collective.functions.CommandConfirmFunctions;
import com.serilum.omegamute.cmds.CommandOmega;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;

public class FabricCommandOmega {
	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommands.literal("omegamute")
			.then(ClientCommands.literal("reload")
			.executes((command) -> {
				return CommandOmega.reload();
			}))

			.then(ClientCommands.literal("query")
			.executes((command) -> {
				return CommandOmega.query();
			}))

			.then(ClientCommands.literal("listen")
			.executes((command) -> {
				return CommandOmega.listen(false);
			}))
			.then(ClientCommands.literal("listen")
			.then(ClientCommands.literal("all")
			.executes((command) -> {
				return CommandOmega.listen(true);
			})))

			.then(ClientCommands.literal("mute")
			.then(ClientCommands.argument("string-contains", StringArgument.greedyString())
			.executes((command) -> {
				return CommandOmega.mute(StringArgument.getString(command, "string-contains"));
			})))

			.then(ClientCommands.literal("cull")
			.then(ClientCommands.argument("cull-time", IntegerArgument.integer(0, 3600))
			.then(ClientCommands.argument("string-contains", StringArgument.greedyString())
			.executes((command) -> {
				return CommandOmega.cull(StringArgument.getString(command, "string-contains"), IntegerArgument.getInteger(command, "cull-time"));
			}))))

			.then(ClientCommands.literal("unmute")
			.then(ClientCommands.argument("string-contains", StringArgument.greedyString())
			.executes((command) -> {
				return CommandOmega.unmute(StringArgument.getString(command, "string-contains"));
			})))

			.then(ClientCommands.literal("settings")
			.then(ClientCommands.literal("serilum")
			.executes((command) -> {
				return CommandConfirmFunctions.askToConfirm(command, CommandOmega.getSettingsWarning(), () -> CommandOmega.applySettings("serilum"));
			})
			.then(ClientCommands.literal("confirm")
			.executes((command) -> {
				return CommandConfirmFunctions.confirm(command);
			}))))
		);
	}
}
