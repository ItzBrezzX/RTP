package com.kingbrezz.rtp.core.commands;

import com.kingbrezz.rtp.core.commands.types.CmdBiome;
import com.kingbrezz.rtp.core.commands.types.CmdDeveloper;
import com.kingbrezz.rtp.core.commands.types.CmdEdit;
import com.kingbrezz.rtp.core.commands.types.CmdHelp;
import com.kingbrezz.rtp.core.commands.types.CmdInfo;
import com.kingbrezz.rtp.core.commands.types.CmdLocation;
import com.kingbrezz.rtp.core.commands.types.CmdLogger;
import com.kingbrezz.rtp.core.commands.types.CmdPlayer;
import com.kingbrezz.rtp.core.commands.types.CmdPlayerSudo;
import com.kingbrezz.rtp.core.commands.types.CmdQueue;
import com.kingbrezz.rtp.core.commands.types.CmdReload;
import com.kingbrezz.rtp.core.commands.types.CmdTest;
import com.kingbrezz.rtp.core.commands.types.CmdVersion;
import com.kingbrezz.rtp.core.commands.types.CmdWorld;

public enum RTPCommandType {
   BIOME(new CmdBiome()),
   EDIT(new CmdEdit()),
   HELP(new CmdHelp()),
   INFO(new CmdInfo()),
   LOCATION(new CmdLocation()),
   PLAYER(new CmdPlayer()),
   PLAYERSUDO(new CmdPlayerSudo()),
   QUEUE(new CmdQueue(), true),
   RELOAD(new CmdReload()),
   TEST(new CmdTest(), true),
   VERSION(new CmdVersion()),
   WORLD(new CmdWorld()),
   DEV(new CmdDeveloper(), true),
   LOGGER(new CmdLogger(), true);

   private final RTPCommand cmd;
   private boolean debugOnly = false;

   private RTPCommandType(RTPCommand cmd) {
      this.cmd = cmd;
   }

   private RTPCommandType(RTPCommand cmd, boolean debugOnly) {
      this.cmd = cmd;
      this.debugOnly = debugOnly;
   }

   public boolean isDebugOnly() {
      return this.debugOnly;
   }

   public RTPCommand getCmd() {
      return this.cmd;
   }

   // $FF: synthetic method
   private static RTPCommandType[] $values() {
      return new RTPCommandType[]{BIOME, EDIT, HELP, INFO, LOCATION, PLAYER, PLAYERSUDO, QUEUE, RELOAD, TEST, VERSION, WORLD, DEV, LOGGER};
   }
}
